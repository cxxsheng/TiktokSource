package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.Size;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ABUserProfileCustomDisk;
import com.ss.android.ugc.aweme.experiment.StaticImageReuseExternalImageExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxPostTabLayoutStyleExp;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.experiment.LandscapeHomepageCoverExperiment;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget.FixRatioRoundFrameLayout;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DXR, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXR extends AbstractC1040350d4Q<C1DYV> {
    public SmartImageView LJIIIIZZ;
    public FixRatioRoundFrameLayout LJIIIZ;
    public boolean LJIIJ;
    public Size LJIIJJI;
    public boolean LJIIL;
    public Integer LJIILIIL;
    public C2261611DXg LJIILJJIL;
    public DuxImageView LJIILLIIL;
    public int LJIJI;
    public final String LJI = "VideoCoverComponent";
    public final boolean LJII = true;
    public final C501990Jfe LJIILL = new C501990Jfe();
    public final C1892700zFB LJIIZILJ = new C1892700zFB();
    public final C1893830zH0 LJIJ = new C1893830zH0();
    public final C1DXV LJIJJ = new DummyImageDisplayListener() { // from class: X.1DXV
        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
        public final void onFailed(Uri uri, View view, Throwable th) {
            String message;
            Intrinsics.checkNotNullParameter(uri, "uri");
            if (C330901Aa.LIZ) {
                C1DXT c1dxtLIZ = C1DXD.LIZ(this.LIZIZ);
                if (c1dxtLIZ != null) {
                    c1dxtLIZ.LJJIIJZLJL(this.LIZIZ.LJIIJJI().getLayoutPosition());
                }
                C1DXR c1dxr = this.LIZIZ;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                c1dxr.LJJIII(String.valueOf(message));
                this.LIZIZ.LJIILIIL = null;
            }
        }

        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) throws JSONException {
            Integer numValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            int i;
            C1DXT c1dxtLIZ;
            C1DXT c1dxtLIZ2;
            Intrinsics.checkNotNullParameter(uri, "uri");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onComplete1: imageInfo.w=");
            Aweme aweme = null;
            if (imageInfo != null) {
                numValueOf = Integer.valueOf(imageInfo.getWidth());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" imageInfo.h=");
            if (imageInfo != null) {
                numValueOf2 = Integer.valueOf(imageInfo.getHeight());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            sb.append(",type is ");
            if (imageInfo != null) {
                numValueOf3 = Integer.valueOf(imageInfo.LIZJ);
            } else {
                numValueOf3 = null;
            }
            sb.append(numValueOf3);
            sb.append(",position is ");
            sb.append(this.LIZIZ.LJIIJJI().getLayoutPosition());
            StringBuilderCache.release(sb);
            if (C330901Aa.LIZ && (c1dxtLIZ2 = C1DXD.LIZ(this.LIZIZ)) != null) {
                c1dxtLIZ2.LJJIIZ(this.LIZIZ.LJIIJJI().getLayoutPosition());
            }
            int layoutPosition = this.LIZIZ.LJIIJJI().getLayoutPosition();
            C1DXT c1dxtLIZ3 = C1DXD.LIZ(this.LIZIZ);
            int i2 = -1;
            if (c1dxtLIZ3 != null) {
                i = c1dxtLIZ3.LJIIIIZZ;
            } else {
                i = -1;
            }
            if (imageInfo != null) {
                i2 = imageInfo.LIZJ;
            }
            if (C00EM.LIZ) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tab_name", C19292310Sw.LIZIZ(i));
                jSONObject.put("image_type", i2);
                jSONObject.put("position", layoutPosition);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_cover_success_monitor", jSONObject, "com.ss.android.ugc.aweme.profile.tab2.vh.components.VideoCoverComponent", "com.ss.android.ugc.aweme.profile.tab2.vh.components.VideoCoverComponent", "reportImageLoadSuccess", "(III)V", "0");
            }
            if ((imageInfo == null || imageInfo.getWidth() > imageInfo.getHeight()) && (c1dxtLIZ = C1DXD.LIZ(this.LIZIZ)) != null) {
                C1DYV c1dyv = (C1DYV) this.LIZIZ.LIZLLL;
                if (c1dyv != null) {
                    aweme = c1dyv.LIZ;
                }
                if (c1dxtLIZ.LJJIJ(aweme)) {
                    if (LandscapeHomepageCoverExperiment.LIZ() || LandscapeHomepageCoverExperiment.LIZIZ()) {
                        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                        SmartImageView smartImageView = this.LIZIZ.LJIIIIZZ;
                        Intrinsics.checkNotNull(smartImageView);
                        smartImageView.getHierarchy().setActualImageScaleType(scaleType);
                        this.LIZIZ.LJJIIJZLJL();
                    }
                }
            }
        }
    };
    public final C1DXY LJIJJLI = new C874250YBg() { // from class: X.1DXY
        @Override // X.C874250YBg, X.InterfaceC1893820zGz
        public final void LIZJ() {
            Aweme aweme;
            C1DXT c1dxtLIZ = C1DXD.LIZ(this.LIZ);
            if (c1dxtLIZ != null) {
                C1DYV c1dyv = (C1DYV) this.LIZ.LIZLLL;
                if (c1dyv != null) {
                    aweme = c1dyv.LIZ;
                } else {
                    aweme = null;
                }
                if (c1dxtLIZ.LJJIJ(aweme)) {
                    if (LandscapeHomepageCoverExperiment.LIZ() || LandscapeHomepageCoverExperiment.LIZIZ()) {
                        this.LIZ.LJJIIJZLJL();
                    }
                }
            }
        }

        @Override // X.C874250YBg, X.InterfaceC1893820zGz
        public final void LIZIZ(SmartImageView coverView) {
            Intrinsics.checkNotNullParameter(coverView, "coverView");
            if (C330901Aa.LIZ) {
                C1DXT c1dxtLIZ = C1DXD.LIZ(this.LIZ);
                if (c1dxtLIZ != null) {
                    c1dxtLIZ.LJJIIJZLJL(this.LIZ.LJIIJJI().getLayoutPosition());
                }
                this.LIZ.LJIILIIL = null;
            }
        }

        @Override // X.InterfaceC1893820zGz
        public final void LIZ(SmartImageView coverView, ImageInfo imageInfo) {
            Integer numValueOf;
            Integer numValueOf2;
            C1DXT c1dxtLIZ;
            C1DXT c1dxtLIZ2;
            Intrinsics.checkNotNullParameter(coverView, "coverView");
            if (C330901Aa.LIZ && (c1dxtLIZ2 = C1DXD.LIZ(this.LIZ)) != null) {
                c1dxtLIZ2.LJJIIZ(this.LIZ.LJIIJJI().getLayoutPosition());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onComplete2: imageInfo.w=");
            Aweme aweme = null;
            if (imageInfo != null) {
                numValueOf = Integer.valueOf(imageInfo.getWidth());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" imageInfo.h=");
            if (imageInfo != null) {
                numValueOf2 = Integer.valueOf(imageInfo.getHeight());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            StringBuilderCache.release(sb);
            if ((imageInfo == null || imageInfo.getWidth() > imageInfo.getHeight()) && (c1dxtLIZ = C1DXD.LIZ(this.LIZ)) != null) {
                C1DYV c1dyv = (C1DYV) this.LIZ.LIZLLL;
                if (c1dyv != null) {
                    aweme = c1dyv.LIZ;
                }
                if (c1dxtLIZ.LJJIJ(aweme)) {
                    if (LandscapeHomepageCoverExperiment.LIZ() || LandscapeHomepageCoverExperiment.LIZIZ()) {
                        this.LIZ.LJJIIJZLJL();
                    }
                }
            }
        }
    };

    @Override // X.AbstractC1040350d4Q
    public final boolean LJIIJ() {
        return this.LJII;
    }

    public final boolean LJJII() {
        PostLayoutType postLayoutType;
        C1DXT c1dxtLIZ = C1DXD.LIZ(this);
        if (c1dxtLIZ != null) {
            postLayoutType = c1dxtLIZ.LJIIJ;
        } else {
            postLayoutType = null;
        }
        if (postLayoutType == PostLayoutType.waterfall) {
            return true;
        }
        return false;
    }

    public final void LJJIIJZLJL() {
        PostLayoutType postLayoutType;
        C1DXT c1dxtLIZ = C1DXD.LIZ(this);
        if (c1dxtLIZ != null) {
            postLayoutType = c1dxtLIZ.LJIIJ;
        } else {
            postLayoutType = null;
        }
        if (postLayoutType == PostLayoutType.single) {
            return;
        }
        DuxImageView duxImageView = this.LJIILLIIL;
        if (duxImageView != null) {
            ViewExtensionsKt.LJIIIIZZ(duxImageView);
        }
        DuxImageView duxImageView2 = this.LJIILLIIL;
        if (duxImageView2 != null) {
            duxImageView2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    public final void LJJ() {
        Aweme aweme;
        PostLayoutType postLayoutType;
        Integer numValueOf;
        Integer numValueOf2;
        GenericDraweeHierarchy hierarchy;
        C1DYV c1dyv = (C1DYV) this.LIZLLL;
        if (c1dyv != null && (aweme = c1dyv.LIZ) != null) {
            if (LandscapeHomepageCoverExperiment.LIZJ()) {
                DuxImageView duxImageView = this.LJIILLIIL;
                Intrinsics.checkNotNull(duxImageView);
                ViewExtensionsKt.makeGone(duxImageView);
                SmartImageView smartImageView = this.LJIIIIZZ;
                if (smartImageView != null) {
                    smartImageView.setImageResource(R.color.__res_0x7f061728);
                }
                SmartImageView smartImageView2 = this.LJIIIIZZ;
                if (smartImageView2 != null) {
                    smartImageView2.setVisibility(0);
                }
                DuxImageView duxImageView2 = this.LJIILLIIL;
                if (duxImageView2 != null) {
                    duxImageView2.setImageResource(R.color.__res_0x7f061728);
                }
            }
            ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
            C1DXT c1dxtLIZ = C1DXD.LIZ(this);
            PostLayoutType postLayoutType2 = null;
            if (c1dxtLIZ != null) {
                postLayoutType = c1dxtLIZ.LJIIJ;
            } else {
                postLayoutType = null;
            }
            if (postLayoutType == PostLayoutType.single) {
                scaleType = ScalingUtils.ScaleType.CENTER_INSIDE;
            }
            SmartImageView smartImageView3 = this.LJIIIIZZ;
            if (smartImageView3 != null && (hierarchy = smartImageView3.getHierarchy()) != null) {
                hierarchy.setActualImageScaleType(scaleType);
            }
            Video video = aweme.getVideo();
            if (aweme.isCopyRightLongVideo()) {
                UrlModel urlModelLJIILJJIL = C1695730u7U.LJIILJJIL(aweme);
                if (C1902270zUc.LIZ(urlModelLJIILJJIL)) {
                    this.LJIJI = 12;
                    LJJIIJ(urlModelLJIILJJIL, this.LJIIZILJ);
                }
            } else if (video != null && video.isCallback()) {
                LJJI(video);
            } else {
                UrlModel urlModelLIZ = this.LJIILL.LIZ(aweme.getAid());
                if (!C1902270zUc.LIZ(urlModelLIZ)) {
                    LJJI(aweme.getVideo());
                } else {
                    LJJIIJ(urlModelLIZ, this.LJIIZILJ);
                    this.LJIJI = 7;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindCover() coverType: ");
            sb.append(this.LJIJI);
            sb.append(", position: ");
            sb.append(LJIIJJI().getLayoutPosition());
            sb.append(", width=");
            if (video != null) {
                numValueOf = Integer.valueOf(video.getWidth());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" height=");
            if (video != null) {
                numValueOf2 = Integer.valueOf(video.getHeight());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            sb.append(" desc=");
            sb.append(aweme.getDesc());
            StringBuilderCache.release(sb);
            if (this.LJIIL) {
                Lazy lazy = PostTabHolderHelper.LIZ;
                FixRatioRoundFrameLayout fixRatioRoundFrameLayout = this.LJIIIZ;
                SmartImageView smartImageView4 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(smartImageView4);
                int i = this.LJIJI;
                C1DXT c1dxtLIZ2 = C1DXD.LIZ(this);
                if (c1dxtLIZ2 != null) {
                    postLayoutType2 = c1dxtLIZ2.LJIIJ;
                }
                PostTabHolderHelper.LJIJI(fixRatioRoundFrameLayout, aweme, smartImageView4, i, postLayoutType2, this.LJIIJJI);
                return;
            }
            Lazy lazy2 = PostTabHolderHelper.LIZ;
            FixRatioRoundFrameLayout fixRatioRoundFrameLayout2 = this.LJIIIZ;
            SmartImageView smartImageView5 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(smartImageView5);
            int i2 = this.LJIJI;
            C1DXT c1dxtLIZ3 = C1DXD.LIZ(this);
            if (c1dxtLIZ3 != null) {
                postLayoutType2 = c1dxtLIZ3.LJIIJ;
            }
            PostTabHolderHelper.LJIJI(fixRatioRoundFrameLayout2, aweme, smartImageView5, i2, postLayoutType2, null);
        }
    }

    public static boolean LJJIFFI(UrlModel urlModel) {
        List<String> urlList;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJI(Object obj) {
        boolean z;
        if (obj instanceof Aweme) {
            C1DYV c1dyv = (C1DYV) this.LIZLLL;
            if (c1dyv == null) {
                c1dyv = new C1DYV();
            }
            c1dyv.LIZ = (Aweme) obj;
            C1DXT c1dxtLIZ = C1DXD.LIZ(this);
            if (c1dxtLIZ != null) {
                z = c1dxtLIZ.LJIILIIL;
            } else {
                z = false;
            }
            c1dyv.LIZIZ = z;
            return c1dyv;
        }
        return null;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        C1DYV state = (C1DYV) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme != null) {
            if (state.LIZIZ) {
                LJJ();
                C1DY8 c1dy8LIZ = C1DY8.LIZ();
                if (!((HashSet) c1dy8LIZ.LIZIZ).contains(aweme.getAid())) {
                    C1DY8 c1dy8LIZ2 = C1DY8.LIZ();
                    ((HashSet) c1dy8LIZ2.LIZIZ).add(aweme.getAid());
                    C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                    Context contextLJIIIZ = LJIIIZ();
                    c2261691DXo.getClass();
                    C2261691DXo.LJIILJJIL(contextLJIIIZ, aweme);
                }
            }
            SmartImageView smartImageView = this.LJIIIIZZ;
            if (smartImageView != null) {
                smartImageView.setForeground(LJIIIZ().getDrawable(R.drawable.__res_0x7f084eeb));
            }
        }
    }

    public final void LJJIII(String str) {
        boolean z;
        Fragment fragment;
        int i;
        int i2;
        Context applicationContext;
        Fragment fragment2;
        String str2;
        int i3;
        C1DXT c1dxtLIZ = C1DXD.LIZ(this);
        boolean z2 = false;
        if (c1dxtLIZ != null && c1dxtLIZ.LJIIIZ) {
            z = true;
        } else {
            z = false;
        }
        String str3 = null;
        if (z) {
            C19290610Sf c19290610SfLIZJ = C19287610Rb.LIZJ(c1dxtLIZ.LJJ);
            if (c19290610SfLIZJ != null) {
                str3 = c19290610SfLIZJ.LJIIJJI;
            }
        } else {
            if (c1dxtLIZ != null) {
                fragment = c1dxtLIZ.LJJ;
            } else {
                fragment = null;
            }
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(fragment);
            if (c19290610SfLIZ != null) {
                str3 = c19290610SfLIZ.LJIIJJI;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c1dxtLIZ != null && c1dxtLIZ.LJIIIZ) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_self", i);
        if (c1dxtLIZ != null) {
            if (c1dxtLIZ.LJIIIZ) {
                C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(c1dxtLIZ.LJJ);
                if (c19290810ShLIZIZ != null && C098S.LIZIZ(Boolean.valueOf(c19290810ShLIZIZ.a.LJJI()))) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                eventMapBuilderNewBuilder.appendParam("is_from_home", i3);
            }
            i2 = c1dxtLIZ.LJIIIIZZ;
        } else {
            i2 = -1;
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", C19292310Sw.LIZIZ(i2));
        if (str3 == null || str3.length() == 0) {
            z2 = true;
        }
        String str4 = "";
        if (z2 && (c1dxtLIZ == null || (str3 = c1dxtLIZ.LJIILL) == null)) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("page_enter_from", str3);
        if (c1dxtLIZ != null && (str2 = c1dxtLIZ.LJIILLIIL) != null) {
            str4 = str2;
        }
        eventMapBuilderNewBuilder.appendParam("page_enter_method", str4);
        eventMapBuilderNewBuilder.appendParam("is_dynamic_cover", Boolean.valueOf(this.LJIIJ));
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        if (c1dxtLIZ == null || (fragment2 = c1dxtLIZ.LJJ) == null || (applicationContext = fragment2.getContext()) == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        eventMapBuilderNewBuilder.appendParam("is_no_network", !NetworkUtils.isNetworkAvailable(applicationContext) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("index", LJIIJJI().getLayoutPosition());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_cover_error_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.vh.components.VideoCoverComponent", "com.ss.android.ugc.aweme.profile.tab2.vh.components.VideoCoverComponent", "mobCoverLoadFailed", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ba  */
    /* JADX WARN: Type inference failed for: r0v82, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(com.ss.android.ugc.aweme.feed.model.Video r14) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DXR.LJJI(com.ss.android.ugc.aweme.feed.model.Video):void");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIIZZ = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.LJIIIZ = (FixRatioRoundFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v4__res_0x7f0a90bb);
        this.LJIILLIIL = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.far);
        this.LJIIZILJ.LIZ(this.LJIJJ);
        this.LJIJ.LIZLLL(this.LJIJJLI);
    }

    public final void LJJIIJ(UrlModel urlModel, C1892700zFB c1892700zFB) {
        Integer numValueOf;
        int[] iArrLIZ;
        C1DXT c1dxtLIZ;
        Size size;
        String str;
        Aweme aweme;
        C1DYV c1dyv;
        Aweme aweme2;
        Video video;
        PostLayoutType postLayoutType;
        Integer width;
        GenericDraweeHierarchy hierarchy;
        PostLayoutType postLayoutType2;
        Integer numValueOf2;
        Integer numValueOf3;
        C1DXT c1dxtLIZ2 = C1DXD.LIZ(this);
        Aweme aweme3 = null;
        if (c1dxtLIZ2 != null) {
            numValueOf = Integer.valueOf(c1dxtLIZ2.LJIIIIZZ);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 16 || numValueOf.intValue() == 2)) {
            Integer num = this.LJIILIIL;
            if (urlModel != null) {
                numValueOf2 = Integer.valueOf(urlModel.hashCode());
            } else {
                numValueOf2 = null;
            }
            if (Intrinsics.areEqual(num, numValueOf2)) {
                return;
            }
            if (urlModel != null) {
                numValueOf3 = Integer.valueOf(urlModel.hashCode());
            } else {
                numValueOf3 = null;
            }
            this.LJIILIIL = numValueOf3;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        if (JxPostTabLayoutStyleExp.LIZ()) {
            C1DXT c1dxtLIZ3 = C1DXD.LIZ(this);
            if (c1dxtLIZ3 != null && (postLayoutType2 = c1dxtLIZ3.LJIIJ) != null && C2261741DXt.LIZ[postLayoutType2.ordinal()] == 1) {
                iArrLIZ = C10K4.LIZ(201);
            } else {
                iArrLIZ = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
            }
        } else if (C19512111Fk.LIZIZ.getPostCacheSerialType().isStaggerLayoutSupported() && (c1dxtLIZ = C1DXD.LIZ(this)) != null && c1dxtLIZ.LJJIFFI()) {
            iArrLIZ = C10K4.LIZ(201);
        } else {
            iArrLIZ = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
        }
        if (iArrLIZ != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
        }
        if (urlModel != null) {
            Integer width2 = urlModel.getWidth();
            Intrinsics.checkNotNullExpressionValue(width2, "getWidth(...)");
            int iIntValue = width2.intValue();
            Integer height = urlModel.getHeight();
            Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
            size = new Size(iIntValue, height.intValue());
        } else {
            size = null;
        }
        this.LJIIJJI = size;
        lightenImageRequestBuilderLoad.LJIILLIIL = 0;
        if (c1dxtLIZ2 != null) {
            C1893930zHA c1893930zHA = (C1893930zHA) ABUserProfileCustomDisk.LIZIZ.getValue();
            if (c1dxtLIZ2.LJIIIZ && c1893930zHA.LIZ()) {
                lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
                c1dxtLIZ2.getClass();
                lightenImageRequestBuilderLoad.LJJJJI = "my_profile_fresco_cache";
            }
        }
        lightenImageRequestBuilderLoad.into(this.LJIIIIZZ);
        if (c1dxtLIZ2 != null) {
            if (c1dxtLIZ2.LJIIIZ) {
                str = "AwemeViewHolder2_My";
            } else {
                str = c1dxtLIZ2.LJII;
            }
        } else {
            str = null;
        }
        lightenImageRequestBuilderLoad.callerId(str);
        lightenImageRequestBuilderLoad.display(c1892700zFB);
        DuxImageView duxImageView = this.LJIILLIIL;
        if (duxImageView != null) {
            C1DXT c1dxtLIZ4 = C1DXD.LIZ(this);
            if (c1dxtLIZ4 != null) {
                postLayoutType = c1dxtLIZ4.LJIIJ;
            } else {
                postLayoutType = null;
            }
            if (postLayoutType == PostLayoutType.single && urlModel != null && ((width = urlModel.getWidth()) == null || width.intValue() != 0)) {
                if (urlModel.getHeight().intValue() / urlModel.getWidth().intValue() >= 1.0f) {
                    ViewExtensionKt.LJI(duxImageView);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(urlModel));
                    lightenImageRequestBuilderLoad2.intoImageView(duxImageView);
                    lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad2.LJJJJL = true;
                    lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad2.blur(new BlurOptions(50, 30, 0));
                    lightenImageRequestBuilderLoad2.display();
                } else {
                    SmartImageView smartImageView = this.LJIIIIZZ;
                    if (smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
                        hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                    }
                    ViewExtensionKt.LJFF(duxImageView);
                }
            } else {
                ViewExtensionKt.LJFF(duxImageView);
            }
        }
        C1DYV c1dyv2 = (C1DYV) this.LIZLLL;
        if (c1dyv2 != null && (aweme = c1dyv2.LIZ) != null && aweme.getVideo() != null && c1dxtLIZ2 != null) {
            C1DYV c1dyv3 = (C1DYV) this.LIZLLL;
            if (c1dyv3 != null) {
                aweme3 = c1dyv3.LIZ;
            }
            if (!c1dxtLIZ2.LJJIJ(aweme3) && !StaticImageReuseExternalImageExperiment.LIZ() && (c1dyv = (C1DYV) this.LIZLLL) != null && (aweme2 = c1dyv.LIZ) != null && (video = aweme2.getVideo()) != null) {
                video.setCachedOuterCoverUrl(urlModel);
                video.setCachedOuterCoverSize(iArrLIZ);
            }
        }
    }
}

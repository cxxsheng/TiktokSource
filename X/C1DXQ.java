package X;

import O.O;
import Y.ACListenerS84S0100000_48;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.experiment.ABUserProfileCustomDisk;
import com.ss.android.ugc.aweme.experiment.StaticImageReuseExternalImageExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.experiment.LandscapeHomepageCoverExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.lefttop.LeftTopLabelType;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget.FixRatioRoundFrameLayout;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1DXQ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXQ extends AbstractC874340YBp {
    public final C501990Jfe A;
    public final DuxImageView B;
    public final C1892700zFB C;
    public final C1893830zH0 D;
    public boolean h;
    public final Context i;
    public final String j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1477705jg f4714m;
    public final View n;
    public boolean o;
    public String p;
    public long q;
    public LongPressLayout r;
    public JSONObject s;

    /* renamed from: t, reason: collision with root package name */
    public final C1DYG f4715t;
    public final C2261651DXk u;
    public final C1DY3 v;
    public final C1DXK w;
    public final FixRatioRoundFrameLayout x;
    public ConstraintLayout y;
    public int z;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        p2();
    }

    @Override // X.AbstractC874340YBp
    public final int[] j2() {
        if (C19512111Fk.LIZIZ.getPostCacheSerialType().isStaggerLayoutSupported() && this.h) {
            return C10K4.LIZ(201);
        }
        return C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p2() {
        Video video;
        float fLJII;
        Integer width;
        if (this.a == 0) {
            return;
        }
        if (LandscapeHomepageCoverExperiment.LIZJ()) {
            DuxImageView duxImageView = this.B;
            if (duxImageView != null) {
                ViewExtensionsKt.makeGone(duxImageView);
                this.B.setImageResource(R.color.__res_0x7f061728);
            }
            this.b.setImageResource(R.color.__res_0x7f061728);
            this.b.setVisibility(0);
        }
        this.b.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        Video video2 = ((Aweme) this.a).getVideo();
        if (video2 != null && video2.isCallback()) {
            q2(video2);
        } else {
            Aweme aweme = (Aweme) this.a;
            UrlModel urlModelLIZ = this.A.LIZ(aweme.getAid());
            if (!C1902270zUc.LIZ(urlModelLIZ)) {
                q2(aweme.getVideo());
            } else {
                m2(urlModelLIZ, "AwemeViewHolder2", this.C);
                this.z = 0;
            }
        }
        Lazy lazy = PostTabHolderHelper.LIZ;
        FixRatioRoundFrameLayout fixRatioRoundFrameLayout = this.x;
        Aweme aweme2 = (Aweme) this.a;
        SmartImageView coverView = this.b;
        int i = this.z;
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        if (fixRatioRoundFrameLayout != null && aweme2 != null && (video = aweme2.getVideo()) != null) {
            if (i != 1) {
                if (i != 7) {
                    fLJII = PostTabHolderHelper.LJII(Integer.valueOf(video.getWidth()), Integer.valueOf(video.getHeight()), C21629519e6.LJJJIL(aweme2));
                } else {
                    UrlModel cover = video.getCover();
                    Integer height = null;
                    if (cover != null) {
                        width = cover.getWidth();
                    } else {
                        width = null;
                    }
                    UrlModel cover2 = video.getCover();
                    if (cover2 != null) {
                        height = cover2.getHeight();
                    }
                    fLJII = PostTabHolderHelper.LJII(width, height, C21629519e6.LJJJIL(aweme2));
                }
            } else {
                fLJII = 1.3333334f;
            }
            int iLJIIJJI = (int) (PostTabHolderHelper.LJIIJJI() * fLJII);
            Lazy lazy2 = PandaViewUtils.LIZ;
            PandaViewUtils.LJIILLIIL(-1, iLJIIJJI, coverView);
            fixRatioRoundFrameLayout.LIZ(PostTabHolderHelper.LJIIJJI(), iLJIIJJI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q2(Video video) {
        boolean z;
        String str;
        if (video != null) {
            if (video.getResetCover() != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Pair<Integer, UrlModel> pairLIZLLL = C1902270zUc.LIZLLL(video);
                this.z = ((Integer) pairLIZLLL.first).intValue();
                m2((UrlModel) pairLIZLLL.second, "AwemeViewHolder2", this.C);
                return;
            }
            if (((Aweme) this.a).isMeteor()) {
                Pair<Integer, UrlModel> pairLIZIZ = C1902270zUc.LIZIZ(video);
                this.z = ((Integer) pairLIZIZ.first).intValue();
                m2((UrlModel) pairLIZIZ.second, "AwemeViewHolder2", this.C);
                return;
            }
            if (this.o) {
                str = "AwemeViewHolder2_My";
            } else {
                str = "AwemeViewHolder2_User";
            }
            if (o2(str, video)) {
                this.c = true;
                this.z = 2;
                return;
            }
            if (!C1902270zUc.LIZ((UrlModel) C1902270zUc.LIZJ(video).second)) {
                C14F6.LIZJ(this.k, this.o).LJ(getLayoutPosition());
                if (!LandscapeHomepageCoverExperiment.LIZJ()) {
                    this.b.setImageResource(R.color.__res_0x7f061728);
                }
                this.z = 0;
                return;
            }
            if (C21316618Nl.LIZ(this.k, (Aweme) this.a, this.h)) {
                if (LandscapeHomepageCoverExperiment.LIZIZ() && video.getHorizonalBlurCover() != null) {
                    m2(video.getHorizonalBlurCover(), "AwemeViewHolder2", this.C);
                    this.z = 10;
                    return;
                } else {
                    m2(video.getCover(), "AwemeViewHolder2", this.C);
                    this.z = 7;
                    return;
                }
            }
            Pair<Integer, UrlModel> pairLIZJ = C1902270zUc.LIZJ(video);
            this.z = ((Integer) pairLIZJ.first).intValue();
            m2((UrlModel) pairLIZJ.second, "AwemeViewHolder2", this.C);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r2(View view) {
        Object obj;
        Object obj2;
        boolean z;
        String authorUid;
        User author;
        String str = "null";
        if (this.a == 0) {
            obj = "null";
        } else {
            obj = "not null";
        }
        if (view == null) {
            obj2 = "null";
        } else {
            obj2 = "not null";
        }
        if (this.f4714m != null) {
            str = "not null";
        }
        ALog.d("PANDA_AwemeHolderClick", O.C("view clicked. mData is ", obj, "; v is ", obj2, "; mClickListener is ", str));
        T t2 = this.a;
        if (t2 != 0 && this.f4714m != null) {
            if (C21629519e6.LJJJLIIL((Aweme) t2) || PhotosService.LIZIZ.LJIIL((Aweme) this.a)) {
                PhotosService.LIZIZ.LJJIIJZLJL(this.i, (Aweme) this.a);
            }
            C1DY5 c1dy5 = (C1DY5) ((LinkedHashMap) this.f4715t.LIZ).get(LeftTopLabelType.ENTERPRISE_TAG);
            if (c1dy5 != null && c1dy5.isVisible()) {
                z = true;
            } else {
                z = false;
            }
            String str2 = null;
            if (z) {
                EnterpriseServiceImpl.LJJJJLL().LJJIIJ(1, 2);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("page_name", "enter_enterprise_homepage_page");
                eventMapBuilderNewBuilder.appendParam("tab_name", C19292310Sw.LIZIZ(0));
                eventMapBuilderNewBuilder.appendParam("label", C2261691DXo.LIZLLL((Aweme) this.a));
                eventMapBuilderNewBuilder.appendParam("label_source", "video_output");
                eventMapBuilderNewBuilder.appendParam("enter_from", this.p);
                eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ((Aweme) this.a));
                IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
                T t3 = this.a;
                if (t3 != 0) {
                    author = ((Aweme) t3).getAuthor();
                } else {
                    author = null;
                }
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) iEnterpriseServiceLJJJJLL.LJJIJ(author));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_video_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeViewHolder2", "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeViewHolder2", "handleNormalClick", "(Landroid/view/View;)V", "0");
            }
            if ("related_video".equals(this.v.LIZ)) {
                HashMap map = new HashMap();
                map.put("enter_from", "others_homepage");
                map.put("to_user_id", ((Aweme) this.a).getAuthorUid());
                map.put("area", UGCMonitor.TYPE_VIDEO);
                ProfileMobEvent.LIZJ(ProfileMobEvent.Name.search_related_anchor_click, map, this.s);
            }
            this.f4714m.onClick(view, (Aweme) this.a, this.j);
            T t4 = this.a;
            if (t4 != 0) {
                authorUid = ((Aweme) t4).getAuthorUid();
            } else {
                authorUid = "";
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("author_id", authorUid);
            eventMapBuilderNewBuilder2.appendParam("enter_from", this.j);
            eventMapBuilderNewBuilder2.appendParam("group_id", C21629519e6.LJFF((Aweme) this.a));
            eventMapBuilderNewBuilder2.appendParam("tab_name", C19292310Sw.LIZIZ(this.k));
            Iterator it = ((LinkedHashMap) this.f4715t.LIZ).values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String strLJJLIIIIJ = ((C1DY5) it.next()).LJJLIIIIJ();
                if (strLJJLIIIIJ != null) {
                    str2 = strLJJLIIIIJ;
                    break;
                }
            }
            eventMapBuilderNewBuilder2.appendParam("coverlabel_title", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_client_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeViewHolder2", "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeViewHolder2", "handleNormalClick", "(Landroid/view/View;)V", "0");
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder3.appendParam("enter_from", this.j);
            eventMapBuilderNewBuilder3.appendParam("tab_name", C19292310Sw.LIZIZ(this.k));
            eventMapBuilderNewBuilder3.appendParam("second_tab_name", "all");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("client_click", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeViewHolder2", "com.ss.android.ugc.aweme.profile.deprecated.OldAwemeViewHolder2", "handleNormalClick", "(Landroid/view/View;)V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874340YBp
    public final boolean o2(String str, Video video) {
        ScaleType scaleType;
        if (video.isUseStaticCover()) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            int i = this.k;
            c2261691DXo.getClass();
            if ((i == 0 || i == 2 || i == 16) && this.h) {
                return false;
            }
        }
        if (C21316618Nl.LIZ(this.k, (Aweme) this.a, this.h) && (LandscapeHomepageCoverExperiment.LIZ() || LandscapeHomepageCoverExperiment.LIZIZ())) {
            scaleType = ScaleType.FIT_CENTER;
        } else {
            scaleType = null;
        }
        if (i2()) {
            int i2 = C1893800zGx.LIZ;
            if (C1893800zGx.LIZIZ(this.b, video, str, true, this.D, null, false, scaleType)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874340YBp
    public final void m2(UrlModel urlModel, String str, ImageDisplayListener imageDisplayListener) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        int[] iArrJ2 = j2();
        if (iArrJ2 != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArrJ2);
        }
        lightenImageRequestBuilderLoad.LJIILLIIL = 0;
        C1893930zHA c1893930zHA = (C1893930zHA) ABUserProfileCustomDisk.LIZIZ.getValue();
        if (this.o && c1893930zHA.LIZ()) {
            lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
            lightenImageRequestBuilderLoad.LJJJJI = "my_profile_fresco_cache";
        }
        String str2 = "AwemeViewHolder2_My";
        if (imageDisplayListener == null) {
            lightenImageRequestBuilderLoad.into(this.b);
            if (!this.o) {
                str2 = "AwemeViewHolder2_User";
            }
            lightenImageRequestBuilderLoad.callerId(str2);
            lightenImageRequestBuilderLoad.display();
        } else {
            lightenImageRequestBuilderLoad.into(this.b);
            if (!this.o) {
                str2 = "AwemeViewHolder2_User";
            }
            lightenImageRequestBuilderLoad.callerId(str2);
            lightenImageRequestBuilderLoad.display(imageDisplayListener);
        }
        T t2 = this.a;
        if (t2 != 0 && ((Aweme) t2).getVideo() != null) {
            if (!C21316618Nl.LIZ(this.k, (Aweme) this.a, this.h) && !StaticImageReuseExternalImageExperiment.LIZ()) {
                ((Aweme) this.a).getVideo().setCachedOuterCoverUrl(urlModel);
                ((Aweme) this.a).getVideo().setCachedOuterCoverSize(iArrJ2);
            }
        }
    }

    public C1DXQ(View view, String str, InterfaceC1477705jg interfaceC1477705jg) {
        super(view);
        C1DYG c1dyg = new C1DYG();
        this.f4715t = c1dyg;
        this.u = new C2261651DXk();
        this.v = new C1DY3();
        this.w = new C1DXK();
        this.z = 0;
        this.A = new C501990Jfe();
        DummyImageDisplayListener dummyImageDisplayListener = new DummyImageDisplayListener() { // from class: X.1DXZ
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view2, Throwable th) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                if (imageInfo != null && imageInfo.getWidth() <= imageInfo.getHeight()) {
                    return;
                }
                C1DXQ c1dxq = this.LIZIZ;
                if (C21316618Nl.LIZ(c1dxq.k, (Aweme) c1dxq.a, c1dxq.h)) {
                    if (LandscapeHomepageCoverExperiment.LIZ() || LandscapeHomepageCoverExperiment.LIZIZ()) {
                        this.LIZIZ.b.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                        DuxImageView duxImageView = this.LIZIZ.B;
                        if (duxImageView != null) {
                            ViewExtensionsKt.LJIIIIZZ(duxImageView);
                            this.LIZIZ.B.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        }
                    }
                }
            }
        };
        C874250YBg c874250YBg = new C874250YBg() { // from class: X.1DXi
            @Override // X.C874250YBg, X.InterfaceC1893820zGz
            public final void LIZIZ(SmartImageView smartImageView) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C874250YBg, X.InterfaceC1893820zGz
            public final void LIZJ() {
                DuxImageView duxImageView;
                C1DXQ c1dxq = this.LIZ;
                if (C21316618Nl.LIZ(c1dxq.k, (Aweme) c1dxq.a, c1dxq.h)) {
                    if ((LandscapeHomepageCoverExperiment.LIZ() || LandscapeHomepageCoverExperiment.LIZIZ()) && (duxImageView = this.LIZ.B) != null) {
                        ViewExtensionsKt.LJIIIIZZ(duxImageView);
                        this.LIZ.B.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1893820zGz
            public final void LIZ(SmartImageView smartImageView, ImageInfo imageInfo) {
                DuxImageView duxImageView;
                if (imageInfo != null && imageInfo.getWidth() <= imageInfo.getHeight()) {
                    return;
                }
                C1DXQ c1dxq = this.LIZ;
                if (C21316618Nl.LIZ(c1dxq.k, (Aweme) c1dxq.a, c1dxq.h)) {
                    if ((LandscapeHomepageCoverExperiment.LIZ() || LandscapeHomepageCoverExperiment.LIZIZ()) && (duxImageView = this.LIZ.B) != null) {
                        ViewExtensionsKt.LJIIIIZZ(duxImageView);
                        this.LIZ.B.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                }
            }
        };
        this.n = view;
        this.j = str;
        this.i = view.getContext();
        this.B = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.far);
        C1892700zFB c1892700zFB = new C1892700zFB();
        this.C = c1892700zFB;
        c1892700zFB.LIZ(dummyImageDisplayListener);
        C1893830zH0 c1893830zH0 = new C1893830zH0();
        this.D = c1893830zH0;
        c1893830zH0.LIZLLL(c874250YBg);
        this.h = false;
        LongPressLayout longPressLayout = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p23);
        this.r = longPressLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressLayout, new ACListenerS84S0100000_48(this, 36));
        this.f4714m = interfaceC1477705jg;
        if (this.h) {
            ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
            this.y = constraintLayout;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS84S0100000_48(this, 36));
            this.f4714m = interfaceC1477705jg;
        }
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        this.b.setAnimationListener(this.g);
        ((LinkedHashMap) c1dyg.LIZ).clear();
        for (LeftTopLabelType leftTopLabelType : LeftTopLabelType.values()) {
            c1dyg.LIZ.put(leftTopLabelType, leftTopLabelType.newLabelInstance());
        }
        Iterator it = ((LinkedHashMap) c1dyg.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((C1DY5) ((Map.Entry) it.next()).getValue()).LIZ(view);
        }
        C2261651DXk c2261651DXk = this.u;
        c2261651DXk.getClass();
        c2261651DXk.LIZJ = new C1693150u3K((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lkx));
        c2261651DXk.LJ = new C1693150u3K((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i_n_res_0x7f0a3f44));
        c2261651DXk.LJII = new C1693150u3K((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zyo));
        c2261651DXk.LJIIJ = new C1693150u3K((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yxw));
        c2261651DXk.LJIIJJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4et_res_0x7f0ac56a);
        C1DXK c1dxk = this.w;
        c1dxk.getClass();
        c1dxk.LIZ = view.getContext();
        c1dxk.LJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4fo_res_0x7f0ac58d);
        c1dxk.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2wp_res_0x7f0abb9e);
        c1dxk.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4gk_res_0x7f0ac5b3);
        c1dxk.LJII = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wwy);
        c1dxk.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3hz_res_0x7f0abf97);
        c1dxk.LJIILL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12h_res_0x7f0ab63c);
        c1dxk.LJIILLIIL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3jp_res_0x7f0abfe1);
        c1dxk.LJIILJJIL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.onm);
        c1dxk.LJIIZILJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2fy_res_0x7f0ab8f7);
        c1dxk.LJIJJ = new C1693150u3K((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yxt));
        c1dxk.LJJI = new C1693150u3K((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u3m));
        C1DY3 c1dy3 = this.v;
        c1dy3.getClass();
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n9_);
        c1dy3.LIZLLL = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2b4d);
        c1dy3.LJ = view;
        c1dy3.LJFF = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vv6);
        c1dy3.LJI = new C1DWZ(new C1693150u3K((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_z_res_0x7f0aa49c)));
        C1DXK c1dxk2 = this.w;
        C2261651DXk c2261651DXk2 = this.u;
        c1dxk2.LIZIZ = c2261651DXk2;
        c1dxk2.LIZJ = this;
        C1DY3 c1dy32 = this.v;
        c1dy32.getClass();
        C1DYG c1dyg2 = this.f4715t;
        c1dy32.LIZJ = c1dyg2;
        c2261651DXk2.LIZ = c1dyg2;
        this.x = (FixRatioRoundFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v4__res_0x7f0a90bb);
    }
}

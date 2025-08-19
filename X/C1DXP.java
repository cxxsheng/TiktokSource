package X;

import O.O;
import Y.ACListenerS84S0100000_48;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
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
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.experiment.StaticImageReuseExternalImageExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.experiment.LandscapeHomepageCoverExperiment;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCoverDiggTintExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;

/* renamed from: X.1DXP, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1DXP extends AbstractC874340YBp {
    public final ViewStub A;
    public final DuxTextView B;
    public final DuxImageView C;
    public C1892700zFB D;
    public C1893830zH0 E;
    public Drawable F;
    public Drawable G;
    public Drawable H;
    public final LongPressLayout H0;
    public Drawable I;

    /* renamed from: J, reason: collision with root package name */
    public Drawable f4708J;
    public Drawable K;
    public boolean L;
    public final C501990Jfe M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f4709O;
    public final InterfaceC1477705jg P;
    public final View Q;
    public C1DWZ R;
    public final FrameLayout S;
    public final C19PN T;
    public final View U;
    public final DmtTextView V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public String f4710X;

    /* renamed from: Y, reason: collision with root package name */
    public String f4711Y;
    public long Z;
    public final Context h;
    public final String i;
    public final DmtTextView j;
    public final DmtTextView k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f4712m;
    public final View n;
    public final View o;
    public final TextView p;
    public final ImageView q;
    public final TextView r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewGroup f4713t;
    public final View u;
    public final View v;
    public final TextView w;
    public final View x;
    public final TextView y;
    public final View z;

    public boolean t2() {
        return false;
    }

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        q2();
    }

    @Override // X.AbstractC874340YBp
    public final int[] j2() {
        return C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q2() {
        if (this.a == 0) {
            return;
        }
        if (LandscapeHomepageCoverExperiment.LIZJ()) {
            DuxImageView duxImageView = this.C;
            if (duxImageView != null) {
                ViewExtensionsKt.makeGone(duxImageView);
                this.C.setImageResource(R.color.__res_0x7f061728);
            }
            this.b.setImageResource(R.color.__res_0x7f061728);
        }
        this.b.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        Video video = ((Aweme) this.a).getVideo();
        if (video != null && video.isCallback()) {
            r2(video);
            return;
        }
        Aweme aweme = (Aweme) this.a;
        UrlModel urlModelLIZ = this.M.LIZ(aweme.getAid());
        if (!C1902270zUc.LIZ(urlModelLIZ)) {
            r2(aweme.getVideo());
        } else {
            m2(urlModelLIZ, "AwemeViewHolder", this.D);
        }
    }

    public void D2(String str) {
        this.f4711Y = str;
    }

    public static String w2(Aweme aweme) {
        if (aweme != null && aweme.getEnterpriseInfo() != null && !C410370FwG.LIZ(aweme.getEnterpriseInfo().getTagInfos())) {
            return aweme.getEnterpriseInfo().getTagInfos().get(0).getText();
        }
        return null;
    }

    public static boolean z2(Aweme aweme) {
        if (aweme != null && C10HR.LIZ(aweme)) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.LJIIJ()) {
                if (privacyPermissionService.LJJJJLI(aweme) || privacyPermissionService.LJJL(aweme) || privacyPermissionService.LJIJI(aweme)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final CharSequence v2(long j) {
        String strLIZ = C1HGI.LIZ(j);
        if ((LargeFontModeService.LIZ().inFeatureListExperimentGroups() || C10HS.LIZ()) && strLIZ.contains("w")) {
            return strLIZ.replace("w", "万");
        }
        return strLIZ;
    }

    public final void F2(Aweme aweme) {
        long diggCount;
        if (ProfileCoverDiggTintExp.LIZ() && aweme != null && this.H != null && !s2(aweme)) {
            Drawable drawableLJ = PostTabHolderHelper.LJ(aweme);
            this.H = drawableLJ;
            C2(drawableLJ, this.r);
            if (aweme.getStatistics() == null) {
                diggCount = 0;
            } else {
                diggCount = aweme.getStatistics().getDiggCount();
            }
            CharSequence charSequenceV2 = v2(diggCount);
            this.r.setText(charSequenceV2);
            this.r.setContentDescription(this.h.getString(R.string.__res_0x7f116e5c, charSequenceV2));
            if (this.r.getVisibility() == 4 && C21629519e6.LJJIJIL(aweme)) {
                this.r.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r2(Video video) {
        boolean z;
        if (video != null) {
            if (video.getResetCover() != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                m2((UrlModel) C1902270zUc.LIZLLL(video).second, "AwemeViewHolder", this.D);
                return;
            }
            if (((Aweme) this.a).isMeteor()) {
                m2((UrlModel) C1902270zUc.LIZIZ(video).second, "AwemeViewHolder", this.D);
                return;
            }
            if (o2("AwemeViewHolder", video)) {
                this.c = true;
                return;
            }
            if (!C1902270zUc.LIZ((UrlModel) C1902270zUc.LIZJ(video).second)) {
                C14F6.LIZJ(this.N, this.W).LJ(getLayoutPosition());
                if (LandscapeHomepageCoverExperiment.LIZJ()) {
                    return;
                }
                this.b.setImageResource(R.color.__res_0x7f061728);
                return;
            }
            if (C21316618Nl.LIZ(this.N, (Aweme) this.a, false)) {
                if (LandscapeHomepageCoverExperiment.LIZIZ()) {
                    m2(video.getHorizonalBlurCover(), "AwemeViewHolder", this.D);
                    return;
                } else {
                    m2(video.getCover(), "AwemeViewHolder", this.D);
                    return;
                }
            }
            m2((UrlModel) C1902270zUc.LIZJ(video).second, "AwemeViewHolder", this.D);
        }
    }

    public final boolean s2(Aweme aweme) {
        TextView textView;
        AwemeStatus status = aweme.getStatus();
        VideoControl videoControl = aweme.getVideoControl();
        if (status != null) {
            if (status.isInReviewing() && !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                if (this.F == null) {
                    this.F = ContextCompat.getDrawable(this.h, R.drawable.__res_0x7f0850cf);
                }
                C2(this.F, this.r);
                this.r.setText(R.string.__res_0x7f110ac7);
                this.r.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.h.getResources(), R.color.ConstTextInverse));
                this.r.setTypeface(Typeface.DEFAULT);
                this.r.setContentDescription(this.h.getString(R.string.__res_0x7f110ac7));
                return true;
            }
            if (!status.isProhibited() && aweme.isPreview() && status.isSelfSee() && status.isReviewed() && !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                if (this.F == null) {
                    this.F = ContextCompat.getDrawable(this.h, R.drawable.__res_0x7f0850cf);
                }
                this.r.setCompoundDrawablesWithIntrinsicBounds(this.F, (Drawable) null, (Drawable) null, (Drawable) null);
                this.r.setText(R.string.__res_0x7f110ac8);
                this.r.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.h.getResources(), R.color.ConstTextInverse));
                this.r.setTypeface(Typeface.DEFAULT);
                this.r.setContentDescription(this.h.getString(R.string.__res_0x7f110ac8));
                return true;
            }
        }
        if (videoControl != null && videoControl.timerStatus == 0) {
            if (this.F == null) {
                this.F = ContextCompat.getDrawable(this.h, R.drawable.__res_0x7f0850cf);
            }
            C2(this.F, this.r);
            this.r.setText(R.string.__res_0x7f110acb);
            this.r.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.h.getResources(), R.color.ConstTextInverse));
            this.r.setTypeface(Typeface.DEFAULT);
            this.r.setContentDescription(this.h.getString(R.string.__res_0x7f110acb));
            return true;
        }
        if (aweme.isLiveReplay() && this.L && TextUtils.isEmpty(aweme.getStarRecommendTag()) && (textView = this.y) != null) {
            textView.setVisibility(0);
            this.y.setText(R.string.__res_0x7f110ad3);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x2(View view) {
        Object obj;
        Object obj2;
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
        if (this.P != null) {
            str = "not null";
        }
        ALog.d("PANDA_AwemeHolderClick", O.C("view clicked. mData is ", obj, "; v is ", obj2, "; mClickListener is ", str));
        T t2 = this.a;
        if (t2 != 0 && this.P != null) {
            if (C21629519e6.LJJJLIIL((Aweme) t2) || PhotosService.LIZIZ.LJIIL((Aweme) this.a)) {
                PhotosService.LIZIZ.LJJIIJZLJL(this.h, (Aweme) this.a);
            }
            if (ViewUtils.LJI(this.U)) {
                EnterpriseServiceImpl.LJJJJLL().LJJIIJ(1, 2);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("page_name", "enter_enterprise_homepage_page");
                eventMapBuilderNewBuilder.appendParam("tab_name", C19292310Sw.LIZIZ(0));
                eventMapBuilderNewBuilder.appendParam("label", w2((Aweme) this.a));
                eventMapBuilderNewBuilder.appendParam("label_source", "video_output");
                eventMapBuilderNewBuilder.appendParam("enter_from", this.f4711Y);
                eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ((Aweme) this.a));
                IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
                T t3 = this.a;
                if (t3 != 0) {
                    author = ((Aweme) t3).getAuthor();
                } else {
                    author = null;
                }
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) iEnterpriseServiceLJJJJLL.LJJIJ(author));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_video_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.AwemeViewHolder", "com.ss.android.ugc.aweme.social.AwemeViewHolder", "handleNormalClick", "(Landroid/view/View;)V", "0");
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("text", w2((Aweme) this.a));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ads_enterprise_video_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.social.AwemeViewHolder", "com.ss.android.ugc.aweme.social.AwemeViewHolder", "handleNormalClick", "(Landroid/view/View;)V", "0");
            }
            if ("related_video".equals(null)) {
                HashMap map = new HashMap();
                map.put("enter_from", "others_homepage");
                map.put("to_user_id", ((Aweme) this.a).getAuthorUid());
                map.put("area", UGCMonitor.TYPE_VIDEO);
                ProfileMobEvent.LIZJ(ProfileMobEvent.Name.search_related_anchor_click, map, null);
            }
            this.P.onClick(view, (Aweme) this.a, this.i);
        }
    }

    public static void A2(ImageView imageView, int i) {
        Context context;
        Drawable drawable;
        if (imageView == null || (context = imageView.getContext()) == null || (drawable = ContextCompat.getDrawable(context, i)) == null) {
            return;
        }
        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600b1));
        imageView.setImageDrawable(drawable);
    }

    public static void C2(Drawable drawable, TextView textView) {
        ProfileLargeFontModeUtil.LIZ.getClass();
        int iLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(16);
        drawable.setBounds(0, 0, iLJIIZILJ, iLJIIZILJ);
        textView.setCompoundDrawables(drawable, null, null, null);
        textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874340YBp
    public final boolean o2(String str, Video video) {
        if (video.isUseStaticCover()) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            int i = this.N;
            c2261691DXo.getClass();
            if (i == 0 || i == 2 || i == 16) {
                return false;
            }
        }
        ScaleType scaleType = ScaleType.CENTER_CROP;
        if (C21316618Nl.LIZ(this.N, (Aweme) this.a, false) && (LandscapeHomepageCoverExperiment.LIZ() || LandscapeHomepageCoverExperiment.LIZIZ())) {
            scaleType = ScaleType.FIT_CENTER;
        }
        if (i2()) {
            int i2 = C1893800zGx.LIZ;
            if (C1893800zGx.LIZIZ(this.b, video, "AwemeViewHolder", true, this.E, null, false, scaleType)) {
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
        if (imageDisplayListener == null) {
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.callerId(str);
            lightenImageRequestBuilderLoad.display();
        } else {
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.callerId(str);
            lightenImageRequestBuilderLoad.display(imageDisplayListener);
        }
        T t2 = this.a;
        if (t2 != 0 && ((Aweme) t2).getVideo() != null) {
            if (!C21316618Nl.LIZ(this.N, (Aweme) this.a, false) && !StaticImageReuseExternalImageExperiment.LIZ()) {
                ((Aweme) this.a).getVideo().setCachedOuterCoverUrl(urlModel);
                ((Aweme) this.a).getVideo().setCachedOuterCoverSize(iArrJ2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u2(Aweme aweme, String str, boolean z) {
        String str2;
        User author;
        if (aweme == null) {
            return;
        }
        if (z) {
            this.U.setVisibility(0);
            DmtTextView dmtTextView = this.V;
            if (!TextUtils.isEmpty(str)) {
                str2 = str;
            } else {
                str2 = "";
            }
            dmtTextView.setText(str2);
            EnterpriseServiceImpl.LJJJJLL().LJJIIJ(1, 1);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("page_name", "enter_enterprise_homepage_page");
            eventMapBuilderNewBuilder.appendParam("tab_name", C19292310Sw.LIZIZ(0));
            eventMapBuilderNewBuilder.appendParam("label", str);
            eventMapBuilderNewBuilder.appendParam("label_source", "video_output");
            eventMapBuilderNewBuilder.appendParam("enter_from", this.f4711Y);
            eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ((Aweme) this.a));
            IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
            T t2 = this.a;
            if (t2 != 0) {
                author = ((Aweme) t2).getAuthor();
            } else {
                author = null;
            }
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) iEnterpriseServiceLJJJJLL.LJJIJ(author));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_video_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.AwemeViewHolder", "com.ss.android.ugc.aweme.social.AwemeViewHolder", "enterpriseTagVisibleChange", "(ZLjava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("text", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ads_enterprise_video_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.social.AwemeViewHolder", "com.ss.android.ugc.aweme.social.AwemeViewHolder", "enterpriseTagVisibleChange", "(ZLjava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            return;
        }
        this.U.setVisibility(8);
    }

    public C1DXP(View view, String str, InterfaceC1477705jg interfaceC1477705jg) {
        super(view);
        this.L = true;
        this.M = new C501990Jfe();
        this.f4709O = false;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.Q = view;
        this.P = interfaceC1477705jg;
        this.h = view.getContext();
        this.i = str;
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2wp_res_0x7f0abb9e);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3gk_res_0x7f0abf60);
        this.B = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2vc_res_0x7f0abb69);
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2jn_res_0x7f0ab98f);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lkw);
        this.f4712m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i_m_res_0x7f0a3f43);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4oo_res_0x7f0ac6f7);
        this.S = frameLayout;
        this.U = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.phr);
        this.V = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._19h_res_0x7f0ab754);
        if (frameLayout != null) {
            this.T = IHotSpotFeedService.CC.getInst().createHotSpotTopWidget(frameLayout);
        }
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yxv);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yxx);
        this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4gk_res_0x7f0ac5b3);
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u3l);
        this.f4713t = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4fo_res_0x7f0ac58d);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yxs);
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yxq);
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zym);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p5w);
        this.C = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.far);
        LongPressLayout longPressLayout = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p23);
        this.H0 = longPressLayout;
        this.D = new C1892700zFB();
        this.E = new C1893830zH0();
        this.D.LIZ(new DummyImageDisplayListener() { // from class: X.1DXh
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view2, Throwable th) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                DuxImageView duxImageView;
                if (imageInfo != null && imageInfo.getWidth() <= imageInfo.getHeight()) {
                    return;
                }
                C1DXP c1dxp = this.LIZIZ;
                if (C21316618Nl.LIZ(c1dxp.N, (Aweme) c1dxp.a, false)) {
                    if ((LandscapeHomepageCoverExperiment.LIZ() || LandscapeHomepageCoverExperiment.LIZIZ()) && (duxImageView = this.LIZIZ.C) != null) {
                        ViewExtensionsKt.LJIIIIZZ(duxImageView);
                        this.LIZIZ.C.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                }
            }
        });
        this.E.LIZLLL(new C874250YBg() { // from class: X.1DXc
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C874250YBg, X.InterfaceC1893820zGz
            public final void LIZJ() {
                DuxImageView duxImageView;
                C1DXP c1dxp = this.LIZ;
                if (C21316618Nl.LIZ(c1dxp.N, (Aweme) c1dxp.a, false) && LandscapeHomepageCoverExperiment.LIZ() && (duxImageView = this.LIZ.C) != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxImageView);
                    this.LIZ.C.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1893820zGz
            public final void LIZ(SmartImageView smartImageView, ImageInfo imageInfo) {
                if (imageInfo != null && imageInfo.getWidth() <= imageInfo.getHeight()) {
                    return;
                }
                C1DXP c1dxp = this.LIZ;
                if (C21316618Nl.LIZ(c1dxp.N, (Aweme) c1dxp.a, false)) {
                    if (LandscapeHomepageCoverExperiment.LIZ() || LandscapeHomepageCoverExperiment.LIZIZ()) {
                        DuxImageView duxImageView = this.LIZ.C;
                        if (duxImageView != null) {
                            ViewExtensionsKt.LJIIIIZZ(duxImageView);
                            this.LIZ.C.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        }
                        this.LIZ.b.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressLayout, new ACListenerS84S0100000_48(this, 33));
        this.b.setAnimationListener(this.g);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4d__res_0x7f0ac554);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n9_);
        this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setLayoutResource(R.layout.__res_0x7f0d2b4c);
        this.A = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vv6);
        this.R = new C1DWZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y9__res_0x7f0aa481), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_b_res_0x7f0aa484), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u01), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u02));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void G2(int r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DXP.G2(int, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x056f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void p2(com.ss.android.ugc.aweme.feed.model.Aweme r20, int r21, boolean r22, java.lang.String r23, boolean r24, int r25) {
        /*
            Method dump skipped, instructions count: 1812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DXP.p2(com.ss.android.ugc.aweme.feed.model.Aweme, int, boolean, java.lang.String, boolean, int):void");
    }
}

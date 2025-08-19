package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ExtendTemplateInfo;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.VideoCutDetailParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.IGeneralVegaService;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.material.service.GeneralVegaServiceImpl;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.0kU9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewOnClickListenerC1325380kU9 extends AbstractC550300LbN implements View.OnClickListener {
    public View A;
    public boolean B;
    public ImageView C;
    public final String D;
    public LinearLayout q;
    public DmtTextView r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f3179t;
    public SmartImageView u;
    public DmtTextView v;
    public DmtTextView w;
    public FrameLayout x;
    public ImageView y;
    public DmtTextView z;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        EventBusWrapper.unregister(this);
    }

    public static IFamiliarVideoCutService LJJIIZ() {
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
        Intrinsics.checkNotNullExpressionValue(iFamiliarVideoCutServiceLJIJJ, "getService(...)");
        return iFamiliarVideoCutServiceLJIJJ;
    }

    public final void LJJIIJ() {
        View view = this.A;
        if (view != null) {
            view.setVisibility(8);
        }
        LJJIIZ().LIZIZ();
    }

    public final void LJJIJIIJI() {
        SmartImageView smartImageView = this.u;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        DmtTextView dmtTextView = this.v;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        DmtTextView dmtTextView2 = this.w;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        LinearLayout linearLayout = this.q;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    public final void LJJIL() {
        DmtTextView dmtTextView = this.z;
        if (dmtTextView != null) {
            dmtTextView.setText(ResUtilKt.getString(R.string.__res_0x7f1123f5));
        }
        ImageView imageView = this.C;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        LJJIZ(100);
    }

    public final String LJJIJ() {
        String extendTemplateId;
        VideoCutDetailParam videoCutDetailParam;
        ExtendTemplateInfo extendTemplateInfoFromExtra;
        Aweme aweme = this.a;
        if (aweme != null && (extendTemplateInfoFromExtra = aweme.getExtendTemplateInfoFromExtra()) != null) {
            extendTemplateId = extendTemplateInfoFromExtra.getExtendTemplateId();
        } else {
            extendTemplateId = null;
        }
        if (TextUtils.isEmpty(extendTemplateId)) {
            FeedParam feedParam = this.o;
            if (feedParam == null || (videoCutDetailParam = feedParam.videoCutDetailParam) == null) {
                return null;
            }
            return videoCutDetailParam.getTemplateId();
        }
        return extendTemplateId;
    }

    public final void LJJJ() {
        if (LJJIIZ().LIZJ()) {
            View view = this.A;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.A;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS50S0100000_13(this, 216));
            }
        }
    }

    public final void LJJJI() {
        VideoCutDetailParam videoCutDetailParam;
        FeedParam feedParam;
        VideoCutDetailParam videoCutDetailParam2;
        FeedParam feedParam2 = this.o;
        if (feedParam2 != null && (videoCutDetailParam = feedParam2.videoCutDetailParam) != null && videoCutDetailParam.getTemplateName() != null && (feedParam = this.o) != null && (videoCutDetailParam2 = feedParam.videoCutDetailParam) != null && videoCutDetailParam2.getTemplateAvatarURL() != null) {
            LinearLayout linearLayout = this.q;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            SmartImageView smartImageView = this.u;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            DmtTextView dmtTextView = this.v;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
                return;
            }
            return;
        }
        LJJIJIIJI();
    }

    public final void LJJIJIIJIL() {
        HashMap<String, String> map;
        int i = 1;
        int i2 = this.n + 1;
        if (i2 >= 1) {
            i = i2;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "music_list");
        eventMapBuilderNewBuilder.appendParam("bottom_page", "video_feed_enter");
        eventMapBuilderNewBuilder.appendParam("btn_type", "2");
        eventMapBuilderNewBuilder.appendParam("group_id", this.a.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", this.a.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("video_rank", String.valueOf(i));
        FeedParam feedParam = this.o;
        if (feedParam != null && (map = feedParam.logExtra) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.detailoperation.VideoCutDetailBottomView", "com.ss.android.ugc.aweme.material.detailoperation.VideoCutDetailBottomView", "mobShootBtnShow", "()V", "0");
    }

    public final boolean LJJIFFI() {
        Context context;
        VideoCutDetailParam videoCutDetailParam;
        FeedParam feedParam;
        VideoCutDetailParam videoCutDetailParam2;
        FeedParam feedParam2;
        VideoCutDetailParam videoCutDetailParam3;
        FeedParam feedParam3;
        VideoCutDetailParam videoCutDetailParam4;
        FeedParam feedParam4;
        VideoCutDetailParam videoCutDetailParam5;
        FeedParam feedParam5;
        VideoCutDetailParam videoCutDetailParam6;
        FeedParam feedParam6;
        VideoCutDetailParam videoCutDetailParam7;
        FeedParam feedParam7;
        VideoCutDetailParam videoCutDetailParam8;
        FeedParam feedParam8;
        VideoCutDetailParam videoCutDetailParam9;
        Fragment fragment = this.i.getFragment();
        if (fragment == null || (context = fragment.getContext()) == null) {
            return true;
        }
        boolean zLJIILJJIL = LJJIIZ().LJIILJJIL(context);
        if (zLJIILJJIL) {
            LJJJI();
        } else {
            FeedParam feedParam9 = this.o;
            if (feedParam9 != null && (videoCutDetailParam = feedParam9.videoCutDetailParam) != null && videoCutDetailParam.getLvAgeLevel() != null && (feedParam = this.o) != null && (videoCutDetailParam2 = feedParam.videoCutDetailParam) != null && videoCutDetailParam2.getLvDisplayName() != null && (feedParam2 = this.o) != null && (videoCutDetailParam3 = feedParam2.videoCutDetailParam) != null && videoCutDetailParam3.getLvVersionName() != null && (feedParam3 = this.o) != null && (videoCutDetailParam4 = feedParam3.videoCutDetailParam) != null && videoCutDetailParam4.getPrivilegeListName() != null && (feedParam4 = this.o) != null && (videoCutDetailParam5 = feedParam4.videoCutDetailParam) != null && videoCutDetailParam5.getPrivacyPolicyName() != null && (feedParam5 = this.o) != null && (videoCutDetailParam6 = feedParam5.videoCutDetailParam) != null && videoCutDetailParam6.getLvDeveloperInfo() != null && (feedParam6 = this.o) != null && (videoCutDetailParam7 = feedParam6.videoCutDetailParam) != null && videoCutDetailParam7.getPrivilegeListURL() != null && (feedParam7 = this.o) != null && (videoCutDetailParam8 = feedParam7.videoCutDetailParam) != null && videoCutDetailParam8.getPrivacyPolicyURL() != null && (feedParam8 = this.o) != null && (videoCutDetailParam9 = feedParam8.videoCutDetailParam) != null && videoCutDetailParam9.getLvRecordNumber() != null) {
                SmartImageView smartImageView = this.u;
                if (smartImageView != null) {
                    smartImageView.setVisibility(8);
                }
                DmtTextView dmtTextView = this.v;
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(8);
                }
                DmtTextView dmtTextView2 = this.w;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(8);
                }
                LinearLayout linearLayout = this.q;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                    return zLJIILJJIL;
                }
            } else {
                LJJJI();
                return zLJIILJJIL;
            }
        }
        return zLJIILJJIL;
    }

    public static OpenPlatformAnchorExtra LJJIIZI(String str) {
        try {
            return (OpenPlatformAnchorExtra) new Gson().fromJson(str, OpenPlatformAnchorExtra.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat.det7.vid26", "goppla1ancex", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJLI(int i) {
        String enterFrom;
        this.n = i;
        FeedParam feedParam = this.o;
        if (feedParam != null) {
            enterFrom = feedParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (Intrinsics.areEqual(enterFrom, "music_list")) {
            LJJIJIIJIL();
        }
    }

    public final boolean LJJIJL(Context context) {
        boolean z;
        if (UIUtils.px2dip(context, UIUtils.getScreenWidth(context)) <= 360) {
            z = true;
        } else {
            z = false;
        }
        if (LJJIIZ().LJIJI() && z) {
            return true;
        }
        return false;
    }

    public final void LJJIZ(int i) {
        ImageView imageView = this.y;
        Drawable drawable = null;
        if (imageView != null) {
            drawable = imageView.getDrawable();
        }
        if ((drawable instanceof ClipDrawable) && drawable != null) {
            drawable.setLevel(i * 100);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJII(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1325380kU9.class.getName());
            LJJII(this, view);
        }
    }

    public static String LJJIIJZLJL(String str) {
        String schema;
        OpenPlatformAnchorExtra.AnchorInfo anchorInfo;
        try {
            if (str != null) {
                OpenPlatformAnchorExtra openPlatformAnchorExtraLJJIIZI = LJJIIZI(str);
                if (openPlatformAnchorExtraLJJIIZI != null && (anchorInfo = openPlatformAnchorExtraLJJIIZI.getAnchorInfo()) != null) {
                    schema = anchorInfo.getSchema();
                } else {
                    schema = null;
                }
                Uri uri = Uri.parse(schema);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                return RouterServiceKt.getQueryParameterSafely(uri, "download_url");
            }
            Result.m1866constructorimpl(null);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.det7.vid26", "gdowurfser1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        String enterFrom;
        if (view == null) {
            return;
        }
        EventBusWrapper.register(this);
        float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        this.q = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oaf);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evf);
        if (dmtTextView != null) {
            this.r = dmtTextView;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (LJJIJL(context)) {
                dmtTextView.setTextSize(1, 9.0f);
            } else {
                dmtTextView.setTextSize(1, UIUtils.px2dip(view.getContext(), dmtTextView.getTextSize() / currentFontScale) * 1.0f);
            }
        }
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evg);
        if (dmtTextView2 != null) {
            this.s = dmtTextView2;
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (LJJIJL(context2)) {
                dmtTextView2.setTextSize(1, 9.0f);
            } else {
                dmtTextView2.setTextSize(1, UIUtils.px2dip(view.getContext(), dmtTextView2.getTextSize() / currentFontScale) * 1.0f);
            }
        }
        DmtTextView dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evh);
        if (dmtTextView3 != null) {
            this.f3179t = dmtTextView3;
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            if (LJJIJL(context3)) {
                dmtTextView3.setTextSize(1, 9.0f);
            } else {
                dmtTextView3.setTextSize(1, UIUtils.px2dip(view.getContext(), dmtTextView3.getTextSize() / currentFontScale) * 1.0f);
            }
        }
        this.u = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_7);
        DmtTextView dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_1_res_0x7f0aab3a);
        if (dmtTextView4 != null) {
            this.v = dmtTextView4;
            dmtTextView4.setTextSize(1, UIUtils.px2dip(view.getContext(), dmtTextView4.getTextSize() / currentFontScale) * 1.0f);
        }
        DmtTextView dmtTextView5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_2_res_0x7f0aab3b);
        if (dmtTextView5 != null) {
            this.w = dmtTextView5;
            dmtTextView5.setTextSize(1, UIUtils.px2dip(view.getContext(), dmtTextView5.getTextSize() / currentFontScale) * 1.0f);
        }
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv__res_0x7f0a3cff);
        this.x = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ocy);
        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m36);
        DmtTextView dmtTextView6 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2ct_res_0x7f0ab87a);
        if (dmtTextView6 != null) {
            this.z = dmtTextView6;
            dmtTextView6.setTextSize(1, UIUtils.px2dip(view.getContext(), dmtTextView6.getTextSize() / currentFontScale) * 1.0f);
        }
        this.C = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m37);
        FrameLayout frameLayout = this.x;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        LJJIJIIJI();
        FeedParam feedParam = this.o;
        if (feedParam != null) {
            enterFrom = feedParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (Intrinsics.areEqual(enterFrom, "music_list")) {
            LJJIJIIJIL();
        }
    }

    @Subscribe
    public final void onVideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent event) throws Resources.NotFoundException, NumberFormatException {
        Context context;
        Intrinsics.checkNotNullParameter(event, "event");
        Fragment fragment = this.i.getFragment();
        if (fragment != null && (context = fragment.getContext()) != null) {
            LJJIFFI();
            String string = null;
            switch (C1325570kUS.LIZ[event.LIZ.ordinal()]) {
                case 1:
                    LJJIJIL(context, "download_start");
                    break;
                case 2:
                    LJJIZ(event.LIZJ);
                    DmtTextView dmtTextView = this.z;
                    if (dmtTextView != null) {
                        Resources resources = context.getResources();
                        if (resources != null) {
                            string = resources.getString(R.string.__res_0x7f112458, Integer.valueOf(event.LIZJ));
                        }
                        dmtTextView.setText(string);
                    }
                    LJJJ();
                    this.B = true;
                    LJJIIZ().LIZIZ();
                    ImageView imageView = this.C;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                        break;
                    }
                    break;
                case 3:
                    LJJIZ(event.LIZJ);
                    DmtTextView dmtTextView2 = this.z;
                    if (dmtTextView2 != null) {
                        if (LJJIIZ().LJIJI()) {
                            Resources resources2 = context.getResources();
                            if (resources2 != null) {
                                string = resources2.getString(R.string.__res_0x7f112456);
                            }
                        } else {
                            Resources resources3 = context.getResources();
                            if (resources3 != null) {
                                string = resources3.getString(R.string.__res_0x7f112457, Integer.valueOf(event.LIZJ));
                            }
                        }
                        dmtTextView2.setText(string);
                    }
                    ImageView imageView2 = this.C;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    LJJJ();
                    LJJIJIL(context, "download_suspend");
                    this.B = true;
                    break;
                case 4:
                    LJJJI();
                    LJJIL();
                    LJJIIJ();
                    this.B = false;
                    break;
                case 5:
                    LJJIZ(100);
                    LJJIL();
                    LJJIIJ();
                    LJJIJIL(context, "download_finish");
                    this.B = false;
                    break;
                case 6:
                    LJJIL();
                    LJJIIJ();
                    if (this.B) {
                        LJJIJIL(context, "download_cancel");
                    }
                    this.B = false;
                    break;
                default:
                    LJJIL();
                    LJJIIJ();
                    this.B = false;
                    break;
            }
            FrameLayout frameLayout = this.x;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0136  */
    @Override // X.AbstractC550510Lbi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.feed.model.VideoItemParams r20) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1325380kU9.LJFF(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1325380kU9(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.D = "lv_enter_from";
    }

    public static void LJJII(ViewOnClickListenerC1325380kU9 viewOnClickListenerC1325380kU9, View view) {
        String simpleName;
        viewOnClickListenerC1325380kU9.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1325380kU9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat.det7.vid26", "com_ss_android_ugc_aweme_material_detailoperation_VideoCutDetailBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJJIJIL(Context context, String str) throws NumberFormatException {
        String extendTemplateId;
        String templateAuthorId;
        String aid;
        VideoCutDetailParam videoCutDetailParam;
        VideoCutDetailParam videoCutDetailParam2;
        Integer templateResponseItemType;
        VideoCutDetailParam videoCutDetailParam3;
        String templateId;
        String templateId2;
        VideoCutDetailParam videoCutDetailParam4;
        ExtendTemplateInfo extendTemplateInfoFromExtra;
        String str2 = "";
        Aweme aweme = this.a;
        HashMap<String, String> mapHashMapOf = null;
        if (aweme != null && (extendTemplateInfoFromExtra = aweme.getExtendTemplateInfoFromExtra()) != null) {
            extendTemplateId = extendTemplateInfoFromExtra.getExtendTemplateId();
        } else {
            extendTemplateId = null;
        }
        int i = 0;
        long j = 0;
        try {
            if (!TextUtils.isEmpty(extendTemplateId)) {
                if (extendTemplateId != null) {
                    j = Long.parseLong(extendTemplateId);
                }
                Pair[] pairArr = new Pair[2];
                FeedParam feedParam = this.o;
                if (feedParam == null || (videoCutDetailParam4 = feedParam.videoCutDetailParam) == null || (templateId2 = videoCutDetailParam4.getTemplateId()) == null) {
                    templateId2 = "";
                }
                pairArr[0] = TuplesKt.to("origin_template_id", templateId2);
                pairArr[1] = TuplesKt.to("extend_template_type", "re_create");
                mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            } else {
                FeedParam feedParam2 = this.o;
                if (feedParam2 != null && (videoCutDetailParam3 = feedParam2.videoCutDetailParam) != null && (templateId = videoCutDetailParam3.getTemplateId()) != null) {
                    j = Long.parseLong(templateId);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat.det7.vid26", "mstra3ins2sta", "java/lang/Exception", ProfileManager.VERSION);
        }
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJJIIZ = LJJIIZ();
        boolean zLJIILJJIL = LJJIIZ().LJIILJJIL(context);
        FeedParam feedParam3 = this.o;
        if (feedParam3 != null && (videoCutDetailParam2 = feedParam3.videoCutDetailParam) != null && (templateResponseItemType = videoCutDetailParam2.getTemplateResponseItemType()) != null && templateResponseItemType.intValue() == 1) {
            i = 1;
        }
        int i2 = i ^ 1;
        FeedParam feedParam4 = this.o;
        if (feedParam4 == null || (videoCutDetailParam = feedParam4.videoCutDetailParam) == null || (templateAuthorId = videoCutDetailParam.getTemplateAuthorId()) == null) {
            templateAuthorId = "";
        }
        FeedParam feedParam5 = this.o;
        if (feedParam5 != null && (aid = feedParam5.getAid()) != null) {
            str2 = aid;
        }
        iFamiliarVideoCutServiceLJJIIZ.LJIILL(str, zLJIILJJIL ? 1 : 0, i2, j, templateAuthorId, str2, "anchor", mapHashMapOf);
    }

    public final C1324980kTV LJJIII(FragmentActivity fragmentActivity, String str, String str2) {
        String stringExtra;
        String aid;
        String topicId;
        String enterFrom;
        String authorUid;
        String fromEntrance;
        String eventType;
        VideoCutDetailParam videoCutDetailParam;
        String prefetchJson;
        ExtendTemplateInfo extendTemplateInfoFromExtra;
        Long musicBeginTime;
        ExtendTemplateInfo extendTemplateInfoFromExtra2;
        String musicId;
        String extra;
        OpenPlatformAnchorExtra.AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        VideoCutDetailParam videoCutDetailParam2;
        String eventType2;
        VideoCutDetailParam videoCutDetailParam3;
        Pair[] pairArr = new Pair[2];
        Intent intent = fragmentActivity.getIntent();
        String schema = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("activity_mob_json");
        } else {
            stringExtra = null;
        }
        pairArr[0] = TuplesKt.to("activity_mob_json", stringExtra);
        pairArr[1] = TuplesKt.to("pass_through_mob_params", C21621719cq.LJII(this.a, this.o));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(CommonUtilsKt.LJIIZILJ(pairArr));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        FeedParam feedParam = this.o;
        if (feedParam != null) {
            aid = feedParam.getAid();
        } else {
            aid = null;
        }
        FeedParam feedParam2 = this.o;
        if (feedParam2 != null && (videoCutDetailParam3 = feedParam2.videoCutDetailParam) != null) {
            topicId = videoCutDetailParam3.getTopicId();
        } else {
            topicId = null;
        }
        FeedParam feedParam3 = this.o;
        if (feedParam3 != null) {
            enterFrom = feedParam3.getEnterFrom();
        } else {
            enterFrom = null;
        }
        String str3 = "music_list";
        if (!Intrinsics.areEqual(enterFrom, "music_list")) {
            FeedParam feedParam4 = this.o;
            if (feedParam4 != null) {
                eventType2 = feedParam4.getEventType();
            } else {
                eventType2 = null;
            }
            str3 = "single_song";
            if (!Intrinsics.areEqual(eventType2, "single_song")) {
                str3 = "aweme_template";
            }
        }
        String stringExtra2 = fragmentActivity.getIntent().getStringExtra(this.D);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (AccountProxyService.userService().isLogin()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            linkedHashMap.put("aweme_user_id", curUserId);
        }
        String stringExtra3 = fragmentActivity.getIntent().getStringExtra("videocut_anchor_aweme_item_id");
        String str4 = "";
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        linkedHashMap.put("aweme_item_id_new", stringExtra3);
        FeedParam feedParam5 = this.o;
        if (feedParam5 != null && (videoCutDetailParam2 = feedParam5.videoCutDetailParam) != null) {
            Integer numValueOf = Integer.valueOf(videoCutDetailParam2.getFreePaidTemplate());
            if (numValueOf.intValue() != -1) {
                linkedHashMap.put("free_paid_template", String.valueOf(numValueOf.intValue()));
            }
        }
        if (TextUtils.isEmpty(str)) {
            Aweme aweme = this.a;
            if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null) {
                extra = anchorInfo2.getExtra();
            } else {
                extra = null;
            }
            try {
                if (extra != null) {
                    OpenPlatformAnchorExtra openPlatformAnchorExtraLJJIIZI = LJJIIZI(extra);
                    if (openPlatformAnchorExtraLJJIIZI != null && (anchorInfo = openPlatformAnchorExtraLJJIIZI.getAnchorInfo()) != null) {
                        schema = anchorInfo.getSchema();
                    }
                    Uri uri = Uri.parse(schema);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    HashMap<String, String> mapLIZ = C400001aF.LIZ(new JSONObject(RouterServiceKt.getQueryParameterSafely(uri, "server_jump_lv_params")));
                    if (mapLIZ != null) {
                        linkedHashMap.putAll(mapLIZ);
                    }
                } else {
                    Result.m1866constructorimpl(null);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.det7.vid26", "gser1jup", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Aweme aweme2 = this.a;
        if (aweme2 != null && (extendTemplateInfoFromExtra2 = aweme2.getExtendTemplateInfoFromExtra()) != null && (musicId = extendTemplateInfoFromExtra2.getMusicId()) != null) {
            linkedHashMap.put("music_id", musicId);
        }
        Aweme aweme3 = this.a;
        if (aweme3 != null && (extendTemplateInfoFromExtra = aweme3.getExtendTemplateInfoFromExtra()) != null && (musicBeginTime = extendTemplateInfoFromExtra.getMusicBeginTime()) != null) {
            linkedHashMap.put("music_begin_time", String.valueOf(musicBeginTime.longValue()));
        }
        FeedParam feedParam6 = this.o;
        if (feedParam6 != null && (videoCutDetailParam = feedParam6.videoCutDetailParam) != null && (prefetchJson = videoCutDetailParam.getPrefetchJson()) != null && prefetchJson.length() > 0) {
            linkedHashMap.put("prefetch_json", prefetchJson);
        }
        Aweme aweme4 = this.a;
        if (aweme4 == null || (authorUid = aweme4.getAuthorUid()) == null) {
            authorUid = "";
        }
        linkedHashMap.put("author_id", authorUid);
        FeedParam feedParam7 = this.o;
        if (feedParam7 == null || (fromEntrance = feedParam7.getFromEntrance()) == null) {
            fromEntrance = "";
        }
        linkedHashMap.put("from_entrance", fromEntrance);
        FeedParam feedParam8 = this.o;
        if (feedParam8 != null && (eventType = feedParam8.getEventType()) != null) {
            str4 = eventType;
        }
        linkedHashMap.put("diversion_enter_from", str4);
        return new C1324980kTV(str, fragmentActivity, str2, aid, topicId, str3, stringExtra2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, linkedHashMap);
    }

    public final void LJJIJLIJ(String str, String str2, String str3, String str4) {
        IGeneralVegaService iGeneralVegaServiceLJIILIIL;
        String aid;
        String authorUid;
        String launchEventType;
        VideoCutDetailParam videoCutDetailParam;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGeneralVegaService.class, false);
        if (serviceFromMap != null) {
            iGeneralVegaServiceLJIILIIL = (IGeneralVegaService) serviceFromMap;
        } else {
            iGeneralVegaServiceLJIILIIL = GeneralVegaServiceImpl.LJIILIIL();
        }
        Aweme aweme = this.a;
        String outerAnchorInfoLogExtra = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.a;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        FeedParam feedParam = this.o;
        if (feedParam == null || (launchEventType = feedParam.getLaunchEventType()) == null) {
            launchEventType = "";
        }
        FeedParam feedParam2 = this.o;
        if (feedParam2 != null && (videoCutDetailParam = feedParam2.videoCutDetailParam) != null) {
            outerAnchorInfoLogExtra = videoCutDetailParam.getOuterAnchorInfoLogExtra();
        }
        iGeneralVegaServiceLJIILIIL.LIZLLL(str, null, null, aid, authorUid, launchEventType, str2, "lv", null, null, null, str2, outerAnchorInfoLogExtra, str3, str4);
    }
}

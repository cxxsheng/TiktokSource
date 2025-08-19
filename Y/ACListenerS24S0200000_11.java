package Y;

import X.AbstractC1805820wz3;
import X.C0IZ9;
import X.C0J0H;
import X.C0J0I;
import X.C0J0P;
import X.C0J0U;
import X.C0J0Z;
import X.C0JBE;
import X.C0JI2;
import X.C0JSZ;
import X.C0XNL;
import X.C472780IZd;
import X.C473260IaP;
import X.C482310Ip0;
import X.C483600Ir5;
import X.C489140J0b;
import X.C489160J0d;
import X.C489340J0v;
import X.C489610J1w;
import X.C490650J5w;
import X.C492590JDi;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.interactgame.util.InteractTitleBarUtil;
import com.bytedance.bdp.app.miniapp.se.permission.JointAuthorizeServiceImpl;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.media.ImageService;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.DateUtils;
import com.bytedance.bdp.bdpbase.util.MimeTypeUtil;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnShareAppMessageApiInvokeParamBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.business.ui.ActivityEnterViewServiceImpl;
import com.minigame.merge.miniapp.document.AppbrandOpenDocumentActivity;
import com.minigame.merge.miniapp.extraWeb.control.DebugWebViewControl;
import com.minigame.merge.miniapp.feedback.FeedbackLogHandler;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService;
import com.minigame.merge.miniapp.launch.LaunchScreenService;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.friends.IDouyinInfoInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.about.AboutInfo;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.util.ProcessUtils;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ACListenerS24S0200000_11 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS24S0200000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0200000_11.class.getName());
            LIZ$0(aCListenerS24S0200000_11, view);
        }
    }

    public static final void onClick$1(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS24S0200000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0200000_11.class.getName());
            LIZ$1(aCListenerS24S0200000_11, view);
        }
    }

    public static final void onClick$10(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS24S0200000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0200000_11.class.getName());
            LIZ$9(aCListenerS24S0200000_11, view);
        }
    }

    public static final void onClick$11(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS24S0200000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0200000_11.class.getName());
            LIZ$10(aCListenerS24S0200000_11, view);
        }
    }

    public static final void onClick$2(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS24S0200000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0200000_11.class.getName());
            LIZ$2(aCListenerS24S0200000_11, view);
        }
    }

    public static final void onClick$3(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS24S0200000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0200000_11.class.getName());
            LIZ$3(aCListenerS24S0200000_11, view);
        }
    }

    public static final void onClick$4(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS24S0200000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0200000_11.class.getName());
            LIZ$4(aCListenerS24S0200000_11, view);
        }
    }

    public static final void onClick$5(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS24S0200000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0200000_11.class.getName());
            LIZ$5(aCListenerS24S0200000_11, view);
        }
    }

    public static final void onClick$6(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS24S0200000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0200000_11.class.getName());
            LIZ$6(aCListenerS24S0200000_11, view);
        }
    }

    public static final void onClick$7(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS24S0200000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0200000_11.class.getName());
            LIZ$7(aCListenerS24S0200000_11, view);
        }
    }

    public static final void onClick$9(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS24S0200000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0200000_11.class.getName());
            LIZ$8(aCListenerS24S0200000_11, view);
        }
    }

    public static void LIZ$0(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        String simpleName;
        C490650J5w c490650J5w = (C490650J5w) aCListenerS24S0200000_11.l1;
        final AboutInfo aboutInfo = (AboutInfo) aCListenerS24S0200000_11.l0;
        c490650J5w.getClass();
        final BdpAppContext bdpAppContext = c490650J5w.b;
        final C489610J1w c489610J1w = c490650J5w.f;
        c490650J5w.f.LIZ(new C489340J0v(bdpAppContext, aboutInfo, c489610J1w) { // from class: X.0J62
            public String h;
            public final List<String> i;

            @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout, com.bytedance.bdp.appbase.base.language.LanguageChangeListener
            public final void onLanguageChange() {
            }

            public final String getVersion() {
                return this.h;
            }

            public final void setVersion(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.h = str;
            }

            @Override // X.C489340J0v, X.C489600J1v, com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.con.men.it.abo.InteractSubjectInfoView", "com_bytedance_bdp_app_interactgame_biz_ui_container_menu_item_about_InteractSubjectInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                String string;
                super(bdpAppContext, c489610J1w);
                Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
                Intrinsics.checkNotNullParameter(aboutInfo, "aboutInfo");
                Intrinsics.checkNotNullParameter(c489610J1w, "router");
                String str = aboutInfo.icon;
                str = str == null ? "" : str;
                String str2 = aboutInfo.name;
                str2 = str2 == null ? "" : str2;
                if (aboutInfo.is_corp) {
                    string = aboutInfo.corp_name;
                    if (string == null) {
                        string = "";
                    }
                } else {
                    string = getContext().getString(R.string.__res_0x7f110cc4);
                }
                String str3 = aboutInfo.service_category;
                str3 = str3 == null ? "" : str3;
                String str4 = aboutInfo.version;
                this.h = str4 != null ? str4 : "";
                long j = aboutInfo.update_time;
                ArrayList<String> arrayList = aboutInfo.domains;
                this.i = arrayList;
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1d6e, this.c);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                final ViewGroup viewGroup = (ViewGroup) viewInflate;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, new FrameLayout.LayoutParams(-1, -1));
                final RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.khn);
                final float microAppLogoCornerRadiusRatio = BdpCustomUiConfig.getMicroAppLogoCornerRadiusRatio();
                int measuredHeight = (int) (roundedImageView.getMeasuredHeight() * microAppLogoCornerRadiusRatio);
                if (measuredHeight >= 0) {
                    roundedImageView.setCornerRadius(measuredHeight);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xpn);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xpl);
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xpo);
                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_version);
                TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yh0);
                TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xpm);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.m5p);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.m5n);
                TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.l25);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                String string2 = ResUtils.getString(R.string.__res_0x7f11590d);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.micro…bout_subject_information)");
                this.d.addHeader(InteractTitleBarUtil.LIZ(context, string2, new ALambdaS895S0100000_11(this, 12)).getRootView());
                if (TextUtils.isEmpty(str3)) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                if (!TextUtils.isEmpty(str)) {
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(str));
                    bdpLoadImageOptions.into(roundedImageView);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
                } else {
                    roundedImageView.setImageDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f08465f));
                }
                if (!TextUtils.isEmpty(str2)) {
                    textView.setText(str2);
                }
                if (!TextUtils.isEmpty(string)) {
                    textView2.setText(string);
                }
                if (!TextUtils.isEmpty(str3) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.isShown()) {
                    textView3.setText(str3);
                }
                if (j != 0) {
                    textView5.setText(DateUtils.parseDate(j * 1000));
                } else {
                    textView5.setText(ResUtils.getString(R.string.__res_0x7f115b31));
                }
                if (arrayList != null && arrayList.size() != 0) {
                    StringBuffer stringBuffer = new StringBuffer();
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        if (i > 0) {
                            stringBuffer.append("\n");
                        }
                        if (!viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.isShown()) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                        }
                        stringBuffer.append(this.i.get(i));
                    }
                    textView6.setText(stringBuffer);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(roundedImageView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0J63
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(roundedImageView.getViewTreeObserver(), this);
                        RoundedImageView roundedImageView2 = roundedImageView;
                        int measuredHeight2 = (int) (microAppLogoCornerRadiusRatio * roundedImageView2.getMeasuredHeight());
                        if (measuredHeight2 >= 0) {
                            roundedImageView2.setCornerRadius(measuredHeight2);
                        }
                    }
                });
                UserPrivacyAgreementService userPrivacyAgreementService = (UserPrivacyAgreementService) this.b.getService(UserPrivacyAgreementService.class);
                BdpAppContext bdpAppContext2 = this.b;
                Intrinsics.checkNotNullExpressionValue(bdpAppContext2, "bdpAppContext");
                SpannableStringBuilder spannableStringBuilderCreateUserPrivacyCollectSpan = userPrivacyAgreementService.createUserPrivacyCollectSpan(bdpAppContext2, null);
                if (spannableStringBuilderCreateUserPrivacyCollectSpan != null) {
                    textView7.setText(spannableStringBuilderCreateUserPrivacyCollectSpan.toString());
                    textView7.setMovementMethod(LinkMovementMethod.getInstance());
                    textView7.setHighlightColor(ResUtils.getColor(R.color.__res_0x7f061367));
                }
                String version = this.b.getAppInfo().getVersion();
                if (!TextUtils.isEmpty(version)) {
                    this.h = version;
                }
                if (!TextUtils.isEmpty(this.h)) {
                    if (!TextUtils.equals("null", this.h)) {
                        textView4.setText(this.h);
                    } else {
                        textView4.setText(ResUtils.getString(R.string.__res_0x7f115b31));
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewGroup.getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0J5m
                    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                    public final void onScrollChanged() {
                        this.a.e.setScrollTop(!viewGroup.canScrollVertically(-1));
                    }
                });
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0200000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.con.men.it.abo.InteractAboutView$6", "com_bytedance_bdp_app_interactgame_biz_ui_container_menu_item_about_InteractAboutView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        ((LaunchScreenService) ((ActivityEnterViewServiceImpl) aCListenerS24S0200000_11.l0).getAppContext().getService(LaunchScreenService.class)).launchScreen((C0JI2) aCListenerS24S0200000_11.l1, true);
        String simpleName = null;
        ((ActivityEnterViewServiceImpl) aCListenerS24S0200000_11.l0).hideActivityEnterView(null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0200000_11.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ui.ActivityEnterViewServiceImpl$showView$clickListener$1", "com_minigame_merge_miniapp_business_ui_ActivityEnterViewServiceImpl$showView$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$8(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        C0J0U c0j0u = (C0J0U) aCListenerS24S0200000_11.l0;
        BdpAppContext bdpAppContext = (BdpAppContext) aCListenerS24S0200000_11.l1;
        c0j0u.getClass();
        ((MoreGameManager) bdpAppContext.getService(MoreGameManager.class)).onV2EntranceTrigger("tips", new C492590JDi(((MoreGameManager) bdpAppContext.getService(MoreGameManager.class)).getCallbackApiRuntime(), ((CpApiService) bdpAppContext.getService(CpApiService.class)).getApiRuntime()));
        String appId = bdpAppContext.getAppInfo().getAppId();
        String ttId = bdpAppContext.getAppInfo().getTtId();
        String appName = bdpAppContext.getAppInfo().getAppName();
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_moreselect_click", bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("mp_id", appId);
        c473260IaPLIZ.LIZ.kv("mp_gid", ttId);
        c473260IaPLIZ.LIZ.kv("mp_name", appName);
        c473260IaPLIZ.LIZ.kv("target_type", "game_center");
        c473260IaPLIZ.LIZ();
        c0j0u.dismissMenuDialog();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        String simpleName;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(((C0JBE) aCListenerS24S0200000_11.l0).LJII);
        ImageService imageService = (ImageService) ((JointAuthorizeServiceImpl) aCListenerS24S0200000_11.l1).bdpAppContext.getService(ImageService.class);
        final JointAuthorizeServiceImpl jointAuthorizeServiceImpl = (JointAuthorizeServiceImpl) aCListenerS24S0200000_11.l1;
        imageService.previewImage("", listListOf, null, null, false, new ImageService.ResultCallback<List<? extends Integer>>() { // from class: X.0JBF
            @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
            public final void onSucceed(List<? extends Integer> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                EcoCoreEvent.Companion.builder("mp_business_license_show", jointAuthorizeServiceImpl.bdpAppContext, null, null).flush();
                BdpLogger.d("JointAuthorizeServiceImpl", "preview success");
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
            public final void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cause: ");
                sb.append(i);
                sb.append(", errMsg: ");
                sb.append(extraMsg);
                BdpLogger.d("JointAuthorizeServiceImpl", StringBuilderCache.release(sb));
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0200000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.per.JointAuthorizeServiceImpl$initLicense$1", "com_bytedance_bdp_app_miniapp_se_permission_JointAuthorizeServiceImpl$initLicense$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        C482310Ip0.LJJIIZ((BdpAppContext) aCListenerS24S0200000_11.l0, "mp_more_selected_btn_click", MenuItemEventType.DESKTOP.getTypeName(), ((C489140J0b) aCListenerS24S0200000_11.l1).isReady);
        ((C489140J0b) aCListenerS24S0200000_11.l1).dismissMenuDialog();
        ShortcutService shortcutService = (ShortcutService) ((C489140J0b) aCListenerS24S0200000_11.l1).getAppContext().getService(ShortcutService.class);
        String simpleName = null;
        shortcutService.installShortcut(new ShortcutRequest(2, shortcutService.getShortcutEntityFromContext()), null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0200000_11.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.ShortcutMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_ShortcutMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        String simpleName;
        final AppbrandOpenDocumentActivity appbrandOpenDocumentActivity = (AppbrandOpenDocumentActivity) aCListenerS24S0200000_11.l0;
        appbrandOpenDocumentActivity.getClass();
        try {
            Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType(MimeTypeUtil.getMimeType(new File(appbrandOpenDocumentActivity.f)));
            intent.putExtra("android.intent.extra.TITLE", appbrandOpenDocumentActivity.g);
            new BdpActivityResultRequest(appbrandOpenDocumentActivity).startForResult(intent, new BdpActivityResultRequest.Callback() { // from class: com.minigame.merge.miniapp.document.AppbrandOpenDocumentActivity$saveToPhone$1
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i, int i2, Intent intent2) {
                    if (i2 == -1 && intent2.getData() != null) {
                        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS536S0200000_11(appbrandOpenDocumentActivity, intent2, 78));
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.doc.app39", "satpho", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("OpenDocumentActivity", "error when save file to phone: ", e);
            ToastManager globalInstance = ToastManager.Companion.getGlobalInstance();
            String string = appbrandOpenDocumentActivity.getString(R.string.__res_0x7f115a3e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.microapp_m_od_save_failed)");
            globalInstance.showToast(appbrandOpenDocumentActivity, string, 1L);
        }
        ((AppbrandOpenDocumentActivity.MoreActionDialog) aCListenerS24S0200000_11.l1).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0200000_11.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.doc.AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2", "com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        String simpleName;
        ((DebugWebViewControl) aCListenerS24S0200000_11.l1).switchDebugWebViewShowState();
        KeyBoardHeightService keyBoardHeightService = (KeyBoardHeightService) ((DebugWebViewControl) aCListenerS24S0200000_11.l1).getAppContext().getService(KeyBoardHeightService.class);
        if (((DebugWebViewControl) aCListenerS24S0200000_11.l1).isDebugWebViewShowing()) {
            keyBoardHeightService.addObserver((C0JSZ) aCListenerS24S0200000_11.l0);
        } else {
            keyBoardHeightService.removeObserver((C0JSZ) aCListenerS24S0200000_11.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0200000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ext11.con7.DebugWebViewControl$5", "com_minigame_merge_miniapp_extraWeb_control_DebugWebViewControl$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        String simpleName;
        ((C0J0I) aCListenerS24S0200000_11.l1).dismissMenuDialog();
        boolean zIsAutoRecordSwitchOn = ((C0J0I) aCListenerS24S0200000_11.l1).b.isAutoRecordSwitchOn();
        ((C0J0I) aCListenerS24S0200000_11.l1).b.setAutoRecordSwitchOn(!zIsAutoRecordSwitchOn);
        if (zIsAutoRecordSwitchOn) {
            ((JscCoreService) ((BdpAppContext) aCListenerS24S0200000_11.l0).getService(JscCoreService.class)).sendOnBeforeExit("closeAutoRecord");
        } else {
            Application hostApplication = HostAppInfoUtil.getHostApplication();
            if (ProcessUtil.checkProcessExist(hostApplication, hostApplication.getPackageName())) {
                ((LaunchAppService) ((BdpAppContext) aCListenerS24S0200000_11.l0).getService(LaunchAppService.class)).restartApp(false, "auto-record");
            } else {
                ProcessUtils.killCurrentMiniAppProcess();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0200000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.AutoRecordMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_AutoRecordMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        String simpleName;
        SchemaInfo schemeInfo = ((C489160J0d) aCListenerS24S0200000_11.l1).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null && schemeInfo.isLocalTest()) {
            if (((C489160J0d) aCListenerS24S0200000_11.l1).LIZ()) {
                C483600Ir5.LIZ((BdpAppContext) aCListenerS24S0200000_11.l0, "mp_record_issues_finish_click");
            } else {
                C483600Ir5.LIZ((BdpAppContext) aCListenerS24S0200000_11.l0, "mp_record_issues_start_click");
            }
            ((FeedbackLogHandler) ((C489160J0d) aCListenerS24S0200000_11.l1).getAppContext().getService(FeedbackLogHandler.class)).setSwitchOn(!((C489160J0d) aCListenerS24S0200000_11.l1).LIZ());
        }
        ((C489160J0d) aCListenerS24S0200000_11.l1).dismissMenuDialog();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0200000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.RecordProblemMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_RecordProblemMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) throws JSONException {
        ((C0J0Z) aCListenerS24S0200000_11.l1).dismissMenuDialog();
        AbstractC1805820wz3.LJIJJ = "top";
        C482310Ip0.LJJIIZ((BdpAppContext) aCListenerS24S0200000_11.l0, "mp_more_selected_btn_click", MenuItemEventType.SHARE.getTypeName(), ((C0J0Z) aCListenerS24S0200000_11.l1).isReady);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("position", "top");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.ShareMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_ShareMenuItem$1__onClick$___twin___", "org/json/JSONException", ProfileManager.VERSION);
        }
        IApiRuntime apiRuntime = ((CpApiService) ((BdpAppContext) aCListenerS24S0200000_11.l0).getService(CpApiService.class)).getApiRuntime();
        JsRuntimeService jsRuntimeService = (JsRuntimeService) ((BdpAppContext) aCListenerS24S0200000_11.l0).getService(JsRuntimeService.class);
        OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate = OnShareAppMessageApiInvokeParamBuilder.create();
        String simpleName = null;
        onShareAppMessageApiInvokeParamBuilderCreate.webViewUrl(null);
        onShareAppMessageApiInvokeParamBuilderCreate.extra(jSONObject);
        jsRuntimeService.handleApiInvoke(ApiInvokeInfo.Builder.create(apiRuntime, "onShareAppMessage", onShareAppMessageApiInvokeParamBuilderCreate.build()).build());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0200000_11.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.tit2.it.ShareMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_ShareMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        String simpleName = null;
        if (((C0J0H) aCListenerS24S0200000_11.l1).b != null) {
            BdpAppContext bdpAppContext = (BdpAppContext) aCListenerS24S0200000_11.l0;
            String typeName = MenuItemEventType.DIAMOND_PAY_SETTING.getTypeName();
            C0J0H c0j0h = (C0J0H) aCListenerS24S0200000_11.l1;
            boolean z = c0j0h.isReady;
            int i = c0j0h.b.LIZIZ;
            int i2 = C482310Ip0.LIZIZ;
            C473260IaP c473260IaP = new C473260IaP("mp_more_selected_btn_click", bdpAppContext, null, null);
            c473260IaP.LIZ.kv("btn_type", typeName);
            c473260IaP.LIZ.kv("isReady", Integer.valueOf(z ? 1 : 0));
            c473260IaP.LIZ.kv("mg_user_dp_type", Integer.valueOf(i));
            c473260IaP.LIZ();
        }
        ((C0J0H) aCListenerS24S0200000_11.l1).dismissMenuDialog();
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL("bdp_game_links");
        String strOptString = "sslocal://lynxview/?url=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fmicro_game%2Flynx%2Funiversal%2Fmicro_game_lynx_universal_webcast%2Fpages%2Fdiamond_payment%2Ftemplate.js&use_xbridge3=1&use_bullet_container=1&disable_swipe=0&width_percent=100&height_percent=100&pad_adapter=width_percent&enable_latch=1&bdhm_bid=ies_game_hybrid&pad_use_phone_size=1&hide_nav_bar=1&should_full_screen=1&status_font_mode=dark&container_bg_color=%23FFFFFF&mix_container_type=annie&containerKey=annie_x_live&engine_type=new";
        if (jSONObjectLIZLLL != null) {
            strOptString = jSONObjectLIZLLL.optString("diamond_payment", "sslocal://lynxview/?url=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fmicro_game%2Flynx%2Funiversal%2Fmicro_game_lynx_universal_webcast%2Fpages%2Fdiamond_payment%2Ftemplate.js&use_xbridge3=1&use_bullet_container=1&disable_swipe=0&width_percent=100&height_percent=100&pad_adapter=width_percent&enable_latch=1&bdhm_bid=ies_game_hybrid&pad_use_phone_size=1&hide_nav_bar=1&should_full_screen=1&status_font_mode=dark&container_bg_color=%23FFFFFF&mix_container_type=annie&containerKey=annie_x_live&engine_type=new");
        }
        ((RouterService) ((C0J0H) aCListenerS24S0200000_11.l1).getAppContext().getService(RouterService.class)).openSchema(new RouterService.OpenSchemaEntity(Uri.parse(strOptString).buildUpon().appendQueryParameter("mp_id", ((BdpAppContext) aCListenerS24S0200000_11.l0).getAppInfo().getAppId()).appendQueryParameter("mp_name", ((BdpAppContext) aCListenerS24S0200000_11.l0).getAppInfo().getAppName()).appendQueryParameter("launch_from", ((BdpAppContext) aCListenerS24S0200000_11.l0).getAppInfo().getLaunchFrom()).appendQueryParameter("location", ((BdpAppContext) aCListenerS24S0200000_11.l0).getAppInfo().getLocation()).appendQueryParameter(Scene.SCENE_SERVICE, ((BdpAppContext) aCListenerS24S0200000_11.l0).getAppInfo().getScene()).appendQueryParameter("bdp_log", ((BdpAppContext) aCListenerS24S0200000_11.l0).getAppInfo().getBdpLog()).build(), false, false, false, true, false, LivePhotoEditExperiments.DEFAULT), new ExtendOperateListener<OpenSchemaError>() { // from class: X.0Izj
            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public final void onCommonError(ExtendOperateResult<OpenSchemaError> extendOperateResult) {
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public final void onSuccess() {
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public final /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0200000_11.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.DiamondPaySettingMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_DiamondPaySettingMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS24S0200000_11 aCListenerS24S0200000_11, View view) {
        C482310Ip0.LJJIIZ((BdpAppContext) aCListenerS24S0200000_11.l0, "mp_more_selected_btn_click", MenuItemEventType.GAME_COMMUNITY.getTypeName(), ((C0J0P) aCListenerS24S0200000_11.l1).isReady);
        ((C0J0P) aCListenerS24S0200000_11.l1).dismissMenuDialog();
        C0J0P c0j0p = (C0J0P) aCListenerS24S0200000_11.l1;
        BdpAppContext bdpAppContext = (BdpAppContext) aCListenerS24S0200000_11.l0;
        c0j0p.getClass();
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        String simpleName = null;
        if (schemeInfo != null && !TextUtils.isEmpty(schemeInfo.getAppId())) {
            try {
                ((IDouyinInfoInterface) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(IDouyinInfoInterface.class)).getGameDetailSchema(schemeInfo.getAppId());
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.gam153", "oplivgacom41sc", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                BdpLogger.e("GameCommunityMenuItem", "getGameDetailSchema ipc error", e);
            }
            if (TextUtils.isEmpty(null)) {
                ToastUtils.INSTANCE.showToast(bdpAppContext.getApplicationContext(), bdpAppContext.getApplicationContext().getResources().getString(R.string.__res_0x7f115811), 0);
                BdpLogger.e("GameCommunityMenuItem", "getGameDetailSchema errornull");
            } else {
                ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(bdpAppContext.getApplicationContext(), null, new Function2<Boolean, String, Unit>() { // from class: X.0Fxk
                    @Override // kotlin.jvm.functions.Function2
                    public final Unit invoke(Boolean bool, String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("open game community result=");
                        sb.append(bool);
                        sb.append(", msg");
                        sb.append(str);
                        BdpLogger.i("GameCommunityMenuItem", StringBuilderCache.release(sb));
                        return null;
                    }
                });
            }
        } else {
            ToastUtils.INSTANCE.showToast(bdpAppContext.getApplicationContext(), bdpAppContext.getApplicationContext().getResources().getString(R.string.__res_0x7f115811), 0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0200000_11.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.tit2.it.GameCommunityMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_GameCommunityMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS24S0200000_11(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }
}

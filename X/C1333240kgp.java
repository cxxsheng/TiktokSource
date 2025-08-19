package X;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.commerce.Anchor;
import defpackage.v2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0kgp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333240kgp {
    public static final C1333240kgp LIZ = new C1333240kgp();

    public static void LIZ(RecordConfig.Builder builder, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("commerce_data_in_tools_line");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() > 0) {
            try {
                Anchor anchor = (Anchor) GsonProtectorUtils.fromJson(new Gson(), strOptString, Anchor.class);
                if (anchor != null) {
                    builder.nonCommerceAnchor(anchor);
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.h.mus37", "aanc5reccon", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                CrashlyticsWrapper.log("MusicDetailHelper.addAnchor2RecordConfig: " + e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow] */
    @JvmStatic
    public static final BubblePopupWindow LIZIZ(final View view, final Activity activity, final String id, final boolean z, final int i, final int i2, final int i3, final boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(id, "id");
        if (view == null) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new BubblePopupWindow(activity, true);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0kdr
            public CallbackRunnable _d_p;
            public final /* synthetic */ int i = 80;
            public final /* synthetic */ String j = "music_detail";

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.CharSequence] */
            @Override // java.lang.Runnable
            public final void run() {
                float fDip2Px;
                Object systemService = activity.getApplicationContext().getSystemService("layout_inflater");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d0afc, (ViewGroup) null);
                String strBubbleTipAfterCollecting = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().bubbleTipAfterCollecting();
                Activity activity2 = activity;
                int length = strBubbleTipAfterCollecting.length();
                String text = strBubbleTipAfterCollecting;
                if (length == 0) {
                    text = activity2.getText(R.string.__res_0x7f1123b5);
                }
                Intrinsics.checkNotNullExpressionValue(text, "ifEmpty(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_z_res_0x7f0aab61);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(text);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_0_res_0x7f0aab62);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(R.string.__res_0x7f11245c);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lpe);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "null cannot be cast to non-null type android.widget.LinearLayout");
                final String str = this.j;
                final String str2 = id;
                final Ref.ObjectRef<BubblePopupWindow> objectRef2 = objectRef;
                final Activity activity3 = activity;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: X.0fvM
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC1150050fvM.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1150050fvM viewOnClickListenerC1150050fvM, View view2) {
                        viewOnClickListenerC1150050fvM.getClass();
                        C1333240kgp c1333240kgp = C1333240kgp.LIZ;
                        String str3 = str;
                        String str4 = str2;
                        c1333240kgp.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
                        eventMapBuilderNewBuilder.appendParam("music_id", str4);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_favourite_hint", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.helper.MusicDetailHelper", "com.ss.android.ugc.aweme.music.helper.MusicDetailHelper", "mobClickEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(objectRef2.element);
                        String simpleName = null;
                        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().landingProfileAfterCollecting()) {
                            String str5 = str;
                            if (str5 == null) {
                                str5 = "";
                            }
                            C10OL.LIZ(activity3, 5, str5, "click_favourite_hint");
                        } else {
                            C2249061Cth.LIZLLL();
                            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("aweme://favorite?enter_from=");
                            sb.append(str);
                            sb.append("&enter_method=click_favourite_hint&tab_name=music");
                            c2249061Cth.LJIIIZ(StringBuilderCache.release(sb));
                        }
                        C1335300kk9.LIZ("single_song", "music");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(viewOnClickListenerC1150050fvM.toString());
                                sb2.append(',');
                                if (view2 != null) {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.h.MusicDetailHelper$showHeadCollectSuccess$1$1", "com_ss_android_ugc_aweme_music_helper_MusicDetailHelper$showHeadCollectSuccess$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.leftMargin = (int) UIUtils.dip2Px(activity, 4.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_0_res_0x7f0aab62), layoutParams);
                if (Intrinsics.areEqual(text, activity.getText(R.string.__res_0x7f1123b4))) {
                    fDip2Px = UIUtils.dip2Px(activity, 249.0f);
                } else {
                    fDip2Px = UIUtils.dip2Px(activity, 202.0f);
                }
                int i4 = (int) fDip2Px;
                objectRef.element.LJIILJJIL(i4, (int) UIUtils.dip2Px(activity, 50.0f));
                BubblePopupWindow bubblePopupWindow = objectRef.element;
                bubblePopupWindow.LJIIZILJ = 200L;
                bubblePopupWindow.LJIJ = 300L;
                bubblePopupWindow.LJIIL(viewInflate);
                BubblePopupWindow bubblePopupWindow2 = objectRef.element;
                bubblePopupWindow2.LJIILJJIL = PageSessionHandleDelay.DEFAULT;
                bubblePopupWindow2.LJFF = false;
                bubblePopupWindow2.LJI = i2;
                bubblePopupWindow2.LJII = i3;
                boolean z3 = z;
                if (!z3 && z2) {
                    int i5 = (i4 / 2) - i;
                    if (i5 > 0) {
                        bubblePopupWindow2.LJIIJ = i5;
                        bubblePopupWindow2.LJIILL(0.0f, this.i, view, true);
                    } else {
                        bubblePopupWindow2.LJIILL(0.0f, this.i, view, true);
                    }
                } else {
                    bubblePopupWindow2.LJIILL(i, this.i, view, z3);
                }
                C1335300kk9.LIZIZ("single_song", "music");
            }
        });
        return (BubblePopupWindow) objectRef.element;
    }
}

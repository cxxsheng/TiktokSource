package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.view;

import O.O;
import X.C0XNL;
import X.C1438080nPv;
import X.C1438090nPw;
import X.C1448970nhU;
import X.C1621630sBy;
import X.CountDownTimerC1448960nhT;
import X.InterfaceC1485280oe3;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.popup.LiveRepelPopupRegion;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class MiniAppChooseTitleBar extends RelativeLayout {
    public static final String c;
    public static final String d;
    public static final String e;
    public Map<Integer, View> a;
    public final SharedPrefHelper b;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final MemoryStatus getCurrentMemoryStatus() {
        MemoryStatus memoryStatus;
        IMiddlewareOpenPlatformAnchorService iMiddlewareOpenPlatformAnchorService = (IMiddlewareOpenPlatformAnchorService) ServiceManager.getService(IOpenPlatformAnchorService.class);
        if (iMiddlewareOpenPlatformAnchorService == null || (memoryStatus = iMiddlewareOpenPlatformAnchorService.getMemoryStatus()) == null) {
            return new MemoryStatus(0);
        }
        return memoryStatus;
    }

    static {
        Object objCreateFailure;
        String serverDeviceId;
        String serverDeviceId2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String str = "";
        try {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (objCreateFailure = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                objCreateFailure = "";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.cho1.v.MiniAppChooseTitleBar", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        c = O.C("miniapp_auto_open_memory_uid_key:", (String) objCreateFailure);
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext == null || (serverDeviceId = iHostContext.getServerDeviceId()) == null) {
            serverDeviceId = "";
        }
        d = "miniapp_close_memory_did_key:".concat(serverDeviceId);
        IHostContext iHostContext2 = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext2 != null && (serverDeviceId2 = iHostContext2.getServerDeviceId()) != null) {
            str = serverDeviceId2;
        }
        e = "miniapp_talent_tip_show_did_key:".concat(str);
    }

    public final void setCloseBtnOnClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.c_x_res_0x7f0a19ab), new ACListenerS40S0100000_2(listener, 456));
    }

    public final void setHelpBtnOnClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.km0), new ACListenerS40S0100000_2(listener, 457));
    }

    public final void setHelpBtnOnLongClickListener(final Function0<Boolean> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(LIZ(R.id.km0), new View.OnLongClickListener() { // from class: X.050M
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C050M.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C050M c050m, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c050m.toString());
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
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.o.im.min6.cho1.v.MiniAppChooseTitleBar$setHelpBtnOnLongClickListener$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_view_MiniAppChooseTitleBar$setHelpBtnOnLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Boolean boolValueOf = Boolean.valueOf(listener.invoke().booleanValue());
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    public final void setSearchBtnOnClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.search_btn), new ACListenerS40S0100000_2(listener, 458));
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.o.im.min6.cho1.v.MiniAppChooseTitleBar", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_view_MiniAppChooseTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = getContext();
        if (context != null) {
            final C1448970nhU c1448970nhU = new C1448970nhU();
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3f6c, (ViewGroup) null);
            c1448970nhU.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ub9);
            c1448970nhU.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubv);
            C1438090nPw c1438090nPwLIZ = C1438080nPv.LIZ(context, LiveRepelPopupRegion.PREVIEW_FULL);
            c1438090nPwLIZ.l = true;
            c1438090nPwLIZ.d = viewInflate;
            c1438090nPwLIZ.e = 0;
            c1438090nPwLIZ.LIZ();
            c1448970nhU.LIZJ = c1438090nPwLIZ;
            TextView textView = c1448970nhU.LIZ;
            if (textView != null) {
                textView.setText(text);
            }
            final View view = LIZ(R.id.xwl);
            Intrinsics.checkNotNullParameter(view, "view");
            C1438090nPw c1438090nPw = c1448970nhU.LIZJ;
            if ((c1438090nPw != null && c1438090nPw.LJII()) || !UIUtils.isViewVisible(view)) {
                return;
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0nhS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1438090nPw c1438090nPw2 = c1448970nhU.LIZJ;
                    if (c1438090nPw2 != null) {
                        c1438090nPw2.LJIIIIZZ(view, 2, 3, C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(12.0f));
                    }
                }
            });
            CountDownTimerC1448960nhT countDownTimerC1448960nhT = c1448970nhU.LIZLLL;
            if (countDownTimerC1448960nhT != null) {
                CallbackContextCarrier.captureAndSet(countDownTimerC1448960nhT);
            }
            countDownTimerC1448960nhT.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppChooseTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
        Intrinsics.checkNotNullExpressionValue(sharedPrefHelperLIZIZ, "from(...)");
        this.b = sharedPrefHelperLIZIZ;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3f71, this);
    }
}

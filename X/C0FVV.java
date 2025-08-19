package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FVV, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FVV extends ConstraintLayout {
    public InterfaceC1642806Op a;

    public final InterfaceC1642806Op getCallback() {
        return this.a;
    }

    public final void setCallback(InterfaceC1642806Op interfaceC1642806Op) {
        this.a = interfaceC1642806Op;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.int14.w.tee20", "com_ss_android_ugc_aweme_teen_profile_intro_widget_TeenStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FVV(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        String string;
        super(context, attributeSet);
        String string2 = "";
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d36ca, this);
        viewInflate.setBackgroundColor(-1);
        viewInflate.setPadding(0, StatusBarUtil.getStatusBarHeight(), 0, 0);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uje);
        try {
            string = context.getResources().getString(R.string.__res_0x7f11b48d);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.int14.w.tee20", "<i", "java/lang/Exception", ProfileManager.VERSION);
            string = "";
        }
        Intrinsics.checkNotNull(string);
        try {
            string2 = context.getResources().getString(R.string.__res_0x7f11b489);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.pr.int14.w.tee20", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        Intrinsics.checkNotNull(string2);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(viewInflate.getContext());
        builderCreateDefaultBuilder.LIZIZ(string, string2);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(viewInflate.getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builderCreateDefaultBuilder.setErrorViewStatus(builder.build());
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setForceLightTheme(Boolean.TRUE);
        dmtStatusView.showError();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.r2x), new ACListenerS41S0100000_3(this, 467));
        ((DuxButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.title_bar)).setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.06Oq
            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onEndBtnClick(View view) {
            }

            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onBackClick(View view) {
                InterfaceC1642806Op callback = this.a.getCallback();
                if (callback != null) {
                    callback.onBackClick();
                }
            }
        });
    }
}

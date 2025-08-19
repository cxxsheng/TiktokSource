package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.PullUpLayout;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Wp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839120Wp9 extends PopupWindow implements InterfaceC839100Wp7 {
    public final Activity a;
    public int b;
    public PullUpLayout c;
    public boolean d;
    public final RunnableC839160WpD e;
    public long f;
    public final View g;
    public final C839150WpC h;
    public LinearLayout i;
    public View.OnClickListener j;

    @Override // X.InterfaceC839100Wp7
    public final void LIZ() {
    }

    @Override // X.InterfaceC839100Wp7
    public final void LIZIZ() {
        this.d = false;
        LIZJ();
    }

    public final void LIZJ() {
        if (isShowing() && !this.d) {
            try {
                Activity activity = this.a;
                if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    PullUpLayout pullUpLayout = this.c;
                    if (pullUpLayout != null) {
                        pullUpLayout.LIZ(0.0f, true);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ina.ina1", "odis", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C839120Wp9(Activity mActivity) {
        super(mActivity);
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.a = mActivity;
        this.b = 5000;
        View mWholeView = LayoutInflater.from(mActivity).inflate(R.layout.__res_0x7f0d35f7, (ViewGroup) null);
        this.g = mWholeView;
        Intrinsics.checkNotNullExpressionValue(mWholeView, "mWholeView");
        this.h = new C839150WpC(mWholeView);
        this.c = (PullUpLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mWholeView, R.id.u72);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mWholeView, R.id.content_root);
        this.i = linearLayout;
        PullUpLayout pullUpLayout = this.c;
        if (pullUpLayout != null) {
            pullUpLayout.c = linearLayout;
            pullUpLayout.setPullUpListener(this);
        }
        PullUpLayout pullUpLayout2 = this.c;
        if (pullUpLayout2 != null) {
            pullUpLayout2.setInternalTouchEventListener(new InterfaceC763780Tqv() { // from class: X.0WpB
                @Override // X.InterfaceC763780Tqv
                public final void onTouchEvent(MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action == 2) {
                                this.LIZ.d = true;
                                return;
                            }
                            return;
                        }
                        C839120Wp9 c839120Wp9 = this.LIZ;
                        c839120Wp9.d = false;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C839120Wp9 c839120Wp92 = this.LIZ;
                        int i = c839120Wp92.b;
                        c839120Wp9.f = jCurrentTimeMillis + i;
                        RunnableC839160WpD runnableC839160WpD = c839120Wp92.e;
                        if (runnableC839160WpD != null) {
                            runnableC839160WpD.a = false;
                        }
                        LinearLayout linearLayout2 = c839120Wp92.i;
                        if (linearLayout2 == null) {
                            return;
                        }
                        TimonTransmit.android_view_View_postDelayed(linearLayout2, runnableC839160WpD, i);
                        return;
                    }
                    C839120Wp9 c839120Wp93 = this.LIZ;
                    c839120Wp93.d = true;
                    RunnableC839160WpD runnableC839160WpD2 = c839120Wp93.e;
                    if (runnableC839160WpD2 == null) {
                        return;
                    }
                    runnableC839160WpD2.a = true;
                }
            });
        }
        LinearLayout linearLayout2 = this.i;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS40S0100000_2(this, 4648));
        }
        this.e = new RunnableC839160WpD(this);
        setBackgroundDrawable(new ColorDrawable(0));
        setContentView(mWholeView);
        setWidth(UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()));
        setHeight(-2);
        update();
        setAnimationStyle(R.style.__res_0x7f120b33);
    }
}

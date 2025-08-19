package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595200NFz extends FrameLayout implements InterfaceC564930Lyy {
    public final TextView a;

    @Override // X.InterfaceC2287771EZw
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIIIIZZ(float f, int i, int i2) {
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIIJ(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIILJJIL(C2287631EZi kernel, int i, int i2) {
        Intrinsics.checkNotNullParameter(kernel, "kernel");
    }

    @Override // X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // X.InterfaceC2287771EZw
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC2287771EZw
    public void setPrimaryColors(int... colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
    }

    static {
        new Object() { // from class: X.0NCO
        };
    }

    @Override // X.InterfaceC2287771EZw
    public C2287831Ea2 getSpinnerStyle() {
        C2287831Ea2 Translate = C2287831Ea2.LIZJ;
        Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
        return Translate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C595200NFz(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3437, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gb4);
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.w.DefaultRefreshHeaderView", "com_bytedance_android_shopping_mall_widget_DefaultRefreshHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setNightMode(boolean z) {
        if (z) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0619e4));
                return;
            }
            return;
        }
        TextView textView2 = this.a;
        if (textView2 == null) {
            return;
        }
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0619d5));
    }

    @Override // X.InterfaceC2287771EZw
    public final int LJIILL(SmartRefreshLayout refreshLayout, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        TextView textView = this.a;
        if (textView != null) {
            if (z) {
                str = "刷新完成";
            } else {
                str = "刷新失败";
            }
            textView.setText(str);
            return 10;
        }
        return 10;
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        TextView textView = this.a;
        if (textView != null) {
            textView.setText("加载中..");
        }
    }

    @Override // X.InterfaceC2287771EZw
    public final void LIZ(float f, int i, int i2, boolean z, int i3) {
        TextView textView;
        String str;
        if (z && (textView = this.a) != null) {
            if (f > 1.0f) {
                str = "释放立即刷新";
            } else {
                str = "下拉可以刷新";
            }
            textView.setText(str);
        }
    }
}

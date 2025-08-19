package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Axm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283910Axm extends DmtStatusView {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public C283910Axm() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C283910Axm(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static int LIZ(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            return marginLayoutParams.topMargin;
        }
        return 0;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.com175.LiveSubMultiTabStatusView", "com_ss_android_ugc_aweme_xtab_newtab_commonui_LiveSubMultiTabStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public final void LIZJ(int i, boolean z) {
        if (this.a == z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isSkyShow: ");
            sb.append(this.a);
            sb.append(", isShow:");
            sb.append(z);
            sb.append(", statusHeight:");
            sb.append(i);
            C932530aGW.LIZ("LiveSubMultiTabStatusView", StringBuilderCache.release(sb));
            return;
        }
        if (z) {
            View statusView = getStatusView(0);
            if (statusView != null) {
                this.b = LIZ(statusView);
                LIZIZ(i, statusView);
            }
            View statusView2 = getStatusView(1);
            if (statusView2 != null) {
                this.c = LIZ(statusView2);
                LIZIZ(i, statusView2);
            }
            View statusView3 = getStatusView(2);
            if (statusView3 != null) {
                this.d = LIZ(statusView3);
                LIZIZ(i, statusView3);
            }
            View statusView4 = getStatusView(3);
            if (statusView4 != null) {
                this.e = LIZ(statusView4);
                LIZIZ(i, statusView4);
            }
            View statusView5 = getStatusView(4);
            if (statusView5 != null) {
                this.f = LIZ(statusView5);
                LIZIZ(i, statusView5);
            }
            View statusView6 = getStatusView(5);
            if (statusView6 != null) {
                this.g = LIZ(statusView6);
                LIZIZ(i, statusView6);
            }
        } else {
            View statusView7 = getStatusView(0);
            if (statusView7 != null) {
                LIZIZ(this.b, statusView7);
            }
            View statusView8 = getStatusView(1);
            if (statusView8 != null) {
                LIZIZ(this.c, statusView8);
            }
            View statusView9 = getStatusView(2);
            if (statusView9 != null) {
                LIZIZ(this.d, statusView9);
            }
            View statusView10 = getStatusView(3);
            if (statusView10 != null) {
                LIZIZ(this.e, statusView10);
            }
            View statusView11 = getStatusView(4);
            if (statusView11 != null) {
                LIZIZ(this.f, statusView11);
            }
            View statusView12 = getStatusView(5);
            if (statusView12 != null) {
                LIZIZ(this.g, statusView12);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isSkyShow:");
        sb2.append(this.a);
        sb2.append(", isShow:");
        sb2.append(z);
        sb2.append(", statusHeight:");
        sb2.append(i);
        sb2.append(", oldLoadingTop:");
        sb2.append(this.b);
        sb2.append(", oldEmptyTop:");
        sb2.append(this.c);
        sb2.append(", oldErrorTop:");
        sb2.append(this.d);
        sb2.append(", oldError2Top: ");
        sb2.append(this.e);
        sb2.append(", oldError3Top: ");
        sb2.append(this.f);
        sb2.append(", oldError4Top: ");
        sb2.append(this.g);
        C932530aGW.LIZ("LiveSubMultiTabStatusView", StringBuilderCache.release(sb2));
        this.a = z;
    }
}

package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04DF, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04DF extends ConstraintLayout implements InterfaceC654860Pfd {
    public final Map<String, View> a;
    public final C10795043y b;

    @Override // X.InterfaceC654860Pfd
    public final void LLL(boolean z) {
        this.b.LIZ(false);
        if (z) {
            setBackgroundResource(R.drawable.__res_0x7f084177);
        }
    }

    @Override // X.InterfaceC654860Pfd
    public final void onSelected(boolean z) {
        this.b.LIZ(true);
        if (z) {
            setBackgroundResource(R.drawable.__res_0x7f084176);
        }
    }

    @Override // X.InterfaceC654860Pfd
    public void setTabName(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C10795043y c10795043y = this.b;
        c10795043y.getClass();
        c10795043y.setText(tabName);
    }

    @Override // X.InterfaceC654860Pfd
    public final void LLZZLLIL(int i) {
        View childAt = getChildAt(indexOfChild((View) ((LinkedHashMap) this.a).get("YellowDotView")));
        if (childAt != null) {
            childAt.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04DF(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        C10795043y c10795043y = new C10795043y(context);
        this.b = c10795043y;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-2, -2));
        D1(c10795043y, "TabTextView");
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.com175.CustomViewTab", "com_bytedance_android_live_ktv_common_commonui_CustomViewTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(View customView, String customViewName) {
        Intrinsics.checkNotNullParameter(customView, "customView");
        Intrinsics.checkNotNullParameter(customViewName, "customViewName");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, customView);
        addView(customView);
        this.a.put(customViewName, customView);
    }
}

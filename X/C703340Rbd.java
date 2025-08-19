package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703340Rbd extends FrameLayout implements InterfaceC21119517e2<CommonUiState> {
    public final Map<CommonUiState, View> a;
    public final Map<CommonUiState, Function1<ViewGroup, View>> b;
    public CommonUiState c;

    public C703340Rbd() {
        throw null;
    }

    @Override // X.InterfaceC21119517e2
    public CommonUiState getState() {
        return this.c;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.sta3.StateView", "com_ss_android_ugc_tools_view_widget_state_StateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC21119517e2
    public void setState(CommonUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        View view = (View) ((LinkedHashMap) this.a).get(this.c);
        if (view != null) {
            view.setVisibility(8);
        }
        this.c = state;
        Function1 function1 = (Function1) ((LinkedHashMap) this.b).get(state);
        if (function1 != null) {
            if (!this.a.containsKey(this.c)) {
                View view2 = (View) function1.invoke(this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(-1, -1));
                addView(view2);
                this.a.put(this.c, view2);
            }
            View view3 = (View) ((LinkedHashMap) this.a).get(this.c);
            if (view3 != null) {
                view3.setVisibility(0);
            }
        }
    }

    public final void LIZ(CommonUiState state, Function1<? super ViewGroup, ? extends View> provider) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.b.put(state, provider);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C703340Rbd(Context context, Map providers, CommonUiState initState) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(initState, "initState");
        this.a = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.b = linkedHashMap;
        linkedHashMap.putAll(providers);
        this.c = initState;
    }
}

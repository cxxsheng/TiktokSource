package X;

import Y.ACListenerS43S0100000_6;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.search.view.CommonSearchEnterView;
import com.bytedance.android.live.ktv.common.search.view.CommonSearchResultView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655610Pgq extends FrameLayout implements InterfaceC1429805bx {
    public final InterfaceC655620Pgr a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public Function1<? super C0PS7, Unit> h;
    public final LifecycleRegistry i;

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.i;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    private final LinearLayout getFeedbackContainer() {
        return (LinearLayout) this.d.getValue();
    }

    private final TextView getSearchGoFeedback() {
        return (TextView) this.f.getValue();
    }

    private final TextView getSearchGoFeedbackTips() {
        return (TextView) this.e.getValue();
    }

    public final InterfaceC655600Pgp getCommonSearchViewModel() {
        return (InterfaceC655600Pgp) this.g.getValue();
    }

    public final CommonSearchResultView getMSearchResult() {
        return (CommonSearchResultView) this.c.getValue();
    }

    public final CommonSearchEnterView getMSearchView() {
        return (CommonSearchEnterView) this.b.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i.setCurrentState(Lifecycle.State.STARTED);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i.setCurrentState(Lifecycle.State.DESTROYED);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b A[PHI: r4
      0x004b: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:9:0x0018, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r6 = this;
            X.0Pgr r0 = r6.a
            r0.A8()
            X.0Pgp r0 = r6.getCommonSearchViewModel()
            r5 = 0
            if (r0 == 0) goto L4e
            X.0AdW r0 = r0.Pp0()
        L10:
            if (r0 == 0) goto L16
            java.lang.String r4 = r0.LIZJ
            if (r4 != 0) goto L4b
        L16:
            java.lang.String r4 = ""
            if (r0 != 0) goto L4b
            r3 = r5
        L1b:
            X.0Pgr r0 = r6.a
            java.lang.String r2 = r0.Qe()
            X.0PZz r1 = X.C651350PZy.LIZ
            if (r1 == 0) goto L2c
            java.lang.String r0 = X.C270760AcZ.LJI()
            r1.LJFF(r0, r4, r3, r2)
        L2c:
            com.bytedance.android.live.ktv.common.search.view.CommonSearchEnterView r1 = r6.getMSearchView()
            if (r1 == 0) goto L3f
            X.0Pgp r0 = r6.getCommonSearchViewModel()
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.Sv0()
        L3c:
            r1.LIZ(r0)
        L3f:
            X.0Pgp r0 = r6.getCommonSearchViewModel()
            if (r0 == 0) goto L48
            r0.NK(r5)
        L48:
            return
        L49:
            r0 = r5
            goto L3c
        L4b:
            java.lang.String r3 = r0.LIZIZ
            goto L1b
        L4e:
            r0 = r5
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C655610Pgq.LIZ():void");
    }

    public void setGoFeedbackAction(Function1<? super C0PS7, Unit> goFeedbackAction) {
        Intrinsics.checkNotNullParameter(goFeedbackAction, "goFeedbackAction");
        this.h = goFeedbackAction;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.sea.v.CommonSearchContainer", "com_bytedance_android_live_ktv_common_search_view_CommonSearchContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C655610Pgq(InterfaceC655620Pgr outerCallback, Context context, boolean z, int i) {
        int i2;
        super(context, null, 0);
        z = (i & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(outerCallback, "outerCallback");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = outerCallback;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 90));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 89));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 88));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 92));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 91));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 87));
        this.i = new LifecycleRegistry(this);
        if (z) {
            i2 = R.layout.__res_0x7f0d3d71;
        } else {
            i2 = R.layout.__res_0x7f0d3d7c;
        }
        LayoutInflater.from(context).inflate(i2, this);
        this.i.setCurrentState(Lifecycle.State.CREATED);
        CommonSearchResultView mSearchResult = getMSearchResult();
        if (mSearchResult != null) {
            mSearchResult.setOuterCallback(outerCallback);
        }
        CommonSearchEnterView mSearchView = getMSearchView();
        if (mSearchView != null) {
            mSearchView.setOuterCallback(outerCallback);
        }
        CommonSearchEnterView mSearchView2 = getMSearchView();
        if (mSearchView2 != null) {
            mSearchView2.setSearchResultView(getMSearchResult());
        }
        CommonSearchEnterView mSearchView3 = getMSearchView();
        if (mSearchView3 != null) {
            mSearchView3.setCancelAction(new ALambdaS846S0100000_15(this, 86));
        }
        TextView searchGoFeedback = getSearchGoFeedback();
        if (searchGoFeedback != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchGoFeedback, new ACListenerS43S0100000_6(this, 101));
        }
        TextView searchGoFeedbackTips = getSearchGoFeedbackTips();
        if (searchGoFeedbackTips != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJFF, searchGoFeedbackTips);
        }
        KtvOrderSongThemeManager.LIZIZ(1, this);
        InterfaceC655600Pgp commonSearchViewModel = getCommonSearchViewModel();
        if (commonSearchViewModel != null) {
            commonSearchViewModel.JJ0(this, new AObjectS153S0100000_15(this, 19));
        }
        InterfaceC655600Pgp commonSearchViewModel2 = getCommonSearchViewModel();
        if (commonSearchViewModel2 != null) {
            commonSearchViewModel2.Sr(this, new AObjectS153S0100000_15(this, 20));
        }
        InterfaceC655600Pgp commonSearchViewModel3 = getCommonSearchViewModel();
        if (commonSearchViewModel3 != null) {
            commonSearchViewModel3.o91(this, new AObjectS153S0100000_15(this, 21));
        }
        InterfaceC655600Pgp commonSearchViewModel4 = getCommonSearchViewModel();
        if (commonSearchViewModel4 != null) {
            commonSearchViewModel4.ik0(this, new AObjectS153S0100000_15(this, 22));
        }
        LinearLayout feedbackContainer = getFeedbackContainer();
        if (feedbackContainer != null) {
            feedbackContainer.setVisibility(outerCallback.Ue() ? 0 : 8);
        }
        setClickable(true);
        setEnabled(true);
    }
}

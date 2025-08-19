package X;

import Y.AObjectS99S0200000_50;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixHotSpotFusionBottomBar;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.presenter.viewmodel.SearchHotSpotPublishViewModel;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKX, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FKX extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public boolean d;

    public abstract void LIZ(BottomBarConfig bottomBarConfig);

    public abstract void LIZIZ(Context context);

    public abstract boolean LIZJ(BottomBarConfig bottomBarConfig);

    public abstract void LIZLLL(boolean z);

    public final C884030YfO getCommonSubTabViewModel() {
        return (C884030YfO) this.b.getValue();
    }

    public final C0YZH getMixItemViewModel() {
        return (C0YZH) this.c.getValue();
    }

    public final SearchHotSpotPublishViewModel getSearchHotSpotPublishViewModel() {
        return (SearchHotSpotPublishViewModel) this.a.getValue();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.w.SearchMixBaseBottomBar", "com_ss_android_ugc_aweme_discover_mixfeed_ui_widget_SearchMixBaseBottomBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1FKX(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 180));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(context, 66));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 179));
        C884030YfO commonSubTabViewModel = getCommonSubTabViewModel();
        if (commonSubTabViewModel != null) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            LifecycleOwner owner = (LifecycleOwner) context;
            AObjectS99S0200000_50 aObjectS99S0200000_50 = new AObjectS99S0200000_50((SearchMixHotSpotFusionBottomBar) this, context, 0);
            Intrinsics.checkNotNullParameter(owner, "owner");
            commonSubTabViewModel.e.observe(owner, aObjectS99S0200000_50);
        }
    }
}

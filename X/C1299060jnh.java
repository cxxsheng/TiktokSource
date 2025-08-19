package X;

import android.util.TypedValue;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.other.CloseFriendsPageStageViewModel;
import com.ss.android.ugc.aweme.familiar.experiment.FamiliarMomentAndroidSettings;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.aweme.widget.SwipeBackLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0jnh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299060jnh {
    public final FragmentActivity LIZ;
    public SwipeBackLayout LIZIZ;
    public final FragmentActivity LIZJ;
    public final Lazy LIZLLL;

    public final boolean LIZJ() {
        return ((Boolean) this.LIZLLL.getValue()).booleanValue();
    }

    public C1299060jnh(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZJ = activity;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(104));
    }

    public final void LIZIZ(boolean z) {
        if (LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changePullEnable , ");
            sb.append(z);
            C939510aRm.LIZ("moment_pull_exit", StringBuilderCache.release(sb));
            SwipeBackLayout swipeBackLayout = this.LIZIZ;
            if (swipeBackLayout != null) {
                swipeBackLayout.setPullGestureEnable(z);
            }
        }
    }

    public final void LIZ(Function0 onFinish) {
        CloseFriendsPageStageViewModel closeFriendsPageStageViewModel;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        SwipeBackLayout swipeBackLayout = (SwipeBackLayout) this.LIZJ.findViewById(R.id.dvg);
        this.LIZIZ = swipeBackLayout;
        if (swipeBackLayout == null) {
            return;
        }
        if (!LIZJ()) {
            SwipeBackLayout swipeBackLayout2 = this.LIZIZ;
            if (swipeBackLayout2 != null) {
                swipeBackLayout2.setPullGestureEnable(false);
                return;
            }
            return;
        }
        FragmentActivity fragmentActivity = this.LIZ;
        if (fragmentActivity != null && !fragmentActivity.isFinishing() && (closeFriendsPageStageViewModel = (CloseFriendsPageStageViewModel) ViewModelProviders.of(fragmentActivity).get(CloseFriendsPageStageViewModel.class)) != null) {
            closeFriendsPageStageViewModel.Yk1(new ALambdaS912S0100000_28(this, 48));
        }
        swipeBackLayout.setScrollChild(this.LIZJ.findViewById(R.id.k46));
        final RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) this.LIZJ.findViewById(R.id.dvf);
        C1297460jl7 c1297460jl7 = new C1297460jl7(this.LIZ, true);
        c1297460jl7.LIZJ = new InterfaceC1297480jl9() { // from class: X.0jni
            @Override // X.InterfaceC1297480jl9
            public final void LIZ() {
                this.getClass();
            }

            @Override // X.InterfaceC1297480jl9
            public final void onStopPull() {
                RoundedFrameLayout roundedFrameLayout2 = roundedFrameLayout;
                if (roundedFrameLayout2 != null) {
                    roundedFrameLayout2.setRadius(1);
                }
                this.getClass();
            }

            @Override // X.InterfaceC1297480jl9
            public final void onStartPull() {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                RoundedFrameLayout roundedFrameLayout2 = roundedFrameLayout;
                if (roundedFrameLayout2 != null) {
                    roundedFrameLayout2.setRadius(iRoundToInt);
                }
                this.getClass();
            }
        };
        SwipeBackLayout swipeBackLayout3 = this.LIZIZ;
        c1297460jl7.LIZLLL = swipeBackLayout3;
        if (swipeBackLayout3 != null) {
            swipeBackLayout3.setDragEdge(SwipeBackLayout.DragEdge.TOP);
            swipeBackLayout3.setOnSwipeBackListener(new C1297470jl8(c1297460jl7));
        }
        float fApplyDimension = TypedValue.applyDimension(1, ((C1299090jnk) FamiliarMomentAndroidSettings.LIZ.getValue()).LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        SwipeBackLayout swipeBackLayout4 = c1297460jl7.LIZLLL;
        if (swipeBackLayout4 != null) {
            swipeBackLayout4.setFinishAnchor(fApplyDimension);
        }
        ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(onFinish, (Function0<Unit>) 84);
        SwipeBackLayout swipeBackLayout5 = c1297460jl7.LIZLLL;
        if (swipeBackLayout5 != null) {
            swipeBackLayout5.setOnFinishListener(new C1297430jl4(aLambdaS859S0100000_28));
        }
    }
}

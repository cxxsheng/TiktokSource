package Y;

import X.C924620a3l;
import X.C924660a3p;
import android.widget.ViewSwitcher;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.ImageFeatureReporter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class AActionS412S0200000_22 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
        }
    }

    public static final void run$3(AActionS412S0200000_22 aActionS412S0200000_22) {
        ((Disposable) aActionS412S0200000_22.l0).dispose();
        ((Disposable) aActionS412S0200000_22.l1).dispose();
    }

    public static final void run$6(AActionS412S0200000_22 aActionS412S0200000_22) {
        MutableLiveData mutableLiveData = (MutableLiveData) aActionS412S0200000_22.l0;
        if (mutableLiveData != null) {
            mutableLiveData.removeObserver((Observer) aActionS412S0200000_22.l1);
        }
    }

    public static final void run$0(AActionS412S0200000_22 aActionS412S0200000_22) {
        T t2 = ((Ref.ObjectRef) aActionS412S0200000_22.l0).element;
        if (t2 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("disposable");
            return;
        }
        Disposable disposable = (Disposable) t2;
        if (disposable == null) {
            return;
        }
        ((ImageFeatureReporter) aActionS412S0200000_22.l1).LIZLLL.remove(disposable);
    }

    public static final void run$1(AActionS412S0200000_22 aActionS412S0200000_22) {
        T t2 = ((Ref.ObjectRef) aActionS412S0200000_22.l0).element;
        if (t2 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("disposable");
            return;
        }
        Disposable disposable = (Disposable) t2;
        if (disposable == null) {
            return;
        }
        ((ImageFeatureReporter) aActionS412S0200000_22.l1).LIZLLL.remove(disposable);
    }

    public static final void run$2(AActionS412S0200000_22 aActionS412S0200000_22) {
        T t2 = ((Ref.ObjectRef) aActionS412S0200000_22.l0).element;
        if (t2 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("disposable");
            return;
        }
        Disposable disposable = (Disposable) t2;
        if (disposable == null) {
            return;
        }
        ((ImageFeatureReporter) aActionS412S0200000_22.l1).LIZLLL.remove(disposable);
    }

    public static final void run$4(AActionS412S0200000_22 aActionS412S0200000_22) {
        Function1 function1 = (Function1) aActionS412S0200000_22.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        final C924620a3l c924620a3l = (C924620a3l) aActionS412S0200000_22.l1;
        c924620a3l.j = null;
        c924620a3l.f2712m = null;
        TimonTransmit.android_view_View_postDelayed(c924620a3l, new Runnable() { // from class: X.0a3n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C924620a3l c924620a3l2 = c924620a3l;
                ViewSwitcher viewSwitcher = c924620a3l2.b;
                int iIndexOfChild = viewSwitcher.indexOfChild(c924620a3l2.f);
                if (iIndexOfChild >= 0 && viewSwitcher.getDisplayedChild() != iIndexOfChild) {
                    viewSwitcher.setDisplayedChild(iIndexOfChild);
                }
                c924620a3l.c.LIZ();
            }
        }, 1000L);
    }

    public static final void run$5(AActionS412S0200000_22 aActionS412S0200000_22) {
        Function1 function1 = (Function1) aActionS412S0200000_22.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        final C924660a3p c924660a3p = (C924660a3p) aActionS412S0200000_22.l1;
        c924660a3p.k = null;
        c924660a3p.n = null;
        TimonTransmit.android_view_View_postDelayed(c924660a3p, new Runnable() { // from class: X.0a3s
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C924660a3p c924660a3p2 = c924660a3p;
                c924660a3p2.LJII(c924660a3p2.b, c924660a3p2.f);
                c924660a3p.c.LIZ();
            }
        }, 1000L);
    }

    public AActionS412S0200000_22(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

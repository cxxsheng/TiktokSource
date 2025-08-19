package X;

import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19701411vt implements InterfaceC19703611wF {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final CardAnimationControllerPreView LIZJ;
    public boolean LIZLLL;
    public final CompositeDisposable LJ;
    public boolean LJFF;

    public final void LIZIZ() {
        if (this.LIZLLL) {
            return;
        }
        Function0<Unit> function0 = this.LIZIZ;
        if (function0 != null) {
            function0.invoke();
        }
        this.LIZJ.LJIILIIL(true);
        this.LJ.dispose();
        this.LIZLLL = true;
    }

    public AbstractC19701411vt(Function0<Unit> function0, Function0<Unit> function02, CardAnimationControllerPreView controllerPreView) {
        Intrinsics.checkNotNullParameter(controllerPreView, "controllerPreView");
        this.LIZ = function0;
        this.LIZIZ = function02;
        this.LIZJ = controllerPreView;
        this.LJ = new CompositeDisposable();
    }
}

package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zPV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899100zPV<V extends View> extends AbstractC951020akL<LynxBaseUI, V> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC951020akL
    public final int LIZIZ() {
        return ((LynxBaseUI) this.LIZ).getChildren().size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC951020akL
    public final int LIZJ() {
        return ((LynxBaseUI) this.LIZ).getMarginLeft();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC951020akL
    public final int LIZLLL() {
        return ((LynxBaseUI) this.LIZ).getMarginLeft();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC951020akL
    public final Object LJ() {
        return ((LynxBaseUI) this.LIZ).getProps().get("is_separate");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC951020akL
    public final int LJFF() {
        return Math.max(((LynxBaseUI) this.LIZ).getWidth(), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC951020akL
    public final void LJI() {
        LynxUI lynxUI;
        T t2 = this.LIZ;
        if ((t2 instanceof LynxUI) && (lynxUI = (LynxUI) t2) != null) {
            lynxUI.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC951020akL
    public final AbstractC951020akL<LynxBaseUI, ? extends View> LIZ(int i) {
        Object objCreateFailure;
        Object obj = null;
        try {
            LynxBaseUI childAt = ((LynxBaseUI) this.LIZ).getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            objCreateFailure = new C1899100zPV(childAt, null);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.dsl1.lyn29.v.lyn108", "gchi1at", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (AbstractC951020akL) obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1899100zPV(LynxBaseUI delegate, V v) {
        super(v, delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
    }
}

package X;

import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g6Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156910g6Q extends AbstractC1156890g6O<C1156790g6E> {
    public C1156930g6S LIZLLL;
    public final C1156920g6R LJ;

    @Override // X.AbstractC1156890g6O
    public final String LIZJ() {
        return "lynx";
    }

    @Override // X.AbstractC1156890g6O
    public final boolean LIZ() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        return luckyCatConfigManager.isLynxInited();
    }

    @Override // X.AbstractC1156890g6O
    public final void LJFF() {
        C1156930g6S c1156930g6S = this.LIZLLL;
        if (c1156930g6S != null) {
            c1156930g6S.LIZIZ();
        }
        this.LIZLLL = null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0g6R] */
    public C1156910g6Q(final C1156940g6T c1156940g6T) {
        this.LJ = new C1156960g6V(c1156940g6T) { // from class: X.0g6R
            @Override // X.InterfaceC1156970g6W
            public final void onInitSuccess() {
                InterfaceC1156970g6W interfaceC1156970g6W = this.LIZ;
                if (interfaceC1156970g6W != null) {
                    interfaceC1156970g6W.onInitSuccess();
                }
                C1156930g6S c1156930g6S = this.LIZIZ.LIZLLL;
                if (c1156930g6S != null) {
                    c1156930g6S.LIZIZ();
                }
                this.LIZIZ.LIZIZ("lynx env ready!!!");
                this.LIZIZ.LIZLLL();
            }

            @Override // X.InterfaceC1156970g6W
            public final void LIZ() {
                InterfaceC1156970g6W interfaceC1156970g6W = this.LIZ;
                if (interfaceC1156970g6W != null) {
                    interfaceC1156970g6W.LIZ();
                }
                C1156930g6S c1156930g6S = this.LIZIZ.LIZLLL;
                if (c1156930g6S != null) {
                    c1156930g6S.LIZIZ();
                }
                C1156910g6Q c1156910g6Q = this.LIZIZ;
                C1156840g6J c1156840g6J = new C1156840g6J();
                Function1<? super C1156840g6J, Unit> function1 = c1156910g6Q.LIZJ;
                if (function1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("doWhenError");
                }
                function1.invoke(c1156840g6J);
            }
        };
    }

    @Override // X.AbstractC1156890g6O
    public final void LJ(C1156790g6E c1156790g6E) {
        if (LIZ()) {
            LIZIZ("lynx env is ready!!!");
            LIZLLL();
        } else {
            LIZIZ("start to wait lynx ready...");
            this.LIZLLL = new C1156930g6S(this.LJ);
            LuckyCatConfigManager.getInstance().tryInitLynx(c1156790g6E.LIZ, this.LIZLLL);
        }
    }
}

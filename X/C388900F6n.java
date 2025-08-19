package X;

import androidx.compose.animation.EnterExitState;
import androidx.compose.animation.core.Transition;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0F6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388900F6n {
    public static final EnterExitState LIZIZ(Transition transition, Function1 function1, Object obj, C0F5S c0f5s) {
        EnterExitState enterExitState;
        c0f5s.LJIILJJIL(361571134);
        c0f5s.LJ(-721835388, transition);
        if (transition.LJ()) {
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                enterExitState = EnterExitState.Visible;
            } else if (((Boolean) function1.invoke(transition.LIZIZ())).booleanValue()) {
                enterExitState = EnterExitState.PostExit;
            } else {
                enterExitState = EnterExitState.PreEnter;
            }
        } else {
            c0f5s.LJIILJJIL(-492369756);
            Object objLJII = c0f5s.LJII();
            C0F5S.LIZ.getClass();
            if (objLJII == C0F5X.LIZIZ) {
                Boolean bool = Boolean.FALSE;
                C388910F6o.LJIILIIL();
                objLJII = C388910F6o.LJ(bool, C385960Exz.LIZ);
                c0f5s.LJIILIIL(objLJII);
            }
            c0f5s.LJJIJIIJI();
            AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
            if (((Boolean) function1.invoke(transition.LIZIZ())).booleanValue()) {
                anonymousClass0974.setValue(Boolean.TRUE);
            }
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                enterExitState = EnterExitState.Visible;
            } else if (((Boolean) anonymousClass0974.getValue()).booleanValue()) {
                enterExitState = EnterExitState.PostExit;
            } else {
                enterExitState = EnterExitState.PreEnter;
            }
        }
        c0f5s.LJIILL();
        c0f5s.LJJIJIIJI();
        return enterExitState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020b  */
    /* JADX WARN: Type inference failed for: r13v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(final androidx.compose.animation.core.Transition r18, final kotlin.jvm.functions.Function1 r19, final X.InterfaceC387190Ezy r20, final X.C0F71 r21, final X.AbstractC389020F6z r22, final kotlin.jvm.functions.Function2 r23, final kotlin.jvm.functions.Function3 r24, X.C0F5S r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 1296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C388900F6n.LIZ(androidx.compose.animation.core.Transition, kotlin.jvm.functions.Function1, X.0Ezy, X.0F71, X.0F6z, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, X.0F5S, int, int):void");
    }
}

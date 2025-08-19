package X;

import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RqG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712410RqG {
    public final NLEEditor LIZ;
    public final INLEMediaSession LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final C712420RqH LJIIJJI;

    public final synchronized void LIZ() {
        this.LJIIJJI.LIZ();
    }

    public final synchronized void LIZIZ() {
        this.LJIIJJI.LIZIZ();
    }

    public final InterfaceC712530RqS LIZJ() {
        return (InterfaceC712530RqS) this.LJI.getValue();
    }

    public final InterfaceC712570RqW LIZLLL() {
        return (InterfaceC712570RqW) this.LJFF.getValue();
    }

    public final InterfaceC712350RqA LJ() {
        return (InterfaceC712350RqA) this.LIZLLL.getValue();
    }

    public final InterfaceC713430Rru LJFF() {
        return (InterfaceC713430Rru) this.LIZJ.getValue();
    }

    public final InterfaceC712360RqB LJI() {
        return (InterfaceC712360RqB) this.LJIIIIZZ.getValue();
    }

    public final C0S11 LJII() {
        return (C0S11) this.LJ.getValue();
    }

    public final void LJIIJ() {
        LJFF().LJJJLL(this.LIZ);
        LJ().LJJJLL(this.LIZ);
        LJII().LJJJLL(this.LIZ);
        LIZLLL().LJJJLL(this.LIZ);
        LIZJ().LJJJLL(this.LIZ);
    }

    public final NLETrack LJIIIIZZ(Function1<? super NLETrack, Boolean> block) {
        NLETrack next;
        Intrinsics.checkNotNullParameter(block, "block");
        ArrayList<NLETrack> arrayListLJJLIIIJL = this.LIZ.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Intrinsics.checkNotNull(next);
                if (block.invoke(next).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final void LJIIIZ(AbstractC712450RqK operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        C712420RqH c712420RqH = this.LJIIJJI;
        InterfaceC712440RqJ managerProxy = (InterfaceC712440RqJ) this.LJIIJ.getValue();
        synchronized (c712420RqH) {
            Intrinsics.checkNotNullParameter(managerProxy, "managerProxy");
            if (!c712420RqH.LIZLLL) {
                operation.LJ((InterfaceC712440RqJ) this.LJIIJ.getValue());
                System.currentTimeMillis();
                operation.LIZIZ(this.LIZIZ);
                System.currentTimeMillis();
                operation.LIZJ(this.LIZ);
                System.currentTimeMillis();
                this.LIZ.LIZJ();
                System.currentTimeMillis();
                operation.LIZ(this.LIZIZ);
                return;
            }
            operation.LJ(managerProxy);
            System.currentTimeMillis();
            operation.LIZIZ(c712420RqH.LIZIZ);
            System.currentTimeMillis();
            operation.LIZJ(c712420RqH.LIZ);
            System.currentTimeMillis();
            c712420RqH.LIZJ.add(operation);
        }
    }

    public C712410RqG(NLEMediaSessionPublic nleSession, C712520RqR editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LIZ = editor;
        this.LIZIZ = nleSession;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 8));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 6));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 11));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 5));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 4));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 10));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 9));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(2));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 7));
        this.LJIIJJI = new C712420RqH(nleSession, editor);
    }
}

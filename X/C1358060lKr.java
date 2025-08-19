package X;

import com.google.common.util.concurrent.SettableFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358060lKr implements InterfaceC1357730lKK<Object, Object, Object> {
    public int LIZ = -1;
    public final /* synthetic */ SettableFuture<C1357790lKQ<Object, Object, Object>> LIZIZ;
    public final /* synthetic */ Function1<Integer, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1358060lKr(SettableFuture<C1357790lKQ<Object, Object, Object>> settableFuture, Function1<? super Integer, Unit> function1) {
        this.LIZIZ = settableFuture;
        this.LIZJ = function1;
    }

    @Override // X.InterfaceC1357730lKK
    public final void LIZ(int i, Object obj) {
        if (C2314321Fbf.LIZIZ.LJII()) {
            if (i == this.LIZ) {
                return;
            } else {
                this.LIZ = i;
            }
        }
        this.LIZJ.invoke(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1357730lKK
    public final void LIZLLL(Object obj, Object obj2) {
        this.LIZIZ.LJIIJJI(new C1357790lKQ<>(obj, obj2, true, null, null, null));
    }

    @Override // X.InterfaceC1357730lKK
    public final void LIZIZ(Object obj, Object obj2, Object obj3, long j) {
        this.LIZIZ.LJIIJJI(new C1357790lKQ<>(obj, obj2, false, obj3, Long.valueOf(j), null));
    }

    @Override // X.InterfaceC1357730lKK
    public final void LIZJ(Object obj, Exception exc, Object obj2, long j) {
        String message;
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        if (Intrinsics.areEqual(message, "10019")) {
            LIZ(this.LIZ, obj);
        } else {
            this.LIZIZ.LJIIJJI(new C1357790lKQ<>(obj, null, false, obj2, Long.valueOf(j), exc));
        }
    }
}

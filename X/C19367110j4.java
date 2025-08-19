package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10j4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19367110j4 implements InterfaceC19370110jY {
    public final /* synthetic */ Function2<C19366110iu, InterfaceC19367210j5, Unit> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C19367110j4(Function2<? super C19366110iu, ? super InterfaceC19367210j5, Unit> function2) {
        this.LIZ = function2;
    }

    @Override // X.InterfaceC19370110jY
    public final void LIZ(C19366110iu state, InterfaceC19367210j5 view) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.invoke(state, view);
    }
}

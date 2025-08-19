package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ah6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949010ah6 {
    public final InterfaceC500170Jci LIZ;
    public final Function1<? super Integer, Integer> LIZIZ;

    public C949010ah6(C948960ah1 root, Function1 getElementIndexByItemIndex) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(getElementIndexByItemIndex, "getElementIndexByItemIndex");
        this.LIZ = root;
        this.LIZIZ = getElementIndexByItemIndex;
    }
}

package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mo1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583620Mo1 extends C583630Mo2 implements InterfaceC583250MnQ {
    public final InterfaceC583650Mo4 LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C583620Mo1(InterfaceC583650Mo4 listener) {
        super(listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ = listener;
    }

    @Override // X.InterfaceC583250MnQ
    public final void LIZ(String flag) {
        Intrinsics.checkNotNullParameter(flag, "flag");
        this.LIZIZ.LIZ(flag);
    }
}

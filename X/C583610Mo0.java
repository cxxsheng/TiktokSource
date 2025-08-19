package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mo0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583610Mo0 extends C583630Mo2 implements InterfaceC583230MnO {
    public final InterfaceC583640Mo3 LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C583610Mo0(InterfaceC583640Mo3 listener) {
        super(listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ = listener;
    }

    @Override // X.InterfaceC583230MnO
    public final void LIZIZ(Map extraInfo, boolean z) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.LIZIZ.LIZIZ(extraInfo, z);
    }
}

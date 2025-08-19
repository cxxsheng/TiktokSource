package X;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327031FwA implements InterfaceC2327041FwB, InterfaceC2327051FwC {
    @Override // X.InterfaceC2327041FwB
    public final boolean match(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return true;
    }

    @Override // X.InterfaceC2327041FwB
    public final Pair<C19521211Ix, InterfaceC2327051FwC> LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new Pair<>(new C19521211Ix(source, null), this);
    }

    @Override // X.InterfaceC2327051FwC
    public final InterfaceC2326071Fuc LIZIZ(String lineData, String str, List<? extends InterfaceC2326691Fvc> list) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        Intrinsics.checkNotNullParameter(list, "list");
        C2326881Fvv c2326881Fvv = new C2326881Fvv();
        c2326881Fvv.LIZIZ = lineData;
        c2326881Fvv.LJFF(list);
        return c2326881Fvv;
    }
}

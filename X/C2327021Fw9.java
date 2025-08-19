package X;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Fw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327021Fw9 implements InterfaceC2327041FwB, InterfaceC2327051FwC {
    @Override // X.InterfaceC2327041FwB
    public final boolean match(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return StringsKt__StringsJVMKt.startsWith$default(source, "- ", false, 2, null);
    }

    @Override // X.InterfaceC2327041FwB
    public final Pair<C19521211Ix, InterfaceC2327051FwC> LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new Pair<>(new C19521211Ix(StringsKt__StringsJVMKt.replaceFirst$default(source, "- ", "", false, 4, (Object) null), null), this);
    }

    @Override // X.InterfaceC2327051FwC
    public final InterfaceC2326071Fuc LIZIZ(String lineData, String str, List<? extends InterfaceC2326691Fvc> list) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        Intrinsics.checkNotNullParameter(list, "list");
        C2326851Fvs c2326851Fvs = new C2326851Fvs();
        c2326851Fvs.LIZIZ = lineData;
        c2326851Fvs.LJFF(list);
        return c2326851Fvs;
    }
}

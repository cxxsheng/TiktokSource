package X;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Fw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327011Fw8 implements InterfaceC2327041FwB, InterfaceC2327051FwC {
    @Override // X.InterfaceC2327041FwB
    public final boolean match(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return StringsKt__StringsJVMKt.startsWith$default(source, "<title>", false, 2, null);
    }

    @Override // X.InterfaceC2327041FwB
    public final Pair<C19521211Ix, InterfaceC2327051FwC> LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new Pair<>(new C19521211Ix(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(source, "<title>", "", false, 4, (Object) null), "</title>", "", false, 4, (Object) null), null), this);
    }

    @Override // X.InterfaceC2327051FwC
    public final InterfaceC2326071Fuc LIZIZ(String lineData, String str, List<? extends InterfaceC2326691Fvc> list) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        Intrinsics.checkNotNullParameter(list, "list");
        C2326871Fvu c2326871Fvu = new C2326871Fvu();
        c2326871Fvu.LIZIZ = lineData;
        c2326871Fvu.LJFF(list);
        return c2326871Fvu;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Fw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327001Fw7 implements InterfaceC2327041FwB, InterfaceC2327051FwC {
    @Override // X.InterfaceC2327041FwB
    public final boolean match(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return StringsKt__StringsJVMKt.startsWith$default(source, "<pr>", false, 2, null);
    }

    @Override // X.InterfaceC2327041FwB
    public final Pair<C19521211Ix, InterfaceC2327051FwC> LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(source, "<pr>", "", false, 4, (Object) null), "</pr>", "", false, 4, (Object) null));
        return new Pair<>(new C19521211Ix(StringBuilderCache.release(sb), null), this);
    }

    @Override // X.InterfaceC2327051FwC
    public final InterfaceC2326071Fuc LIZIZ(String lineData, String str, List<? extends InterfaceC2326691Fvc> list) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        Intrinsics.checkNotNullParameter(list, "list");
        C2326861Fvt c2326861Fvt = new C2326861Fvt();
        c2326861Fvt.LIZIZ = lineData;
        c2326861Fvt.LJFF(list);
        return c2326861Fvt;
    }
}

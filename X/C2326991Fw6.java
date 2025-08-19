package X;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Fw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326991Fw6 implements InterfaceC2327041FwB, InterfaceC2327051FwC {
    public final Regex LIZ = new Regex("^\\s*[0-9]+\\. (.*)");

    @Override // X.InterfaceC2327041FwB
    public final boolean match(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return this.LIZ.matches(source);
    }

    @Override // X.InterfaceC2327041FwB
    public final Pair<C19521211Ix, InterfaceC2327051FwC> LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) source, ". ", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return new Pair<>(new C19521211Ix(source, null), this);
        }
        String strSubstring = source.substring(iIndexOf$default + 2, source.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = source.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return new Pair<>(new C19521211Ix(strSubstring, strSubstring2), this);
    }

    @Override // X.InterfaceC2327051FwC
    public final InterfaceC2326071Fuc LIZIZ(String lineData, String str, List<? extends InterfaceC2326691Fvc> list) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        Intrinsics.checkNotNullParameter(list, "list");
        C2326821Fvp c2326821Fvp = new C2326821Fvp();
        if (str == null) {
            str = "";
        }
        c2326821Fvp.LIZLLL = str;
        c2326821Fvp.LIZIZ = lineData;
        c2326821Fvp.LJFF(list);
        return c2326821Fvp;
    }
}

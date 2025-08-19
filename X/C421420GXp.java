package X;

import android.text.Spannable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0GXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421420GXp implements InterfaceC421460GXt {
    public final C421110GWk a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationArtStyleKeywordSpan:%s", this.a);
    }

    public C421420GXp(C421110GWk keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.a = keyword;
    }

    public static boolean LIZJ(String str) {
        if (StringsKt__StringsJVMKt.endsWith$default(str, "，", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(str, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421420GXp)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C421420GXp) obj).a}, new Object[]{this.a});
    }

    @Override // X.InterfaceC421460GXt
    public final boolean LIZ(Spannable text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int spanStart = text.getSpanStart(this);
        int spanEnd = text.getSpanEnd(this);
        if (spanStart >= 0 && spanEnd >= 0) {
            String string = text.subSequence(spanStart, spanEnd).toString();
            String string2 = text.subSequence(spanStart, Math.min(spanEnd + 1, text.length())).toString();
            if (spanStart == 0) {
                if (LIZJ(string) && spanEnd < text.length()) {
                    return true;
                }
            } else if (spanEnd == text.length()) {
                if (LIZIZ(text, spanStart)) {
                    return true;
                }
            } else if (LIZIZ(text, spanStart) || (LIZJ(string) && LIZJ(string2))) {
                return true;
            }
            if (!Intrinsics.areEqual(StringsKt__StringsKt.trim(string, ',', 65292), StringsKt__StringsKt.trim(this.a.LIZIZ, ',', 65292))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(Spannable spannable, int i) {
        String string = spannable.subSequence(i - 1, i).toString();
        if (StringsKt__StringsJVMKt.startsWith$default(string, "，", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(string, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
            return false;
        }
        return true;
    }
}

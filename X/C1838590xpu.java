package X;

import android.text.SpannableString;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xpu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838590xpu {
    public final String LIZ;
    public final int LIZIZ;
    public Pair<String, ? extends SpannableString> LIZJ;

    public /* synthetic */ C1838590xpu() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1838590xpu) {
            return CheckNpe.checkEqual(((C1838590xpu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Highlight:%s,%s", LIZ());
    }

    public C1838590xpu(String keyword, int i) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = keyword;
        this.LIZIZ = i;
    }
}

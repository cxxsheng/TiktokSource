package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301081EvP {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301081EvP) {
            return CheckNpe.checkEqual(((C2301081EvP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetMoreData:%s,%s", LIZ());
    }

    public C2301081EvP(String searchWord, String goSearch) {
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        Intrinsics.checkNotNullParameter(goSearch, "goSearch");
        this.LIZ = searchWord;
        this.LIZIZ = goSearch;
    }
}

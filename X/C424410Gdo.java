package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424410Gdo {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C424410Gdo() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C424410Gdo)) {
            return false;
        }
        C424410Gdo c424410Gdo = (C424410Gdo) obj;
        return Intrinsics.areEqual(this.LIZ, c424410Gdo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c424410Gdo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c424410Gdo.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordCommonParameter(shootWay=");
        sb.append(this.LIZ);
        sb.append(", creationId=");
        sb.append(this.LIZIZ);
        sb.append(", enterForm=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C424410Gdo(int i) {
        this("", "", "");
    }

    public C424410Gdo(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}

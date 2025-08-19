package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02KW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02KW {
    public final String LIZ;
    public final JsonObject LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02KW) {
            return CheckNpe.checkEqual(((C02KW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DynamicCoverSyncEntity:%s,%s,%s,%s,%s", LIZ());
    }

    public C02KW(String str, JsonObject jsonObject, long j, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = jsonObject;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}

package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02KV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02KV {
    public final String LIZ;
    public final JsonObject LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02KV) {
            return CheckNpe.checkEqual(((C02KV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverSyncEntity:%s,%s,%s", LIZ());
    }

    public C02KV(long j, JsonObject jsonObject, String str) {
        this.LIZ = str;
        this.LIZIZ = jsonObject;
        this.LIZJ = j;
    }
}

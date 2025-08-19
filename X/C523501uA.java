package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01uA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C523501uA {

    @SerializedName("state")
    public final int LIZ;

    @SerializedName("state_desc")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C523501uA) {
            return CheckNpe.checkEqual(((C523501uA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$StateContentConf:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C523501uA(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}

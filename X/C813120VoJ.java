package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VoJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813120VoJ {

    @SerializedName("ts_sign")
    public final String LIZ;

    @SerializedName("ts_sign_ree")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C813120VoJ) {
            return CheckNpe.checkEqual(((C813120VoJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TicketDataBean$CombineTsSign:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C813120VoJ(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

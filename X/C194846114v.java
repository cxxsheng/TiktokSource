package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.114v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194846114v {

    @SerializedName("max_btm_chain_length")
    public int LIZ;

    @SerializedName("should_remove_id")
    public boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C194846114v) {
            return CheckNpe.checkEqual(((C194846114v) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BtmChainConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C194846114v() {
        this(10, false);
    }

    public C194846114v(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}

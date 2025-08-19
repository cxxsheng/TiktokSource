package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C420801db {

    @SerializedName("fatal_item_ids")
    public final List<Object> LIZ;

    @SerializedName("logid")
    public final String LIZIZ;

    @SerializedName("now")
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C420801db) {
            return CheckNpe.checkEqual(((C420801db) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Extra:%s,%s,%s", LIZ());
    }

    public C420801db(List<? extends Object> fatal_item_ids, String logid, long j) {
        Intrinsics.checkNotNullParameter(fatal_item_ids, "fatal_item_ids");
        Intrinsics.checkNotNullParameter(logid, "logid");
        this.LIZ = fatal_item_ids;
        this.LIZIZ = logid;
        this.LIZJ = j;
    }
}

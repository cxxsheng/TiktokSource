package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wsc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801830wsc {

    @SerializedName("reminder_type")
    public Long LIZ;

    @SerializedName("reminder_status")
    public Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1801830wsc)) {
            return false;
        }
        C1801830wsc c1801830wsc = (C1801830wsc) obj;
        return Intrinsics.areEqual(this.LIZ, c1801830wsc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1801830wsc.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public C1801830wsc() {
        this(null, null);
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(this)");
        return json;
    }

    public C1801830wsc(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906560zbX {

    @SerializedName("card_detail_log")
    public final Map<String, C1906550zbW> LIZ;

    @SerializedName("fmp_time")
    public Long LIZIZ;

    @SerializedName("fmp_start_time")
    public Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1906560zbX)) {
            return false;
        }
        C1906560zbX c1906560zbX = (C1906560zbX) obj;
        return Intrinsics.areEqual(this.LIZ, c1906560zbX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1906560zbX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1906560zbX.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAllCardDetailLogRecord(cardSizeChangeRecord=");
        sb.append(this.LIZ);
        sb.append(", fmpTime=");
        sb.append(this.LIZIZ);
        sb.append(", fmpStartTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C1906550zbW> LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public C1906560zbX() {
        this(new LinkedHashMap(), null, null);
    }

    public final void LIZLLL() {
        Iterator<T> it = this.LIZ.values().iterator();
        while (it.hasNext()) {
            ((C1906550zbW) it.next()).LIZ(this.LIZIZ);
        }
    }

    public final void LJ(Long l) {
        this.LIZJ = l;
    }

    public final void LJFF(Long l) {
        this.LIZIZ = l;
    }

    public C1906560zbX(Map<String, C1906550zbW> cardSizeChangeRecord, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(cardSizeChangeRecord, "cardSizeChangeRecord");
        this.LIZ = cardSizeChangeRecord;
        this.LIZIZ = l;
        this.LIZJ = l2;
    }
}

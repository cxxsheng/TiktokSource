package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.RecallReasonStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14IG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14IG {

    @SerializedName("ug_source_bizid")
    public final String LIZ;

    @SerializedName("gd_label")
    public final String LIZIZ;

    @SerializedName("medium_chan_client_insert_2column_layout")
    public final RecallReasonStruct LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14IG)) {
            return false;
        }
        C14IG c14ig = (C14IG) obj;
        return Intrinsics.areEqual(this.LIZ, c14ig.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14ig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14ig.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RecallReasonStruct recallReasonStruct = this.LIZJ;
        return iHashCode2 + (recallReasonStruct != null ? recallReasonStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForceInsertUgSource(ugSourceBizId=");
        sb.append(this.LIZ);
        sb.append(", gdLabel=");
        sb.append(this.LIZIZ);
        sb.append(", recallReason=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final RecallReasonStruct LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C14IG() {
        this(null, null, null);
    }

    public C14IG(String str, String str2, RecallReasonStruct recallReasonStruct) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = recallReasonStruct;
    }
}

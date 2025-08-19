package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashSet;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Foj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405700Foj {

    @SerializedName("first_trigger_time")
    public final long LIZ;

    @SerializedName("dialog_show_record")
    public final HashSet<Long> LIZIZ;

    @SerializedName("not_agree_times")
    public int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C405700Foj)) {
            return false;
        }
        C405700Foj c405700Foj = (C405700Foj) obj;
        return this.LIZ == c405700Foj.LIZ && Intrinsics.areEqual(this.LIZIZ, c405700Foj.LIZIZ) && this.LIZJ == c405700Foj.LIZJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        HashSet<Long> hashSet = this.LIZIZ;
        return ((i + (hashSet == null ? 0 : hashSet.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogRecord(firstTriggerTime=");
        sb.append(this.LIZ);
        sb.append(", dialogShowRecord=");
        sb.append(this.LIZIZ);
        sb.append(", notAgreeTimes=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashSet<Long> LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C405700Foj() {
        this(0L, new LinkedHashSet(), 0);
    }

    public final void LIZLLL(int i) {
        this.LIZJ = i;
    }

    public C405700Foj(long j, HashSet<Long> hashSet, int i) {
        this.LIZ = j;
        this.LIZIZ = hashSet;
        this.LIZJ = i;
    }
}

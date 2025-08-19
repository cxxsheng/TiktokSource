package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317790kHu {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("remind")
    public final int LIZ;

    @SerializedName("remind_id")
    public final String LIZIZ;

    @SerializedName("identifierV2")
    public final String LIZJ;

    @SerializedName("remind_shown_time")
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1317790kHu) {
            return CheckNpe.checkEqual(((C1317790kHu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccurateRemindRecord:%s,%s,%s,%s", LIZ());
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public C1317790kHu() {
        this(0, "", "", 0L);
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remindId=");
        sb.append(this.LIZIZ);
        sb.append(", identifierV2=");
        sb.append(this.LIZJ);
        sb.append(", showtime=");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C1317790kHu(int i, String remindId, String identifierV2, long j) {
        Intrinsics.checkNotNullParameter(remindId, "remindId");
        Intrinsics.checkNotNullParameter(identifierV2, "identifierV2");
        this.LIZ = i;
        this.LIZIZ = remindId;
        this.LIZJ = identifierV2;
        this.LIZLLL = j;
    }
}

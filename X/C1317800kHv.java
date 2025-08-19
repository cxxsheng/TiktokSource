package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317800kHv {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("remind")
    public final int LIZ;

    @SerializedName("remind_id")
    public final String LIZIZ;

    @SerializedName("identifierV2")
    public final String LIZJ;

    @SerializedName("remind_click_time")
    public final long LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1317800kHv) {
            return CheckNpe.checkEqual(((C1317800kHv) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RemindEventClickRecord:%s,%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C1317800kHv() {
        this(0, "", "", 0L);
    }

    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remindId=");
        sb.append(this.LIZIZ);
        sb.append(", identifierV2=");
        sb.append(this.LIZJ);
        sb.append(", clickTime=");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C1317800kHv(int i, String remindId, String identifierV2, long j) {
        Intrinsics.checkNotNullParameter(remindId, "remindId");
        Intrinsics.checkNotNullParameter(identifierV2, "identifierV2");
        this.LIZ = i;
        this.LIZIZ = remindId;
        this.LIZJ = identifierV2;
        this.LIZLLL = j;
    }
}

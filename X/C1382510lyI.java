package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382510lyI {

    @SerializedName("creation_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("cover_path")
    public final String LIZJ;

    @SerializedName("time")
    public final long LIZLLL;

    @SerializedName("is_damage")
    public final boolean LJ;

    @SerializedName("not_support_migrate")
    public final boolean LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeDraftDesc(creationId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", coverPath=");
        sb.append(this.LIZJ);
        sb.append(", time=");
        sb.append(this.LIZLLL);
        sb.append(", isDamage=");
        sb.append(this.LJ);
        sb.append(", notSupportMigrate=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C1382510lyI() {
        this("", "", "", 0L, false, false);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C1382510lyI) && Intrinsics.areEqual(((C1382510lyI) obj).LIZ, this.LIZ)) {
            return true;
        }
        return false;
    }

    public C1382510lyI(String creationId, String title, String coverPath, long j, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        this.LIZ = creationId;
        this.LIZIZ = title;
        this.LIZJ = coverPath;
        this.LIZLLL = j;
        this.LJ = z;
        this.LJFF = z2;
    }
}

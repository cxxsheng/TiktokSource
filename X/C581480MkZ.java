package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581480MkZ {

    @SerializedName("method")
    public final String LIZ;

    @SerializedName("recommend_id")
    public final long LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final C581540Mkf LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C581480MkZ)) {
            return false;
        }
        C581480MkZ c581480MkZ = (C581480MkZ) obj;
        return Intrinsics.areEqual(this.LIZ, c581480MkZ.LIZ) && this.LIZIZ == c581480MkZ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c581480MkZ.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        C581540Mkf c581540Mkf = this.LIZJ;
        return i + (c581540Mkf != null ? c581540Mkf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartAssistantMessageUsage(method=");
        sb.append(this.LIZ);
        sb.append(", recommendId=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C581540Mkf LIZ() {
        return this.LIZJ;
    }

    public C581480MkZ() {
        this(null, 0L, null);
    }

    public C581480MkZ(String str, long j, C581540Mkf c581540Mkf) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = c581540Mkf;
    }
}

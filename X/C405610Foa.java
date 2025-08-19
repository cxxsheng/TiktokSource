package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Foa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405610Foa {

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName("msg_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C405610Foa)) {
            return false;
        }
        C405610Foa c405610Foa = (C405610Foa) obj;
        return Intrinsics.areEqual(this.LIZ, c405610Foa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c405610Foa.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowerNoticePayloadStruct(uid=");
        sb.append(this.LIZ);
        sb.append(", msgId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C405610Foa() {
        this("", "");
    }

    public C405610Foa(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

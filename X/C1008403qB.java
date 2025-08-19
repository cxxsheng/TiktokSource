package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03qB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1008403qB {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZ;

    @SerializedName("is_img_rs")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1008403qB)) {
            return false;
        }
        C1008403qB c1008403qB = (C1008403qB) obj;
        return Intrinsics.areEqual(this.LIZ, c1008403qB.LIZ) && this.LIZIZ == c1008403qB.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelatedQuery(content=");
        sb.append(this.LIZ);
        sb.append(", isImgRs=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C1008403qB() {
        this(null, false);
    }

    public C1008403qB(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}

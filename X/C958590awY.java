package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0awY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958590awY {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C958590awY)) {
            return false;
        }
        C958590awY c958590awY = (C958590awY) obj;
        return Intrinsics.areEqual(this.LIZ, c958590awY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c958590awY.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateGroupEntranceItem(title=");
        sb.append(this.LIZ);
        sb.append(", desc=");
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

    public C958590awY() {
        this(null, null);
    }

    public C958590awY(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

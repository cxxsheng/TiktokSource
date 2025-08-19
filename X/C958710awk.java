package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0awk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958710awk {

    @SerializedName("public_group")
    public final C958590awY LIZ;

    @SerializedName("face_to_face")
    public final C958590awY LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C958710awk)) {
            return false;
        }
        C958710awk c958710awk = (C958710awk) obj;
        return Intrinsics.areEqual(this.LIZ, c958710awk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c958710awk.LIZIZ);
    }

    public final int hashCode() {
        C958590awY c958590awY = this.LIZ;
        int iHashCode = (c958590awY == null ? 0 : c958590awY.hashCode()) * 31;
        C958590awY c958590awY2 = this.LIZIZ;
        return iHashCode + (c958590awY2 != null ? c958590awY2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateGroupEntranceConfigs(publicGroup=");
        sb.append(this.LIZ);
        sb.append(", f2f=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C958590awY LIZ() {
        return this.LIZIZ;
    }

    public final C958590awY LIZIZ() {
        return this.LIZ;
    }

    public C958710awk() {
        this(null, null);
    }

    public C958710awk(C958590awY c958590awY, C958590awY c958590awY2) {
        this.LIZ = c958590awY;
        this.LIZIZ = c958590awY2;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337750D5u {

    @SerializedName("is_shop_guide")
    public final boolean LIZ;

    @SerializedName("shop_guide_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C337750D5u)) {
            return false;
        }
        C337750D5u c337750D5u = (C337750D5u) obj;
        return this.LIZ == c337750D5u.LIZ && Intrinsics.areEqual(this.LIZIZ, c337750D5u.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopGuideInfo(isShopGuide=");
        sb.append(this.LIZ);
        sb.append(", shopGuideId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C337750D5u() {
        this(false, null);
    }

    public C337750D5u(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}

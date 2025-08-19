package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07rK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2034707rK {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2034707rK) && Intrinsics.areEqual(this.LIZ, ((C2034707rK) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckRequestBody(scene=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2034707rK() {
        this("ecom_1x1");
        Lazy lazy = CouponUtils.LIZ;
    }

    public C2034707rK(String str) {
        this.LIZ = str;
    }
}

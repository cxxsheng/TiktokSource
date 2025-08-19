package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01M2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01M2 {

    @SerializedName("local_life_qrcode_scan_rules")
    public final List<C01N0> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01M2) && Intrinsics.areEqual(this.LIZ, ((C01M2) obj).LIZ);
    }

    public final int hashCode() {
        List<C01N0> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiMultiClientSettingEntity(poiQrCodeScanBackTo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C01N0> LIZ() {
        return this.LIZ;
    }

    public C01M2() {
        this(null);
    }

    public C01M2(List<C01N0> list) {
        this.LIZ = list;
    }
}

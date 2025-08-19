package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zv8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918710zv8 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;

    public C1918710zv8() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918710zv8)) {
            return false;
        }
        C1918710zv8 c1918710zv8 = (C1918710zv8) obj;
        return Intrinsics.areEqual(this.LIZ, c1918710zv8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918710zv8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1918710zv8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1918710zv8.LIZLLL) && Intrinsics.areEqual(this.LJ, c1918710zv8.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TileGuideConfig(scanTileSchema=");
        sb.append(this.LIZ);
        sb.append(", scanObjectTileSchema=");
        sb.append(this.LIZIZ);
        sb.append(", searchTileSchema=");
        sb.append(this.LIZJ);
        sb.append(", publishTileSchema=");
        sb.append(this.LIZLLL);
        sb.append(", maxGuideShowTimes=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1918710zv8(int i) {
        this.LIZ = "//vision/camera?enter_scan=1&enter_scan_from=tile_service_scan&shoot_way=reality&type=normal&enter_from=tile_service_scan";
        this.LIZIZ = "//vision/camera?enter_scan=1&enter_scan_from=tile_service_scan_object&shoot_way=reality&type=normal&enter_from=tile_service_scan_object";
        this.LIZJ = "//search?search_style=normal&enter_from=tile_service_search";
        this.LIZLLL = "//studio/composer?biz_info=MH8EDEd%2BAhNNqV5lwr24lgRd4SNj21XkUCoHKkjPysfPgeCc%2Fj27pxmMQu0Cg6g1YTE6utiMm6f4m98EkbHWArT3UQACvO0CGi9eKssIKwWbT%2FTMQdhOyM5SX9EKQTsU1MMnzwJ5RNFXfcLQrr7XBBCPquhsUFyHvfzGhRNmJtBN&config=%7B%22camera%22%3A%7B%7D%2C%22common_data%22%3A%7B%22initial_scene%22%3A1%7D%2C%22biz_data%22%3A%7B%22shoot_way%22%3A%22ug_tile%22%2C%22enter_from%22%3A%22ug_tile%22%7D%7D";
        this.LJ = 1;
    }
}

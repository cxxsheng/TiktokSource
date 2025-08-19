package X;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0y4D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847460y4D {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, int i3, long j, String str) {
        if (CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"select_group", "scan_db"}), str)) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", str);
            c1849320y7D.LJJIFFI("cost_time", String.valueOf(j));
            c1849320y7D.LJJIFFI("page_count", String.valueOf(i2));
            c1849320y7D.LJJIFFI("query_count", String.valueOf(i));
            c1849320y7D.LJJIFFI("total_count", String.valueOf(i3));
            C1866710yZG.LJFF("im_incentivechat_fetch_all_group_conv", c1849320y7D.builder());
        }
    }
}

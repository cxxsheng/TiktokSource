package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378670EmE {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("user_center_common_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    public static String LIZIZ() {
        String string = LIZ().getString("last_report_params", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static String LIZJ() {
        String string = LIZ().getString("last_sync_params", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static long LIZLLL(UCTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_report_time_");
        sb.append(table.getIdlTableName());
        return kevaLIZ.getLong(StringBuilderCache.release(sb), 0L);
    }

    public static String LJ(UCTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("meta_");
        sb.append(table.getIdlTableName());
        String string = kevaLIZ.getString(StringBuilderCache.release(sb), "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public static long LJFF(UCTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report_at_");
        sb.append(table.getIdlTableName());
        return kevaLIZ.getLong(StringBuilderCache.release(sb), 0L);
    }

    public static void LJI(String syncParams) {
        Intrinsics.checkNotNullParameter(syncParams, "syncParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSyncParams, ");
        sb.append(syncParams);
        C379350EnK.LJFF(StringBuilderCache.release(sb));
        LIZ().storeString("last_sync_params", syncParams);
    }

    public static void LJII(UCTable table, long j) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_report_time_");
        sb.append(table.getIdlTableName());
        kevaLIZ.storeLong(StringBuilderCache.release(sb), j);
    }

    public static void LJIIIZ(UCTable table, long j) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report_at_");
        sb.append(table.getIdlTableName());
        kevaLIZ.storeLong(StringBuilderCache.release(sb), j);
    }

    public static void LJIIJ(UCTable table, boolean z) {
        Intrinsics.checkNotNullParameter(table, "table");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTableSyncFlag, ");
        sb.append(table.getIdlTableName());
        sb.append(", ");
        sb.append(z);
        C379350EnK.LJFF(StringBuilderCache.release(sb));
        Keva kevaLIZ = LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sync_");
        sb2.append(table.getIdlTableName());
        kevaLIZ.storeBoolean(StringBuilderCache.release(sb2), z);
    }

    public static void LJIIIIZZ(UCTable table, String str, String scene) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTableMeta ");
        sb.append(table);
        sb.append(" from ");
        sb.append(scene);
        sb.append(" -> ");
        sb.append(str);
        C379350EnK.LIZIZ(StringBuilderCache.release(sb));
        Keva kevaLIZ = LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("meta_");
        sb2.append(table.getIdlTableName());
        String strRelease = StringBuilderCache.release(sb2);
        if (str == null) {
            str = "";
        }
        kevaLIZ.storeString(strRelease, str);
    }
}

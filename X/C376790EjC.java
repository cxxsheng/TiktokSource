package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376790EjC {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("localize_data_kv_");
        sb.append(OutAbilityKt.LIZ().LIZ());
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    public static long LIZIZ(String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_report_time_");
        sb.append(table);
        return kevaLIZ.getLong(StringBuilderCache.release(sb), 0L);
    }

    public static int LIZLLL(String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("migrate_");
        sb.append(table);
        return kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
    }

    public static long LJ(String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report_at_");
        sb.append(table);
        return kevaLIZ.getLong(StringBuilderCache.release(sb), 0L);
    }

    public static boolean LJFF(String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync_");
        sb.append(table);
        return kevaLIZ.getBoolean(StringBuilderCache.release(sb), false);
    }

    public static String LIZJ(String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("meta_");
        sb.append(table);
        String string = kevaLIZ.getString(StringBuilderCache.release(sb), "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public static void LJI(long j, String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_report_time_");
        sb.append(table);
        kevaLIZ.storeLong(StringBuilderCache.release(sb), j);
    }

    public static void LJIIIZ(long j, String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report_at_");
        sb.append(table);
        kevaLIZ.storeLong(StringBuilderCache.release(sb), j);
    }

    public static void LJIIIIZZ(int i, String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        InterfaceC377340Ek5 interfaceC377340Ek5LIZLLL = LocalizeLog.LIZLLL(table);
        C376890EjM c376890EjM = C376890EjM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTableMigrateFlag, ");
        sb.append(table);
        sb.append(", ");
        sb.append(i);
        interfaceC377340Ek5LIZLLL.LIZ(c376890EjM, StringBuilderCache.release(sb));
        Keva kevaLIZ = LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("migrate_");
        sb2.append(table);
        kevaLIZ.storeInt(StringBuilderCache.release(sb2), i);
    }

    public static void LJIIJ(String table, boolean z) {
        Intrinsics.checkNotNullParameter(table, "table");
        InterfaceC377340Ek5 interfaceC377340Ek5LIZLLL = LocalizeLog.LIZLLL(table);
        C376880EjL c376880EjL = C376880EjL.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTableSyncFlag, ");
        sb.append(table);
        sb.append(", ");
        sb.append(z);
        interfaceC377340Ek5LIZLLL.LIZ(c376880EjL, StringBuilderCache.release(sb));
        Keva kevaLIZ = LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sync_");
        sb2.append(table);
        kevaLIZ.storeBoolean(StringBuilderCache.release(sb2), z);
    }

    public static void LJII(String table, String str, String scene) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC377340Ek5 interfaceC377340Ek5LIZLLL = LocalizeLog.LIZLLL(table);
        C376880EjL c376880EjL = C376880EjL.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTableMeta from ");
        sb.append(scene);
        sb.append(" -> ");
        sb.append(str);
        interfaceC377340Ek5LIZLLL.LIZ(c376880EjL, StringBuilderCache.release(sb));
        Keva kevaLIZ = LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("meta_");
        sb2.append(table);
        String strRelease = StringBuilderCache.release(sb2);
        if (str == null) {
            str = "";
        }
        kevaLIZ.storeString(strRelease, str);
    }
}

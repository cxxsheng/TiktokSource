package com.bytedance.android.anniex.scene.data;

import X.C1987407jh;
import X.C789590UrS;
import X.C789600UrT;
import X.C789630UrW;
import X.C789640UrX;
import X.C790090UsG;
import X.C790210UsS;
import X.C790340Usf;
import X.C790350Usg;
import X.C790360Ush;
import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.bytedance.android.anniex.scene.connect.SceneConnectCenter;
import com.bytedance.android.anniex.scene.settings.SwitchCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class SceneDbManager {
    public static final C790210UsS LJIILLIIL = new C790210UsS();
    public static volatile SceneDbManager LJIIZILJ;
    public final C790340Usf LIZ;
    public final ReentrantLock LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final List<Triple<String, String, Long>> LJFF;
    public int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final SceneDbManager$sceneCountMap$1 LJIIJ;
    public final Lazy LJIIJJI;
    public int LJIIL;
    public final int LJIILIIL;
    public final double LJIILJJIL;
    public final TimeUnit LJIILL;

    public final SQLiteDatabase LJFF() {
        Object value = this.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-db>(...)");
        return (SQLiteDatabase) value;
    }

    public final void LIZJ() throws SQLException {
        String str;
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("UrlUsageTracker", "cleanupIfNecessary 数据清理", null, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorRawQuery = LJFF().rawQuery("SELECT COUNT(*) FROM url_records", null);
        if (cursorRawQuery.moveToFirst()) {
            int i = cursorRawQuery.getInt(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleanupIfNecessary total:");
            sb.append(i);
            sb.append(", maxSize:");
            Lazy lazy = SwitchCenter.LJJIIJZLJL;
            sb.append(((Number) lazy.getValue()).longValue());
            HybridLogger.LIZIZ("UrlUsageTracker", StringBuilderCache.release(sb), null, null);
            long j = i;
            if (j > ((Number) lazy.getValue()).longValue()) {
                long jLongValue = j - ((Number) lazy.getValue()).longValue();
                if (((Boolean) SwitchCenter.LJJIJIL.getValue()).booleanValue()) {
                    str = "count";
                } else {
                    str = "decayed_score";
                }
                SQLiteDatabase sQLiteDatabaseLJFF = LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("\n                    DELETE FROM url_records WHERE decayed_score IN (\n                        SELECT decayed_score FROM url_records\n                        ORDER BY ");
                sb2.append(str);
                sb2.append(" ASC LIMIT ");
                sb2.append(jLongValue);
                sb2.append("\n                    )\n                    ");
                sQLiteDatabaseLJFF.execSQL(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("cleanupIfNecessary 使用策略：");
                sb3.append(str);
                sb3.append("，删除记录数：");
                sb3.append(jLongValue);
                HybridLogger.LIZIZ("UrlUsageTracker", StringBuilderCache.release(sb3), null, null);
            }
        }
        cursorRawQuery.close();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("cleanupIfNecessary 数据清理结束 耗时：");
        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
        HybridLogger.LIZIZ("UrlUsageTracker", StringBuilderCache.release(sb4), null, null);
    }

    public static void LJIIIZ(SQLiteDatabase sQLiteDatabase) throws Throwable {
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null) {
            final long length = application.getDatabasePath("scene_recognition.db").length();
            final long j = length / 1024;
            final int iLJII = LJII(sQLiteDatabase, "scenes");
            final int iLJII2 = LJII(sQLiteDatabase, "transitions");
            SceneConnectCenter.LIZLLL(iLJII, iLJII2, LJII(sQLiteDatabase, "url_records"), (int) j);
            C790090UsG.LIZ("AnnieXSceneManager", new Function0<String>() { // from class: com.bytedance.android.anniex.scene.data.SceneDbManager$reportSqliteStatus$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("数据库实时大小：");
                    sb.append(j);
                    sb.append("kb, ");
                    sb.append(length);
                    sb.append("byte, sceneTableCount:");
                    sb.append(iLJII);
                    sb.append(", transTableCount:");
                    sb.append(iLJII2);
                    return StringBuilderCache.release(sb);
                }
            });
        }
    }

    public final boolean LIZ(SQLiteDatabase sQLiteDatabase) throws Throwable {
        sQLiteDatabase.execSQL("DELETE FROM scenes WHERE timestamp < ?", new Long[]{Long.valueOf(System.currentTimeMillis() - this.LJ)});
        Throwable th = null;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM scenes", null);
        try {
            if (cursorRawQuery.moveToFirst() && cursorRawQuery.getInt(0) > this.LIZJ) {
                int i = cursorRawQuery.getInt(0) - this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n                    DELETE FROM scenes\n                    WHERE scene_id IN (\n                        SELECT scene_id\n                        FROM scenes\n                        ORDER BY timestamp ASC\n                        LIMIT ");
                sb.append(i);
                sb.append("\n                    )\n                ");
                sQLiteDatabase.execSQL(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
                AFLambdaS317S0000000_19 message = AFLambdaS317S0000000_19.get$arr$(15);
                Intrinsics.checkNotNullParameter(message, "message");
                C790090UsG.LIZIZ(5, "AnnieXSceneManager", message);
                CloseableKt.closeFinally(cursorRawQuery, null);
                return true;
            }
            CloseableKt.closeFinally(cursorRawQuery, null);
            return false;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.a.ann1.sce.dat.SceneDbManager", "autoCleanScenes", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(cursorRawQuery, th);
                throw th;
            }
        }
    }

    public final boolean LIZIZ(SQLiteDatabase sQLiteDatabase) throws Throwable {
        sQLiteDatabase.execSQL("DELETE FROM transitions WHERE last_update < ?", new Long[]{Long.valueOf(System.currentTimeMillis() - this.LJ)});
        Throwable th = null;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM transitions", null);
        try {
            if (cursorRawQuery.moveToFirst() && cursorRawQuery.getInt(0) > this.LIZLLL) {
                int i = cursorRawQuery.getInt(0) - this.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n                    DELETE FROM transitions\n                    WHERE rowid IN (\n                        SELECT rowid FROM transitions\n                        ORDER BY last_update ASC\n                        LIMIT ");
                sb.append(i);
                sb.append("\n                    )\n                ");
                sQLiteDatabase.execSQL(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
                C790090UsG.LIZ("AnnieXSceneManager", AFLambdaS317S0000000_19.get$arr$(16));
                CloseableKt.closeFinally(cursorRawQuery, null);
                return true;
            }
            CloseableKt.closeFinally(cursorRawQuery, null);
            return false;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.a.ann1.sce.dat.SceneDbManager", "autoCleanTransitions", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(cursorRawQuery, th);
                throw th;
            }
        }
    }

    public SceneDbManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C790350Usg c790350Usg = C790340Usf.a;
        C790340Usf c790340Usf = C790340Usf.b;
        if (c790340Usf == null) {
            synchronized (c790350Usg) {
                c790340Usf = C790340Usf.b;
                if (c790340Usf == null) {
                    c790340Usf = new C790340Usf(context);
                    C790340Usf.b = c790340Usf;
                }
            }
        }
        this.LIZ = c790340Usf;
        this.LIZIZ = new ReentrantLock();
        this.LIZJ = ((Number) SwitchCenter.LJIILLIIL.getValue()).intValue();
        this.LIZLLL = ((Number) SwitchCenter.LJIIZILJ.getValue()).intValue();
        this.LJ = ((Number) SwitchCenter.LJIJ.getValue()).longValue();
        this.LJFF = new ArrayList();
        this.LJII = ((Number) SwitchCenter.LJIJI.getValue()).intValue();
        this.LJIIIIZZ = ((Number) SwitchCenter.LJIJJ.getValue()).intValue();
        int iIntValue = ((Number) SwitchCenter.LJIIL.getValue()).intValue();
        this.LJIIIZ = iIntValue;
        this.LJIIJ = new SceneDbManager$sceneCountMap$1(this, iIntValue);
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 6));
        this.LJIILIIL = ((Number) SwitchCenter.LJJIII.getValue()).intValue();
        this.LJIILJJIL = ((Number) SwitchCenter.LJJIIJ.getValue()).doubleValue();
        this.LJIILL = TimeUnit.DAYS;
    }

    public final void LJ(SQLiteDatabase sQLiteDatabase) throws SQLException {
        long j;
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            Triple triple = (Triple) it.next();
            String str = (String) triple.getFirst();
            String str2 = (String) triple.getSecond();
            long jLongValue = ((Number) triple.getThird()).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = 0;
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT count, avg_duration\nFROM transitions\nWHERE from_scene_id = ? AND to_scene_id = ?", new String[]{str, str2});
            Throwable th = null;
            try {
                if (cursorRawQuery.moveToFirst()) {
                    i = cursorRawQuery.getInt(0);
                    j = cursorRawQuery.getLong(1);
                } else {
                    j = 0;
                }
                CloseableKt.closeFinally(cursorRawQuery, null);
                if (i > 0) {
                    long j2 = (j * i) + jLongValue;
                    long j3 = i + 1;
                    SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("UPDATE transitions SET\n    count = ?,\n    last_update = ?,\n    avg_duration = ?\nWHERE from_scene_id = ? AND to_scene_id = ?");
                    sQLiteStatementCompileStatement.bindLong(1, j3);
                    sQLiteStatementCompileStatement.bindLong(2, jCurrentTimeMillis);
                    sQLiteStatementCompileStatement.bindLong(3, j2 / j3);
                    sQLiteStatementCompileStatement.bindString(4, str);
                    sQLiteStatementCompileStatement.bindString(5, str2);
                    sQLiteStatementCompileStatement.executeUpdateDelete();
                    sQLiteStatementCompileStatement.close();
                } else {
                    SQLiteStatement sQLiteStatementCompileStatement2 = sQLiteDatabase.compileStatement("INSERT INTO transitions\n(from_scene_id, to_scene_id,\n count, last_update,\n avg_duration)\nVALUES (?, ?, 1, ?, ?)");
                    sQLiteStatementCompileStatement2.bindString(1, str);
                    sQLiteStatementCompileStatement2.bindString(2, str2);
                    sQLiteStatementCompileStatement2.bindLong(3, jCurrentTimeMillis);
                    sQLiteStatementCompileStatement2.bindLong(4, jLongValue);
                    sQLiteStatementCompileStatement2.executeInsert();
                    sQLiteStatementCompileStatement2.close();
                }
            } finally {
            }
        }
        ((ArrayList) this.LJFF).clear();
    }

    public final synchronized List<C789590UrS> LJI(List<String> sceneIds) {
        Intrinsics.checkNotNullParameter(sceneIds, "sceneIds");
        ArrayList arrayList = new ArrayList();
        if (((ArrayList) sceneIds).isEmpty()) {
            return arrayList;
        }
        ReentrantLock reentrantLock = this.LIZIZ;
        reentrantLock.lock();
        try {
            LJFF().beginTransaction();
            try {
                try {
                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(sceneIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS377S0000000_19.get$arr$(3), 30, null);
                    SQLiteDatabase sQLiteDatabaseLJFF = LJFF();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("\n                        SELECT scene_id, \n                               origin,\n                               attach_scene,\n                               client_component,\n                               view_count\n                        FROM scenes\n                        WHERE scene_id IN (");
                    sb.append(strJoinToString$default);
                    sb.append(")\n                        ");
                    Cursor cursorRawQuery = sQLiteDatabaseLJFF.rawQuery(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)), (String[]) sceneIds.toArray(new String[0]));
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (true) {
                        Throwable th = null;
                        try {
                            if (!cursorRawQuery.moveToNext()) {
                                break;
                            }
                            String sceneId = cursorRawQuery.getString(0);
                            String origin = cursorRawQuery.getString(1);
                            String attachScene = cursorRawQuery.getString(2);
                            String clientComponent = cursorRawQuery.getString(3);
                            int i = cursorRawQuery.getInt(4);
                            Intrinsics.checkNotNullExpressionValue(sceneId, "sceneId");
                            Intrinsics.checkNotNullExpressionValue(origin, "origin");
                            Intrinsics.checkNotNullExpressionValue(attachScene, "attachScene");
                            Intrinsics.checkNotNullExpressionValue(clientComponent, "clientComponent");
                            linkedHashMap.put(sceneId, new C789600UrT(origin, attachScene, clientComponent, i));
                            linkedHashSet.addAll(StringsKt__StringsKt.split$default((CharSequence) sceneId, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                        } finally {
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.a.ann1.sce.dat.SceneDbManager", "getFullSceneInfoBySceneIds", "java/lang/Throwable", ProfileManager.VERSION);
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                CloseableKt.closeFinally(cursorRawQuery, th);
                            }
                        }
                    }
                    CloseableKt.closeFinally(cursorRawQuery, null);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (!linkedHashSet.isEmpty()) {
                        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS377S0000000_19.get$arr$(2), 30, null);
                        SQLiteDatabase sQLiteDatabaseLJFF2 = LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("\n                            SELECT host,\n                                   path\n                            FROM url_records\n                            WHERE path IN (");
                        sb2.append(strJoinToString$default2);
                        sb2.append(")\n                            ");
                        cursorRawQuery = sQLiteDatabaseLJFF2.rawQuery(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb2)), (String[]) linkedHashSet.toArray(new String[0]));
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                String host = cursorRawQuery.getString(0);
                                String path = cursorRawQuery.getString(1);
                                Intrinsics.checkNotNullExpressionValue(path, "path");
                                Intrinsics.checkNotNullExpressionValue(host, "host");
                                linkedHashMap2.put(path, host);
                            } finally {
                            }
                        }
                        CloseableKt.closeFinally(cursorRawQuery, null);
                    }
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        String str = (String) entry.getKey();
                        C789600UrT c789600UrT = (C789600UrT) entry.getValue();
                        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str2 : listSplit$default) {
                            String str3 = (String) linkedHashMap2.get(str2);
                            if (str3 != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(str3);
                                sb3.append(str2);
                                arrayList2.add(StringBuilderCache.release(sb3));
                            }
                        }
                        arrayList.add(new C789590UrS(str, c789600UrT.LIZ, c789600UrT.LIZIZ, c789600UrT.LIZJ, arrayList2, c789600UrT.LIZLLL));
                    }
                    LJFF().setTransactionSuccessful();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann1.sce.dat.SceneDbManager", "getFullSceneInfoBySceneIds", "java/lang/Exception", ProfileManager.VERSION);
                    Lazy lazy = SceneConnectCenter.LIZ;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    SceneConnectCenter.LIZJ(message);
                }
                return arrayList;
            } finally {
                LJFF().endTransaction();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public static int LJII(SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
        String strConcat = "SELECT COUNT(*) FROM ".concat(str);
        Throwable th = null;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(strConcat, null);
        try {
            int i = 0;
            if (cursorRawQuery.moveToFirst()) {
                i = cursorRawQuery.getInt(0);
            }
            CloseableKt.closeFinally(cursorRawQuery, null);
            return i;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.a.ann1.sce.dat.SceneDbManager", "getRowCount", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th2;
                } catch (Throwable th3) {
                    th = th3;
                    th = th2;
                    CloseableKt.closeFinally(cursorRawQuery, th);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public final Pair LJIIIIZZ(long j, String str) {
        double d;
        ArrayList arrayList = new ArrayList();
        System.currentTimeMillis();
        try {
            Cursor cursorRawQuery = LJFF().rawQuery("SELECT count FROM url_records", null);
            double d2 = 0.0d;
            while (cursorRawQuery.moveToNext()) {
                d2 += cursorRawQuery.getDouble(0);
            }
            cursorRawQuery.close();
            SQLiteDatabase sQLiteDatabaseLJFF = LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\n                SELECT host, path,\n                       count, template_size,\n                       last_visit_ts, decayed_score\n                FROM url_records\n                ORDER BY ");
            sb.append(str);
            sb.append(" DESC\n            ");
            Cursor cursorRawQuery2 = sQLiteDatabaseLJFF.rawQuery(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)), null);
            double d3 = 0.0d;
            int i = 0;
            while (cursorRawQuery2.moveToNext()) {
                double d4 = cursorRawQuery2.getDouble(2);
                int i2 = cursorRawQuery2.getInt(3);
                i += i2;
                if (i > j) {
                    break;
                }
                d3 += d4;
                String string = cursorRawQuery2.getString(0);
                Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(0)");
                String string2 = cursorRawQuery2.getString(1);
                Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(1)");
                arrayList.add(new C1987407jh(string, string2, d4, i2, cursorRawQuery2.getLong(4), cursorRawQuery2.getDouble(5)));
            }
            cursorRawQuery2.close();
            if (d2 > 0.0d) {
                d = d3 / d2;
            } else {
                d = 0.0d;
            }
            return TuplesKt.to(arrayList, Double.valueOf(d));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.sce.dat.SceneDbManager", "queryTopUrlsByOrderColumn", "java/lang/Exception", ProfileManager.VERSION);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("queryTopUrlsByTemplateTotalSize 查询（排序字段：");
            sb2.append(str);
            sb2.append("）异常：");
            sb2.append(e.getMessage());
            hybridLogger.e("UrlUsageTracker", StringBuilderCache.release(sb2), null, null);
            arrayList.clear();
            return TuplesKt.to(arrayList, Double.valueOf(0.0d));
        }
    }

    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.bytedance.ies.bullet.base.utils.logger.LoggerContext, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public final synchronized void LIZLLL(C789630UrW scoreModel, Map<String, C789640UrX> cacheMap) {
        Intrinsics.checkNotNullParameter(scoreModel, "scoreModel");
        Intrinsics.checkNotNullParameter(cacheMap, "cacheMap");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJFF().beginTransaction();
        try {
            try {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flushBatch 数据入库, cacheMap size:");
                sb.append(cacheMap.size());
                String strRelease = StringBuilderCache.release(sb);
                ?? r5 = 0;
                hybridLogger.getClass();
                HybridLogger.LIZIZ("UrlUsageTracker", strRelease, null, null);
                int i = 1;
                int i2 = this.LJIIL + 1;
                this.LJIIL = i2;
                if (i2 % this.LJIILIIL == 0) {
                    LIZJ();
                }
                for (Map.Entry<String, C789640UrX> entry : cacheMap.entrySet()) {
                    String key = entry.getKey();
                    C789640UrX value = entry.getValue();
                    Pair<String, String> pairLIZ = C790360Ush.LIZ(key);
                    if (pairLIZ != null) {
                        String first = pairLIZ.getFirst();
                        String second = pairLIZ.getSecond();
                        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("flushBatch 数据入库, item ");
                        sb2.append(pairLIZ);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        hybridLogger2.getClass();
                        HybridLogger.LIZIZ("UrlUsageTracker", strRelease2, r5, r5);
                        double d = value.LIZ;
                        Integer num = value.LIZJ;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            SQLiteDatabase sQLiteDatabaseLJFF = LJFF();
                            String[] strArr = new String[2];
                            strArr[0] = first;
                            strArr[i] = second;
                            Cursor cursorRawQuery = sQLiteDatabaseLJFF.rawQuery("SELECT count, last_visit_ts FROM url_records WHERE host=? AND path=?", strArr);
                            if (cursorRawQuery.moveToFirst()) {
                                d += cursorRawQuery.getDouble(0) * Math.exp((-this.LJIILJJIL) * this.LJIILL.convert(jCurrentTimeMillis - cursorRawQuery.getLong(i), TimeUnit.MILLISECONDS));
                            }
                            cursorRawQuery.close();
                            double dPow = Math.pow(d, scoreModel.LIZ) * Math.pow(iIntValue, scoreModel.LIZIZ);
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("host", first);
                            contentValues.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, second);
                            contentValues.put("count", Double.valueOf(d));
                            contentValues.put("template_size", Integer.valueOf(iIntValue));
                            contentValues.put("last_visit_ts", Long.valueOf(jCurrentTimeMillis));
                            contentValues.put("decayed_score", Double.valueOf(dPow));
                            LJFF().insertWithOnConflict("url_records", null, contentValues, 5);
                        }
                    }
                    i = 1;
                    r5 = 0;
                }
                LJFF().setTransactionSuccessful();
                HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("flushBatch 数据入库完毕，耗时:");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                String strRelease3 = StringBuilderCache.release(sb3);
                hybridLogger3.getClass();
                HybridLogger.LIZIZ("UrlUsageTracker", strRelease3, r5, r5);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann1.sce.dat.SceneDbManager", "flushBatch", "java/lang/Exception", ProfileManager.VERSION);
                HybridLogger hybridLogger4 = HybridLogger.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("flushBatch 数据入库异常：");
                sb4.append(e.getMessage());
                hybridLogger4.e("UrlUsageTracker", StringBuilderCache.release(sb4), null, null);
            }
        } finally {
            LJFF().endTransaction();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized X.C785530Uku LJIIJ(X.C790040UsB r20, java.lang.String r21, long r22) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.scene.data.SceneDbManager.LJIIJ(X.0UsB, java.lang.String, long):X.0Uku");
    }
}

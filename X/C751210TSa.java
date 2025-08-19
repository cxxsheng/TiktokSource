package X;

import O.O;
import Y.AObjectS300S0100000_9;
import Y.AObjectS498S0100000_18;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.photo.publish.Publish;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.database.DraftDatabaseService;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751210TSa implements InterfaceC426800Ghf {
    public final SQLiteDatabase LIZ;
    public final SQLiteDatabase LIZIZ;
    public final ReentrantReadWriteLock LIZJ;
    public final DraftDatabaseService LIZLLL;

    public static int LJ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("user_draft_count");
        }
        Object[] objArr = {"user_draft_count"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("user_draft_count");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-410854192);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("user_draft_count");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int LJFF(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(225899019);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int LJI(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(485076985);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public final String LJIIL() {
        return this.LIZIZ.getPath();
    }

    public static String LJIIJJI() {
        return C2268221DjV.LIZ().getAccountService().getCurrentUserID();
    }

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_draft' where user_id = '");
        sb.append(LJIIJJI());
        sb.append("' or ");
        sb.append("user_id");
        sb.append(" is null");
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_draft' where user_id = '");
        sb.append(LJIIJJI());
        sb.append("' or ");
        sb.append("user_id");
        sb.append(" is null order by '");
        sb.append("time");
        sb.append("' desc");
        return StringBuilderCache.release(sb);
    }

    public C751210TSa() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.LIZJ = reentrantReadWriteLock;
        if (C0TSX.a == null) {
            synchronized (C0TSX.class) {
                if (C0TSX.a == null) {
                    C0TSX.a = new C0TSX();
                }
            }
        }
        SQLiteDatabase writableDatabase = C0TSX.a.getWritableDatabase();
        this.LIZ = writableDatabase;
        this.LIZIZ = C0TSX.LIZ().getReadableDatabase();
        this.LIZLLL = new DraftDatabaseService(writableDatabase, reentrantReadWriteLock);
        writableDatabase.getVersion();
        DraftMobUtils.LJII();
    }

    public final boolean LIZLLL() {
        LJIIZILJ(false);
        boolean z = true;
        try {
            this.LIZ.beginTransaction();
            try {
                this.LIZ.delete("local_draft", null, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "cle1aldr", "java/lang/Exception", ProfileManager.VERSION);
                try {
                    C19870712i6.LIZ(new AObjectS498S0100000_18(e, 36), new AObjectS498S0100000_18(e, 37));
                    z = false;
                } catch (Throwable unused) {
                    z = false;
                    LJJIJL(false);
                    return z;
                }
            }
            this.LIZ.setTransactionSuccessful();
            this.LIZ.endTransaction();
            LJJIJL(false);
            return z;
        } catch (Throwable unused2) {
        }
    }

    public static void LJJIIZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ("draft_db_helper", "数据库v1", "游标窗口");
        try {
            Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
            declaredField.setAccessible(true);
            int iIntValue = ((Integer) declaredField.get(null)).intValue();
            if (iIntValue == 8388608) {
                c426560GhHLIZ.LIZ("Resize cursor window size is equal to original size.");
                return;
            }
            declaredField.set(null, 8388608);
            c426560GhHLIZ.LIZ("Resize cursor window size successful! Resize form :" + iIntValue + "to 8388608");
            DraftMonitorLog.LIZIZ("Resize cursor window size successful! Resize form :" + iIntValue + "to 8388608");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "res6curwisi", "java/lang/Exception", ProfileManager.VERSION);
            c426560GhHLIZ.LIZ("refect resize cursor error:" + e.getMessage());
            C1G59.LJI(C0GFS.LIZIZ, "refect resize cursor error:" + Log.getStackTraceString(e));
        }
    }

    public final List<AwemeDraft> LJIJJ() {
        StringBuilder sb;
        int iLJIIJ;
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ("draft_db_helper", "数据库v1", "查询所有草稿");
        ArrayList arrayList = new ArrayList();
        LJIIZILJ(true);
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = this.LIZIZ.rawQuery("select * from 'local_draft' order by 'time' desc", null);
                if (cursorRawQuery != null) {
                    iLJIIJ = LJIIJ(cursorRawQuery);
                } else {
                    iLJIIJ = -1;
                }
                c426560GhHLIZ.LIZJ("[queryAllDraftListOrderByTimeDesc]: cursorCount: " + iLJIIJ);
                if (iLJIIJ > 0) {
                    while (LJIJI(cursorRawQuery)) {
                        AwemeDraft awemeDraftLJIILJJIL = LJIILJJIL(cursorRawQuery);
                        if (awemeDraftLJIILJJIL != null) {
                            arrayList.add(awemeDraftLJIILJJIL);
                        }
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                sb = new StringBuilder("all draft list count = ");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "qaldrliordbtides1", "java/lang/Exception", ProfileManager.VERSION);
                LJIJ(e);
                c426560GhHLIZ.LIZIZ(e.getMessage());
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                sb = new StringBuilder("all draft list count = ");
            }
            sb.append(arrayList.size());
            c426560GhHLIZ.LIZ(sb.toString());
            LJJIJL(true);
            return arrayList;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            c426560GhHLIZ.LIZ("all draft list count = " + arrayList.size());
            LJJIJL(true);
            throw th;
        }
    }

    public final List<AwemeDraft> LJIJJLI() {
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ("draft_db_helper", "数据库v1", "查询所有草稿（数据校验）");
        ArrayList arrayList = new ArrayList();
        LJIIZILJ(true);
        Cursor cursorRawQuery = null;
        int iLJIIJ = 0;
        try {
            try {
                cursorRawQuery = this.LIZIZ.rawQuery("select * from 'local_draft' order by 'time' desc", null);
                if (cursorRawQuery != null) {
                    iLJIIJ = LJIIJ(cursorRawQuery);
                } else {
                    iLJIIJ = -1;
                }
                c426560GhHLIZ.LIZJ("[queryAllDraftListOrderByTimeWithBadDataCheck]: cursorCount = " + iLJIIJ);
                if (iLJIIJ > 0) {
                    while (LJIJI(cursorRawQuery)) {
                        AwemeDraft awemeDraftLJIILJJIL = LJIILJJIL(cursorRawQuery);
                        if (awemeDraftLJIILJJIL != null) {
                            arrayList.add(awemeDraftLJIILJJIL);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "qaldrliordbtiwbad1dch", "java/lang/Exception", ProfileManager.VERSION);
                LJIJ(e);
                c426560GhHLIZ.LIZIZ(e.getMessage());
                if (cursorRawQuery != null) {
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            LJJIJL(true);
            DraftMonitorLog.LIZIZ("[queryAllDraftListWhenDataValid]: cursorCount = " + iLJIIJ + "  awemeDrafts.size() = " + arrayList.size());
            c426560GhHLIZ.LIZ("[queryAllDraftListWhenDataValid]: cursorCount = " + iLJIIJ + "  awemeDrafts.size() = " + arrayList.size());
            if (iLJIIJ > 0 && iLJIIJ == arrayList.size()) {
                return arrayList;
            }
            return Collections.emptyList();
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            LJJIJL(true);
            throw th;
        }
    }

    public final int LJJI() {
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ("draft_db_helper", "数据库v1", "查询个人草稿（埋点）");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJIIZILJ(true);
        Cursor cursorRawQuery = null;
        int i = 0;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select count(*) from '");
                sb.append(LIZIZ());
                cursorRawQuery = sQLiteDatabase.rawQuery(StringBuilderCache.release(sb), null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    i = cursorRawQuery.getInt(0);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[queryMyAllDraftCount]: count = ");
                sb2.append(i);
                c426560GhHLIZ.LIZJ(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[queryMyAllDraftCount]: count = ");
                sb3.append(i);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "qmyaldrcoufom", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIIZZ(C0GFS.LIZIZ, "aweme-draft-monitor", e);
                c426560GhHLIZ.LIZIZ(e.getMessage());
                if (cursorRawQuery != null) {
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("queryMyAllDraftCount cost: ");
            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
            c426560GhHLIZ.LIZ(StringBuilderCache.release(sb4));
            LJJIJL(true);
            return i;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("queryMyAllDraftCount cost: ");
            sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
            c426560GhHLIZ.LIZ(StringBuilderCache.release(sb5));
            LJJIJL(true);
            throw th;
        }
    }

    public final List<AwemeDraft> LJJII() {
        int iLJIIJ;
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ("draft_db_helper", "数据库v1", "查询个人草稿（按音乐排序）");
        Set<String> setLIZ = C426380Ggz.LIZ();
        ArrayList arrayList = new ArrayList();
        String str = "select * from local_draft where user_id = '" + LJIIJJI() + "' order by cast(music_id as integer) desc";
        LJIIZILJ(true);
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = this.LIZIZ.rawQuery(str, null);
                if (cursorRawQuery == null) {
                    iLJIIJ = -1;
                } else {
                    iLJIIJ = LJIIJ(cursorRawQuery);
                }
                c426560GhHLIZ.LIZJ("[queryMyAllVisibleDraftOrderByMusicId]: cursorCount:" + iLJIIJ);
                if (iLJIIJ > 0) {
                    while (LJIJI(cursorRawQuery)) {
                        AwemeDraft awemeDraftLJIILJJIL = LJIILJJIL(cursorRawQuery);
                        if (awemeDraftLJIILJJIL != null) {
                            DraftMonitorLog.LIZIZ("[queryDraft]: draft.getPublishStage() = " + awemeDraftLJIILJJIL.LJLJLLL() + " PrimaryKey = " + awemeDraftLJIILJJIL.LJJIJIIJI() + " publishingDraft = " + C2317371Fga.LIZIZ.toJson(setLIZ));
                        }
                        if (!LJJIJIL(setLIZ, awemeDraftLJIILJJIL, false)) {
                            arrayList.add(awemeDraftLJIILJJIL);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "qmyalvisdrordbmuid", "java/lang/Exception", ProfileManager.VERSION);
                LJIJ(e);
                c426560GhHLIZ.LIZIZ(e.getMessage());
                if (cursorRawQuery != null) {
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            c426560GhHLIZ.LIZ("");
            LJJIJL(true);
            return arrayList;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            c426560GhHLIZ.LIZ("");
            LJJIJL(true);
            throw th;
        }
    }

    public static int LJIIJ(Cursor cursor) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            return cursor.getCount();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "gcousaf1", "java/lang/Exception", ProfileManager.VERSION);
            LJJIIZ();
            return cursor.getCount();
        }
    }

    public static AwemeDraft LJIILJJIL(Cursor cursor) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            return LJIILIIL(cursor);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "gdrsaf1", "java/lang/Exception", ProfileManager.VERSION);
            LJIJ(e);
            return null;
        }
    }

    public static boolean LJIJI(Cursor cursor) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            return cursor.moveToNext();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "movtnexsaf1", "java/lang/Exception", ProfileManager.VERSION);
            LJJIIZ();
            return cursor.moveToNext();
        }
    }

    public final void LJIIZILJ(boolean z) {
        if (z) {
            this.LIZJ.readLock().lock();
        } else {
            this.LIZJ.writeLock().lock();
        }
    }

    public final void LJJIJL(boolean z) {
        try {
            if (z) {
                this.LIZJ.readLock().unlock();
            } else {
                this.LIZJ.writeLock().unlock();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.dra1", "unl1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "crash happened in DraftDBHelper.unlock()");
        }
    }

    public static HashMap LJII(Cursor cursor) {
        int columnCount = cursor.getColumnCount();
        HashMap map = new HashMap();
        for (int i = 0; i < columnCount; i++) {
            String columnName = cursor.getColumnName(i);
            int type = cursor.getType(i);
            if (type != 0) {
                if (type != 1) {
                    if (type != 2) {
                        if (type != 3) {
                            if (type == 4) {
                                map.put(columnName, cursor.getBlob(i));
                            }
                        } else {
                            map.put(columnName, cursor.getString(i));
                        }
                    } else {
                        map.put(columnName, Double.valueOf(cursor.getDouble(i)));
                    }
                } else {
                    map.put(columnName, Long.valueOf(cursor.getLong(i)));
                }
            } else {
                map.put(columnName, null);
            }
        }
        return map;
    }

    public static void LJIJ(Throwable throwable) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        DraftMonitorLog.LIZIZ("crash happened!");
        C1G59.LJIIIIZZ(C0GFS.LIZIZ, "aweme-draft-monitor", throwable);
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        EnsureManager.ensureNotReachHere(throwable, "query draft crash happened");
        CreativeMonitorExperiment.LJII("draft_db_query_crash", new AObjectS300S0100000_9(throwable, 3));
        DraftMonitorLog.LJIILLIIL(throwable);
        C426860Ghl.LIZ(null, CurdTrackNode.RESTORE, "", DraftTrackEvent.NodeStatus.HANDLING, "draft_query_crash");
        if (throwable.toString().contains("SQLiteBlobTooBigException") || throwable.toString().contains("IllegalStateException")) {
            LJJIIZ();
        }
    }

    public final boolean LJIILLIIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        LJIIZILJ(true);
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = this.LIZIZ.rawQuery(O.C("select * from local_draft where video_path = '", str, "'"), null);
                if (cursorRawQuery != null) {
                    if (LJIIJ(cursorRawQuery) > 0) {
                        cursorRawQuery.close();
                        LJJIJL(true);
                        return true;
                    }
                    cursorRawQuery.close();
                }
                LJJIJL(true);
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "isindb", "java/lang/Exception", ProfileManager.VERSION);
                LJIJ(e);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                LJJIJL(true);
                return true;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            LJJIJL(true);
            throw th;
        }
    }

    public final AwemeDraft LJIL(String str) throws Throwable {
        Cursor cursorRawQuery;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LJIIZILJ(true);
        try {
            cursorRawQuery = this.LIZIZ.rawQuery(O.C("select * from local_draft where video_path = '", str, "'"), null);
        } catch (Exception e) {
            e = e;
            cursorRawQuery = null;
        } catch (Throwable th) {
            th = th;
            LJJIJL(true);
            throw th;
        }
        if (cursorRawQuery != null) {
            try {
                try {
                    if (LJIIJ(cursorRawQuery) > 0) {
                        LJIJI(cursorRawQuery);
                        AwemeDraft awemeDraftLJIILIIL = LJIILIIL(cursorRawQuery);
                        cursorRawQuery.close();
                        LJJIJL(true);
                        return awemeDraftLJIILIIL;
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "qdr", "java/lang/Exception", ProfileManager.VERSION);
                    LJIJ(e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    LJJIJL(true);
                    return null;
                }
                cursorRawQuery.close();
            } catch (Throwable th2) {
                th = th2;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                LJJIJL(true);
                throw th;
            }
        }
        LJJIJL(true);
        return null;
    }

    public final List<Integer> LJJ(boolean z) {
        String strC;
        ArrayList arrayList = new ArrayList();
        if (!z) {
            strC = O.C("select count(*) as user_draft_count from local_draft where user_id != ", LJIIJJI());
        } else {
            strC = "select count(*) as user_draft_count from local_draft";
        }
        new StringBuilder();
        String strC2 = O.C(strC, " group by user_id");
        LJIIZILJ(true);
        try {
            try {
                Cursor cursorRawQuery = this.LIZIZ.rawQuery(strC2, null);
                if (cursorRawQuery != null) {
                    try {
                        if (LJIIJ(cursorRawQuery) > 0) {
                            while (LJIJI(cursorRawQuery)) {
                                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(LJ(cursorRawQuery))));
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.dra1", "qdrcougrbusid", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            cursorRawQuery.close();
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dr.dat1.dra1", "qdrcougrbusid", "java/lang/Throwable", ProfileManager.VERSION);
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } finally {
                LJJIJL(true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "qdrcougrbusid", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C0GFS.LIZIZ, "aweme-draft-monitor", e);
        }
        return arrayList;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0052: IF  (r5 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:26:0x0059 (LINE:17104978), block:B:23:0x0052 */
    public final AwemeDraft LJJIIJ(String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LJIIZILJ(true);
        try {
            try {
                cursorRawQuery = this.LIZIZ.rawQuery(O.C("select * from local_draft where user_id = '", LJIIJJI(), "' and video_path = '", str, "'"), null);
            } catch (Throwable th) {
                th = th;
                if (cursor != null) {
                    cursor.close();
                }
                LJJIJL(true);
                throw th;
            }
        } catch (Exception e) {
            e = e;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            LJJIJL(true);
            throw th;
        }
        if (cursorRawQuery != null) {
            try {
                if (LJIIJ(cursorRawQuery) > 0) {
                    LJIJI(cursorRawQuery);
                    AwemeDraft awemeDraftLJIILIIL = LJIILIIL(cursorRawQuery);
                    cursorRawQuery.close();
                    LJJIJL(true);
                    return awemeDraftLJIILIIL;
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "qmydr", "java/lang/Exception", ProfileManager.VERSION);
                LJIJ(e);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                LJJIJL(true);
                return null;
            }
            cursorRawQuery.close();
        }
        LJJIJL(true);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LJJIIJZLJL(java.lang.String r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r1 = "select * from local_draft where video_path = '"
            r6 = 1
            r8.LJIIZILJ(r6)
            r7 = 0
            java.lang.String r0 = "'"
            java.lang.String r1 = O.O.C(r1, r9, r0)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L4e
            android.database.sqlite.SQLiteDatabase r0 = r8.LIZIZ     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L4e
            android.database.Cursor r5 = r0.rawQuery(r1, r7)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L4e
            if (r5 == 0) goto L42
            int r0 = LJIIJ(r5)     // Catch: java.lang.Exception -> L29 java.lang.Throwable -> L4b
            if (r0 <= 0) goto L42
            LJIJI(r5)     // Catch: java.lang.Exception -> L29 java.lang.Throwable -> L4b
            java.util.HashMap r0 = LJII(r5)     // Catch: java.lang.Exception -> L29 java.lang.Throwable -> L4b
            r5.close()
            r8.LJJIJL(r6)
            return r0
        L29:
            r4 = move-exception
            goto L2d
        L2b:
            r4 = move-exception
            r5 = r7
        L2d:
            java.lang.String r3 = "c.s.a.u.aw.t.dr.dat1.dra1"
            java.lang.String r2 = "qrow3ma"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L4b
            X.0GFS r1 = X.C0GFS.LIZIZ     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = "aweme-draft-monitor"
            X.C1G59.LJIIIIZZ(r1, r0, r4)     // Catch: java.lang.Throwable -> L4b
            if (r5 == 0) goto L47
            goto L44
        L42:
            if (r5 == 0) goto L47
        L44:
            r5.close()
        L47:
            r8.LJJIJL(r6)
            return r7
        L4b:
            r0 = move-exception
            r7 = r5
            goto L4f
        L4e:
            r0 = move-exception
        L4f:
            if (r7 == 0) goto L54
            r7.close()
        L54:
            r8.LJJIJL(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751210TSa.LJJIIJZLJL(java.lang.String):java.util.Map");
    }

    public static AwemeDraft LJIILL(Cursor cursor) {
        AwemeDraft awemeDraft = new AwemeDraft();
        try {
            Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
            if (cursor.getColumnCount() >= 0) {
                awemeDraft.LJIIIIZZ(cursor.getString(LJI(cursor, "video_path")));
                awemeDraft.LJIIJ(cursor.getLong(LJI(cursor, "time")));
                awemeDraft.LLLIL((C750150TNy) gson.fromJson(cursor.getString(LJI(cursor, "draft_extras")), C750150TNy.class));
                awemeDraft.LJII((C425890GgC) gson.fromJson(cursor.getString(LJI(cursor, "meta_info")), C425890GgC.class));
                Map<String, String> map = (Map) gson.fromJson(cursor.getString(LJI(cursor, "attachments_paths")), Map.class);
                awemeDraft.LLJLIL(map);
                if (map != null) {
                    C751410TSu.LIZIZ(awemeDraft);
                }
                int iLJI = LJI(cursor, "visibility");
                if (cursor.isNull(iLJI)) {
                    awemeDraft.setVisibility(null);
                    return awemeDraft;
                }
                awemeDraft.setVisibility(Integer.valueOf(cursor.getInt(iLJI)));
                return awemeDraft;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "gsimdr", "java/lang/Exception", ProfileManager.VERSION);
            DraftMonitorLog.LJIILLIIL(e);
            C1G59.LJIIIIZZ(C0GFS.LIZIZ, "aweme-draft-monitor", e);
        }
        return awemeDraft;
    }

    public final void LJJIJ(AwemeDraft awemeDraft) {
        String strLJJIJIIJI = awemeDraft.LJJIJIIJI();
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ(strLJJIJIIJI, "数据库v1", "写入草稿标识");
        if (TextUtils.isEmpty(strLJJIJIIJI)) {
            c426560GhHLIZ.LIZ("primaryKey is empty!");
            return;
        }
        LJIIZILJ(false);
        ContentValues contentValues = new ContentValues();
        try {
            try {
                boolean z = true;
                if (awemeDraft.LJJJJI() != null) {
                    awemeDraft.LJJJJI().LLLLLLLLL(true);
                }
                contentValues.put("photo_movie", "from_draft");
                if (this.LIZ.update("local_draft", contentValues, "video_path = ?", new String[]{strLJJIJIIJI}) <= 0) {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[saveRealFromDraft] end, result = ");
                sb.append(z);
                c426560GhHLIZ.LIZJ(StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "sarea1fdr", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("saveRealFromDraft failed primaryKey = ");
                sb2.append(strLJJIJIIJI);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("saveRealFromDraft failed primaryKey = ");
                sb3.append(strLJJIJIIJI);
                sb3.append(", error msg = ");
                sb3.append(e.getMessage());
                c426560GhHLIZ.LIZIZ(StringBuilderCache.release(sb3));
            }
        } finally {
            LJJIJL(false);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("saveRealFromDraft primaryKey = ");
            sb4.append(strLJJIJIIJI);
            c426560GhHLIZ.LIZ(StringBuilderCache.release(sb4));
        }
    }

    public final void LJJIJIIJI(Map<String, ?> map) {
        LJIIZILJ(false);
        try {
            ContentValues contentValues = new ContentValues();
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ("user_id".equals(key)) {
                    String strLJIIJJI = LJIIJJI();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[Feedback] replace user id ");
                    sb.append(value);
                    sb.append(" -> ");
                    sb.append(strLJIIJJI);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                    value = strLJIIJJI;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[Feedback] restore db item: key = ");
                sb2.append(key);
                sb2.append(", value = ");
                sb2.append(value);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                if (value instanceof String) {
                    contentValues.put(key, (String) value);
                } else if (value instanceof Byte) {
                    contentValues.put(key, (Byte) value);
                } else if (value instanceof Short) {
                    contentValues.put(key, (Short) value);
                } else if (value instanceof Integer) {
                    contentValues.put(key, (Integer) value);
                } else if (value instanceof Long) {
                    contentValues.put(key, (Long) value);
                } else if (value instanceof Float) {
                    contentValues.put(key, (Float) value);
                } else if (value instanceof Double) {
                    contentValues.put(key, (Double) value);
                } else if (value instanceof Boolean) {
                    contentValues.put(key, (Boolean) value);
                } else if (value instanceof byte[]) {
                    contentValues.put(key, (byte[]) value);
                }
            }
            this.LIZ.replace("local_draft", null, contentValues);
        } finally {
            LJJIJL(false);
        }
    }

    public final List LJJIFFI(C751220TSb c751220TSb) throws Throwable {
        Cursor cursorRawQuery;
        int iLJIIJ;
        AwemeDraft awemeDraftLJIILL;
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ("draft_db_helper", "数据库v1", "查询个人草稿");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        LJIIZILJ(true);
        Cursor cursor = null;
        try {
            try {
                String strLIZJ = LIZJ();
                SQLiteDatabase sQLiteDatabase = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from '");
                sb.append(strLIZJ);
                cursorRawQuery = sQLiteDatabase.rawQuery(StringBuilderCache.release(sb), null);
                if (cursorRawQuery == null) {
                    iLJIIJ = 0;
                } else {
                    try {
                        try {
                            iLJIIJ = LJIIJ(cursorRawQuery);
                        } catch (Exception e) {
                            e = e;
                            cursor = cursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "qmyaldrordbtides1", "java/lang/Exception", ProfileManager.VERSION);
                            LJIJ(e);
                            c426560GhHLIZ.LIZIZ(e.getMessage());
                            if (cursor != null) {
                                cursor.close();
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("cost: ");
                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            c426560GhHLIZ.LIZJ(StringBuilderCache.release(sb2));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("draft list size = ");
                            sb3.append(arrayList.size());
                            c426560GhHLIZ.LIZ(StringBuilderCache.release(sb3));
                            LJJIJL(true);
                            return arrayList;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("cost: ");
                        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        c426560GhHLIZ.LIZJ(StringBuilderCache.release(sb4));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("draft list size = ");
                        sb5.append(arrayList.size());
                        c426560GhHLIZ.LIZ(StringBuilderCache.release(sb5));
                        LJJIJL(true);
                        throw th;
                    }
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("[queryListWithFilter]: count = ");
                sb6.append(iLJIIJ);
                c426560GhHLIZ.LIZJ(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("[queryListWithFilter]: count = ");
                sb7.append(iLJIIJ);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb7));
                if (iLJIIJ > 0) {
                    while (LJIJI(cursorRawQuery)) {
                        try {
                            awemeDraftLJIILL = LJIILL(cursorRawQuery);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.dr.dat1.dra1", "gsimdrsaf1focou", "java/lang/Exception", ProfileManager.VERSION);
                            LJIJ(e2);
                            awemeDraftLJIILL = null;
                        }
                        if (awemeDraftLJIILL != null) {
                            awemeDraftLJIILL.LJJIJIIJI();
                        }
                        AwemeDraft awemeDraftLJIILJJIL = LJIILJJIL(cursorRawQuery);
                        if (awemeDraftLJIILJJIL != null && c751220TSb.LIZ(awemeDraftLJIILJJIL)) {
                            arrayList.add(awemeDraftLJIILJJIL);
                        }
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th2) {
                th = th2;
                cursorRawQuery = cursor;
            }
        } catch (Exception e3) {
            e = e3;
        }
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("cost: ");
        sb22.append(System.currentTimeMillis() - jCurrentTimeMillis);
        c426560GhHLIZ.LIZJ(StringBuilderCache.release(sb22));
        StringBuilder sb32 = StringBuilderCache.get();
        sb32.append("draft list size = ");
        sb32.append(arrayList.size());
        c426560GhHLIZ.LIZ(StringBuilderCache.release(sb32));
        LJJIJL(true);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03a4  */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.ss.android.ugc.aweme.shortvideo.AVMusic] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.draft.model.AwemeDraft LJIILIIL(android.database.Cursor r15) {
        /*
            Method dump skipped, instructions count: 997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751210TSa.LJIILIIL(android.database.Cursor):com.ss.android.ugc.aweme.draft.model.AwemeDraft");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ae A[Catch: all -> 0x00dd, TryCatch #1 {all -> 0x00dd, blocks: (B:17:0x00a5, B:19:0x00ae, B:20:0x00c1, B:16:0x0072), top: B:39:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.String> LJIIIIZZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r12, java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751210TSa.LJIIIIZZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft, java.lang.String):kotlin.Pair");
    }

    public static void LIZ(AwemeDraft awemeDraft, C751230TSc c751230TSc) {
        String json;
        String json2;
        String str;
        String json3;
        String musicId = "";
        if (awemeDraft.LJIIZILJ() == null) {
            json = "";
        } else {
            json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), awemeDraft.LJIIZILJ());
        }
        c751230TSc.LIZIZ("aweme", json);
        c751230TSc.LIZIZ("music_path", awemeDraft.LJJZZI());
        c751230TSc.LIZ("video_volume", Integer.valueOf(awemeDraft.LLILLIZIL()));
        c751230TSc.LIZ("music_volume", Integer.valueOf(awemeDraft.LJL()));
        if (awemeDraft.LJJZ() == null) {
            json2 = "";
        } else {
            json2 = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), awemeDraft.LJJZ());
        }
        c751230TSc.LIZIZ("music", json2);
        c751230TSc.LIZ("filter", Integer.valueOf(awemeDraft.LJJJJJL()));
        c751230TSc.LIZ("music_start", Integer.valueOf(awemeDraft.LJJZZIII()));
        c751230TSc.LIZ("effect", Integer.valueOf(awemeDraft.LJJJ()));
        c751230TSc.LIZ("origin", Integer.valueOf(awemeDraft.LJLJJL()));
        c751230TSc.LIZ("face_beauty", Integer.valueOf(awemeDraft.LJJJJIZL()));
        c751230TSc.LIZIZ("user_id", awemeDraft.LJ());
        c751230TSc.LIZ("hard_encode", Integer.valueOf(awemeDraft.LJJJLZIJ()));
        c751230TSc.LIZ("special_points", Integer.valueOf(awemeDraft.LLF()));
        c751230TSc.LIZIZ("sticker_id", awemeDraft.LLFFF());
        c751230TSc.LIZ("camera_poi", Integer.valueOf(awemeDraft.LJIJI()));
        c751230TSc.LIZIZ("filter_label", awemeDraft.LJJJJZI());
        c751230TSc.LIZ("beauty_label", Integer.valueOf(awemeDraft.LLIIJI()));
        c751230TSc.LIZIZ("video_speed", awemeDraft.LLILIL());
        c751230TSc.LIZ("is_private", Integer.valueOf(awemeDraft.LJLJL()));
        Long lValueOf = Long.valueOf(awemeDraft.LJJLIL());
        ContentValues contentValues = c751230TSc.LIZ;
        if (contentValues != null) {
            contentValues.put("max_duration", lValueOf);
            c751230TSc.LIZIZ("audio_track", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), awemeDraft.LJIILL()));
            if (!awemeDraft.LJJJJI().LJJLIIIIJ()) {
                str = "";
            } else {
                str = "from_draft";
            }
            c751230TSc.LIZIZ("photo_movie", str);
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "areu1drfie1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (awemeDraft.LJJJI() == null) {
                json3 = "";
            } else {
                json3 = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(awemeDraft.LJJJI());
            }
            c751230TSc.LIZIZ("effect_list", json3);
            if (awemeDraft.LJJZ() != null && awemeDraft.LJJZ().getMusicId() != null) {
                musicId = awemeDraft.LJJZ().getMusicId();
            }
            c751230TSc.LIZIZ("music_id", musicId);
            Float fValueOf = Float.valueOf(awemeDraft.LJJIIJ());
            ContentValues contentValues2 = c751230TSc.LIZ;
            if (contentValues2 != null) {
                contentValues2.put("custom_cover_start", fValueOf);
                c751230TSc.LIZIZ("duet_from", awemeDraft.LJJIJLIJ());
                c751230TSc.LIZIZ("sync_platforms", awemeDraft.LLI());
                return;
            }
            Intrinsics.checkNotNull(null);
            throw null;
        }
        Intrinsics.checkNotNull(null);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.draft.model.AwemeDraft> LJJIII(boolean r16, boolean r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751210TSa.LJJIII(boolean, boolean):java.util.List");
    }

    public static boolean LJIIIZ(String str, Map map, boolean z) {
        if (map == null) {
            return false;
        }
        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.ATTACHMENTS);
        for (String str2 : map.values()) {
            if (!FileUtils.LIZ(new File(strLIZIZ, str2).getAbsolutePath())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update draft db failed attachment_file not exists = ");
                sb.append(str2);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                return false;
            }
        }
        if (z && !FileUtils.LIZ(new File(C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.INFINI_CORE), "inf_data.json").getAbsolutePath())) {
            DraftMonitorLog.LIZIZ("update draft db failed inf_data not exists");
            return false;
        }
        return true;
    }

    public static boolean LJJIJIL(Collection<String> collection, BriefAwemeDraft briefAwemeDraft, boolean z) {
        Integer numLIZJ;
        Object obj;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[shouldDraftHide] start ");
        sb.append(briefAwemeDraft.LIZIZ());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        String strLIZIZ = briefAwemeDraft.LIZIZ();
        String strLIZ = C426060GgT.LIZ(briefAwemeDraft);
        Integer numLIZJ2 = C426060GgT.LIZJ(briefAwemeDraft);
        C425890GgC c425890GgCLIZ = briefAwemeDraft.LIZ();
        if (c425890GgCLIZ != null) {
            numLIZJ = c425890GgCLIZ.LIZJ();
        } else {
            numLIZJ = null;
        }
        boolean zLJJIJIIJIL = LJJIJIIJIL(numLIZJ2, numLIZJ, strLIZIZ, strLIZ);
        Integer visibility = briefAwemeDraft.getVisibility();
        String strLIZIZ2 = briefAwemeDraft.LIZIZ();
        String strLIZ2 = C426060GgT.LIZ(briefAwemeDraft);
        Integer numLIZJ3 = C426060GgT.LIZJ(briefAwemeDraft);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("; visibility: ");
        Object obj2 = "/";
        if (visibility == null) {
            obj = "/";
        } else {
            obj = visibility;
        }
        sb2.append(obj);
        sb2.append("; publishStage: ");
        if (numLIZJ3 != null) {
            obj2 = numLIZJ3;
        }
        sb2.append(obj2);
        sb2.append("; calVisibility: ");
        sb2.append(!zLJJIJIIJIL);
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[shouldDraftHide]  params process : ");
        sb3.append(strRelease);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
        if (briefAwemeDraft.LIZ() != null && briefAwemeDraft.LIZ().LIZJ().intValue() == 1059 && visibility != null && visibility.intValue() != DraftVisibility.VISIBLE.getVisibility()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[shouldDraftHide]: in invisible draftType: ");
            sb4.append(briefAwemeDraft.LIZ().LIZJ());
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
            return true;
        }
        if (briefAwemeDraft.LIZ() != null && briefAwemeDraft.LIZ().LJI().intValue() == DraftSaveFrom.SOCIAL_TEXT.getUniqueCode()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[shouldDraftHide]: in invisible getSaveFrom: ");
            sb5.append(briefAwemeDraft.LIZ().LJI());
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb5));
            return true;
        }
        if (zLJJIJIIJIL) {
            return true;
        }
        if (strLIZ2 != null && numLIZJ3 != null) {
            if ((briefAwemeDraft instanceof AwemeDraft) && ((AwemeDraft) briefAwemeDraft).LJIIL()) {
                DraftMonitorLog.LIZIZ("[shouldDraftHide] forbidSaveDraft ");
                return true;
            }
            Iterator<String> it = collection.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (TextUtils.equals(it.next(), strLIZIZ2)) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            if (!z && z2) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("[shouldDraftHide]  is publishing : ");
                sb6.append(strLIZIZ2);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb6));
                return true;
            }
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && orNull.publishService().isHideDraftOnAutoRetry(strLIZ2)) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("[shouldDraftHide]  HideDraftOnAutoRetry : ");
                sb7.append(strLIZIZ2);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb7));
                return true;
            }
            if (visibility != null) {
                try {
                    if (visibility.intValue() == DraftVisibility.INVISIBLE.getVisibility()) {
                        DraftMobUtils.LJ("visibility_not_align", new IllegalStateException(strRelease), briefAwemeDraft);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("visibility_not_align : ");
                        sb8.append(strRelease);
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb8));
                        return false;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra1", "shodrhi", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("[shouldDraftHide]  Exception : ");
                    sb9.append(e.getMessage());
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb9));
                }
            }
            return false;
        }
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("[shouldDraftHide]: double-check error data: ");
        sb10.append(numLIZJ3);
        sb10.append(", ");
        sb10.append(strLIZ2);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb10));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0224 A[PHI: r1 r6 r7 r8
      0x0224: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v18 java.lang.String) binds: [B:55:0x0222, B:41:0x01cf] A[DONT_GENERATE, DONT_INLINE]
      0x0224: PHI (r6v3 kotlin.Pair) = (r6v2 kotlin.Pair), (r6v10 kotlin.Pair) binds: [B:55:0x0222, B:41:0x01cf] A[DONT_GENERATE, DONT_INLINE]
      0x0224: PHI (r7v6 java.lang.String) = (r7v4 java.lang.String), (r7v13 java.lang.String) binds: [B:55:0x0222, B:41:0x01cf] A[DONT_GENERATE, DONT_INLINE]
      0x0224: PHI (r8v6 com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode) = 
      (r8v5 com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode)
      (r8v12 com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode)
     binds: [B:55:0x0222, B:41:0x01cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0230 A[PHI: r1 r6 r7 r8
      0x0230: PHI (r1v6 java.lang.String) = (r1v3 java.lang.String), (r1v18 java.lang.String) binds: [B:55:0x0222, B:41:0x01cf] A[DONT_GENERATE, DONT_INLINE]
      0x0230: PHI (r6v5 kotlin.Pair) = (r6v2 kotlin.Pair), (r6v10 kotlin.Pair) binds: [B:55:0x0222, B:41:0x01cf] A[DONT_GENERATE, DONT_INLINE]
      0x0230: PHI (r7v8 java.lang.String) = (r7v4 java.lang.String), (r7v13 java.lang.String) binds: [B:55:0x0222, B:41:0x01cf] A[DONT_GENERATE, DONT_INLINE]
      0x0230: PHI (r8v8 com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode) = 
      (r8v5 com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode)
      (r8v12 com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode)
     binds: [B:55:0x0222, B:41:0x01cf] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair LJJIIZI(int r13, com.ss.android.ugc.aweme.draft.base.DraftVisibility r14, com.ss.android.ugc.aweme.draft.model.AwemeDraft r15) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751210TSa.LJJIIZI(int, com.ss.android.ugc.aweme.draft.base.DraftVisibility, com.ss.android.ugc.aweme.draft.model.AwemeDraft):kotlin.Pair");
    }

    public final boolean LJJIJLIJ(int i, DraftVisibility draftVisibility, AwemeDraft awemeDraft) throws Throwable {
        boolean z;
        String message;
        DraftTrackEvent.NodeStatus nodeStatus;
        DraftTrackEvent.NodeStatus nodeStatus2;
        HashMap<String, String> mapLIZJ;
        String json;
        DraftTrackEvent.NodeStatus nodeStatus3;
        String musicId;
        String json2;
        String strLJJIJIIJI = awemeDraft.LJJIJIIJI();
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ(strLJJIJIIJI, "数据库v1", "更新");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftDBHelper#update");
        sb.append(awemeDraft.LJJIJIIJI());
        sb.append("   ");
        sb.append(i);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        LJIIZILJ(false);
        ContentValues contentValues = new ContentValues();
        try {
            if (!TextUtils.isEmpty(strLJJIJIIJI)) {
                Collections.emptySet();
                C751420TSv.LIZ.LIZ();
                Set<String> set = C751420TSv.LIZIZ;
                if (!set.isEmpty()) {
                    mapLIZJ = C751410TSu.LIZJ(awemeDraft);
                    if (mapLIZJ != null) {
                        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(strLJJIJIIJI, DraftResourceType.ATTACHMENTS);
                        for (String str : mapLIZJ.values()) {
                            if (!FileUtils.LIZ(new File(strLIZIZ, str).getAbsolutePath())) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("update draft db failed file not exists = ");
                                sb2.append(str);
                                throw new Throwable(StringBuilderCache.release(sb2));
                            }
                        }
                    } else {
                        throw new Throwable("writeToAttachmentsFile failed");
                    }
                } else {
                    mapLIZJ = null;
                }
                if (i != DraftSaveFrom.UPDATE_SYS.getUniqueCode()) {
                    contentValues.put("meta_info", C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(C425870GgA.LIZ(awemeDraft)));
                    contentValues.put("draft_extras", C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(awemeDraft.LJJJJI()));
                } else {
                    AwemeDraft awemeDraftLJIL = LJIL(awemeDraft.LIZIZ());
                    if (awemeDraftLJIL != null) {
                        Map<String, String> mapLJIILJJIL = awemeDraftLJIL.LJIILJJIL();
                        if (mapLIZJ != null && mapLJIILJJIL != null && mapLJIILJJIL.containsKey("extras")) {
                            mapLIZJ.put("extras", mapLJIILJJIL.get("extras"));
                        } else {
                            contentValues.put("draft_extras", C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(awemeDraftLJIL.LJJJJI()));
                        }
                    }
                }
                if (i == DraftSaveFrom.MUSIC.getUniqueCode()) {
                    if (awemeDraft.LJJZ() == null) {
                        musicId = "";
                    } else {
                        musicId = awemeDraft.LJJZ().getMusicId();
                    }
                    contentValues.put("music_id", musicId);
                    contentValues.put("music_path", awemeDraft.LJJZZI());
                    if (awemeDraft.LJJZ() == null) {
                        json2 = "";
                    } else {
                        json2 = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(awemeDraft.LJJZ());
                    }
                    contentValues.put("music", json2);
                }
                contentValues.put("draft_model", C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(awemeDraft.LJJIJ()));
                contentValues.put("time", Long.valueOf(awemeDraft.LIZLLL()));
                contentValues.put("user_id", awemeDraft.LJ());
                if (mapLIZJ == null) {
                    json = null;
                } else {
                    json = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(mapLIZJ);
                }
                contentValues.put("attachments_paths", json);
                if (draftVisibility != null) {
                    contentValues.put("visibility", Integer.valueOf(draftVisibility.getVisibility()));
                }
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    contentValues.put(it.next(), (String) null);
                }
                if (!LJIIIZ(strLJJIJIIJI, mapLIZJ, awemeDraft.LLJILLL())) {
                    LJJIJL(false);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("draft creation id = ");
                    sb3.append(awemeDraft.LJJIII());
                    c426560GhHLIZ.LIZ(StringBuilderCache.release(sb3));
                    CurdTrackNode curdTrackNode = CurdTrackNode.UPDATE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(i);
                    sb4.append("");
                    C426860Ghl.LIZ(awemeDraft, curdTrackNode, StringBuilderCache.release(sb4), DraftTrackEvent.NodeStatus.ERROR, "");
                    return false;
                }
                boolean z2 = true;
                if (this.LIZ.update("local_draft", contentValues, "video_path = ?", new String[]{strLJJIJIIJI}) > 0) {
                    try {
                        awemeDraft.LLJLIL(mapLIZJ);
                        C751410TSu.LIZ(awemeDraft);
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        try {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.dra1", "u", "java/lang/Throwable", ProfileManager.VERSION);
                            message = th.getMessage();
                            try {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("update draft db failed: ");
                                sb5.append(th.getMessage());
                                c426560GhHLIZ.LIZIZ(StringBuilderCache.release(sb5));
                                LJJIJL(false);
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("draft creation id = ");
                                sb6.append(awemeDraft.LJJIII());
                                c426560GhHLIZ.LIZ(StringBuilderCache.release(sb6));
                                CurdTrackNode curdTrackNode2 = CurdTrackNode.UPDATE;
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(i);
                                sb7.append("");
                                String strRelease = StringBuilderCache.release(sb7);
                                if (z) {
                                    nodeStatus2 = DraftTrackEvent.NodeStatus.SUCCESS;
                                } else {
                                    nodeStatus2 = DraftTrackEvent.NodeStatus.ERROR;
                                }
                                C426860Ghl.LIZ(awemeDraft, curdTrackNode2, strRelease, nodeStatus2, message);
                                return z;
                            } catch (Throwable th2) {
                                th = th2;
                                LJJIJL(false);
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("draft creation id = ");
                                sb8.append(awemeDraft.LJJIII());
                                c426560GhHLIZ.LIZ(StringBuilderCache.release(sb8));
                                CurdTrackNode curdTrackNode3 = CurdTrackNode.UPDATE;
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append(i);
                                sb9.append("");
                                String strRelease2 = StringBuilderCache.release(sb9);
                                if (z) {
                                    nodeStatus = DraftTrackEvent.NodeStatus.SUCCESS;
                                } else {
                                    nodeStatus = DraftTrackEvent.NodeStatus.ERROR;
                                }
                                C426860Ghl.LIZ(awemeDraft, curdTrackNode3, strRelease2, nodeStatus, message);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            message = "";
                        }
                    }
                } else {
                    z2 = false;
                }
                LJJIJL(false);
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("draft creation id = ");
                sb10.append(awemeDraft.LJJIII());
                c426560GhHLIZ.LIZ(StringBuilderCache.release(sb10));
                CurdTrackNode curdTrackNode4 = CurdTrackNode.UPDATE;
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(i);
                sb11.append("");
                String strRelease3 = StringBuilderCache.release(sb11);
                if (z2) {
                    nodeStatus3 = DraftTrackEvent.NodeStatus.SUCCESS;
                } else {
                    nodeStatus3 = DraftTrackEvent.NodeStatus.ERROR;
                }
                C426860Ghl.LIZ(awemeDraft, curdTrackNode4, strRelease3, nodeStatus3, "");
                return z2;
            }
            throw new Throwable("primaryKey is empty!");
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
    }

    public static boolean LJJIJIIJIL(Integer num, Integer num2, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[shouldDraftHide] start ");
        sb.append(str);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (str2 != null && num != null) {
            if (num2.equals(1060)) {
                return true;
            }
            if (Publish.LIZ.contains(num)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[shouldDraftHide]: in invisible publishStage: ");
                sb2.append(num);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                return true;
            }
            if (str.endsWith("creation")) {
                return true;
            }
            if (TextUtils.equals(str, "pre_publish")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[shouldDraftHide]: is prePublish independently saved draft");
                sb3.append(str2);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                return true;
            }
            if (TextUtils.equals(str, "check_point")) {
                DraftMonitorLog.LIZIZ("[shouldDraftHide]: is isCheckPoint");
                return true;
            }
            return false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[shouldDraftHide]: error data: ");
        sb4.append(num);
        sb4.append(", ");
        sb4.append(str2);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
        return true;
    }
}

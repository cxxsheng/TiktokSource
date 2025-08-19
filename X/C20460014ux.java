package X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeColumn;
import com.tencent.wcdb.compat.SQLiteDatabase;
import com.tencent.wcdb.compat.SQLiteOpenHelper;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20460014ux extends SQLiteOpenHelper {
    public final C20460114uy LIZ;

    public static int LIZLLL(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(337975900);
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

    public static int LJ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(711742530);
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

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void close() {
        super.close();
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        IMLog.i("NoticeCache_DISK", "onCreate");
        if (sQLiteDatabase != null) {
            try {
                this.LIZ.getClass();
                sQLiteDatabase.execSQL(C20460114uy.LIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ses.sto1.wcdb2.GeneralNoticeWcdb2OpenHelper", "oc", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }

    public static ContentValues LIZIZ(C20460314v0 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ContentValues contentValues = new ContentValues();
        contentValues.put(GeneralNoticeColumn.COLUMN_GROUP_ID.getKey(), String.valueOf(model.LIZ));
        contentValues.put(GeneralNoticeColumn.COLUMN_NID.getKey(), model.LIZIZ);
        contentValues.put(GeneralNoticeColumn.COLUMN_C_TIME.getKey(), String.valueOf(model.LIZJ));
        contentValues.put(GeneralNoticeColumn.COLUMN_SHOW_CONTENT.getKey(), model.LIZLLL);
        contentValues.put(GeneralNoticeColumn.COLUMN_NAME.getKey(), model.LJ);
        contentValues.put(GeneralNoticeColumn.COLUMN_ICON.getKey(), model.LJFF);
        contentValues.put(GeneralNoticeColumn.COLUMN_HIGHLIGHT.getKey(), model.LJI);
        contentValues.put(GeneralNoticeColumn.COLUMN_SCHEMA.getKey(), model.LJII);
        return contentValues;
    }

    public static List LIZ(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        int iLJ = LJ(cursor, GeneralNoticeColumn.COLUMN_GROUP_ID.getKey());
        int iLJ2 = LJ(cursor, GeneralNoticeColumn.COLUMN_NID.getKey());
        int iLJ3 = LJ(cursor, GeneralNoticeColumn.COLUMN_C_TIME.getKey());
        int iLJ4 = LJ(cursor, GeneralNoticeColumn.COLUMN_SHOW_CONTENT.getKey());
        int iLJ5 = LJ(cursor, GeneralNoticeColumn.COLUMN_NAME.getKey());
        int iLJ6 = LJ(cursor, GeneralNoticeColumn.COLUMN_ICON.getKey());
        int iLJ7 = LJ(cursor, GeneralNoticeColumn.COLUMN_HIGHLIGHT.getKey());
        int iLJ8 = LJ(cursor, GeneralNoticeColumn.COLUMN_SCHEMA.getKey());
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            C20460314v0 c20460314v0 = C20460314v0.LJIIIIZZ;
            C20460314v0 c20460314v0LIZIZ = C20461214v9.LIZIZ(cursor.getString(iLJ), cursor.getString(iLJ2), cursor.getString(iLJ3), cursor.getString(iLJ4));
            if (c20460314v0LIZIZ != null) {
                c20460314v0LIZIZ.LJ = cursor.getString(iLJ5);
                c20460314v0LIZIZ.LJFF = cursor.getString(iLJ6);
                c20460314v0LIZIZ.LJI = cursor.getString(iLJ7);
                c20460314v0LIZIZ.LJII = cursor.getString(iLJ8);
                arrayList.add(c20460314v0LIZIZ);
            }
        }
        return arrayList;
    }

    public final SparseArray<C20460314v0> LJFF(List<C20460314v0> list) {
        StringBuilder sb = new StringBuilder();
        SparseArray<C20460314v0> sparseArray = new SparseArray<>();
        int size = list.size();
        int i = 0;
        while (i < size) {
            sb.append(list.get(i).LIZ);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            int i2 = i + 1;
            if (i2 % 100 == 0 || i == list.size() - 1) {
                sb.deleteCharAt(sb.length() - 1);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select * from GENERAL_NOTICE where ");
                sb2.append(GeneralNoticeColumn.COLUMN_GROUP_ID.getKey());
                sb2.append(" in (");
                sb2.append((Object) sb);
                sb2.append(')');
                Cursor cursorRawQuery = getWritableDatabase().rawQuery(StringBuilderCache.release(sb2), null);
                if (cursorRawQuery != null) {
                    List listLIZ = LIZ(cursorRawQuery);
                    if (listLIZ != null) {
                        ArrayList arrayList = (ArrayList) listLIZ;
                        int size2 = arrayList.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            C20460314v0 c20460314v0 = (C20460314v0) arrayList.get(i3);
                            sparseArray.put(c20460314v0.LIZ, c20460314v0);
                        }
                    }
                    cursorRawQuery.close();
                }
            }
            i = i2;
        }
        return sparseArray;
    }

    public final Single<Boolean> LJI(List<C20460314v0> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            IMLog.i("NoticeCache_DISK", "saveListValue start");
            Intrinsics.checkNotNull(writableDatabase);
            if (!writableDatabase.inTransaction()) {
                writableDatabase.beginTransaction();
                SparseArray<C20460314v0> sparseArrayLJFF = LJFF(dataList);
                for (C20460314v0 c20460314v0 : dataList) {
                    C20460314v0 c20460314v02 = sparseArrayLJFF.get(c20460314v0.LIZ);
                    if (c20460314v02 != null) {
                        ContentValues contentValuesLIZJ = LIZJ(c20460314v0, c20460314v02);
                        if (contentValuesLIZJ.size() > 0) {
                            SQLiteDatabase writableDatabase2 = getWritableDatabase();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(GeneralNoticeColumn.COLUMN_GROUP_ID.getKey());
                            sb.append("=?");
                            writableDatabase2.update("GENERAL_NOTICE", contentValuesLIZJ, StringBuilderCache.release(sb), new String[]{String.valueOf(c20460314v0.LIZ)});
                        }
                    } else {
                        ContentValues contentValuesLIZIZ = LIZIZ(c20460314v0);
                        if (getWritableDatabase().insert("GENERAL_NOTICE", null, contentValuesLIZIZ) == -1) {
                            SQLiteDatabase writableDatabase3 = getWritableDatabase();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(GeneralNoticeColumn.COLUMN_GROUP_ID.getKey());
                            sb2.append("=?");
                            writableDatabase3.update("GENERAL_NOTICE", contentValuesLIZIZ, StringBuilderCache.release(sb2), new String[]{String.valueOf(c20460314v0.LIZ)});
                        }
                    }
                }
                if (writableDatabase.inTransaction()) {
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                    IMLog.i("NoticeCache_DISK", "saveListValue end");
                    Single<Boolean> singleJust = Single.just(Boolean.TRUE);
                    Intrinsics.checkNotNull(singleJust);
                    return singleJust;
                }
                throw new IllegalStateException("should be inTransaction ");
            }
            throw new IllegalStateException("shouldn't be inTransaction ");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ses.sto1.wcdb2.GeneralNoticeWcdb2OpenHelper", "insoru", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            Single<Boolean> singleJust2 = Single.just(Boolean.FALSE);
            Intrinsics.checkNotNull(singleJust2);
            return singleJust2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20460014ux(Context context, String dbName) {
        super(context, dbName, null, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        this.LIZ = new C20460114uy();
    }

    public static ContentValues LIZJ(C20460314v0 c20460314v0, C20460314v0 c20460314v02) {
        ContentValues contentValues = new ContentValues();
        if (!TextUtils.isEmpty(c20460314v0.LIZIZ) && !Intrinsics.areEqual(c20460314v0.LIZIZ, c20460314v02.LIZIZ)) {
            contentValues.put(GeneralNoticeColumn.COLUMN_NID.getKey(), c20460314v0.LIZIZ);
        }
        if (!TextUtils.isEmpty(String.valueOf(c20460314v0.LIZJ)) && c20460314v0.LIZJ != c20460314v02.LIZJ) {
            contentValues.put(GeneralNoticeColumn.COLUMN_C_TIME.getKey(), String.valueOf(c20460314v0.LIZJ));
        }
        if (!TextUtils.isEmpty(c20460314v0.LIZLLL) && !Intrinsics.areEqual(c20460314v0.LIZLLL, c20460314v02.LIZLLL)) {
            contentValues.put(GeneralNoticeColumn.COLUMN_SHOW_CONTENT.getKey(), c20460314v0.LIZLLL);
        }
        if (!TextUtils.isEmpty(c20460314v0.LJ) && !Intrinsics.areEqual(c20460314v0.LJ, c20460314v02.LJ)) {
            contentValues.put(GeneralNoticeColumn.COLUMN_NAME.getKey(), c20460314v0.LJ);
        }
        if (!TextUtils.isEmpty(c20460314v0.LJFF) && !Intrinsics.areEqual(c20460314v0.LJFF, c20460314v02.LJFF)) {
            contentValues.put(GeneralNoticeColumn.COLUMN_ICON.getKey(), c20460314v0.LJFF);
        }
        contentValues.put(GeneralNoticeColumn.COLUMN_HIGHLIGHT.getKey(), c20460314v0.LJI);
        if (!TextUtils.equals(c20460314v0.LJII, c20460314v02.LJII)) {
            contentValues.put(GeneralNoticeColumn.COLUMN_SCHEMA.getKey(), c20460314v0.LJII);
        }
        return contentValues;
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        IMLog.i("NoticeCache_DISK", "onUpgrade");
        if (sQLiteDatabase != null) {
            try {
                this.LIZ.getClass();
                sQLiteDatabase.execSQL("drop table if exists GENERAL_NOTICE");
                this.LIZ.getClass();
                sQLiteDatabase.execSQL(C20460114uy.LIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ses.sto1.wcdb2.GeneralNoticeWcdb2OpenHelper", "oupg", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }
}

package X;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import cn.everphoto.core.cvinfo.cache.AppDatabase;
import cn.everphoto.core.cvinfo.cache.DbAssetCVInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ttve.model.VEMomentsBimResult;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0yqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877200yqB implements InterfaceC1876790ypW {
    public final RoomDatabase LIZ;
    public final C1876880ypf LIZIZ;
    public final C1291060jan LIZJ = new C1291060jan();
    public final C1877220yqD LIZLLL;

    @Override // X.InterfaceC1876790ypW
    public final List<DbAssetCVInfo> getAll() throws Throwable {
        String string;
        String string2;
        boolean z;
        String string3;
        String string4;
        String string5;
        String string6;
        byte[] blob;
        float[] fArr;
        String string7;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM DbAssetCVInfo", 0);
        this.LIZ.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "assetId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "localPath");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "faceVerifyFeatures");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reFrameInfos");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isPorn");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isLeader");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "momentTags");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "faceFeatures");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalScoreInfo");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "scoreInfos");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "similarityFeature");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "c3Feature");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "similarityId");
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "peopleIds");
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "takenTime");
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    DbAssetCVInfo dbAssetCVInfo = new DbAssetCVInfo();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        dbAssetCVInfo.assetId = null;
                    } else {
                        dbAssetCVInfo.assetId = cursorQuery.getString(columnIndexOrThrow);
                    }
                    if (cursorQuery.isNull(columnIndexOrThrow2)) {
                        dbAssetCVInfo.localPath = null;
                    } else {
                        dbAssetCVInfo.localPath = cursorQuery.getString(columnIndexOrThrow2);
                    }
                    if (cursorQuery.isNull(columnIndexOrThrow3)) {
                        string = null;
                    } else {
                        string = cursorQuery.getString(columnIndexOrThrow3);
                    }
                    Gson gson = C1291060jan.LIZ;
                    dbAssetCVInfo.faceVerifyFeatures = (float[][]) GsonProtectorUtils.fromJson(gson, string, float[][].class);
                    if (cursorQuery.isNull(columnIndexOrThrow4)) {
                        string2 = null;
                    } else {
                        string2 = cursorQuery.getString(columnIndexOrThrow4);
                    }
                    dbAssetCVInfo.reFrameInfos = (VEMomentsBimResult.ReframeInfo[]) GsonProtectorUtils.fromJson(gson, string2, VEMomentsBimResult.ReframeInfo[].class);
                    boolean z2 = true;
                    if (cursorQuery.getInt(columnIndexOrThrow5) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dbAssetCVInfo.isPorn = z;
                    if (cursorQuery.getInt(columnIndexOrThrow6) == 0) {
                        z2 = false;
                    }
                    dbAssetCVInfo.isLeader = z2;
                    if (cursorQuery.isNull(columnIndexOrThrow7)) {
                        string3 = null;
                    } else {
                        string3 = cursorQuery.getString(columnIndexOrThrow7);
                    }
                    dbAssetCVInfo.momentTags = (VEMomentsBimResult.MomentTag[]) GsonProtectorUtils.fromJson(gson, string3, VEMomentsBimResult.MomentTag[].class);
                    if (cursorQuery.isNull(columnIndexOrThrow8)) {
                        string4 = null;
                    } else {
                        string4 = cursorQuery.getString(columnIndexOrThrow8);
                    }
                    dbAssetCVInfo.faceFeatures = (VEMomentsBimResult.FaceFeature[]) GsonProtectorUtils.fromJson(gson, string4, VEMomentsBimResult.FaceFeature[].class);
                    if (cursorQuery.isNull(columnIndexOrThrow9)) {
                        string5 = null;
                    } else {
                        string5 = cursorQuery.getString(columnIndexOrThrow9);
                    }
                    dbAssetCVInfo.totalScoreInfo = (VEMomentsBimResult.ScoreInfo) GsonProtectorUtils.fromJson(gson, string5, VEMomentsBimResult.ScoreInfo.class);
                    if (cursorQuery.isNull(columnIndexOrThrow10)) {
                        string6 = null;
                    } else {
                        string6 = cursorQuery.getString(columnIndexOrThrow10);
                    }
                    dbAssetCVInfo.scoreInfos = (VEMomentsBimResult.ScoreInfo[]) GsonProtectorUtils.fromJson(gson, string6, VEMomentsBimResult.ScoreInfo[].class);
                    if (cursorQuery.isNull(columnIndexOrThrow11)) {
                        blob = null;
                        dbAssetCVInfo.similarityFeature = null;
                    } else {
                        blob = null;
                        dbAssetCVInfo.similarityFeature = cursorQuery.getBlob(columnIndexOrThrow11);
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow12)) {
                        blob = cursorQuery.getBlob(columnIndexOrThrow12);
                    }
                    this.LIZJ.getClass();
                    if (blob == null) {
                        fArr = null;
                    } else {
                        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.wrap(blob).asFloatBuffer();
                        fArr = new float[floatBufferAsFloatBuffer.limit()];
                        floatBufferAsFloatBuffer.get(fArr);
                    }
                    dbAssetCVInfo.c3Feature = fArr;
                    dbAssetCVInfo.similarityId = cursorQuery.getInt(columnIndexOrThrow13);
                    if (cursorQuery.isNull(columnIndexOrThrow14)) {
                        string7 = null;
                    } else {
                        string7 = cursorQuery.getString(columnIndexOrThrow14);
                    }
                    dbAssetCVInfo.peopleIds = (List) GsonProtectorUtils.fromJson(gson, string7, new TypeToken<List<Integer>>() { // from class: X.0893
                    }.getType());
                    dbAssetCVInfo.takenTime = cursorQuery.getLong(columnIndexOrThrow15);
                    arrayList.add(dbAssetCVInfo);
                }
                cursorQuery.close();
                roomSQLiteQueryAcquire.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQueryAcquire.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ypf] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yqD] */
    public C1877200yqB(final AppDatabase appDatabase) {
        this.LIZ = appDatabase;
        this.LIZIZ = new EntityInsertionAdapter<DbAssetCVInfo>(appDatabase) { // from class: X.0ypf
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "INSERT OR REPLACE INTO `DbAssetCVInfo` (`assetId`,`localPath`,`faceVerifyFeatures`,`reFrameInfos`,`isPorn`,`isLeader`,`momentTags`,`faceFeatures`,`totalScoreInfo`,`scoreInfos`,`similarityFeature`,`c3Feature`,`similarityId`,`peopleIds`,`takenTime`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, DbAssetCVInfo dbAssetCVInfo) {
                byte[] bArr;
                DbAssetCVInfo dbAssetCVInfo2 = dbAssetCVInfo;
                String str = dbAssetCVInfo2.assetId;
                if (str == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, str);
                }
                String str2 = dbAssetCVInfo2.localPath;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, str2);
                }
                float[][] fArr = dbAssetCVInfo2.faceVerifyFeatures;
                Gson gson = C1291060jan.LIZ;
                String json = GsonProtectorUtils.toJson(gson, fArr);
                if (json == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, json);
                }
                String json2 = GsonProtectorUtils.toJson(gson, dbAssetCVInfo2.reFrameInfos);
                if (json2 == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, json2);
                }
                supportSQLiteStatement.bindLong(5, dbAssetCVInfo2.isPorn ? 1L : 0L);
                supportSQLiteStatement.bindLong(6, dbAssetCVInfo2.isLeader ? 1L : 0L);
                String json3 = GsonProtectorUtils.toJson(gson, dbAssetCVInfo2.momentTags);
                if (json3 == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, json3);
                }
                String json4 = GsonProtectorUtils.toJson(gson, dbAssetCVInfo2.faceFeatures);
                if (json4 == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, json4);
                }
                String json5 = GsonProtectorUtils.toJson(gson, dbAssetCVInfo2.totalScoreInfo);
                if (json5 == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, json5);
                }
                String json6 = GsonProtectorUtils.toJson(gson, dbAssetCVInfo2.scoreInfos);
                if (json6 == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, json6);
                }
                byte[] bArr2 = dbAssetCVInfo2.similarityFeature;
                if (bArr2 == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindBlob(11, bArr2);
                }
                C1291060jan c1291060jan = this.LIZ.LIZJ;
                float[] fArr2 = dbAssetCVInfo2.c3Feature;
                c1291060jan.getClass();
                if (fArr2 == null) {
                    bArr = null;
                } else {
                    bArr = new byte[fArr2.length * 4];
                    ByteBuffer.wrap(bArr).asFloatBuffer().put(fArr2);
                }
                if (bArr == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindBlob(12, bArr);
                }
                supportSQLiteStatement.bindLong(13, dbAssetCVInfo2.similarityId);
                String json7 = GsonProtectorUtils.toJson(gson, dbAssetCVInfo2.peopleIds);
                if (json7 == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindString(14, json7);
                }
                supportSQLiteStatement.bindLong(15, dbAssetCVInfo2.takenTime);
            }
        };
        this.LIZLLL = new EntityDeletionOrUpdateAdapter<DbAssetCVInfo>(appDatabase) { // from class: X.0yqD
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM `DbAssetCVInfo` WHERE `assetId` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, DbAssetCVInfo dbAssetCVInfo) {
                String str = dbAssetCVInfo.assetId;
                if (str == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, str);
                }
            }
        };
        new SharedSQLiteStatement(appDatabase) { // from class: X.0yqF
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM DbAssetCVInfo";
            }
        };
    }

    @Override // X.InterfaceC1876790ypW
    public final List<Long> LIZ(List<DbAssetCVInfo> list) {
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            List<Long> listInsertAndReturnIdsList = insertAndReturnIdsList(list);
            this.LIZ.setTransactionSuccessful();
            return listInsertAndReturnIdsList;
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.InterfaceC1876790ypW
    public final void LIZIZ(DbAssetCVInfo... dbAssetCVInfoArr) {
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            handleMultiple(dbAssetCVInfoArr);
            this.LIZ.setTransactionSuccessful();
        } finally {
            this.LIZ.endTransaction();
        }
    }
}

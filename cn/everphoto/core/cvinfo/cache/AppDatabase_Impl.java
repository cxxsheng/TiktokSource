package cn.everphoto.core.cvinfo.cache;

import X.AbstractC1786270wTW;
import X.C1877200yqB;
import X.InterfaceC1786260wTV;
import X.InterfaceC1876790ypW;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class AppDatabase_Impl extends AppDatabase {
    public volatile C1877200yqB LIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // cn.everphoto.core.cvinfo.cache.AppDatabase
    public final InterfaceC1876790ypW LIZJ() {
        C1877200yqB c1877200yqB;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new C1877200yqB(this);
            }
            c1877200yqB = this.LIZ;
        }
        return c1877200yqB;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "DbAssetCVInfo", "DbMoment", "DbLocation");
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC1876790ypW.class, Collections.emptyList());
        map.put(InterfaceC1786260wTV.class, Collections.emptyList());
        map.put(AbstractC1786270wTW.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `DbAssetCVInfo`");
            writableDatabase.execSQL("DELETE FROM `DbMoment`");
            writableDatabase.execSQL("DELETE FROM `DbLocation`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public final List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0wTc
            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            {
                super(10000009);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `DbAssetCVInfo` (`assetId` TEXT NOT NULL, `localPath` TEXT, `faceVerifyFeatures` TEXT, `reFrameInfos` TEXT, `isPorn` INTEGER NOT NULL, `isLeader` INTEGER NOT NULL, `momentTags` TEXT, `faceFeatures` TEXT, `totalScoreInfo` TEXT, `scoreInfos` TEXT, `similarityFeature` BLOB, `c3Feature` BLOB, `similarityId` INTEGER NOT NULL, `peopleIds` TEXT, `takenTime` INTEGER NOT NULL, PRIMARY KEY(`assetId`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `DbMoment` (`momentId` TEXT NOT NULL, `type` TEXT, `title` TEXT, `effectId` TEXT, `extra` TEXT, `version` INTEGER NOT NULL, `materialIds` TEXT, `templateId` INTEGER NOT NULL, `momentSource` INTEGER NOT NULL, `coverResourcePath` TEXT, `coverWidth` INTEGER NOT NULL, `coverHeight` INTEGER NOT NULL, `coverOrientation` INTEGER NOT NULL, `coverReFrameInfos` TEXT, PRIMARY KEY(`momentId`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `DbLocation` (`uid` TEXT NOT NULL, `place` TEXT NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'fb7652811181331bf3bd2ec4d0a5ba6c')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `DbAssetCVInfo`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `DbMoment`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `DbLocation`");
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                this.LIZ.mDatabase = supportSQLiteDatabase;
                this.LIZ.internalInitInvalidationTracker(supportSQLiteDatabase);
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onOpen(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(15);
                map.put("assetId", new TableInfo.Column("assetId", "TEXT", true, 1, null, 1));
                map.put("localPath", new TableInfo.Column("localPath", "TEXT", false, 0, null, 1));
                map.put("faceVerifyFeatures", new TableInfo.Column("faceVerifyFeatures", "TEXT", false, 0, null, 1));
                map.put("reFrameInfos", new TableInfo.Column("reFrameInfos", "TEXT", false, 0, null, 1));
                map.put("isPorn", new TableInfo.Column("isPorn", "INTEGER", true, 0, null, 1));
                map.put("isLeader", new TableInfo.Column("isLeader", "INTEGER", true, 0, null, 1));
                map.put("momentTags", new TableInfo.Column("momentTags", "TEXT", false, 0, null, 1));
                map.put("faceFeatures", new TableInfo.Column("faceFeatures", "TEXT", false, 0, null, 1));
                map.put("totalScoreInfo", new TableInfo.Column("totalScoreInfo", "TEXT", false, 0, null, 1));
                map.put("scoreInfos", new TableInfo.Column("scoreInfos", "TEXT", false, 0, null, 1));
                map.put("similarityFeature", new TableInfo.Column("similarityFeature", "BLOB", false, 0, null, 1));
                map.put("c3Feature", new TableInfo.Column("c3Feature", "BLOB", false, 0, null, 1));
                map.put("similarityId", new TableInfo.Column("similarityId", "INTEGER", true, 0, null, 1));
                map.put("peopleIds", new TableInfo.Column("peopleIds", "TEXT", false, 0, null, 1));
                map.put("takenTime", new TableInfo.Column("takenTime", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("DbAssetCVInfo", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "DbAssetCVInfo");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DbAssetCVInfo(cn.everphoto.core.cvinfo.cache.DbAssetCVInfo).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(14);
                map2.put("momentId", new TableInfo.Column("momentId", "TEXT", true, 1, null, 1));
                map2.put("type", new TableInfo.Column("type", "TEXT", false, 0, null, 1));
                map2.put(MiPushMessage.KEY_TITLE, new TableInfo.Column(MiPushMessage.KEY_TITLE, "TEXT", false, 0, null, 1));
                map2.put("effectId", new TableInfo.Column("effectId", "TEXT", false, 0, null, 1));
                map2.put(MiPushMessage.KEY_EXTRA, new TableInfo.Column(MiPushMessage.KEY_EXTRA, "TEXT", false, 0, null, 1));
                map2.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
                map2.put("materialIds", new TableInfo.Column("materialIds", "TEXT", false, 0, null, 1));
                map2.put("templateId", new TableInfo.Column("templateId", "INTEGER", true, 0, null, 1));
                map2.put("momentSource", new TableInfo.Column("momentSource", "INTEGER", true, 0, null, 1));
                map2.put("coverResourcePath", new TableInfo.Column("coverResourcePath", "TEXT", false, 0, null, 1));
                map2.put("coverWidth", new TableInfo.Column("coverWidth", "INTEGER", true, 0, null, 1));
                map2.put("coverHeight", new TableInfo.Column("coverHeight", "INTEGER", true, 0, null, 1));
                map2.put("coverOrientation", new TableInfo.Column("coverOrientation", "INTEGER", true, 0, null, 1));
                map2.put("coverReFrameInfos", new TableInfo.Column("coverReFrameInfos", "TEXT", false, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("DbMoment", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "DbMoment");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("DbMoment(cn.everphoto.core.cvinfo.cache.DbMoment).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                HashMap map3 = new HashMap(2);
                map3.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map3.put("place", new TableInfo.Column("place", "TEXT", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("DbLocation", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "DbLocation");
                if (!tableInfo5.equals(tableInfo6)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("DbLocation(cn.everphoto.core.location.DbLocation).\n Expected:\n");
                    sb3.append(tableInfo5);
                    sb3.append("\n Found:\n");
                    sb3.append(tableInfo6);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb3));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "fb7652811181331bf3bd2ec4d0a5ba6c", "def0bef7c915b248466bc675a8c45168");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}

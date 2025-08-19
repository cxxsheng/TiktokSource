package cn.ever.cloud.android.persistence;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import cn.ever.cloud.android.persistence.dao.AlbumDao;
import cn.ever.cloud.android.persistence.dao.AlbumDao_Impl;
import cn.ever.cloud.android.persistence.dao.AssetDao;
import cn.ever.cloud.android.persistence.dao.AssetDao_Impl;
import cn.ever.cloud.android.persistence.dao.KeyValueDao;
import cn.ever.cloud.android.persistence.dao.KeyValueDao_Impl;
import cn.ever.cloud.android.persistence.dao.TodoAssetDao;
import cn.ever.cloud.android.persistence.dao.TodoAssetDao_Impl;
import cn.ever.cloud.android.persistence.dao.UploadTaskDao;
import cn.ever.cloud.android.persistence.dao.UploadTaskDao_Impl;
import cn.ever.cloud.android.persistence.dao.UserDao;
import cn.ever.cloud.android.persistence.dao.UserDao_Impl;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes30.dex */
public final class SdkDatabase_Impl extends SdkDatabase {
    public volatile AlbumDao _albumDao;
    public volatile AssetDao _assetDao;
    public volatile KeyValueDao _keyValueDao;
    public volatile TodoAssetDao _todoAssetDao;
    public volatile UploadTaskDao _uploadTaskDao;
    public volatile UserDao _userDao;

    @Override // cn.ever.cloud.android.persistence.SdkDatabase
    public AlbumDao albumDao() {
        AlbumDao albumDao;
        if (this._albumDao != null) {
            return this._albumDao;
        }
        synchronized (this) {
            if (this._albumDao == null) {
                this._albumDao = new AlbumDao_Impl(this);
            }
            albumDao = this._albumDao;
        }
        return albumDao;
    }

    @Override // cn.ever.cloud.android.persistence.SdkDatabase
    public AssetDao assetDao() {
        AssetDao assetDao;
        if (this._assetDao != null) {
            return this._assetDao;
        }
        synchronized (this) {
            if (this._assetDao == null) {
                this._assetDao = new AssetDao_Impl(this);
            }
            assetDao = this._assetDao;
        }
        return assetDao;
    }

    @Override // cn.ever.cloud.android.persistence.SdkDatabase
    public KeyValueDao keyValueDao() {
        KeyValueDao keyValueDao;
        if (this._keyValueDao != null) {
            return this._keyValueDao;
        }
        synchronized (this) {
            if (this._keyValueDao == null) {
                this._keyValueDao = new KeyValueDao_Impl(this);
            }
            keyValueDao = this._keyValueDao;
        }
        return keyValueDao;
    }

    @Override // cn.ever.cloud.android.persistence.SdkDatabase
    public TodoAssetDao todoAssetDao() {
        TodoAssetDao todoAssetDao;
        if (this._todoAssetDao != null) {
            return this._todoAssetDao;
        }
        synchronized (this) {
            if (this._todoAssetDao == null) {
                this._todoAssetDao = new TodoAssetDao_Impl(this);
            }
            todoAssetDao = this._todoAssetDao;
        }
        return todoAssetDao;
    }

    @Override // cn.ever.cloud.android.persistence.SdkDatabase
    public UploadTaskDao uploadTaskDao() {
        UploadTaskDao uploadTaskDao;
        if (this._uploadTaskDao != null) {
            return this._uploadTaskDao;
        }
        synchronized (this) {
            if (this._uploadTaskDao == null) {
                this._uploadTaskDao = new UploadTaskDao_Impl(this);
            }
            uploadTaskDao = this._uploadTaskDao;
        }
        return uploadTaskDao;
    }

    @Override // cn.ever.cloud.android.persistence.SdkDatabase
    public UserDao userDao() {
        UserDao userDao;
        if (this._userDao != null) {
            return this._userDao;
        }
        synchronized (this) {
            if (this._userDao == null) {
                this._userDao = new UserDao_Impl(this);
            }
            userDao = this._userDao;
        }
        return userDao;
    }

    @Override // androidx.room.RoomDatabase
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "LocalAsset", "CloudAsset", "Album", "AlbumAssetRelation", "KeyValue", "UploadTaskItem", "UserStorage", "ToDelAsset");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `LocalAsset`");
            writableDatabase.execSQL("DELETE FROM `CloudAsset`");
            writableDatabase.execSQL("DELETE FROM `Album`");
            writableDatabase.execSQL("DELETE FROM `AlbumAssetRelation`");
            writableDatabase.execSQL("DELETE FROM `KeyValue`");
            writableDatabase.execSQL("DELETE FROM `UploadTaskItem`");
            writableDatabase.execSQL("DELETE FROM `UserStorage`");
            writableDatabase.execSQL("DELETE FROM `ToDelAsset`");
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
    public SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(2) { // from class: cn.ever.cloud.android.persistence.SdkDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                List<RoomDatabase.Callback> list = SdkDatabase_Impl.this.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        SdkDatabase_Impl.this.mCallbacks.get(i).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `LocalAsset` (`media_id` INTEGER NOT NULL, `uri` TEXT, `path` TEXT, `taken_ms` INTEGER NOT NULL, `duration_ms` INTEGER, `mime` TEXT NOT NULL, `width` INTEGER NOT NULL, `height` INTEGER NOT NULL, `delete_on_upload_end` INTEGER NOT NULL, PRIMARY KEY(`media_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `CloudAsset` (`cloud_id` INTEGER NOT NULL, `md5` TEXT NOT NULL, `taken_ms` INTEGER NOT NULL, `duration_ms` INTEGER, `type` INTEGER NOT NULL, `sub_type` TEXT, `mime` TEXT NOT NULL, `width` INTEGER NOT NULL, `height` INTEGER NOT NULL, `status` INTEGER NOT NULL, `preview_url` TEXT, `thumbnail_url` TEXT, `key` TEXT, `size` INTEGER, PRIMARY KEY(`cloud_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Album` (`album_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `create_at` INTEGER NOT NULL, `update_at` INTEGER NOT NULL, `is_deleted` INTEGER NOT NULL, `cover_link` INTEGER, `cover_md5` TEXT, PRIMARY KEY(`album_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `AlbumAssetRelation` (`link_id` INTEGER NOT NULL, `album_id` INTEGER NOT NULL, `local_id` INTEGER NOT NULL, `cloud_id` INTEGER NOT NULL, `add_time` INTEGER NOT NULL, `taken_time` INTEGER NOT NULL, `status` INTEGER NOT NULL, PRIMARY KEY(`link_id`))");
                supportSQLiteDatabase.execSQL("CREATE  INDEX `QueryIndex` ON `AlbumAssetRelation` (`album_id`, `add_time`, `taken_time`)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `KeyValue` (`key` TEXT NOT NULL, `value` TEXT NOT NULL, PRIMARY KEY(`key`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `UploadTaskItem` (`id` INTEGER NOT NULL, `asset_id` TEXT NOT NULL, `path` TEXT, `uri` TEXT, `tag_id` INTEGER NOT NULL, `link_id` INTEGER NOT NULL, `item_key` TEXT NOT NULL, `group_id` INTEGER NOT NULL, `group_key` TEXT NOT NULL, `state` INTEGER NOT NULL, `cloud_id` INTEGER, `error_code` INTEGER, `error_message` TEXT, `pause_reason` INTEGER, `predefine_album_edit` INTEGER NOT NULL, `delete_on_upload_end` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE  INDEX `index_UploadTaskItem_state` ON `UploadTaskItem` (`state`)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `UserStorage` (`user_id` INTEGER NOT NULL, `quota` INTEGER NOT NULL, `usage` INTEGER NOT NULL, `media_num` INTEGER NOT NULL, PRIMARY KEY(`user_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ToDelAsset` (`asset_id` TEXT NOT NULL, `path` TEXT, `uri` TEXT, PRIMARY KEY(`asset_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd9a809c20ed9a409efe729a431ed696f')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `LocalAsset`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `CloudAsset`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Album`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `AlbumAssetRelation`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `KeyValue`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `UploadTaskItem`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `UserStorage`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `ToDelAsset`");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                SdkDatabase_Impl.this.mDatabase = supportSQLiteDatabase;
                SdkDatabase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
                List<RoomDatabase.Callback> list = SdkDatabase_Impl.this.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        SdkDatabase_Impl.this.mCallbacks.get(i).onOpen(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void validateMigration(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(9);
                map.put("media_id", new TableInfo.Column("media_id", "INTEGER", true, 1));
                map.put("uri", new TableInfo.Column("uri", "TEXT", false, 0));
                map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, new TableInfo.Column(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "TEXT", false, 0));
                map.put("taken_ms", new TableInfo.Column("taken_ms", "INTEGER", true, 0));
                map.put("duration_ms", new TableInfo.Column("duration_ms", "INTEGER", false, 0));
                map.put("mime", new TableInfo.Column("mime", "TEXT", true, 0));
                map.put("width", new TableInfo.Column("width", "INTEGER", true, 0));
                map.put("height", new TableInfo.Column("height", "INTEGER", true, 0));
                map.put("delete_on_upload_end", new TableInfo.Column("delete_on_upload_end", "INTEGER", true, 0));
                TableInfo tableInfo = new TableInfo("LocalAsset", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "LocalAsset");
                if (tableInfo.equals(tableInfo2)) {
                    HashMap map2 = new HashMap(14);
                    map2.put("cloud_id", new TableInfo.Column("cloud_id", "INTEGER", true, 1));
                    map2.put("md5", new TableInfo.Column("md5", "TEXT", true, 0));
                    map2.put("taken_ms", new TableInfo.Column("taken_ms", "INTEGER", true, 0));
                    map2.put("duration_ms", new TableInfo.Column("duration_ms", "INTEGER", false, 0));
                    map2.put("type", new TableInfo.Column("type", "INTEGER", true, 0));
                    map2.put("sub_type", new TableInfo.Column("sub_type", "TEXT", false, 0));
                    map2.put("mime", new TableInfo.Column("mime", "TEXT", true, 0));
                    map2.put("width", new TableInfo.Column("width", "INTEGER", true, 0));
                    map2.put("height", new TableInfo.Column("height", "INTEGER", true, 0));
                    map2.put("status", new TableInfo.Column("status", "INTEGER", true, 0));
                    map2.put("preview_url", new TableInfo.Column("preview_url", "TEXT", false, 0));
                    map2.put("thumbnail_url", new TableInfo.Column("thumbnail_url", "TEXT", false, 0));
                    map2.put("key", new TableInfo.Column("key", "TEXT", false, 0));
                    map2.put("size", new TableInfo.Column("size", "INTEGER", false, 0));
                    TableInfo tableInfo3 = new TableInfo("CloudAsset", map2, new HashSet(0), new HashSet(0));
                    TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "CloudAsset");
                    if (tableInfo3.equals(tableInfo4)) {
                        HashMap map3 = new HashMap(7);
                        map3.put("album_id", new TableInfo.Column("album_id", "INTEGER", true, 1));
                        map3.put("name", new TableInfo.Column("name", "TEXT", true, 0));
                        map3.put("create_at", new TableInfo.Column("create_at", "INTEGER", true, 0));
                        map3.put("update_at", new TableInfo.Column("update_at", "INTEGER", true, 0));
                        map3.put("is_deleted", new TableInfo.Column("is_deleted", "INTEGER", true, 0));
                        map3.put("cover_link", new TableInfo.Column("cover_link", "INTEGER", false, 0));
                        map3.put("cover_md5", new TableInfo.Column("cover_md5", "TEXT", false, 0));
                        TableInfo tableInfo5 = new TableInfo("Album", map3, new HashSet(0), new HashSet(0));
                        TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "Album");
                        if (tableInfo5.equals(tableInfo6)) {
                            HashMap map4 = new HashMap(7);
                            map4.put("link_id", new TableInfo.Column("link_id", "INTEGER", true, 1));
                            map4.put("album_id", new TableInfo.Column("album_id", "INTEGER", true, 0));
                            map4.put("local_id", new TableInfo.Column("local_id", "INTEGER", true, 0));
                            map4.put("cloud_id", new TableInfo.Column("cloud_id", "INTEGER", true, 0));
                            map4.put("add_time", new TableInfo.Column("add_time", "INTEGER", true, 0));
                            map4.put("taken_time", new TableInfo.Column("taken_time", "INTEGER", true, 0));
                            map4.put("status", new TableInfo.Column("status", "INTEGER", true, 0));
                            HashSet hashSet = new HashSet(0);
                            HashSet hashSet2 = new HashSet(1);
                            hashSet2.add(new TableInfo.Index("QueryIndex", false, Arrays.asList("album_id", "add_time", "taken_time")));
                            TableInfo tableInfo7 = new TableInfo("AlbumAssetRelation", map4, hashSet, hashSet2);
                            TableInfo tableInfo8 = TableInfo.read(supportSQLiteDatabase, "AlbumAssetRelation");
                            if (tableInfo7.equals(tableInfo8)) {
                                HashMap map5 = new HashMap(2);
                                map5.put("key", new TableInfo.Column("key", "TEXT", true, 1));
                                map5.put("value", new TableInfo.Column("value", "TEXT", true, 0));
                                TableInfo tableInfo9 = new TableInfo("KeyValue", map5, new HashSet(0), new HashSet(0));
                                TableInfo tableInfo10 = TableInfo.read(supportSQLiteDatabase, "KeyValue");
                                if (tableInfo9.equals(tableInfo10)) {
                                    HashMap map6 = new HashMap(16);
                                    map6.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
                                    map6.put("asset_id", new TableInfo.Column("asset_id", "TEXT", true, 0));
                                    map6.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, new TableInfo.Column(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "TEXT", false, 0));
                                    map6.put("uri", new TableInfo.Column("uri", "TEXT", false, 0));
                                    map6.put("tag_id", new TableInfo.Column("tag_id", "INTEGER", true, 0));
                                    map6.put("link_id", new TableInfo.Column("link_id", "INTEGER", true, 0));
                                    map6.put("item_key", new TableInfo.Column("item_key", "TEXT", true, 0));
                                    map6.put("group_id", new TableInfo.Column("group_id", "INTEGER", true, 0));
                                    map6.put("group_key", new TableInfo.Column("group_key", "TEXT", true, 0));
                                    map6.put("state", new TableInfo.Column("state", "INTEGER", true, 0));
                                    map6.put("cloud_id", new TableInfo.Column("cloud_id", "INTEGER", false, 0));
                                    map6.put("error_code", new TableInfo.Column("error_code", "INTEGER", false, 0));
                                    map6.put(PushMessageHelper.ERROR_MESSAGE, new TableInfo.Column(PushMessageHelper.ERROR_MESSAGE, "TEXT", false, 0));
                                    map6.put("pause_reason", new TableInfo.Column("pause_reason", "INTEGER", false, 0));
                                    map6.put("predefine_album_edit", new TableInfo.Column("predefine_album_edit", "INTEGER", true, 0));
                                    map6.put("delete_on_upload_end", new TableInfo.Column("delete_on_upload_end", "INTEGER", true, 0));
                                    HashSet hashSet3 = new HashSet(0);
                                    HashSet hashSet4 = new HashSet(1);
                                    hashSet4.add(new TableInfo.Index("index_UploadTaskItem_state", false, Arrays.asList("state")));
                                    TableInfo tableInfo11 = new TableInfo("UploadTaskItem", map6, hashSet3, hashSet4);
                                    TableInfo tableInfo12 = TableInfo.read(supportSQLiteDatabase, "UploadTaskItem");
                                    if (tableInfo11.equals(tableInfo12)) {
                                        HashMap map7 = new HashMap(4);
                                        map7.put("user_id", new TableInfo.Column("user_id", "INTEGER", true, 1));
                                        map7.put("quota", new TableInfo.Column("quota", "INTEGER", true, 0));
                                        map7.put("usage", new TableInfo.Column("usage", "INTEGER", true, 0));
                                        map7.put("media_num", new TableInfo.Column("media_num", "INTEGER", true, 0));
                                        TableInfo tableInfo13 = new TableInfo("UserStorage", map7, new HashSet(0), new HashSet(0));
                                        TableInfo tableInfo14 = TableInfo.read(supportSQLiteDatabase, "UserStorage");
                                        if (tableInfo13.equals(tableInfo14)) {
                                            HashMap map8 = new HashMap(3);
                                            map8.put("asset_id", new TableInfo.Column("asset_id", "TEXT", true, 1));
                                            map8.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, new TableInfo.Column(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "TEXT", false, 0));
                                            map8.put("uri", new TableInfo.Column("uri", "TEXT", false, 0));
                                            TableInfo tableInfo15 = new TableInfo("ToDelAsset", map8, new HashSet(0), new HashSet(0));
                                            TableInfo tableInfo16 = TableInfo.read(supportSQLiteDatabase, "ToDelAsset");
                                            if (tableInfo15.equals(tableInfo16)) {
                                                return;
                                            }
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Migration didn't properly handle ToDelAsset(cn.ever.cloud.android.persistence.table.DbToDelAsset).\n Expected:\n");
                                            sb.append(tableInfo15);
                                            sb.append("\n Found:\n");
                                            sb.append(tableInfo16);
                                            throw new IllegalStateException(StringBuilderCache.release(sb));
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("Migration didn't properly handle UserStorage(cn.ever.cloud.android.persistence.table.DbUserStorage).\n Expected:\n");
                                        sb2.append(tableInfo13);
                                        sb2.append("\n Found:\n");
                                        sb2.append(tableInfo14);
                                        throw new IllegalStateException(StringBuilderCache.release(sb2));
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("Migration didn't properly handle UploadTaskItem(cn.ever.cloud.android.persistence.table.DbUploadTaskItem).\n Expected:\n");
                                    sb3.append(tableInfo11);
                                    sb3.append("\n Found:\n");
                                    sb3.append(tableInfo12);
                                    throw new IllegalStateException(StringBuilderCache.release(sb3));
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("Migration didn't properly handle KeyValue(cn.ever.cloud.android.persistence.table.DbKeyValue).\n Expected:\n");
                                sb4.append(tableInfo9);
                                sb4.append("\n Found:\n");
                                sb4.append(tableInfo10);
                                throw new IllegalStateException(StringBuilderCache.release(sb4));
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Migration didn't properly handle AlbumAssetRelation(cn.ever.cloud.android.persistence.table.DbAlbumAssetRelation).\n Expected:\n");
                            sb5.append(tableInfo7);
                            sb5.append("\n Found:\n");
                            sb5.append(tableInfo8);
                            throw new IllegalStateException(StringBuilderCache.release(sb5));
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("Migration didn't properly handle Album(cn.ever.cloud.android.persistence.table.DbAlbum).\n Expected:\n");
                        sb6.append(tableInfo5);
                        sb6.append("\n Found:\n");
                        sb6.append(tableInfo6);
                        throw new IllegalStateException(StringBuilderCache.release(sb6));
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Migration didn't properly handle CloudAsset(cn.ever.cloud.android.persistence.table.DbCloudAsset).\n Expected:\n");
                    sb7.append(tableInfo3);
                    sb7.append("\n Found:\n");
                    sb7.append(tableInfo4);
                    throw new IllegalStateException(StringBuilderCache.release(sb7));
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("Migration didn't properly handle LocalAsset(cn.ever.cloud.android.persistence.table.DbLocalAsset).\n Expected:\n");
                sb8.append(tableInfo);
                sb8.append("\n Found:\n");
                sb8.append(tableInfo2);
                throw new IllegalStateException(StringBuilderCache.release(sb8));
            }
        }, "d9a809c20ed9a409efe729a431ed696f", "4fc7c0de0b77f73d712acbfe97c72644");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}

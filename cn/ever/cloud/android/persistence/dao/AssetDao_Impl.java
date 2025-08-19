package cn.ever.cloud.android.persistence.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import cn.ever.cloud.android.persistence.table.DbAlbumAssetRelation;
import cn.ever.cloud.android.persistence.table.DbCloudAsset;
import cn.ever.cloud.android.persistence.table.DbLocalAsset;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public final class AssetDao_Impl implements AssetDao {
    public final RoomDatabase __db;
    public final EntityDeletionOrUpdateAdapter __deletionAdapterOfDbAlbumAssetRelation;
    public final EntityInsertionAdapter __insertionAdapterOfDbAlbumAssetRelation;
    public final EntityInsertionAdapter __insertionAdapterOfDbCloudAsset;
    public final EntityInsertionAdapter __insertionAdapterOfDbLocalAsset;

    public AssetDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfDbCloudAsset = new EntityInsertionAdapter<DbCloudAsset>(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.AssetDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `CloudAsset`(`cloud_id`,`md5`,`taken_ms`,`duration_ms`,`type`,`sub_type`,`mime`,`width`,`height`,`status`,`preview_url`,`thumbnail_url`,`key`,`size`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DbCloudAsset dbCloudAsset) {
                supportSQLiteStatement.bindLong(1, dbCloudAsset.getCloudId());
                if (dbCloudAsset.getMd5() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, dbCloudAsset.getMd5());
                }
                supportSQLiteStatement.bindLong(3, dbCloudAsset.getTakenMs());
                if (dbCloudAsset.getDurationMs() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindLong(4, dbCloudAsset.getDurationMs().longValue());
                }
                supportSQLiteStatement.bindLong(5, dbCloudAsset.getType());
                if (dbCloudAsset.getSubType() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, dbCloudAsset.getSubType());
                }
                if (dbCloudAsset.getMime() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, dbCloudAsset.getMime());
                }
                supportSQLiteStatement.bindLong(8, dbCloudAsset.getWidth());
                supportSQLiteStatement.bindLong(9, dbCloudAsset.getHeight());
                supportSQLiteStatement.bindLong(10, dbCloudAsset.getStatus());
                if (dbCloudAsset.getPreviewUrl() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, dbCloudAsset.getPreviewUrl());
                }
                if (dbCloudAsset.getThumbnailUrl() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, dbCloudAsset.getThumbnailUrl());
                }
                if (dbCloudAsset.getKey() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, dbCloudAsset.getKey());
                }
                if (dbCloudAsset.getSize() == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindLong(14, dbCloudAsset.getSize().longValue());
                }
            }
        };
        this.__insertionAdapterOfDbLocalAsset = new EntityInsertionAdapter<DbLocalAsset>(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.AssetDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `LocalAsset`(`media_id`,`uri`,`path`,`taken_ms`,`duration_ms`,`mime`,`width`,`height`,`delete_on_upload_end`) VALUES (?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DbLocalAsset dbLocalAsset) {
                supportSQLiteStatement.bindLong(1, dbLocalAsset.getMediaId());
                if (dbLocalAsset.getUri() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, dbLocalAsset.getUri());
                }
                if (dbLocalAsset.getPath() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, dbLocalAsset.getPath());
                }
                supportSQLiteStatement.bindLong(4, dbLocalAsset.getTakenMs());
                if (dbLocalAsset.getDurationMs() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindLong(5, dbLocalAsset.getDurationMs().longValue());
                }
                if (dbLocalAsset.getMime() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, dbLocalAsset.getMime());
                }
                supportSQLiteStatement.bindLong(7, dbLocalAsset.getWidth());
                supportSQLiteStatement.bindLong(8, dbLocalAsset.getHeight());
                supportSQLiteStatement.bindLong(9, dbLocalAsset.getDeleteOnEnd() ? 1L : 0L);
            }
        };
        this.__insertionAdapterOfDbAlbumAssetRelation = new EntityInsertionAdapter<DbAlbumAssetRelation>(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.AssetDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `AlbumAssetRelation`(`link_id`,`album_id`,`local_id`,`cloud_id`,`add_time`,`taken_time`,`status`) VALUES (?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DbAlbumAssetRelation dbAlbumAssetRelation) {
                supportSQLiteStatement.bindLong(1, dbAlbumAssetRelation.getLinkId());
                supportSQLiteStatement.bindLong(2, dbAlbumAssetRelation.getAlbumId());
                supportSQLiteStatement.bindLong(3, dbAlbumAssetRelation.getLocalId());
                supportSQLiteStatement.bindLong(4, dbAlbumAssetRelation.getCloudId());
                supportSQLiteStatement.bindLong(5, dbAlbumAssetRelation.getAddTime());
                supportSQLiteStatement.bindLong(6, dbAlbumAssetRelation.getTakenTime());
                supportSQLiteStatement.bindLong(7, dbAlbumAssetRelation.getStatus());
            }
        };
        this.__deletionAdapterOfDbAlbumAssetRelation = new EntityDeletionOrUpdateAdapter<DbAlbumAssetRelation>(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.AssetDao_Impl.4
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `AlbumAssetRelation` WHERE `link_id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DbAlbumAssetRelation dbAlbumAssetRelation) {
                supportSQLiteStatement.bindLong(1, dbAlbumAssetRelation.getLinkId());
            }
        };
    }

    @Override // cn.ever.cloud.android.persistence.dao.AssetDao
    public void deleteAlbumAssetRelations(List<DbAlbumAssetRelation> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfDbAlbumAssetRelation.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.AssetDao
    public List<Long> upsertAlbumAssetRelation(List<DbAlbumAssetRelation> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            List<Long> listInsertAndReturnIdsList = this.__insertionAdapterOfDbAlbumAssetRelation.insertAndReturnIdsList(list);
            this.__db.setTransactionSuccessful();
            return listInsertAndReturnIdsList;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.AssetDao
    public List<Long> upsertCloudAsset(List<DbCloudAsset> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            List<Long> listInsertAndReturnIdsList = this.__insertionAdapterOfDbCloudAsset.insertAndReturnIdsList(list);
            this.__db.setTransactionSuccessful();
            return listInsertAndReturnIdsList;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.AssetDao
    public List<Long> upsertLocalAsset(List<DbLocalAsset> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            List<Long> listInsertAndReturnIdsList = this.__insertionAdapterOfDbLocalAsset.insertAndReturnIdsList(list);
            this.__db.setTransactionSuccessful();
            return listInsertAndReturnIdsList;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.AssetDao
    public List<DbAlbumAssetRelation> getAlbumAssetRelation(long j) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM AlbumAssetRelation WHERE album_id = ? ORDER BY add_time DESC, taken_time DESC, link_id ASC", 1);
        roomSQLiteQueryAcquire.bindLong(1, j);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "link_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "album_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "local_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cloud_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "add_time");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taken_time");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new DbAlbumAssetRelation(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3), cursorQuery.getLong(columnIndexOrThrow4), cursorQuery.getLong(columnIndexOrThrow5), cursorQuery.getLong(columnIndexOrThrow6), cursorQuery.getInt(columnIndexOrThrow7)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.AssetDao
    public List<DbAlbumAssetRelation> getAlbumAssetRelationsByCloudIds(List<Long> list) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM AlbumAssetRelation WHERE cloud_id IN (");
        int size = list.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i = 1;
        for (Long l : list) {
            if (l == null) {
                roomSQLiteQueryAcquire.bindNull(i);
            } else {
                roomSQLiteQueryAcquire.bindLong(i, l.longValue());
            }
            i++;
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "link_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "album_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "local_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cloud_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "add_time");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taken_time");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new DbAlbumAssetRelation(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3), cursorQuery.getLong(columnIndexOrThrow4), cursorQuery.getLong(columnIndexOrThrow5), cursorQuery.getLong(columnIndexOrThrow6), cursorQuery.getInt(columnIndexOrThrow7)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.AssetDao
    public List<DbAlbumAssetRelation> getAlbumAssetRelationsByLinkIds(List<Long> list) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM AlbumAssetRelation WHERE link_id IN (");
        int size = list.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i = 1;
        for (Long l : list) {
            if (l == null) {
                roomSQLiteQueryAcquire.bindNull(i);
            } else {
                roomSQLiteQueryAcquire.bindLong(i, l.longValue());
            }
            i++;
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "link_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "album_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "local_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cloud_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "add_time");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taken_time");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new DbAlbumAssetRelation(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3), cursorQuery.getLong(columnIndexOrThrow4), cursorQuery.getLong(columnIndexOrThrow5), cursorQuery.getLong(columnIndexOrThrow6), cursorQuery.getInt(columnIndexOrThrow7)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.AssetDao
    public List<DbLocalAsset> getLocalAssets(List<Long> list) {
        Long lValueOf;
        boolean z;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM LocalAsset WHERE media_id in (");
        int size = list.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i = 1;
        for (Long l : list) {
            if (l == null) {
                roomSQLiteQueryAcquire.bindNull(i);
            } else {
                roomSQLiteQueryAcquire.bindLong(i, l.longValue());
            }
            i++;
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "media_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uri");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taken_ms");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "duration_ms");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mime");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "width");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "height");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_on_upload_end");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                long j = cursorQuery.getLong(columnIndexOrThrow);
                String string = cursorQuery.getString(columnIndexOrThrow2);
                String string2 = cursorQuery.getString(columnIndexOrThrow3);
                long j2 = cursorQuery.getLong(columnIndexOrThrow4);
                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow5));
                }
                String string3 = cursorQuery.getString(columnIndexOrThrow6);
                int i2 = cursorQuery.getInt(columnIndexOrThrow7);
                int i3 = cursorQuery.getInt(columnIndexOrThrow8);
                if (cursorQuery.getInt(columnIndexOrThrow9) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new DbLocalAsset(j, string, string2, j2, lValueOf, string3, i2, i3, z));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.AssetDao
    public List<DbCloudAsset> getCloudAssets(List<Long> list) throws Throwable {
        Long lValueOf;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM CloudAsset WHERE cloud_id in (");
        int size = list.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i = 1;
        for (Long l : list) {
            if (l == null) {
                roomSQLiteQueryAcquire.bindNull(i);
            } else {
                roomSQLiteQueryAcquire.bindLong(i, l.longValue());
            }
            i++;
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cloud_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "md5");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taken_ms");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "duration_ms");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sub_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mime");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "width");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "height");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "preview_url");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "thumbnail_url");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "size");
            try {
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    long j = cursorQuery.getLong(columnIndexOrThrow);
                    String string = cursorQuery.getString(columnIndexOrThrow2);
                    long j2 = cursorQuery.getLong(columnIndexOrThrow3);
                    Long lValueOf2 = null;
                    if (cursorQuery.isNull(columnIndexOrThrow4)) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow4));
                    }
                    int i2 = cursorQuery.getInt(columnIndexOrThrow5);
                    String string2 = cursorQuery.getString(columnIndexOrThrow6);
                    String string3 = cursorQuery.getString(columnIndexOrThrow7);
                    int i3 = cursorQuery.getInt(columnIndexOrThrow8);
                    int i4 = cursorQuery.getInt(columnIndexOrThrow9);
                    int i5 = cursorQuery.getInt(columnIndexOrThrow10);
                    String string4 = cursorQuery.getString(columnIndexOrThrow11);
                    String string5 = cursorQuery.getString(columnIndexOrThrow12);
                    String string6 = cursorQuery.getString(columnIndexOrThrow13);
                    if (!cursorQuery.isNull(columnIndexOrThrow14)) {
                        lValueOf2 = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow14));
                    }
                    arrayList.add(new DbCloudAsset(j, string, j2, lValueOf, i2, string2, string3, i3, i4, i5, string4, string5, string6, lValueOf2));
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

    @Override // cn.ever.cloud.android.persistence.dao.AssetDao
    public List<DbAlbumAssetRelation> getAlbumAssetRelations(long j, long j2, long j3, long j4, int i) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM AlbumAssetRelation WHERE (album_id = ? AND add_time = ? AND taken_time = ? AND link_id > ?) OR (album_id = ? AND add_time = ? AND taken_time < ?) OR (album_id = ? AND add_time < ?) ORDER BY add_time DESC, taken_time DESC, link_id ASC LIMIT ?", 10);
        roomSQLiteQueryAcquire.bindLong(1, j);
        roomSQLiteQueryAcquire.bindLong(2, j2);
        roomSQLiteQueryAcquire.bindLong(3, j3);
        roomSQLiteQueryAcquire.bindLong(4, j4);
        roomSQLiteQueryAcquire.bindLong(5, j);
        roomSQLiteQueryAcquire.bindLong(6, j2);
        roomSQLiteQueryAcquire.bindLong(7, j3);
        roomSQLiteQueryAcquire.bindLong(8, j);
        roomSQLiteQueryAcquire.bindLong(9, j2);
        roomSQLiteQueryAcquire.bindLong(10, i);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "link_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "album_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "local_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cloud_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "add_time");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taken_time");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new DbAlbumAssetRelation(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3), cursorQuery.getLong(columnIndexOrThrow4), cursorQuery.getLong(columnIndexOrThrow5), cursorQuery.getLong(columnIndexOrThrow6), cursorQuery.getInt(columnIndexOrThrow7)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }
}

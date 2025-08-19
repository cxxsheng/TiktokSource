package cn.ever.cloud.android.persistence.dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import cn.ever.cloud.android.persistence.table.DbAlbum;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public final class AlbumDao_Impl implements AlbumDao {
    public final RoomDatabase __db;
    public final EntityInsertionAdapter __insertionAdapterOfDbAlbum;
    public final SharedSQLiteStatement __preparedStmtOfUpdateAlbumCover;

    @Override // cn.ever.cloud.android.persistence.dao.AlbumDao
    public List<DbAlbum> getAlbums() {
        boolean z;
        Long lValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Album", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "album_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_at");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_at");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_deleted");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cover_link");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cover_md5");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                long j = cursorQuery.getLong(columnIndexOrThrow);
                String string = cursorQuery.getString(columnIndexOrThrow2);
                long j2 = cursorQuery.getLong(columnIndexOrThrow3);
                long j3 = cursorQuery.getLong(columnIndexOrThrow4);
                if (cursorQuery.getInt(columnIndexOrThrow5) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow6));
                }
                arrayList.add(new DbAlbum(j, string, j2, j3, z, lValueOf, cursorQuery.getString(columnIndexOrThrow7)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public AlbumDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfDbAlbum = new EntityInsertionAdapter<DbAlbum>(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.AlbumDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `Album`(`album_id`,`name`,`create_at`,`update_at`,`is_deleted`,`cover_link`,`cover_md5`) VALUES (?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DbAlbum dbAlbum) {
                supportSQLiteStatement.bindLong(1, dbAlbum.getAlbumId());
                if (dbAlbum.getName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, dbAlbum.getName());
                }
                supportSQLiteStatement.bindLong(3, dbAlbum.getCreateAt());
                supportSQLiteStatement.bindLong(4, dbAlbum.getUpdateAt());
                supportSQLiteStatement.bindLong(5, dbAlbum.isDeleted() ? 1L : 0L);
                if (dbAlbum.getCoverLink() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindLong(6, dbAlbum.getCoverLink().longValue());
                }
                if (dbAlbum.getCoverMd5() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, dbAlbum.getCoverMd5());
                }
            }
        };
        this.__preparedStmtOfUpdateAlbumCover = new SharedSQLiteStatement(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.AlbumDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE Album SET cover_link= ? WHERE album_id = ?";
            }
        };
    }

    @Override // cn.ever.cloud.android.persistence.dao.AlbumDao
    public List<Long> upsertAlbums(List<DbAlbum> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            List<Long> listInsertAndReturnIdsList = this.__insertionAdapterOfDbAlbum.insertAndReturnIdsList(list);
            this.__db.setTransactionSuccessful();
            return listInsertAndReturnIdsList;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.AlbumDao
    public DbAlbum getAlbum(long j) {
        boolean z;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Album WHERE album_id = ?", 1);
        roomSQLiteQueryAcquire.bindLong(1, j);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "album_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_at");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_at");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_deleted");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cover_link");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cover_md5");
            DbAlbum dbAlbum = null;
            Long lValueOf = null;
            if (cursorQuery.moveToFirst()) {
                long j2 = cursorQuery.getLong(columnIndexOrThrow);
                String string = cursorQuery.getString(columnIndexOrThrow2);
                long j3 = cursorQuery.getLong(columnIndexOrThrow3);
                long j4 = cursorQuery.getLong(columnIndexOrThrow4);
                if (cursorQuery.getInt(columnIndexOrThrow5) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!cursorQuery.isNull(columnIndexOrThrow6)) {
                    lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow6));
                }
                dbAlbum = new DbAlbum(j2, string, j3, j4, z, lValueOf, cursorQuery.getString(columnIndexOrThrow7));
            }
            return dbAlbum;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.AlbumDao
    public List<DbAlbum> getAlbums(List<Long> list) {
        boolean z;
        Long lValueOf;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM ALBUM WHERE album_id IN (");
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
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "album_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_at");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_at");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_deleted");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cover_link");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cover_md5");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                long j = cursorQuery.getLong(columnIndexOrThrow);
                String string = cursorQuery.getString(columnIndexOrThrow2);
                long j2 = cursorQuery.getLong(columnIndexOrThrow3);
                long j3 = cursorQuery.getLong(columnIndexOrThrow4);
                if (cursorQuery.getInt(columnIndexOrThrow5) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow6));
                }
                arrayList.add(new DbAlbum(j, string, j2, j3, z, lValueOf, cursorQuery.getString(columnIndexOrThrow7)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.AlbumDao
    public int updateAlbumCover(long j, long j2) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateAlbumCover.acquire();
        supportSQLiteStatementAcquire.bindLong(1, j2);
        supportSQLiteStatementAcquire.bindLong(2, j);
        this.__db.beginTransaction();
        try {
            int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAlbumCover.release(supportSQLiteStatementAcquire);
        }
    }
}

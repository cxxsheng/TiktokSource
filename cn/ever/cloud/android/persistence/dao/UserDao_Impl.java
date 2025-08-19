package cn.ever.cloud.android.persistence.dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import cn.ever.cloud.android.persistence.table.DbUserStorage;

/* loaded from: classes30.dex */
public final class UserDao_Impl implements UserDao {
    public final RoomDatabase __db;
    public final EntityInsertionAdapter __insertionAdapterOfDbUserStorage;

    @Override // cn.ever.cloud.android.persistence.dao.UserDao
    public DbUserStorage getUserStorage() {
        DbUserStorage dbUserStorage;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM UserStorage", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "user_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "quota");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "usage");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "media_num");
            if (cursorQuery.moveToFirst()) {
                dbUserStorage = new DbUserStorage(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3), cursorQuery.getLong(columnIndexOrThrow4));
            } else {
                dbUserStorage = null;
            }
            return dbUserStorage;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public UserDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfDbUserStorage = new EntityInsertionAdapter<DbUserStorage>(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.UserDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `UserStorage`(`user_id`,`quota`,`usage`,`media_num`) VALUES (?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DbUserStorage dbUserStorage) {
                supportSQLiteStatement.bindLong(1, dbUserStorage.getUserId());
                supportSQLiteStatement.bindLong(2, dbUserStorage.getQuota());
                supportSQLiteStatement.bindLong(3, dbUserStorage.getUsage());
                supportSQLiteStatement.bindLong(4, dbUserStorage.getMediaNum());
            }
        };
    }

    @Override // cn.ever.cloud.android.persistence.dao.UserDao
    public long upsertUserStorage(DbUserStorage dbUserStorage) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long jInsertAndReturnId = this.__insertionAdapterOfDbUserStorage.insertAndReturnId(dbUserStorage);
            this.__db.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.__db.endTransaction();
        }
    }
}

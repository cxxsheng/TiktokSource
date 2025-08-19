package cn.ever.cloud.android.persistence.dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import cn.ever.cloud.android.persistence.table.DbKeyValue;

/* loaded from: classes30.dex */
public final class KeyValueDao_Impl implements KeyValueDao {
    public final RoomDatabase __db;
    public final EntityInsertionAdapter __insertionAdapterOfDbKeyValue;

    public KeyValueDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfDbKeyValue = new EntityInsertionAdapter<DbKeyValue>(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.KeyValueDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `KeyValue`(`key`,`value`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DbKeyValue dbKeyValue) {
                if (dbKeyValue.getKey() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, dbKeyValue.getKey());
                }
                if (dbKeyValue.getValue() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, dbKeyValue.getValue());
                }
            }
        };
    }

    @Override // cn.ever.cloud.android.persistence.dao.KeyValueDao
    public long upsert(DbKeyValue dbKeyValue) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long jInsertAndReturnId = this.__insertionAdapterOfDbKeyValue.insertAndReturnId(dbKeyValue);
            this.__db.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.KeyValueDao
    public DbKeyValue query(String str) {
        DbKeyValue dbKeyValue;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM KeyValue WHERE `key`=?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "value");
            if (cursorQuery.moveToFirst()) {
                dbKeyValue = new DbKeyValue(cursorQuery.getString(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2));
            } else {
                dbKeyValue = null;
            }
            return dbKeyValue;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }
}

package cn.ever.cloud.android.persistence.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import cn.ever.cloud.android.persistence.table.DbToDelAsset;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public final class TodoAssetDao_Impl implements TodoAssetDao {
    public final RoomDatabase __db;
    public final EntityDeletionOrUpdateAdapter __deletionAdapterOfDbToDelAsset;
    public final EntityInsertionAdapter __insertionAdapterOfDbToDelAsset;

    @Override // cn.ever.cloud.android.persistence.dao.TodoAssetDao
    public List<DbToDelAsset> get() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ToDelAsset", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "asset_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uri");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new DbToDelAsset(cursorQuery.getString(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getString(columnIndexOrThrow3)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public TodoAssetDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfDbToDelAsset = new EntityInsertionAdapter<DbToDelAsset>(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.TodoAssetDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `ToDelAsset`(`asset_id`,`path`,`uri`) VALUES (?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DbToDelAsset dbToDelAsset) {
                if (dbToDelAsset.getAssetId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, dbToDelAsset.getAssetId());
                }
                if (dbToDelAsset.getPath() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, dbToDelAsset.getPath());
                }
                if (dbToDelAsset.getUri() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, dbToDelAsset.getUri());
                }
            }
        };
        this.__deletionAdapterOfDbToDelAsset = new EntityDeletionOrUpdateAdapter<DbToDelAsset>(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.TodoAssetDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `ToDelAsset` WHERE `asset_id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DbToDelAsset dbToDelAsset) {
                if (dbToDelAsset.getAssetId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, dbToDelAsset.getAssetId());
                }
            }
        };
    }

    @Override // cn.ever.cloud.android.persistence.dao.TodoAssetDao
    public void delete(DbToDelAsset[] dbToDelAssetArr) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfDbToDelAsset.handleMultiple(dbToDelAssetArr);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.TodoAssetDao
    public void insert(DbToDelAsset dbToDelAsset) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfDbToDelAsset.insert((EntityInsertionAdapter) dbToDelAsset);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}

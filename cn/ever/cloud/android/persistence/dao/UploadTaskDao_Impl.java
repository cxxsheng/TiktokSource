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
import cn.ever.cloud.android.persistence.table.DbUploadTaskItem;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes30.dex */
public final class UploadTaskDao_Impl implements UploadTaskDao {
    public final RoomDatabase __db;
    public final EntityInsertionAdapter __insertionAdapterOfDbUploadTaskItem;
    public final SharedSQLiteStatement __preparedStmtOfUpdateStateAndRelativeExtras;

    public UploadTaskDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfDbUploadTaskItem = new EntityInsertionAdapter<DbUploadTaskItem>(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.UploadTaskDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `UploadTaskItem`(`id`,`asset_id`,`path`,`uri`,`tag_id`,`link_id`,`item_key`,`group_id`,`group_key`,`state`,`cloud_id`,`error_code`,`error_message`,`pause_reason`,`predefine_album_edit`,`delete_on_upload_end`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DbUploadTaskItem dbUploadTaskItem) {
                supportSQLiteStatement.bindLong(1, dbUploadTaskItem.getId());
                if (dbUploadTaskItem.getAssetId() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, dbUploadTaskItem.getAssetId());
                }
                if (dbUploadTaskItem.getPath() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, dbUploadTaskItem.getPath());
                }
                if (dbUploadTaskItem.getUri() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, dbUploadTaskItem.getUri());
                }
                supportSQLiteStatement.bindLong(5, dbUploadTaskItem.getTagId());
                supportSQLiteStatement.bindLong(6, dbUploadTaskItem.getLinkId());
                if (dbUploadTaskItem.getItemKey() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, dbUploadTaskItem.getItemKey());
                }
                supportSQLiteStatement.bindLong(8, dbUploadTaskItem.getGroupId());
                if (dbUploadTaskItem.getGroupKey() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, dbUploadTaskItem.getGroupKey());
                }
                supportSQLiteStatement.bindLong(10, dbUploadTaskItem.getState());
                if (dbUploadTaskItem.getCloudId() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindLong(11, dbUploadTaskItem.getCloudId().longValue());
                }
                if (dbUploadTaskItem.getErrorCode() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindLong(12, dbUploadTaskItem.getErrorCode().intValue());
                }
                if (dbUploadTaskItem.getErrorMessage() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, dbUploadTaskItem.getErrorMessage());
                }
                if (dbUploadTaskItem.getPauseReason() == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindLong(14, dbUploadTaskItem.getPauseReason().intValue());
                }
                supportSQLiteStatement.bindLong(15, dbUploadTaskItem.getPredefineAlbumEdit() ? 1L : 0L);
                supportSQLiteStatement.bindLong(16, dbUploadTaskItem.getDeleteOnEnd() ? 1L : 0L);
            }
        };
        this.__preparedStmtOfUpdateStateAndRelativeExtras = new SharedSQLiteStatement(roomDatabase) { // from class: cn.ever.cloud.android.persistence.dao.UploadTaskDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE UploadTaskItem SET state=?, error_code=?, error_message=?, pause_reason=? WHERE id=?";
            }
        };
    }

    @Override // cn.ever.cloud.android.persistence.dao.UploadTaskDao
    public List<Long> batchInsert(List<DbUploadTaskItem> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            List<Long> listInsertAndReturnIdsList = this.__insertionAdapterOfDbUploadTaskItem.insertAndReturnIdsList(list);
            this.__db.setTransactionSuccessful();
            return listInsertAndReturnIdsList;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.UploadTaskDao
    public DbUploadTaskItem queryTaskItem(long j) throws Throwable {
        Long lValueOf;
        Integer numValueOf;
        boolean z;
        boolean z2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM UploadTaskItem WHERE id=?", 1);
        roomSQLiteQueryAcquire.bindLong(1, j);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "asset_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uri");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tag_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "link_id");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "item_key");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "group_id");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "group_key");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cloud_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "error_code");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushMessageHelper.ERROR_MESSAGE);
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pause_reason");
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "predefine_album_edit");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_on_upload_end");
                DbUploadTaskItem dbUploadTaskItem = null;
                Integer numValueOf2 = null;
                if (cursorQuery.moveToFirst()) {
                    long j2 = cursorQuery.getLong(columnIndexOrThrow);
                    String string = cursorQuery.getString(columnIndexOrThrow2);
                    String string2 = cursorQuery.getString(columnIndexOrThrow3);
                    String string3 = cursorQuery.getString(columnIndexOrThrow4);
                    long j3 = cursorQuery.getLong(columnIndexOrThrow5);
                    long j4 = cursorQuery.getLong(columnIndexOrThrow6);
                    String string4 = cursorQuery.getString(columnIndexOrThrow7);
                    long j5 = cursorQuery.getLong(columnIndexOrThrow8);
                    String string5 = cursorQuery.getString(columnIndexOrThrow9);
                    int i = cursorQuery.getInt(columnIndexOrThrow10);
                    if (cursorQuery.isNull(columnIndexOrThrow11)) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow11));
                    }
                    if (cursorQuery.isNull(columnIndexOrThrow12)) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12));
                    }
                    String string6 = cursorQuery.getString(columnIndexOrThrow13);
                    if (!cursorQuery.isNull(columnIndexOrThrow14)) {
                        numValueOf2 = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow14));
                    }
                    Integer num = numValueOf2;
                    if (cursorQuery.getInt(columnIndexOrThrow15) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (cursorQuery.getInt(columnIndexOrThrow16) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dbUploadTaskItem = new DbUploadTaskItem(j2, string, string2, string3, j3, j4, string4, j5, string5, i, lValueOf, numValueOf, string6, num, z, z2);
                }
                cursorQuery.close();
                roomSQLiteQueryAcquire.release();
                return dbUploadTaskItem;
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

    @Override // cn.ever.cloud.android.persistence.dao.UploadTaskDao
    public List<DbUploadTaskItem> queryTasksByState(List<Integer> list) throws Throwable {
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        Long lValueOf;
        Integer numValueOf;
        boolean z;
        boolean z2;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM UploadTaskItem WHERE state in (");
        int size = list.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        Iterator<Integer> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            if (it.next() == null) {
                roomSQLiteQueryAcquire.bindNull(i);
            } else {
                roomSQLiteQueryAcquire.bindLong(i, r0.intValue());
            }
            i++;
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "asset_id");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uri");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tag_id");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "link_id");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "item_key");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "group_id");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "group_key");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cloud_id");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "error_code");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushMessageHelper.ERROR_MESSAGE);
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pause_reason");
        } catch (Throwable th) {
            th = th;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "predefine_album_edit");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_on_upload_end");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                long j = cursorQuery.getLong(columnIndexOrThrow);
                String string = cursorQuery.getString(columnIndexOrThrow2);
                String string2 = cursorQuery.getString(columnIndexOrThrow3);
                String string3 = cursorQuery.getString(columnIndexOrThrow4);
                long j2 = cursorQuery.getLong(columnIndexOrThrow5);
                long j3 = cursorQuery.getLong(columnIndexOrThrow6);
                String string4 = cursorQuery.getString(columnIndexOrThrow7);
                long j4 = cursorQuery.getLong(columnIndexOrThrow8);
                String string5 = cursorQuery.getString(columnIndexOrThrow9);
                int i2 = cursorQuery.getInt(columnIndexOrThrow10);
                Integer numValueOf2 = null;
                if (cursorQuery.isNull(columnIndexOrThrow11)) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow11));
                }
                if (cursorQuery.isNull(columnIndexOrThrow12)) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12));
                }
                String string6 = cursorQuery.getString(columnIndexOrThrow13);
                if (!cursorQuery.isNull(columnIndexOrThrow14)) {
                    numValueOf2 = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow14));
                }
                if (cursorQuery.getInt(columnIndexOrThrow15) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (cursorQuery.getInt(columnIndexOrThrow16) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList.add(new DbUploadTaskItem(j, string, string2, string3, j2, j3, string4, j4, string5, i2, lValueOf, numValueOf, string6, numValueOf2, z, z2));
            }
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // cn.ever.cloud.android.persistence.dao.UploadTaskDao
    public void updateStateAndRelativeExtras(long j, int i, Integer num, String str, Integer num2) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateStateAndRelativeExtras.acquire();
        supportSQLiteStatementAcquire.bindLong(1, i);
        if (num == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindLong(2, num.intValue());
        }
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(3);
        } else {
            supportSQLiteStatementAcquire.bindString(3, str);
        }
        if (num2 == null) {
            supportSQLiteStatementAcquire.bindNull(4);
        } else {
            supportSQLiteStatementAcquire.bindLong(4, num2.intValue());
        }
        supportSQLiteStatementAcquire.bindLong(5, j);
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateStateAndRelativeExtras.release(supportSQLiteStatementAcquire);
        }
    }
}

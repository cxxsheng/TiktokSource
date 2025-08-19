package com.bytedance.android.ec.store.db;

import X.C1785390wS6;
import X.C1785430wSA;
import X.InterfaceC602420NdF;
import X.InterfaceC615550NyQ;
import android.database.Cursor;
import androidx.room.DatabaseConfiguration;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.RoomSQLiteQuery;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class StoreDatabase_Impl extends StoreDatabase {
    public volatile C1785430wSA LIZ;
    public volatile C1785390wS6 LIZIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wS6] */
    @Override // com.bytedance.android.ec.store.db.StoreDatabase
    public final InterfaceC602420NdF LIZJ() {
        C1785390wS6 c1785390wS6;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new InterfaceC602420NdF(this) { // from class: X.0wS6
                    public final RoomDatabase LIZ;
                    public final C1785400wS7 LIZIZ;
                    public final C1785410wS8 LIZJ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wS7] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wS8] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1785420wS9>(this) { // from class: X.0wS7
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `shop_marquee_close` (`id`,`user_id`,`sec_shop_id`,`date`,`close_times`) VALUES (nullif(?, 0),?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1785420wS9 c1785420wS9) {
                                C1785420wS9 c1785420wS92 = c1785420wS9;
                                supportSQLiteStatement.bindLong(1, c1785420wS92.LIZ);
                                String str = c1785420wS92.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                String str2 = c1785420wS92.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                String str3 = c1785420wS92.LIZLLL;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                if (c1785420wS92.LJ == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindLong(5, r0.intValue());
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C1785420wS9>(this) { // from class: X.0wS8
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `shop_marquee_close` SET `id` = ?,`user_id` = ?,`sec_shop_id` = ?,`date` = ?,`close_times` = ? WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1785420wS9 c1785420wS9) {
                                C1785420wS9 c1785420wS92 = c1785420wS9;
                                supportSQLiteStatement.bindLong(1, c1785420wS92.LIZ);
                                String str = c1785420wS92.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                String str2 = c1785420wS92.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                String str3 = c1785420wS92.LIZLLL;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                if (c1785420wS92.LJ == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindLong(5, r0.intValue());
                                }
                                supportSQLiteStatement.bindLong(6, c1785420wS92.LIZ);
                            }
                        };
                    }

                    @Override // X.InterfaceC602420NdF
                    public final long LIZ(C1785420wS9 c1785420wS9) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c1785420wS9);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC602420NdF
                    public final int LIZIZ(C1785420wS9 c1785420wS9) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int iHandle = handle(c1785420wS9);
                            this.LIZ.setTransactionSuccessful();
                            return iHandle;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC602420NdF
                    public final List<C1785420wS9> LIZJ(String str, String str2, String str3) {
                        String string;
                        String string2;
                        String string3;
                        Integer numValueOf;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM shop_marquee_close WHERE user_id = ? and sec_shop_id = ? and date = ?", 3);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str2);
                        }
                        if (str3 == null) {
                            roomSQLiteQueryAcquire.bindNull(3);
                        } else {
                            roomSQLiteQueryAcquire.bindString(3, str3);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "user_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sec_shop_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "date");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "close_times");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                long j = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow5));
                                }
                                arrayList.add(new C1785420wS9(string, numValueOf, j, string2, string3));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785390wS6 = this.LIZIZ;
        }
        return c1785390wS6;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSA] */
    @Override // com.bytedance.android.ec.store.db.StoreDatabase
    public final InterfaceC615550NyQ LIZLLL() {
        C1785430wSA c1785430wSA;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new InterfaceC615550NyQ(this) { // from class: X.0wSA
                    public final RoomDatabase LIZ;
                    public final C1785440wSB LIZIZ;
                    public final C1785450wSC LIZJ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSB] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wSC] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C619780OCn>(this) { // from class: X.0wSB
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `store_float_layout` (`id`,`component_name`,`user_id`,`scope_key`,`action`,`time`,`count`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C619780OCn c619780OCn) {
                                C619780OCn c619780OCn2 = c619780OCn;
                                supportSQLiteStatement.bindLong(1, c619780OCn2.LIZ);
                                String str = c619780OCn2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                String str2 = c619780OCn2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                String str3 = c619780OCn2.LIZLLL;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                supportSQLiteStatement.bindLong(5, c619780OCn2.LJ);
                                String str4 = c619780OCn2.LJFF;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str4);
                                }
                                supportSQLiteStatement.bindLong(7, c619780OCn2.LJI);
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C619780OCn>(this) { // from class: X.0wSC
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `store_float_layout` SET `id` = ?,`component_name` = ?,`user_id` = ?,`scope_key` = ?,`action` = ?,`time` = ?,`count` = ? WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C619780OCn c619780OCn) {
                                C619780OCn c619780OCn2 = c619780OCn;
                                supportSQLiteStatement.bindLong(1, c619780OCn2.LIZ);
                                String str = c619780OCn2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                String str2 = c619780OCn2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                String str3 = c619780OCn2.LIZLLL;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                supportSQLiteStatement.bindLong(5, c619780OCn2.LJ);
                                String str4 = c619780OCn2.LJFF;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str4);
                                }
                                supportSQLiteStatement.bindLong(7, c619780OCn2.LJI);
                                supportSQLiteStatement.bindLong(8, c619780OCn2.LIZ);
                            }
                        };
                    }

                    @Override // X.InterfaceC615550NyQ
                    public final long LIZIZ(C619780OCn c619780OCn) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c619780OCn);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC615550NyQ
                    public final int LIZJ(C619780OCn c619780OCn) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int iHandle = handle(c619780OCn);
                            this.LIZ.setTransactionSuccessful();
                            return iHandle;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC615550NyQ
                    public final List<C619780OCn> LIZ(String str, String str2, String str3) {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM store_float_layout WHERE component_name = ? and user_id = ? and time = ?", 3);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str2);
                        }
                        if (str3 == null) {
                            roomSQLiteQueryAcquire.bindNull(3);
                        } else {
                            roomSQLiteQueryAcquire.bindString(3, str3);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_name");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "user_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "scope_key");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "action");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "count");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                long j = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                int i = cursorQuery.getInt(columnIndexOrThrow5);
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                arrayList.add(new C619780OCn(i, string, string2, j, string3, string4, cursorQuery.getInt(columnIndexOrThrow7)));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785430wSA = this.LIZ;
        }
        return c1785430wSA;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "store_float_layout", "shop_marquee_close");
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC615550NyQ.class, Collections.emptyList());
        map.put(InterfaceC602420NdF.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `store_float_layout`");
            writableDatabase.execSQL("DELETE FROM `shop_marquee_close`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0w9m
            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            {
                super(11);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `store_float_layout` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `component_name` TEXT NOT NULL, `user_id` TEXT, `scope_key` TEXT, `action` INTEGER NOT NULL, `time` TEXT, `count` INTEGER NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `shop_marquee_close` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `user_id` TEXT, `sec_shop_id` TEXT, `date` TEXT, `close_times` INTEGER)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '51f67c621a9fe768e918c77012a7b9f8')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `store_float_layout`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `shop_marquee_close`");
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
                HashMap map = new HashMap(7);
                map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map.put("component_name", new TableInfo.Column("component_name", "TEXT", true, 0, null, 1));
                map.put("user_id", new TableInfo.Column("user_id", "TEXT", false, 0, null, 1));
                map.put("scope_key", new TableInfo.Column("scope_key", "TEXT", false, 0, null, 1));
                map.put("action", new TableInfo.Column("action", "INTEGER", true, 0, null, 1));
                map.put("time", new TableInfo.Column("time", "TEXT", false, 0, null, 1));
                map.put("count", new TableInfo.Column("count", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("store_float_layout", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "store_float_layout");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("store_float_layout(com.bytedance.android.ec.store.db.entity.StoreFloatLayoutEntity).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(5);
                map2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map2.put("user_id", new TableInfo.Column("user_id", "TEXT", false, 0, null, 1));
                map2.put("sec_shop_id", new TableInfo.Column("sec_shop_id", "TEXT", false, 0, null, 1));
                map2.put("date", new TableInfo.Column("date", "TEXT", false, 0, null, 1));
                map2.put("close_times", new TableInfo.Column("close_times", "INTEGER", false, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("shop_marquee_close", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "shop_marquee_close");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("shop_marquee_close(com.bytedance.android.ec.store.db.entity.ShopMarqueeCloseEntity).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "51f67c621a9fe768e918c77012a7b9f8", "8e9a4baec0ffe9fdeeac3deac06581ed");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}

package com.bytedance.android.livesdk.i18n.db;

import X.C0UZP;
import X.C1785730wSe;
import X.C1785750wSg;
import X.InterfaceC773680UGl;
import android.database.Cursor;
import androidx.room.DatabaseConfiguration;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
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
public final class I18nDatabase_Impl extends I18nDatabase {
    public volatile C1785750wSg LIZ;
    public volatile C1785730wSe LIZIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSe] */
    @Override // com.bytedance.android.livesdk.i18n.db.I18nDatabase
    public final InterfaceC773680UGl LIZJ() {
        C1785730wSe c1785730wSe;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new InterfaceC773680UGl(this) { // from class: X.0wSe
                    public final RoomDatabase LIZ;
                    public final C1785740wSf LIZIZ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSf] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C0UZS>(this) { // from class: X.0wSf
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `information` (`key`,`value`) VALUES (?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C0UZS c0uzs) {
                                C0UZS c0uzs2 = c0uzs;
                                String str = c0uzs2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c0uzs2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                            }
                        };
                    }

                    @Override // X.InterfaceC773680UGl
                    public final void LIZ(C0UZS c0uzs) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1785740wSf) c0uzs);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC773680UGl
                    public final C0UZS get(String str) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM information WHERE `key` = ?", 1);
                        roomSQLiteQueryAcquire.bindString(1, str);
                        this.LIZ.assertNotSuspendingTransaction();
                        C0UZS c0uzs = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "value");
                            if (cursorQuery.moveToFirst()) {
                                C0UZS c0uzs2 = new C0UZS();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    c0uzs2.LIZ = null;
                                } else {
                                    c0uzs2.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    c0uzs2.LIZIZ = null;
                                } else {
                                    c0uzs2.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                c0uzs = c0uzs2;
                            }
                            return c0uzs;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785730wSe = this.LIZIZ;
        }
        return c1785730wSe;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSg] */
    @Override // com.bytedance.android.livesdk.i18n.db.I18nDatabase
    public final C0UZP LIZLLL() {
        C1785750wSg c1785750wSg;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new C0UZP(this) { // from class: X.0wSg
                    public final RoomDatabase LIZ;
                    public final C1785760wSh LIZIZ;
                    public final C1785770wSi LIZJ;

                    @Override // X.C0UZP
                    public final void empty() {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        this.LIZ.beginTransaction();
                        try {
                            supportSQLiteStatementAcquire.executeUpdateDelete();
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                            release(supportSQLiteStatementAcquire);
                        }
                    }

                    @Override // X.C0UZP
                    public final List<C0UZR> getAll() {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM translation", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "value");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C0UZR c0uzr = new C0UZR();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    c0uzr.LIZ = null;
                                } else {
                                    c0uzr.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    c0uzr.LIZIZ = null;
                                } else {
                                    c0uzr.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                arrayList.add(c0uzr);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSh] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wSi] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C0UZR>(this) { // from class: X.0wSh
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `translation` (`key`,`value`) VALUES (?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C0UZR c0uzr) {
                                C0UZR c0uzr2 = c0uzr;
                                String str = c0uzr2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c0uzr2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                            }
                        };
                        this.LIZJ = new SharedSQLiteStatement(this) { // from class: X.0wSi
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM translation";
                            }
                        };
                    }

                    @Override // X.C0UZP
                    public final void insert(List<C0UZR> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((Iterable) list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1785750wSg = this.LIZ;
        }
        return c1785750wSg;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "translation", "information");
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(C0UZP.class, Collections.emptyList());
        map.put(InterfaceC773680UGl.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `translation`");
            writableDatabase.execSQL("DELETE FROM `information`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0w98
            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            {
                super(1);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `translation` (`key` TEXT NOT NULL, `value` TEXT, PRIMARY KEY(`key`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `information` (`key` TEXT NOT NULL, `value` TEXT, PRIMARY KEY(`key`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'db08c04e8a10c6c1ddb9d9ab384c2f17')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `translation`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `information`");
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
                HashMap map = new HashMap(2);
                map.put("key", new TableInfo.Column("key", "TEXT", true, 1, null, 1));
                map.put("value", new TableInfo.Column("value", "TEXT", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("translation", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "translation");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("translation(com.bytedance.android.livesdk.i18n.db.I18nTranslation).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(2);
                map2.put("key", new TableInfo.Column("key", "TEXT", true, 1, null, 1));
                map2.put("value", new TableInfo.Column("value", "TEXT", false, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("information", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "information");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("information(com.bytedance.android.livesdk.i18n.db.I18nInformation).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "db08c04e8a10c6c1ddb9d9ab384c2f17", "e3af7f9b450df7204a5f65d0fd2a1eaa");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}

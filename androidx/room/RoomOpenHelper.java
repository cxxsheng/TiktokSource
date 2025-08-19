package androidx.room;

import android.database.Cursor;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class RoomOpenHelper extends SupportSQLiteOpenHelper.Callback {
    public DatabaseConfiguration mConfiguration;
    public final Delegate mDelegate;
    public final String mIdentityHash;
    public final String mLegacyHash;

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public void onConfigure(SupportSQLiteDatabase supportSQLiteDatabase) {
        super.onConfigure(supportSQLiteDatabase);
    }

    public static abstract class Delegate {
        public final int version;

        public abstract void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase);

        public abstract void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase);

        public abstract void onCreate(SupportSQLiteDatabase supportSQLiteDatabase);

        public abstract void onOpen(SupportSQLiteDatabase supportSQLiteDatabase);

        public void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        public void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        public Delegate(int i) {
            this.version = i;
        }

        public ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
            validateMigration(supportSQLiteDatabase);
            return new ValidationResult(true, null);
        }

        public void validateMigration(SupportSQLiteDatabase supportSQLiteDatabase) {
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    private void createMasterTableIfNotExists(SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
        super.onOpen(supportSQLiteDatabase);
        checkIdentity(supportSQLiteDatabase);
        this.mDelegate.onOpen(supportSQLiteDatabase);
        this.mConfiguration = null;
    }

    public static boolean hasEmptySchema(SupportSQLiteDatabase supportSQLiteDatabase) {
        Cursor cursorQuery = supportSQLiteDatabase.query("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (cursorQuery.moveToFirst()) {
                if (cursorQuery.getInt(0) == 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            cursorQuery.close();
        }
    }

    public static boolean hasRoomMasterTable(SupportSQLiteDatabase supportSQLiteDatabase) {
        Cursor cursorQuery = supportSQLiteDatabase.query("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (cursorQuery.moveToFirst()) {
                if (cursorQuery.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            cursorQuery.close();
        }
    }

    private void updateIdentity(SupportSQLiteDatabase supportSQLiteDatabase) {
        createMasterTableIfNotExists(supportSQLiteDatabase);
        String str = this.mIdentityHash;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '");
        sb.append(str);
        sb.append("')");
        supportSQLiteDatabase.execSQL(StringBuilderCache.release(sb));
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
        boolean zHasEmptySchema = hasEmptySchema(supportSQLiteDatabase);
        this.mDelegate.createAllTables(supportSQLiteDatabase);
        if (!zHasEmptySchema) {
            ValidationResult validationResultOnValidateSchema = this.mDelegate.onValidateSchema(supportSQLiteDatabase);
            if (!validationResultOnValidateSchema.isValid) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Pre-packaged database has an invalid schema: ");
                sb.append(validationResultOnValidateSchema.expectedFoundMsg);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
        updateIdentity(supportSQLiteDatabase);
        this.mDelegate.onCreate(supportSQLiteDatabase);
    }

    private void checkIdentity(SupportSQLiteDatabase supportSQLiteDatabase) {
        String string;
        if (hasRoomMasterTable(supportSQLiteDatabase)) {
            Cursor cursorQuery = supportSQLiteDatabase.query(new SimpleSQLiteQuery("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
            try {
                if (cursorQuery.moveToFirst()) {
                    string = cursorQuery.getString(0);
                } else {
                    string = null;
                }
                cursorQuery.close();
                if (!this.mIdentityHash.equals(string) && !this.mLegacyHash.equals(string)) {
                    throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                }
                return;
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        ValidationResult validationResultOnValidateSchema = this.mDelegate.onValidateSchema(supportSQLiteDatabase);
        if (validationResultOnValidateSchema.isValid) {
            this.mDelegate.onPostMigrate(supportSQLiteDatabase);
            updateIdentity(supportSQLiteDatabase);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Pre-packaged database has an invalid schema: ");
            sb.append(validationResultOnValidateSchema.expectedFoundMsg);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public static class ValidationResult {
        public final String expectedFoundMsg;
        public final boolean isValid;

        public ValidationResult(boolean z, String str) {
            this.isValid = z;
            this.expectedFoundMsg = str;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public void onDowngrade(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
        onUpgrade(supportSQLiteDatabase, i, i2);
    }

    public RoomOpenHelper(DatabaseConfiguration databaseConfiguration, Delegate delegate, String str) {
        this(databaseConfiguration, delegate, "", str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        if (r4 != 0) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac A[EDGE_INSN: B:53:0x00ac->B:42:0x00ac BREAK  A[LOOP:1: B:15:0x0033->B:28:0x0065], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onUpgrade(androidx.sqlite.db.SupportSQLiteDatabase r9, int r10, int r11) {
        /*
            r8 = this;
            androidx.room.DatabaseConfiguration r0 = r8.mConfiguration
            if (r0 == 0) goto Lac
            X.0wVe r5 = r0.migrationContainer
            r5.getClass()
            if (r10 != r11) goto L2a
            java.util.List r4 = java.util.Collections.emptyList()
            if (r4 == 0) goto Lac
        L11:
            androidx.room.RoomOpenHelper$Delegate r0 = r8.mDelegate
            r0.onPreMigrate(r9)
            java.util.Iterator r1 = r4.iterator()
        L1a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L81
            java.lang.Object r0 = r1.next()
            androidx.room.migration.Migration r0 = (androidx.room.migration.Migration) r0
            r0.migrate(r9)
            goto L1a
        L2a:
            if (r11 <= r10) goto L7f
            r7 = 1
        L2d:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r6 = r10
        L33:
            if (r7 == 0) goto L7c
            if (r6 >= r11) goto L11
        L37:
            java.util.HashMap<java.lang.Integer, java.util.TreeMap<java.lang.Integer, androidx.room.migration.Migration>> r1 = r5.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            java.lang.Object r3 = r1.get(r0)
            java.util.TreeMap r3 = (java.util.TreeMap) r3
            if (r3 == 0) goto Lac
            if (r7 == 0) goto L77
            java.util.NavigableSet r0 = r3.descendingKeySet()
        L4b:
            java.util.Iterator r2 = r0.iterator()
        L4f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r2.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
            if (r7 == 0) goto L72
            if (r1 > r11) goto L4f
            if (r1 <= r6) goto L4f
        L65:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r3.get(r0)
            r4.add(r0)
            r6 = r1
            goto L33
        L72:
            if (r1 < r11) goto L4f
            if (r1 >= r6) goto L4f
            goto L65
        L77:
            java.util.Set r0 = r3.keySet()
            goto L4b
        L7c:
            if (r6 <= r11) goto L11
            goto L37
        L7f:
            r7 = 0
            goto L2d
        L81:
            androidx.room.RoomOpenHelper$Delegate r0 = r8.mDelegate
            androidx.room.RoomOpenHelper$ValidationResult r3 = r0.onValidateSchema(r9)
            boolean r0 = r3.isValid
            if (r0 == 0) goto L94
            androidx.room.RoomOpenHelper$Delegate r0 = r8.mDelegate
            r0.onPostMigrate(r9)
            r8.updateIdentity(r9)
            return
        L94:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Migration didn't properly handle: "
            r1.append(r0)
            java.lang.String r0 = r3.expectedFoundMsg
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        Lac:
            androidx.room.DatabaseConfiguration r0 = r8.mConfiguration
            if (r0 == 0) goto Lc1
            boolean r0 = r0.isMigrationRequired(r10, r11)
            if (r0 != 0) goto Lc1
            androidx.room.RoomOpenHelper$Delegate r0 = r8.mDelegate
            r0.dropAllTables(r9)
            androidx.room.RoomOpenHelper$Delegate r0 = r8.mDelegate
            r0.createAllTables(r9)
            return
        Lc1:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "A migration from "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = " to "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomOpenHelper.onUpgrade(androidx.sqlite.db.SupportSQLiteDatabase, int, int):void");
    }

    public RoomOpenHelper(DatabaseConfiguration databaseConfiguration, Delegate delegate, String str, String str2) {
        super(delegate.version);
        this.mConfiguration = databaseConfiguration;
        this.mDelegate = delegate;
        this.mIdentityHash = str;
        this.mLegacyHash = str2;
    }
}

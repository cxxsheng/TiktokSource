package androidx.room;

import X.AbstractC1787540wVZ;
import X.C1787590wVe;
import android.content.Context;
import android.content.Intent;
import androidx.room.RoomDatabase;
import androidx.room.migration.AutoMigrationSpec;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes30.dex */
public class DatabaseConfiguration {
    public final boolean allowDestructiveMigrationOnDowngrade;
    public final boolean allowMainThreadQueries;
    public final List<AutoMigrationSpec> autoMigrationSpecs;
    public final List<RoomDatabase.Callback> callbacks;
    public final Context context;
    public final String copyFromAssetPath;
    public final File copyFromFile;
    public final Callable<InputStream> copyFromInputStream;
    public final RoomDatabase.JournalMode journalMode;
    public final Set<Integer> mMigrationNotRequiredFrom;
    public final C1787590wVe migrationContainer;
    public final boolean multiInstanceInvalidation;
    public final Intent multiInstanceInvalidationServiceIntent;
    public final String name;
    public final AbstractC1787540wVZ prepackagedDatabaseCallback;
    public final Executor queryExecutor;
    public final boolean requireMigration;
    public final SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory;
    public final Executor transactionExecutor;
    public final List<Object> typeConverters;

    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory factory, C1787590wVe c1787590wVe, List<RoomDatabase.Callback> list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set<Integer> set, String str2, File file, Callable<InputStream> callable, AbstractC1787540wVZ abstractC1787540wVZ, List<Object> list2, List<AutoMigrationSpec> list3) {
        List<AutoMigrationSpec> list4 = list3;
        List<Object> list5 = list2;
        this.sqliteOpenHelperFactory = factory;
        this.context = context;
        this.name = str;
        this.migrationContainer = c1787590wVe;
        this.callbacks = list;
        this.allowMainThreadQueries = z;
        this.journalMode = journalMode;
        this.queryExecutor = executor;
        this.transactionExecutor = executor2;
        this.multiInstanceInvalidationServiceIntent = intent;
        this.multiInstanceInvalidation = intent != null;
        this.requireMigration = z2;
        this.allowDestructiveMigrationOnDowngrade = z3;
        this.mMigrationNotRequiredFrom = set;
        this.copyFromAssetPath = str2;
        this.copyFromFile = file;
        this.copyFromInputStream = callable;
        this.typeConverters = list5 == null ? Collections.emptyList() : list5;
        this.autoMigrationSpecs = list4 == null ? Collections.emptyList() : list4;
    }

    public boolean isMigrationRequiredFrom(int i) {
        return isMigrationRequired(i, i + 1);
    }

    public boolean isMigrationRequired(int i, int i2) {
        if ((i <= i2 || !this.allowDestructiveMigrationOnDowngrade) && this.requireMigration) {
            Set<Integer> set = this.mMigrationNotRequiredFrom;
            if (set == null || !set.contains(Integer.valueOf(i))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory factory, C1787590wVe c1787590wVe, List<RoomDatabase.Callback> list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, boolean z2, Set<Integer> set) {
        this(context, str, factory, c1787590wVe, list, z, journalMode, executor, executor, false, z2, false, set, (String) null, (File) null, (Callable<InputStream>) null, (AbstractC1787540wVZ) null, (List<Object>) null, (List<AutoMigrationSpec>) null);
    }

    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory factory, C1787590wVe c1787590wVe, List<RoomDatabase.Callback> list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z2, boolean z3, boolean z4, Set<Integer> set) {
        this(context, str, factory, c1787590wVe, list, z, journalMode, executor, executor2, z2, z3, z4, set, (String) null, (File) null, (Callable<InputStream>) null, (AbstractC1787540wVZ) null, (List<Object>) null, (List<AutoMigrationSpec>) null);
    }

    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory factory, C1787590wVe c1787590wVe, List<RoomDatabase.Callback> list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z2, boolean z3, boolean z4, Set<Integer> set, String str2, File file) {
        this(context, str, factory, c1787590wVe, list, z, journalMode, executor, executor2, z2, z3, z4, set, str2, file, (Callable<InputStream>) null, (AbstractC1787540wVZ) null, (List<Object>) null, (List<AutoMigrationSpec>) null);
    }

    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory factory, C1787590wVe c1787590wVe, List<RoomDatabase.Callback> list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z2, boolean z3, boolean z4, Set<Integer> set, String str2, File file, Callable<InputStream> callable) {
        this(context, str, factory, c1787590wVe, list, z, journalMode, executor, executor2, z2, z3, z4, set, str2, file, callable, (AbstractC1787540wVZ) null, (List<Object>) null, (List<AutoMigrationSpec>) null);
    }

    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory factory, C1787590wVe c1787590wVe, List<RoomDatabase.Callback> list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z2, boolean z3, boolean z4, Set<Integer> set, String str2, File file, Callable<InputStream> callable, AbstractC1787540wVZ abstractC1787540wVZ) {
        this(context, str, factory, c1787590wVe, list, z, journalMode, executor, executor2, z2, z3, z4, set, str2, file, callable, abstractC1787540wVZ, (List<Object>) null, (List<AutoMigrationSpec>) null);
    }

    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory factory, C1787590wVe c1787590wVe, List<RoomDatabase.Callback> list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z2, boolean z3, boolean z4, Set<Integer> set, String str2, File file, Callable<InputStream> callable, AbstractC1787540wVZ abstractC1787540wVZ, List<Object> list2) {
        this(context, str, factory, c1787590wVe, list, z, journalMode, executor, executor2, z2, z3, z4, set, str2, file, callable, abstractC1787540wVZ, list2, (List<AutoMigrationSpec>) null);
    }

    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory factory, C1787590wVe c1787590wVe, List<RoomDatabase.Callback> list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z2, boolean z3, boolean z4, Set<Integer> set, String str2, File file, Callable<InputStream> callable, AbstractC1787540wVZ abstractC1787540wVZ, List<Object> list2, List<AutoMigrationSpec> list3) {
        Intent intent;
        if (z2) {
            intent = new Intent(context, (Class<?>) MultiInstanceInvalidationService.class);
        } else {
            intent = null;
        }
        this(context, str, factory, c1787590wVe, list, z, journalMode, executor, executor2, intent, z3, z4, set, str2, file, callable, abstractC1787540wVZ, list2, list3);
    }
}

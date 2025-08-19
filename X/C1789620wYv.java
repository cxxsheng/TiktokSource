package X;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.ss.android.ugc.aweme.pizza_impl.db.PzDatabase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wYv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789620wYv {
    public final PzDatabase LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PzDatabase pzDatabase = PzDatabase.LIZIZ;
        if (pzDatabase == null) {
            synchronized (this) {
                RoomDatabase.Builder builderLIZIZ = LIZIZ(context);
                builderLIZIZ.addCallback(new RoomDatabase.Callback() { // from class: X.0wX9
                    @Override // androidx.room.RoomDatabase.Callback
                    public final void onCreate(SupportSQLiteDatabase db) {
                        Intrinsics.checkNotNullParameter(db, "db");
                        super.onCreate(db);
                        C1789680wZ1.LIZIZ("db onCreate");
                    }

                    @Override // androidx.room.RoomDatabase.Callback
                    public final void onOpen(SupportSQLiteDatabase db) {
                        Intrinsics.checkNotNullParameter(db, "db");
                        super.onOpen(db);
                        C1789680wZ1.LIZIZ("db onOpen");
                    }
                });
                RoomDatabase roomDatabaseBuild = builderLIZIZ.build();
                Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
                pzDatabase = (PzDatabase) roomDatabaseBuild;
                C1789630wYw.LJ(pzDatabase);
                PzDatabase.LIZIZ = pzDatabase;
            }
        }
        return pzDatabase;
    }

    public static RoomDatabase.Builder LIZIZ(Context context) {
        if (C1789690wZ2.LIZIZ()) {
            C1789690wZ2.LIZJ("use test db!!!");
            C1790560waR.LIZ.LJI("Database", "use test db!!!");
            RoomDatabase.Builder builderInMemoryDatabaseBuilder = Room.inMemoryDatabaseBuilder(context.getApplicationContext(), PzDatabase.class);
            builderInMemoryDatabaseBuilder.allowMainThreadQueries();
            Intrinsics.checkNotNull(builderInMemoryDatabaseBuilder);
            return builderInMemoryDatabaseBuilder;
        }
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context.getApplicationContext(), PzDatabase.class, "pz_database");
        builderDatabaseBuilder.allowMainThreadQueries();
        builderDatabaseBuilder.addMigrations(PzDatabase.LIZJ);
        builderDatabaseBuilder.fallbackToDestructiveMigrationOnDowngrade();
        Intrinsics.checkNotNull(builderDatabaseBuilder);
        return builderDatabaseBuilder;
    }
}

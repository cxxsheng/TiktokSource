package X;

import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterAndroidDatabaseUpgradeSettings;
import com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase;
import com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDbMigrations;
import com.tencent.wcdb.compat.SQLiteCipherSpec;
import com.tencent.wcdb.compat.room.WCDBOpenHelperFactory;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0wW6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787870wW6 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final ConcurrentHashMap<String, C380210Eoi> LIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [androidx.room.migration.Migration[]] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.room.RoomDatabase$Builder] */
    public static UserCenterDatabase LIZ(final String str) {
        ?? arrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createDb ");
        sb.append(str);
        C379350EnK.LIZIZ(StringBuilderCache.release(sb));
        C1754190vdm.LIZ.LIZ();
        byte[] bytes = "relation_user_center_passphrase".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        WCDBOpenHelperFactory wCDBOpenHelperFactory = new WCDBOpenHelperFactory();
        wCDBOpenHelperFactory.passphrase(bytes);
        SQLiteCipherSpec sQLiteCipherSpec = new SQLiteCipherSpec();
        sQLiteCipherSpec.setSQLCipherVersion(Database.CipherVersion.version3.ordinal());
        sQLiteCipherSpec.setPageSize(4096);
        sQLiteCipherSpec.setKDFIteration(64000);
        wCDBOpenHelperFactory.cipherSpec(sQLiteCipherSpec);
        wCDBOpenHelperFactory.writeAheadLoggingEnabled(true);
        wCDBOpenHelperFactory.asyncCheckpointEnabled(true);
        ?? DatabaseBuilder = Room.databaseBuilder(AppContextManager.INSTANCE.getApplicationContext(), UserCenterDatabase.class, str);
        DatabaseBuilder.allowMainThreadQueries();
        DatabaseBuilder.addMigrations(new Migration() { // from class: X.0wWB
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("CREATE TABLE `color_ring`(`uid` TEXT NOT NULL PRIMARY KEY, `sync_time` INTEGER NOT NULL, `modify_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, `items` TEXT NOT NULL)");
            }
        });
        List<C1787860wW5> listLIZ = ((C1787940wWD) UserCenterAndroidDatabaseUpgradeSettings.LIZ.getValue()).LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listLIZ.isEmpty()) {
            arrayList = UserCenterDbMigrations.LIZ();
        } else {
            C379350EnK.LIZIZ("db migration, use remote sql");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLIZ) {
                C1787860wW5 c1787860wW5 = (C1787860wW5) obj;
                if (c1787860wW5.LIZJ() > c1787860wW5.LIZ() && c1787860wW5.LIZJ() > 0) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C1787860wW5 c1787860wW52 = (C1787860wW5) it.next();
                List<String> listLIZIZ = c1787860wW52.LIZIZ();
                if (listLIZIZ == null) {
                    listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList3.add(new C1787840wW3(c1787860wW52.LIZ(), c1787860wW52.LIZJ(), new ALambdaS508S0200000_35((List) listLIZIZ, (List<String>) c1787860wW52, (C1787860wW5) 32)));
            }
            List listLIZ2 = UserCenterDbMigrations.LIZ();
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10));
            Iterator it2 = ((ArrayList) listLIZ2).iterator();
            while (it2.hasNext()) {
                Migration migration = (Migration) it2.next();
                Iterator it3 = arrayList3.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        ?? next = it3.next();
                        Migration migration2 = (Migration) next;
                        if (migration2.LIZ == migration.LIZ && migration2.LIZIZ == migration.LIZIZ) {
                            if (next != 0) {
                                migration = next;
                            }
                        }
                    }
                }
                arrayList.add(migration);
            }
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            DatabaseBuilder.addMigrations(new Migration[]{it4.next()});
        }
        DatabaseBuilder.openHelperFactory(wCDBOpenHelperFactory);
        DatabaseBuilder.addCallback(new RoomDatabase.Callback(str) { // from class: X.0wW4
            public final String LIZ;

            {
                Intrinsics.checkNotNullParameter(str, "dbName");
                this.LIZ = str;
            }

            @Override // androidx.room.RoomDatabase.Callback
            public final void onCreate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                super.onCreate(db);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("db, onCreate, version=");
                sb2.append(db.getVersion());
                sb2.append(", ");
                sb2.append(this.LIZ);
                C379350EnK.LIZIZ(StringBuilderCache.release(sb2));
            }

            @Override // androidx.room.RoomDatabase.Callback
            public final void onDestructiveMigration(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                super.onDestructiveMigration(db);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("db, onDestructiveMigration, version-");
                sb2.append(db.getVersion());
                sb2.append(", ");
                sb2.append(this.LIZ);
                C379350EnK.LIZIZ(StringBuilderCache.release(sb2));
            }

            @Override // androidx.room.RoomDatabase.Callback
            public final void onOpen(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                super.onOpen(db);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("db, onOpen, version=");
                sb2.append(db.getVersion());
                sb2.append(", ");
                sb2.append(this.LIZ);
                C379350EnK.LIZIZ(StringBuilderCache.release(sb2));
            }
        });
        RoomDatabase roomDatabaseBuild = DatabaseBuilder.build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
        return (UserCenterDatabase) roomDatabaseBuild;
    }
}

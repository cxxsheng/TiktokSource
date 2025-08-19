package X;

import Y.ACallableS422S0100000_35;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import bolts.Task;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1786510wTu<V extends RoomDatabase> {
    public final C1773310w8c<V> LIZ;
    public final ConcurrentHashMap<String, V> LIZIZ;
    public final C1786720wUF LIZJ;
    public final C1786730wUG LIZLLL;
    public final C1786740wUH LJ;
    public final C1786750wUI LJFF;
    public final C1786760wUJ LJI;
    public final C1786770wUK LJII;
    public final C1786780wUL LJIIIIZZ;
    public final C1786790wUM LJIIIZ;
    public final C1786800wUN LJIIJ;
    public final C1786650wU8 LJIIJJI;
    public final C1786660wU9 LJIIL;
    public final C1786670wUA LJIILIIL;
    public final C1786680wUB LJIILJJIL;
    public final C1786690wUC LJIILL;
    public final C1786700wUD LJIILLIIL;
    public final C1786710wUE LJIIZILJ;

    public final synchronized void LIZ() {
        Collection<V> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List list = CollectionsKt___CollectionsKt.toList(collectionValues);
        this.LIZIZ.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((RoomDatabase) it.next()).close();
        }
    }

    public final V LIZIZ(String str) {
        C1773310w8c<V> c1773310w8c = this.LIZ;
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(c1773310w8c.LIZ, c1773310w8c.LIZJ, str);
        if (!CukaieManifest.LIZJ()) {
            builderDatabaseBuilder.allowMainThreadQueries();
        }
        builderDatabaseBuilder.addMigrations(this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ);
        return (V) builderDatabaseBuilder.build();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0wUM] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0wUN] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0wU8] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0wU9] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0wUA] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0wUB] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0wUC] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0wUD] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0wUE] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wUF] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wUG] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0wUH] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0wUI] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0wUJ] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0wUK] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0wUL] */
    public C1786510wTu(C1773310w8c<V> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new ConcurrentHashMap<>();
        if (config.LIZLLL) {
            C1795780wir.LIZ().getAccountService().LIZ(new InterfaceC1774780wAz(this) { // from class: X.0w9Q
                public final /* synthetic */ C1786510wTu<V> LIZ;

                @Override // X.InterfaceC1774780wAz
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1774780wAz
                public final void LIZLLL(C1775560wCF newUser) {
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                }

                {
                    this.LIZ = this;
                }

                @Override // X.InterfaceC1774780wAz
                public final void LIZ(C1775560wCF user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    Task.callInBackground(new ACallableS422S0100000_35(this.LIZ, 19));
                }

                @Override // X.InterfaceC1774780wAz
                public final void LIZJ(C1775560wCF oldUser, C1775560wCF newUser) {
                    Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                    Task.callInBackground(new ACallableS422S0100000_35(this.LIZ, 20));
                }
            });
        }
        this.LIZJ = new Migration() { // from class: X.0wUF
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `video_type` INTEGER NOT NULL DEFAULT -1");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `cover_file_path` TEXT  DEFAULT ''");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `canvas_width` INTEGER  DEFAULT -1");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `canvas_height` INTEGER DEFAULT -1");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `is_published` INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `content_source` TEXT NOT NULL DEFAULT ''");
            }
        };
        this.LIZLLL = new Migration() { // from class: X.0wUG
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `permission_type` INTEGER NOT NULL DEFAULT 5");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `part_see_user_list` TEXT NOT NULL DEFAULT ''");
            }
        };
        this.LJ = new Migration() { // from class: X.0wUH
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `painted` INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `text_added` INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `extra_upload_text` TEXT NOT NULL DEFAULT ''");
            }
        };
        this.LJFF = new Migration() { // from class: X.0wUI
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `extra_upload_frames` TEXT NOT NULL DEFAULT ''");
            }
        };
        this.LJI = new Migration() { // from class: X.0wUJ
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `activity_video_type` TEXT  DEFAULT ''");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `activity_extra_json` TEXT DEFAULT ''");
            }
        };
        this.LJII = new Migration() { // from class: X.0wUK
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `file_path_secondary` TEXT DEFAULT ''");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `video_type_secondary` INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `cover_file_path_secondary` TEXT DEFAULT ''");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `camera_facing` INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `retake_count` INTEGER NOT NULL DEFAULT 0");
            }
        };
        this.LJIIIIZZ = new Migration() { // from class: X.0wUL
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `beautify_id` TEXT NOT NULL DEFAULT ''");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `zoom` REAL NOT NULL DEFAULT 1.0");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `enable_flash` INTEGER NOT NULL DEFAULT 0");
            }
        };
        this.LJIIIZ = new Migration() { // from class: X.0wUM
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `publish_extra_json` TEXT NOT NULL DEFAULT ''");
            }
        };
        this.LJIIJ = new Migration() { // from class: X.0wUN
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `real_dual_camera` INTEGER NOT NULL DEFAULT 0");
            }
        };
        this.LJIIJJI = new Migration() { // from class: X.0wU8
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `filter_list` TEXT NOT NULL DEFAULT ''");
            }
        };
        this.LJIIL = new Migration() { // from class: X.0wU9
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `filter_extra_json` TEXT NOT NULL DEFAULT ''");
            }
        };
        this.LJIILIIL = new Migration() { // from class: X.0wUA
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `is_new_moment_spring` INTEGER NOT NULL DEFAULT 0");
            }
        };
        this.LJIILJJIL = new Migration() { // from class: X.0wUB
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `notes_moment_text` TEXT NOT NULL DEFAULT ''");
            }
        };
        this.LJIILL = new Migration() { // from class: X.0wUC
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `is_moment_calendar_upload` INTEGER NOT NULL DEFAULT 0");
            }
        };
        this.LJIILLIIL = new Migration() { // from class: X.0wUD
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `is_calendar_recheck` INTEGER DEFAULT 0");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `publish_calendar_time` INTEGER NOT NULL DEFAULT -1");
            }
        };
        this.LJIIZILJ = new Migration() { // from class: X.0wUE
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `notes_audio_wave` TEXT NOT NULL DEFAULT ''");
                database.execSQL("ALTER TABLE `moment_draft` ADD COLUMN `video_duration` INTEGER NOT NULL DEFAULT -1");
            }
        };
    }
}

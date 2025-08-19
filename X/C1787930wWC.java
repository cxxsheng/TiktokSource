package X;

import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787930wWC {
    public static final C1787900wW9 LIZ = new Migration() { // from class: X.0wW9
        @Override // androidx.room.migration.Migration
        public final void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE follower_basic_user ADD COLUMN secret INTEGER NOT NULL DEFAULT 0");
        }
    };
    public static final C1787910wWA LIZIZ = new Migration() { // from class: X.0wWA
        @Override // androidx.room.migration.Migration
        public final void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE follower_basic_user ADD COLUMN account_cert_info TEXT");
        }
    };
}

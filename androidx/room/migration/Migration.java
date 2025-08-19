package androidx.room.migration;

import androidx.sqlite.db.SupportSQLiteDatabase;

/* loaded from: classes30.dex */
public abstract class Migration {
    public final int LIZ;
    public final int LIZIZ;

    public abstract void migrate(SupportSQLiteDatabase supportSQLiteDatabase);

    public Migration(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}

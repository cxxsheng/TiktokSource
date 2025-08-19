package X;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.19kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21672019kx extends SQLiteOpenHelper {
    public volatile int a;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    public C21672019kx(Context context) {
        super(context, "ss_app_log.db", (SQLiteDatabase.CursorFactory) null, UserPublishActiveness.INVALID_VALUE);
        this.a = UserPublishActiveness.INVALID_VALUE;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        sQLiteDatabase.setVersion(this.a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.a = i;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.a = i;
    }
}

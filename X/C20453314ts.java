package X;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.wcdb.compat.SQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20453314ts implements C1FRJ {
    public final SQLiteDatabase LIZ;

    @Override // X.C1FRJ
    public final Cursor LIZ(String str) {
        return this.LIZ.rawQuery(str, null);
    }

    public C20453314ts(SQLiteDatabase sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        this.LIZ = sqLiteDatabase;
    }

    @Override // X.C1FRJ
    public final long LIZIZ(ContentValues contentValues) {
        return this.LIZ.replace("events", null, contentValues);
    }

    @Override // X.C1FRJ
    public final int delete(String[] strArr) {
        return this.LIZ.delete("events", "primary_key = ?", strArr);
    }
}

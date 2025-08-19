package X;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zRX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900360zRX {
    public String LIZ = "";
    public Uri LIZIZ = Uri.EMPTY;
    public String LIZJ = "";
    public String LIZLLL = "";
    public long LJ;
    public long LJFF;

    public static long LIZ(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        try {
            return cursor.getLong(cursor.getColumnIndexOrThrow("date_modified"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.cur1", "gmod3da", "java/lang/Exception", ProfileManager.VERSION);
            String string = cursor.getString(cursor.getColumnIndexOrThrow("date_modified"));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return Long.parseLong(string);
        }
    }

    public final void LIZIZ(Cursor cursor, boolean z) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (z) {
            String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.LIZLLL = string;
            this.LJFF = cursor.getLong(cursor.getColumnIndexOrThrow("_id"));
            this.LJ = LIZ(cursor);
            this.LIZIZ = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this.LJFF);
            this.LIZ = this.LIZLLL;
            if (UGFileUtilsKt.isAndroidQOrLater()) {
                this.LIZ = UGFileUtilsKt.mediaUriToPath(this.LIZIZ);
            }
        } else {
            String string2 = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.LIZLLL = string2;
            this.LJFF = cursor.getLong(cursor.getColumnIndexOrThrow("_id"));
            this.LJ = LIZ(cursor);
            this.LIZIZ = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, this.LJFF);
            this.LIZ = this.LIZLLL;
            if (UGFileUtilsKt.isAndroidQOrLater()) {
                this.LIZ = UGFileUtilsKt.mediaUriToPath(this.LIZIZ);
            }
        }
        this.LIZJ = this.LIZ;
    }
}

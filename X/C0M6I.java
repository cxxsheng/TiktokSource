package X;

import android.database.Cursor;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6I, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M6I {
    public static final int LIZ(Cursor cursor, Mode mode) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (cursor.isClosed()) {
            return 0;
        }
        if (!(cursor instanceof C567240M6l)) {
            return cursor.getCount();
        }
        if (mode == Mode.ALL) {
            return ((C567240M6l) cursor).f;
        }
        if (mode == Mode.VIDEO_ONLY) {
            return ((C567240M6l) cursor).d;
        }
        C567240M6l c567240M6l = (C567240M6l) cursor;
        return c567240M6l.f - c567240M6l.d;
    }
}

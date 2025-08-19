package X;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751230TSc {
    public final ContentValues LIZ;

    public C751230TSc(ContentValues values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.LIZ = values;
    }

    public final void LIZ(String key, Integer num) {
        Intrinsics.checkNotNullParameter(key, "key");
        ContentValues contentValues = this.LIZ;
        if (contentValues != null) {
            contentValues.put(key, num);
        } else {
            Intrinsics.checkNotNull(null);
            throw null;
        }
    }

    public final void LIZIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        ContentValues contentValues = this.LIZ;
        if (contentValues != null) {
            contentValues.put(key, str);
        } else {
            Intrinsics.checkNotNull(null);
            throw null;
        }
    }
}

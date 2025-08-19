package X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.bytedance.timon.result.timon.TimonResultManager;
import kotlin.jvm.internal.ALambdaS49S0500000_10;
import kotlin.jvm.internal.ALambdaS7S2500000_10;

/* renamed from: X.0HE6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HE6 {
    public static final Cursor LIZ(ContentResolver contentResolver, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, String str) {
        return (Cursor) TimonResultManager.LIZ.invoke(str, new ALambdaS49S0500000_10(contentResolver, uri, strArr, bundle, cancellationSignal, 1));
    }

    public static final Cursor LIZIZ(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal, String str3) {
        return (Cursor) TimonResultManager.LIZ.invoke(str, new ALambdaS7S2500000_10(contentResolver, uri, strArr, str2, strArr2, str3, cancellationSignal, 1));
    }
}

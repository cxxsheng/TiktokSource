package X;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;

/* renamed from: X.1A1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C2176801A1b {
    public static ParcelFileDescriptor LIZ(ContentResolver contentResolver, Uri uri, String str, CancellationSignal cancellationSignal) {
        return contentResolver.openFileDescriptor(uri, str, cancellationSignal);
    }
}

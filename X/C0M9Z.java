package X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;

/* renamed from: X.0M9Z, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M9Z {
    public static Cursor LIZ(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, C567980M9h c567980M9h) throws Exception {
        Object obj;
        if (c567980M9h != null) {
            try {
                synchronized (c567980M9h) {
                    if (c567980M9h.LIZJ == null) {
                        CancellationSignal cancellationSignalLIZIZ = C567920M9b.LIZIZ();
                        c567980M9h.LIZJ = cancellationSignalLIZIZ;
                        if (c567980M9h.LIZ) {
                            C567920M9b.LIZ(cancellationSignalLIZIZ);
                        }
                    }
                    obj = c567980M9h.LIZJ;
                }
            } catch (Exception e) {
                if (e instanceof OperationCanceledException) {
                    throw new androidx.core.os.OperationCanceledException();
                }
                throw e;
            }
        } else {
            obj = null;
        }
        return C567910M9a.LIZ(contentResolver, uri, strArr, str, strArr2, str2, (CancellationSignal) obj);
    }
}

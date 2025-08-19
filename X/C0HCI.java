package X;

import android.net.Uri;
import java.util.List;

/* renamed from: X.0HCI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HCI {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static C0HCI LIZ(Uri uri) {
        List<String> pathSegments;
        if (uri == null || (pathSegments = uri.getPathSegments()) == null || pathSegments.size() < 4) {
            return null;
        }
        return new C0HCI(pathSegments.get(0), pathSegments.get(1), pathSegments.get(2), pathSegments.get(3));
    }

    public final Uri LIZIZ(Uri uri) {
        return uri.buildUpon().appendPath(this.LIZ).appendPath(this.LIZIZ).appendPath(this.LIZJ).appendPath(this.LIZLLL).build();
    }

    public C0HCI(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}

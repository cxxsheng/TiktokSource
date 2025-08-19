package X;

import android.net.Uri;

/* renamed from: X.0ftb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148960ftb {
    public static final String LIZ(Uri uri, String str) {
        if (uri.isHierarchical()) {
            return uri.getQueryParameter(str);
        }
        return null;
    }
}

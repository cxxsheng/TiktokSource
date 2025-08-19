package X;

import android.net.Uri;

/* renamed from: X.0feA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139390feA {
    public static String LIZ(String str) {
        return new Uri.Builder().scheme("asset").authority("").path(str).build().toString();
    }

    public static String LIZIZ(String str) {
        return new Uri.Builder().scheme("file").authority("").path(str).build().toString();
    }
}

package X;

import android.net.Uri;

/* renamed from: X.0hpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223310hpW {
    public static final String LIZ(String str) {
        if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZ) {
            String path = Uri.parse(str).getPath();
            if (path == null) {
                return "";
            }
            return path;
        }
        return str;
    }
}

package X;

import android.graphics.BitmapFactory;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KL1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KL1 {
    public static boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            FileAdapterUtils.LIZLLL(str, options);
            if (Intrinsics.areEqual(options.outMimeType, "image/heic")) {
                return true;
            }
            if (Intrinsics.areEqual(options.outMimeType, "image/heif")) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}

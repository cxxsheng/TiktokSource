package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;

/* renamed from: X.0Hwo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461670Hwo {
    @JvmStatic
    public static final boolean LIZ(String str) {
        MediaType mediaType;
        if (str == null || str.length() == 0 || (mediaType = MediaType.parse(str)) == null) {
            return false;
        }
        String strType = mediaType.type();
        String strSubtype = mediaType.subtype();
        if (!Intrinsics.areEqual(strType, "application") || !Intrinsics.areEqual(strSubtype, "json")) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String str) {
        MediaType mediaType;
        if (str == null || str.length() == 0 || (mediaType = MediaType.parse(str)) == null) {
            return false;
        }
        String strType = mediaType.type();
        String strSubtype = mediaType.subtype();
        if (!Intrinsics.areEqual(strType, "application") || !Intrinsics.areEqual(strSubtype, "x-www-form-urlencoded")) {
            return false;
        }
        return true;
    }
}

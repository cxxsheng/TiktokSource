package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;

/* renamed from: X.0ig8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255930ig8 {
    @JvmStatic
    public static final boolean LIZ(MediaType mediaType) {
        String strType;
        String strSubtype = null;
        if (mediaType != null) {
            strType = mediaType.type();
            strSubtype = mediaType.subtype();
        } else {
            strType = null;
        }
        if (Intrinsics.areEqual(strType, "application") && Intrinsics.areEqual(strSubtype, "json")) {
            return true;
        }
        return false;
    }
}

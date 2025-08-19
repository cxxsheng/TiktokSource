package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525170Kbw {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String type, String errorCode, String errorMsg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("file_type", type);
        c1849320y7D.LJJIFFI("error_code", errorCode);
        c1849320y7D.LJJIFFI("error_msg", errorMsg);
        c1849320y7D.LJIL(i, "count");
        C1866710yZG.LJFF("media_file_upload_retry", c1849320y7D.builder());
    }
}

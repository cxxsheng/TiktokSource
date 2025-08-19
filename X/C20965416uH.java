package X;

import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16uH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20965416uH {
    public static final String LIZ(AutoMatchSource autoMatchSource) {
        Intrinsics.checkNotNullParameter(autoMatchSource, "<this>");
        switch (C20982516x2.LIZ[autoMatchSource.ordinal()]) {
            case 1:
            case 2:
                return "overtime";
            case 3:
            case 4:
                return "failed_request";
            case 5:
            case 6:
                return "fail_connection";
            case 7:
            case 8:
            case 9:
                return "invited_interrupt";
            default:
                return "";
        }
    }
}

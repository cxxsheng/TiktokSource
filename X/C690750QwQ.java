package X;

import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootmode.RecordFlowControlShootMode;
import com.ss.android.ugc.aweme.tools.countdown.CountdownShootMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690750QwQ {
    @JvmStatic
    public static RecordFlowControlShootMode LIZIZ(CountdownShootMode countdownShootMode) {
        Intrinsics.checkNotNullParameter(countdownShootMode, "<this>");
        int i = C690740QwP.LIZIZ[countdownShootMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return RecordFlowControlShootMode.QUICK_VIDEO;
        }
        return RecordFlowControlShootMode.PHOTO;
    }

    @JvmStatic
    public static RecordFlowControlShootMode LIZ(C687530QrE c687530QrE) {
        Intrinsics.checkNotNullParameter(c687530QrE, "<this>");
        switch (C690740QwP.LIZ[c687530QrE.LIZIZ.ordinal()]) {
            case 1:
                return RecordFlowControlShootMode.PHOTO;
            case 2:
                return RecordFlowControlShootMode.QUICK_VIDEO;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return RecordFlowControlShootMode.SPLIT_VIDEO;
            default:
                return null;
        }
    }
}

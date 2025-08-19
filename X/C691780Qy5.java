package X;

import com.ss.android.ugc.asve.recorder.camera.CameraRecordMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qy5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691780Qy5 {
    public static final int LIZ(CameraRecordMode cameraRecordMode) {
        Intrinsics.checkNotNullParameter(cameraRecordMode, "<this>");
        switch (C691770Qy4.LIZ[cameraRecordMode.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return -1;
            case 7:
                return -2;
            case 8:
                return -3;
            case 9:
                return -1000;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}

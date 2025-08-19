package X;

import com.bytedance.android.live.middlelayer.alog.ILiveALogService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270521DnD {
    public static final C2270521DnD LIZ = C2270531DnE.LIZ;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ILiveALogService iLiveALogServiceLJFF = C936980aNh.LJFF();
        if (iLiveALogServiceLJFF != null) {
            iLiveALogServiceLJFF.i("TASK_MONITOR", msg);
        }
    }

    public static void LIZIZ(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ILiveALogService iLiveALogServiceLJFF = C936980aNh.LJFF();
        if (iLiveALogServiceLJFF != null) {
            iLiveALogServiceLJFF.e("LIVE_TASK_LOG", errorMsg);
        }
    }
}

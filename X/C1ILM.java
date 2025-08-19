package X;

import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ILM, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ILM {
    public final void LIZ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.e("CountDownTimerV2", msg);
    }

    public final void LIZIZ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("CountDownTimerV2", msg);
    }
}

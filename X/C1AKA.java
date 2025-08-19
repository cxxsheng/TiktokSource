package X;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.TetrisLogEnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AKA, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AKA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (TetrisLogEnable.LIZ()) {
            ALog.i(tag, msg);
        }
    }
}

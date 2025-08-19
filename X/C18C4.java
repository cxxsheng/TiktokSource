package X;

import com.ss.android.agilelogger.ALog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18C4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18C4 {
    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("FeedAnchorHidingMonitor", msg);
    }
}

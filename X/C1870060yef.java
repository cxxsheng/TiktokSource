package X;

import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870060yef {
    public static final C1870060yef LIZ = new C1870060yef();

    public final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.d(tag, msg);
    }

    public final void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.e(tag, msg);
    }

    public final void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i(tag, msg);
    }

    public final void LIZLLL(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.w(tag, msg);
    }
}

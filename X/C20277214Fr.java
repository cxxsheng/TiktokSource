package X;

import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20277214Fr {
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("notice_bubble", msg);
    }

    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.e("quick_notice_list", msg);
    }

    public static final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("quick_notice_list", msg);
    }

    public static final void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.e("notice_smart_preload", msg);
    }

    public static final void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("notice_smart_preload", msg);
    }
}

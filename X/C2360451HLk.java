package X;

import com.ss.android.ugc.aweme.qrcode.utils.ScanLoggerImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360451HLk {
    public static final C2360451HLk LIZIZ = new C2360451HLk();
    public static final ScanLoggerImpl LIZJ = new ScanLoggerImpl("scan_capture");
    public static final ScanLoggerImpl LIZLLL = new ScanLoggerImpl("scan_dispatch");
    public static final ScanLoggerImpl LJ = new ScanLoggerImpl("scan_preprocess");
    public static final ScanLoggerImpl LJFF = new ScanLoggerImpl("ve_call");
    public final /* synthetic */ ScanLoggerImpl LIZ = new ScanLoggerImpl("");

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LIZ(msg);
    }

    public final void LIZIZ() {
        this.LIZ.LIZIZ("------------------------------------\n");
    }

    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LIZJ(msg);
    }
}

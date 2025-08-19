package X;

import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUR implements C0XUX {
    public final /* synthetic */ C856600XcF LIZ;
    public final /* synthetic */ C0XUX LIZIZ;
    public final /* synthetic */ C0XUQ LIZJ;

    @Override // X.C0XUX
    public final void onClickClose() {
        C0XUX c0xux = this.LIZIZ;
        if (c0xux != null) {
            c0xux.onClickClose();
        }
    }

    @Override // X.C0XUX
    public final void LIZ() {
        this.LIZ.LJ();
        C0XUX c0xux = this.LIZIZ;
        if (c0xux != null) {
            c0xux.LIZ();
        }
    }

    @Override // X.C0XUX
    public final void LIZJ(String str) {
        C0XUX c0xux = this.LIZIZ;
        if (c0xux != null) {
            c0xux.LIZJ(str);
        }
    }

    @Override // X.C0XUX
    public final void LIZIZ(CaptionDismissReason reason, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ.LIZIZ();
        C0XUX c0xux = this.LIZIZ;
        if (c0xux != null) {
            c0xux.LIZIZ(reason, str);
        }
        this.LIZJ.b = null;
    }

    @Override // X.C0XUX
    public final void LIZLLL(CaptionShowFailedReason reason, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ.LIZJ();
        C0XUX c0xux = this.LIZIZ;
        if (c0xux != null) {
            c0xux.LIZLLL(reason, str);
        }
        this.LIZJ.b = null;
    }

    public C0XUR(C856600XcF c856600XcF, C0XUX c0xux, C0XUQ c0xuq) {
        this.LIZ = c856600XcF;
        this.LIZIZ = c0xux;
        this.LIZJ = c0xuq;
    }
}

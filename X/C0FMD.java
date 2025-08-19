package X;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.Objects;

/* renamed from: X.0FMD, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FMD {
    public final Object LIZ;
    public final View LIZIZ;

    public final AutofillId LIZ(long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentCaptureSession contentCaptureSession = (ContentCaptureSession) this.LIZ;
            C0FNC c0fncLIZ = C392940FMb.LIZ(this.LIZIZ);
            Objects.requireNonNull(c0fncLIZ);
            return C0FML.LIZ(contentCaptureSession, (AutofillId) c0fncLIZ.LIZ, j);
        }
        return null;
    }

    public C0FMD(ContentCaptureSession contentCaptureSession, View view) {
        this.LIZ = contentCaptureSession;
        this.LIZIZ = view;
    }
}

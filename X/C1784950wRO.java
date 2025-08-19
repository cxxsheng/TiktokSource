package X;

import android.media.MediaRecorder;
import com.bytedance.android.formatimpl.jsbridge.FormatRecordMethodImpl;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.mediarecorder.MediaRecorderEntry;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;

/* renamed from: X.0wRO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784950wRO {
    public final AtomicReference<MediaRecorder> LIZ;
    public final File LIZIZ;
    public final RunnableC1784960wRP LIZJ;

    public final void LIZ() {
        MediaRecorder andSet = this.LIZ.getAndSet(null);
        if (andSet != null) {
            MediaRecorderEntry.Companion companion = MediaRecorderEntry.Companion;
            Lazy<TokenCert> lazy = FormatRecordMethodImpl.d;
            companion.stop(andSet, lazy.getValue());
            companion.release(andSet, lazy.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e1  */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0wRP, java.lang.Runnable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1784950wRO(android.app.Activity r16, int r17) throws java.lang.IllegalStateException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1784950wRO.<init>(android.app.Activity, int):void");
    }
}

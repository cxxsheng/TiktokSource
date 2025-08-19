package X;

import android.graphics.Bitmap;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.vesdk.listener.VEGetFrameCallback;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0vhj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1756640vhj implements VEGetFrameCallback {
    public final /* synthetic */ VEGetFrameCallback LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ Bitmap.CompressFormat LIZJ;

    public C1756640vhj(VEGetFrameCallback vEGetFrameCallback, String str, Bitmap.CompressFormat compressFormat) {
        this.LIZ = vEGetFrameCallback;
        this.LIZIZ = str;
        this.LIZJ = compressFormat;
    }

    @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
    public final void onGetFrame(VEFrame vEFrame, int i) {
        if (vEFrame != null) {
            String str = this.LIZIZ;
            Bitmap.CompressFormat compressFormat = this.LIZJ;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                C1765130vvQ.LIZ(vEFrame.toBitmap(), str, compressFormat);
            }
        }
        this.LIZ.onGetFrame(vEFrame, i);
    }
}

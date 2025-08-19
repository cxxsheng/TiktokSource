package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.video.simplayer.SimPlayer;

/* renamed from: X.13am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20080113am implements InterfaceC20099213dr {
    public final /* synthetic */ SimPlayer LIZ;

    public C20080113am(SimPlayer simPlayer) {
        this.LIZ = simPlayer;
    }

    public final void LIZ(int i, long j, String str) {
        if (!TextUtils.isEmpty(str) && j > 0) {
            if (i != 1) {
                if (i == 2) {
                    C20091113cY c20091113cYLJIIL = this.LIZ.LJIIL(str);
                    c20091113cYLJIIL.LIZIZ = j;
                    this.LIZ.LJIL(str, c20091113cYLJIIL);
                    return;
                }
                return;
            }
            C20091113cY c20091113cYLJIIL2 = this.LIZ.LJIIL(str);
            c20091113cYLJIIL2.LIZ = j;
            this.LIZ.LJIL(str, c20091113cYLJIIL2);
        }
    }
}

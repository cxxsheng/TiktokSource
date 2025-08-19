package X;

import android.hardware.Camera;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wBJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1774980wBJ implements Camera.AutoFocusCallback {
    public final /* synthetic */ C1774880wB9 LIZ;

    public C1774980wBJ(C1774880wB9 c1774880wB9) {
        this.LIZ = c1774880wB9;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final void onAutoFocus(boolean z, Camera camera) {
        this.LIZ.LJ.post(new Runnable() { // from class: X.0wBL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1774880wB9 c1774880wB9 = this.a.LIZ;
                c1774880wB9.LIZIZ = false;
                c1774880wB9.LIZ();
            }
        });
    }
}

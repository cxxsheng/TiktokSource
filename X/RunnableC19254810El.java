package X;

import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class RunnableC19254810El implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C19254710Ek a;
    public final /* synthetic */ boolean b;

    public RunnableC19254810El(C19254710Ek c19254710Ek, boolean z) {
        this.a = c19254710Ek;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19254710Ek c19254710Ek = this.a;
        if (!c19254710Ek.i) {
            if (this.b) {
                c19254710Ek.a0().d.setValue(Boolean.TRUE);
            } else {
                c19254710Ek.b0();
            }
            C19254710Ek c19254710Ek2 = this.a;
            DmtEditText dmtEditText = c19254710Ek2.e;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editView");
                dmtEditText = null;
            }
            TimonTransmit.android_view_View_postDelayed(dmtEditText, new RunnableC19254810El(c19254710Ek2, false), 100L);
        }
    }
}

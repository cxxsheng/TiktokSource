package X;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HMK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HMK implements C0HMI {
    public final /* synthetic */ C0HMJ LIZ;
    public final /* synthetic */ C0HMM LIZIZ;

    public C0HMK(C0HMJ c0hmj, C0HMM c0hmm) {
        this.LIZ = c0hmj;
        this.LIZIZ = c0hmm;
    }

    @Override // X.C0HMI
    public final void LIZ(Network network) {
        C443940HMf c443940HMfLIZIZ;
        C0HMM c0hmm = this.LIZIZ;
        Context context = this.LIZ.a;
        synchronized (c0hmm) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (!c0hmm.LIZLLL.LIZ) {
                c443940HMfLIZIZ = new C443940HMf("101128");
            } else {
                if (Intrinsics.areEqual(c0hmm.LIZIZ.LIZIZ, "-11128")) {
                    c0hmm.LIZLLL(context);
                }
                if (System.currentTimeMillis() - c0hmm.LIZIZ.LJI <= c0hmm.LIZ && !TextUtils.isEmpty(c0hmm.LIZIZ.LIZ)) {
                    c443940HMfLIZIZ = c0hmm.LIZIZ;
                } else {
                    c443940HMfLIZIZ = c0hmm.LIZIZ(context, network);
                }
            }
        }
        C0HMG.LIZ(this.LIZ.a).LIZJ();
        C0HML c0hml = this.LIZ.b;
        if (c0hml != null) {
            c0hml.LIZ(c443940HMfLIZIZ);
        }
    }
}

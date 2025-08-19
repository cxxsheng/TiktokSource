package X;

import android.os.Bundle;
import android.os.Handler;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.04HU, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04HU {
    public boolean LIZIZ;
    public final C04LG LIZJ;
    public final Handler LIZLLL;
    public boolean LIZ = true;
    public final C04K8 LJ = new Runnable() { // from class: X.04K8
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C04LG c04lg;
            C04HU c04hu = this.a;
            if (!c04hu.LIZIZ && (c04lg = c04hu.LIZJ) != null) {
                c04lg.tryShowLoading();
            }
        }
    };

    public final boolean LIZ(Bundle bundle) {
        boolean z;
        if (bundle == null) {
            return false;
        }
        boolean z2 = bundle.getBoolean("first_enter_room", false);
        if (this.LIZ && this.LIZLLL != null && z2) {
            this.LIZLLL.postDelayed(this.LJ, 300);
            this.LIZ = false;
        } else {
            boolean z3 = bundle.getBoolean("is_slide_to_next_room");
            int iIntValue = new SSettingKey<Integer>() { // from class: X.04LN
            }.getValue().intValue();
            if (z3 && this.LIZ && this.LIZLLL != null && iIntValue > 0) {
                z = true;
                this.LIZLLL.postDelayed(this.LJ, iIntValue);
            } else {
                z = false;
            }
            this.LIZ = false;
            if (!z) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.04K8] */
    public C04HU(Handler handler, C04LG c04lg) {
        this.LIZLLL = handler;
        this.LIZJ = c04lg;
    }
}

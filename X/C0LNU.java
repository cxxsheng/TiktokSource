package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LNU, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LNU {
    public double[] LIZ = new double[16];

    public final void LIZ(int i) {
        boolean z;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) || i < 0) {
            return;
        }
        while (true) {
            double[] dArr = this.LIZ;
            if (i < dArr.length) {
                break;
            }
            double[] dArr2 = new double[dArr.length * 2];
            System.arraycopy(dArr, 0, dArr2, 0, dArr.length);
            this.LIZ = dArr2;
        }
        if (SettingsManager.getInstance().getIntValue("visible_manager_obfuscate_handle_settings", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            double[] dArr3 = this.LIZ;
            if (dArr3[i] != 0.0d) {
                return;
            }
            if (i > 0 && dArr3[i - 1] == 0.0d) {
                return;
            }
            dArr3[i] = System.currentTimeMillis() / 1000.0d;
            return;
        }
        while (i >= 0) {
            double[] dArr4 = this.LIZ;
            if (dArr4[i] == 0.0d) {
                dArr4[i] = System.currentTimeMillis() / 1000.0d;
            }
            i--;
        }
    }
}

package X;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* renamed from: X.0fyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151880fyJ {
    public WeakReference<Activity> LIZ;
    public InterfaceC1151870fyI LIZIZ;
    public final C1152000fyV LIZJ = new C1152000fyV(this);

    public final void LIZIZ(boolean z) {
        InterfaceC1151870fyI interfaceC1151870fyI = this.LIZIZ;
        if (interfaceC1151870fyI != null) {
            interfaceC1151870fyI.onResult(z);
        }
    }

    public final void LIZ(Activity activity, String str, InterfaceC1151870fyI interfaceC1151870fyI) {
        this.LIZIZ = interfaceC1151870fyI;
        this.LIZ = new WeakReference<>(activity);
        if (TextUtils.isEmpty("")) {
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse("").buildUpon();
        builderBuildUpon.appendQueryParameter("aim_pkg", str);
        builderBuildUpon.appendQueryParameter("device_brand", Build.BRAND.toLowerCase());
        RunnableC436420GxB.LIZ(new RunnableC1151940fyP(builderBuildUpon.build().toString(), this.LIZJ));
    }
}

package X;

import android.app.Activity;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;

/* renamed from: X.11a0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19565711a0 implements InterfaceC19566311a6 {
    public InterfaceC19563511Ze LIZ;

    @Override // X.InterfaceC19566311a6
    public final boolean hasPermission(Context context, String str) {
        if (context == null || ContextCompat.checkSelfPermission(context, str) != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19566311a6
    public final void LIZ(Activity activity, String[] strArr, InterfaceC19563511Ze interfaceC19563511Ze) {
        this.LIZ = interfaceC19563511Ze;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsActivity(activity, strArr, 1);
    }

    @Override // X.InterfaceC19566311a6
    public final void onRequestPermissionsResult(Activity activity, String[] strArr, int[] iArr) {
        InterfaceC19563511Ze interfaceC19563511Ze;
        if (iArr.length > 0 && (interfaceC19563511Ze = this.LIZ) != null) {
            int i = iArr[0];
            if (i == -1) {
                interfaceC19563511Ze.onDenied(strArr[0]);
            } else {
                if (i != 0) {
                    return;
                }
                interfaceC19563511Ze.onGranted();
            }
        }
    }
}

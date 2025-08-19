package X;

import android.os.Looper;
import com.GlobalProxyLancet;

/* renamed from: X.0sWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final /* synthetic */ class C1634440sWd implements InterfaceC1632220sT3 {
    @Override // X.InterfaceC1632220sT3
    public final boolean getAsBoolean() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return true;
        }
        return false;
    }
}

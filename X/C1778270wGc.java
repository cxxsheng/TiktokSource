package X;

import android.content.Context;
import android.hardware.display.DisplayManager;
import com.GlobalProxyLancet;
import com.ss.android.mannor.mannorarmor.MannorArmorCallApi;

/* renamed from: X.0wGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778270wGc {
    public static volatile C1778260wGb LIZ;
    public static volatile boolean LIZIZ;
    public static DisplayManager LIZJ;

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0wGb] */
    public static void LIZ(Context context) {
        HandlerC1098210eZk handlerC1098210eZkLIZ;
        if (C1778280wGd.LIZ && !LIZIZ && MannorArmorCallApi.LIZ != null) {
            LIZIZ = true;
            if (LIZ == null) {
                LIZ = new DisplayManager.DisplayListener() { // from class: X.0wGb
                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public final void onDisplayAdded(int i) {
                        if (i != 0) {
                            try {
                                MannorArmorCallApi.LIZ(1003, MannorArmorCallApi.LIZ, Integer.valueOf(i));
                            } catch (Throwable th) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    }

                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public final void onDisplayChanged(int i) {
                        if (i != 0) {
                            try {
                                MannorArmorCallApi.LIZ(1005, MannorArmorCallApi.LIZ, Integer.valueOf(i));
                            } catch (Throwable th) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    }

                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public final void onDisplayRemoved(int i) {
                        if (i != 0) {
                            try {
                                MannorArmorCallApi.LIZ(1004, MannorArmorCallApi.LIZ, Integer.valueOf(i));
                            } catch (Throwable th) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    }
                };
            }
            if (LIZJ == null) {
                LIZJ = (DisplayManager) context.getSystemService("display");
            }
            if (LIZJ != null && (handlerC1098210eZkLIZ = C1099300ebV.LIZ()) != null) {
                LIZJ.registerDisplayListener(LIZ, handlerC1098210eZkLIZ);
            }
        }
    }
}

package X;

import com.GlobalProxyLancet;
import java.io.File;

/* renamed from: X.0zHZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894180zHZ {
    public static boolean LIZIZ(File file) {
        if (file.isDirectory()) {
            LIZ(file);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static void LIZ(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                LIZIZ(file2);
            }
        }
    }

    public static void LIZJ(File file, InterfaceC1894190zHa interfaceC1894190zHa) {
        interfaceC1894190zHa.LIZ(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZJ(file2, interfaceC1894190zHa);
                } else {
                    interfaceC1894190zHa.LIZIZ(file2);
                }
            }
        }
        interfaceC1894190zHa.LIZJ(file);
    }
}

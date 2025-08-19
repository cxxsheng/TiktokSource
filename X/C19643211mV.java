package X;

import android.content.Context;
import com.bytedance.android.gamecp.host_api.HostProxy;

/* renamed from: X.11mV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19643211mV {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Context context) {
        if (context == null) {
            return false;
        }
        InterfaceC19643111mU hostFoldPadService = HostProxy.getHostService().getHostFoldPadService();
        if (!hostFoldPadService.isPad() && (!hostFoldPadService.isFoldDevice() || hostFoldPadService.getFoldType() != 1)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r1.equals("webcast_redirect") != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19643211mV.LIZ(java.lang.String):java.lang.String");
    }
}

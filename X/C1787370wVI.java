package X;

import com.ss.ttffmpeg.FFmpegLibLoaderWrapper;
import java.util.ArrayList;

/* renamed from: X.0wVI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787370wVI extends C783500Uhd {
    public static volatile boolean LIZJ;

    static {
        new ArrayList();
    }

    public static void LIZ() {
        if (LIZJ) {
            return;
        }
        C1787380wVJ.LIZ();
        ArrayList arrayList = new ArrayList();
        arrayList.add("bytevc0");
        arrayList.addAll(FFmpegLibLoaderWrapper.LIZ());
        arrayList.add("bvcparser");
        arrayList.add("ByteVC1_dec");
        arrayList.add("bytenn");
        arrayList.add("btch_collection");
        InterfaceC783510Uhe interfaceC783510Uhe = C783500Uhd.LIZ;
        if (interfaceC783510Uhe != null) {
            if (!interfaceC783510Uhe.LIZ(arrayList)) {
                LIZJ = false;
                return;
            }
        } else if (!C783500Uhd.LIZIZ.LIZ(arrayList)) {
            LIZJ = false;
            return;
        }
        LIZJ = true;
    }
}

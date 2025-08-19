package X;

import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Uhc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C783490Uhc implements InterfaceC783510Uhe {
    @Override // X.InterfaceC783510Uhe
    public final boolean LIZ(List<String> list) {
        System.currentTimeMillis();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            System.currentTimeMillis();
            synchronized (C777470UVa.class) {
                List<String> list2 = C777470UVa.LIZ;
                if (!((ArrayList) list2).contains(str)) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                        ((ArrayList) list2).add(str);
                    } catch (UnsatisfiedLinkError unused) {
                        System.mapLibraryName(str);
                        return false;
                    } catch (Throwable unused2) {
                        return false;
                    }
                }
            }
            System.currentTimeMillis();
        }
        return true;
    }
}

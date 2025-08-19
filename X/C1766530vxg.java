package X;

import com.GlobalProxyLancet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0vxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766530vxg implements C0SRH {
    public static final C1766530vxg LIZ = new C1766530vxg();

    @Override // X.C0SRH
    public final boolean LIZ(List<String> list) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary((String) it.next());
            }
            return true;
        }
        return true;
    }
}

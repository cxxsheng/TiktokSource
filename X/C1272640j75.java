package X;

import com.bytedance.ies.seclink.ISecLinkService;
import com.bytedance.ies.seclink.impl.SecLinkServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j75, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272640j75 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String url, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        ISecLinkService iSecLinkServiceLJIIJJI = SecLinkServiceImpl.LJIIJJI();
        iSecLinkServiceLJIIJJI.LIZLLL();
        String strLJIIIIZZ = iSecLinkServiceLJIIJJI.LJIIIIZZ(url, str, "security_url_utils");
        if (strLJIIIIZZ != null) {
            return strLJIIIIZZ;
        }
        return url;
    }
}

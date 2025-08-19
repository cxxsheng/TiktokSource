package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdk.interactivity.service.uplink.UplinkHttpClient;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.12hK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19865912hK {
    public static final C1DGB LIZ;
    public static final C2257881DIx LIZIZ;

    static {
        C1DGB c1dgb = new C1DGB();
        LIZ = c1dgb;
        LIZIZ = new C2257881DIx(new C1DHZ() { // from class: X.12hL
            @Override // X.C1DHZ
            public final C1DHX LIZIZ() {
                return C19865912hK.LIZ;
            }

            @Override // X.C1DHZ
            public final boolean LIZ() {
                return C19866212hN.LIZLLL();
            }

            @Override // X.C1DHZ
            public final long LIZJ() {
                return C19866212hN.LIZ();
            }

            @Override // X.C1DHZ
            public final boolean LIZLLL() {
                return C19866212hN.LIZIZ();
            }

            @Override // X.C1DHZ
            public final boolean enable() {
                return C19866212hN.LJ();
            }

            @Override // X.C1DHZ
            public final String LJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain());
                sb.append("/webcast/im/gw/uplink/message/");
                return StringBuilderCache.release(sb);
            }
        }, c1dgb, new UplinkHttpClient(), new C937390aOM(), new C1408130mdc("Uplink"));
    }

    @JvmStatic
    public static final String LIZ(C19867812hd httpResponse) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
        List<C1603020rhx> list = httpResponse.LIZJ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsJVMKt.equals("x-tt-logid", ((C1603020rhx) next).LIZ, true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1603020rhx c1603020rhx = (C1603020rhx) next;
            if (c1603020rhx != null && (str = c1603020rhx.LIZIZ) != null) {
                return str;
            }
        }
        return "not exist";
    }
}

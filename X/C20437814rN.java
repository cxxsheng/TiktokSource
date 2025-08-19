package X;

import com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.sdk.iescore.IMCoreDependProxyService;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;

/* renamed from: X.14rN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20437814rN {
    public static final /* synthetic */ int LIZ = 0;

    public static AbstractC20438914rY LIZ() {
        return LJFF().LIZJ();
    }

    public static InterfaceC20437614rL LIZIZ() {
        LJFF().LIZIZ();
        return ClientBridgeImpl.LIZ;
    }

    public static InterfaceC20440914rs LIZJ() {
        LJFF().LIZ();
        return new InterfaceC20440914rs() { // from class: X.14ri
        };
    }

    public static InterfaceC20430314qA LIZLLL() {
        LJFF().LJ();
        return C20437914rO.LIZ;
    }

    public static InterfaceC1735820vA9 LJ() {
        LJFF().getNetworkDepend();
        return NetworkDependImpl.LIZ;
    }

    public static InterfaceC1729560v03 LJI() {
        LJFF().LJI();
        return new InterfaceC1729560v03() { // from class: X.14rj
        };
    }

    public static InterfaceC1488705lS LJII() {
        LJFF().LJFF();
        return WsDependImpl.a;
    }

    public static final IIMCoreDependProxyService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMCoreDependProxyService.class, false);
        if (serviceFromMap != null) {
            return (IIMCoreDependProxyService) serviceFromMap;
        }
        return IMCoreDependProxyService.LJII();
    }
}

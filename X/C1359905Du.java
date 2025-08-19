package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1359905Du {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String eventName, Map<String, String> map) {
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("shoot_way", C1445270nbW.LIZ);
        pairArr[1] = TuplesKt.to("event_page", "live_take_preview");
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        pairArr[2] = TuplesKt.to("anchor_id", currentUserIdStr);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (map != null) {
            mapHashMapOf.putAll(map);
        }
        C2359291HGy.LIZLLL().sendLogAsync(eventName, mapHashMapOf, new Object[0]);
    }
}

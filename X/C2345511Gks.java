package X;

import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345511Gks {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, Action action, Map map) {
        InterfaceC1702306eo<C2346421GmL> interfaceC1702306eoDl1;
        C2346421GmL value;
        Intrinsics.checkNotNullParameter(action, "action");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("module", action.getModule()), TuplesKt.to("action", action.getAction()));
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(map);
        C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(str, str2).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoDl1 = c2346411GmKLJIILLIIL.dl1()) != null && (value = interfaceC1702306eoDl1.getValue()) != null) {
            value.LIZLLL(new C2346541GmX(action, mapMutableMapOf));
        }
    }
}

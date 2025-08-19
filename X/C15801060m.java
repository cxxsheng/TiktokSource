package X;

import android.view.View;
import com.bytedance.android.livesdk.log.MiddlewareLiveTraceLogger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.060m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15801060m {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(View view, DataCenter dataCenter) {
        InterfaceC1591810rPs interfaceC1591810rPsLJ;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (view == null) {
            return false;
        }
        Object obj = dataCenter.get("data_link_state", (String) 0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        if (C270180Abd.LIZ(((Number) obj).intValue(), 8) || (((interfaceC1591810rPsLJ = C313670CBe.LJ()) != null && (((interfaceC1702406epLLIIZ = interfaceC1591810rPsLJ.LLIIZ()) != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null && c0c5mLJJIII2.LIZ == 8) || ((interfaceC1702406epLLIIZ2 = interfaceC1591810rPsLJ.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && c0c5mLJJIII.LIZ == 12))) || C15802060n.LIZJ() || C15802060n.LIZ() || C15802060n.LIZIZ() || C15802060n.LIZLLL())) {
            return true;
        }
        UIUtils.setViewVisibility(view, 0);
        HashMap map = new HashMap();
        map.put("event_name", "anchor_pause_tips_status");
        map.put("view_status", "show");
        map.put(MiPushCommandMessage.KEY_REASON, "receive pause control msg by anchor suspend.");
        MiddlewareLiveTraceLogger.inst().LIZIZ("ttlive_room", map);
        return true;
    }
}

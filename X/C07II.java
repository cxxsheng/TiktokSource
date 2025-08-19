package X;

import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.07II, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07II extends C07IK<C07IM, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws NumberFormatException {
        C07HW c07hw;
        C1881607Il value;
        int i;
        int i2;
        int i3;
        C07IM params = (C07IM) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(Reflection.getOrCreateKotlinClass(C07HW.class));
        if ((c1627510sLSLJFF instanceof C07HW) && (c07hw = (C07HW) c1627510sLSLJFF) != null && (value = c07hw.al1().getValue()) != null) {
            Integer numLIZIZ = params.LIZIZ();
            if (numLIZIZ != null && numLIZIZ.intValue() == 1) {
                List<Integer> list = value.LJI;
                String strLIZ = params.LIZ();
                if (strLIZ != null) {
                    i2 = Integer.parseInt(strLIZ);
                } else {
                    i2 = -1;
                }
                if (!list.contains(Integer.valueOf(i2))) {
                    List<Integer> list2 = value.LJI;
                    String strLIZ2 = params.LIZ();
                    if (strLIZ2 != null) {
                        i3 = Integer.parseInt(strLIZ2);
                    } else {
                        i3 = -1;
                    }
                    list2.add(Integer.valueOf(i3));
                }
            } else {
                List<Integer> list3 = value.LJI;
                String strLIZ3 = params.LIZ();
                if (strLIZ3 != null) {
                    i = Integer.parseInt(strLIZ3);
                } else {
                    i = -1;
                }
                list3.remove(Integer.valueOf(i));
            }
            InterfaceC1162204Zt<List<LiveRoomPermission>> interfaceC1162204ZtBl1 = c07hw.bl1();
            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
            interfaceC1162204ZtBl1.setValue(LiveRoomPermission.Companion.LIZIZ(-1, value.LJI));
        }
    }
}

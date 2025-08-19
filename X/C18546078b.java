package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.078b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18546078b {
    @JvmStatic
    public static final void LIZ(DataCenter dataCenter) {
        InterfaceC1618680s7D value;
        List<Integer> listF50;
        C1888507Lc c1888507Lc;
        InterfaceC1702406ep<List<C1888507Lc>> interfaceC1702406epUl1;
        List<C1888507Lc> value2;
        Object next;
        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epNl1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epNl1 = roomContextLIZLLL.nl1()) != null) {
            value = interfaceC1702406epNl1.getValue();
        } else {
            value = null;
        }
        if ((value instanceof InterfaceC1618680s7D) && value != null && (listF50 = value.F50()) != null) {
            Iterator<T> it = listF50.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                C07GT c07gtLIZLLL = C07GT.LIZLLL();
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
                if (roomContextLIZLLL2 != null && (interfaceC1702406epUl1 = roomContextLIZLLL2.ul1()) != null && (value2 = interfaceC1702406epUl1.getValue()) != null) {
                    Iterator<T> it2 = value2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (((C1888507Lc) next).LIZ == iIntValue) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    c1888507Lc = (C1888507Lc) next;
                } else {
                    c1888507Lc = null;
                }
                c07gtLIZLLL.getClass();
                C07GT.LJFF(dataCenter, "livesdk_toolbar_icon_show", iIntValue, c1888507Lc);
            }
        }
    }
}

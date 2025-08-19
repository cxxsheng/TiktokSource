package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersDataExtensionImpl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261840A7v {
    public static final /* synthetic */ C261840A7v LIZ = new C261840A7v();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("gift_panel_topper_tray", 8, new C21247617yh("webcast.data.GiftPanelTopperTray"), new AObjectS15S0000000_5(999));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("enter_gift_animation", 9, new C21247617yh("webcast.data.EnterGiftAnimation"), new AObjectS15S0000000_5(1000));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("group_live_data", 11, new C21247617yh("webcast.data.GroupLiveData"), new AObjectS15S0000000_5(1001));
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainRoomOthersDataExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomOthersData");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IRoomOthersData.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(IMainRoomOthersDataExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

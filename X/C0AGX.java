package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityMainRoomExtensionImpl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AGX, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGX {
    public static final /* synthetic */ C0AGX LIZ = new C0AGX();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("platform_components_data", 311, new C21247617yh("webcast.data.RoomPlatformComponentsData"), new AObjectS15S0000000_5(447));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_data", 307, new C21247617yh("webcast.data.RoomGameData"), new AObjectS15S0000000_5(448));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("client_component_data", 310, new C21247617yh("webcast.data.ClientComponent"), new AObjectS15S0000000_5(449));
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ICommunityMainRoomExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Room");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IRoom.class}[0];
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
        LJ = new C21247817yj(ICommunityMainRoomExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

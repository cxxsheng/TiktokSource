package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.model.extension.IMainRoomExtensionImpl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264230AHa {
    public static final /* synthetic */ C264230AHa LIZ = new C264230AHa();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    public static C21247817yj LIZ() {
        return LJII;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("AnchorABMap", 146, new C1607300ror(c260390A2g, c260390A2g), null);
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("webcast_sdk_version", 138, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("os_type", 16, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("others", 305, new C21247617yh("webcast.data.RoomOthersData"), new AObjectS15S0000000_5(992));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("official_channel", 122, new C21247617yh("webcast.data.OfficialChannelInfo"), new AObjectS15S0000000_5(993));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("game_data", 307, new C21247617yh("webcast.data.RoomGameData"), new AObjectS15S0000000_5(994));
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainRoomExtensionImpl.class));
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
        } while (i < 6);
        LJII = new C21247817yj(IMainRoomExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

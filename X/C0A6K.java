package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContentFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A6K, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6K {
    public static final /* synthetic */ C0A6K LIZ = new C0A6K();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    public static C21247817yj LIZ() {
        return LJI;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ui_layout", 1, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("version", 2, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linked_list_users", 3, new C1607280rop(new C21247617yh("webcast.data.ListUser")), new AObjectS15S0000000_5(391));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linker_content_map", 4, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), new AObjectS15S0000000_5(393));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("client_ui_info", 5, new C21247617yh("webcast.data.ClientUIInfo"), new AObjectS15S0000000_5(395));
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkerClientUIInfoChangeContentFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerClientUIInfoChangeContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(ILinkerClientUIInfoChangeContentFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

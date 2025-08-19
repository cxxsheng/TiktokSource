package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkerUpdateUserContentFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AUZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AUZ {
    public static final /* synthetic */ C0AUZ LIZ = new C0AUZ();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247817yj LJIIIIZZ;

    public static C21247817yj LIZ() {
        return LJIIIIZZ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("linked_users", 4, new C1607280rop(new C21247617yh("webcast.data.ListUser")), new AObjectS15S0000000_5(809));
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("update_info", 3, new C1607300ror(c260390A2g, c260390A2g), null);
        LIZJ = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("linker_content_map", 7, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), new AObjectS15S0000000_5(826));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("version", 6, c0a2z, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("from_user_id", 1, c0a2z, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("to_user_id", 2, c0a2z, null);
        LJII = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk7, c21247917yk5, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkerUpdateUserContentFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerUpdateUserContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(ILinkerUpdateUserContentFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

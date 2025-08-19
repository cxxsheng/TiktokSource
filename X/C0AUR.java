package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.model.extension.IMainRoomDef_IOfficialChannelInfoExtExtensionImpl;
import com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AUR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AUR {
    public static final /* synthetic */ C0AUR LIZ = new C0AUR();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("current_show_id", 6, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("backup_room_id_str", 15, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enable_host", 16, C260360A2d.LIZJ, null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainRoomDef_IOfficialChannelInfoExtExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OfficialChannelInfo");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IOfficialChannelInfo.class}[0];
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
        LJ = new C21247817yj(IMainRoomDef_IOfficialChannelInfoExtExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

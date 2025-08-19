package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.model.extension.IRoomGameDataChannelConfigExtExtensionImpl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomGameDataChannelConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261470A6k {
    public static final /* synthetic */ C261470A6k LIZ = new C261470A6k();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("fusion_tag_id", 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_id", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("live_stay_limit", 3, C0A2Z.LIZJ, null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IRoomGameDataChannelConfigExtExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomGameDataChannelConfig");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IRoomGameDataChannelConfig.class}[0];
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
        LJ = new C21247817yj(IRoomGameDataChannelConfigExtExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

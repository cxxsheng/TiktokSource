package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.model.extension.IRoomLinkExtExtensionImpl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267970AVk {
    public static final /* synthetic */ C267970AVk LIZ = new C267970AVk();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("link_mic", 32, new C21247617yh("webcast.data.LinkMic"), new AObjectS15S0000000_5(996));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("mosaic_status", 29, C0A2Z.LIZJ, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IRoomLinkExtExtensionImpl.class));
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
        } while (i < 2);
        LIZLLL = new C21247817yj(IRoomLinkExtExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

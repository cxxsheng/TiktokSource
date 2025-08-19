package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IBattlePowerContainerBridget;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09eY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2465109eY {
    public static final /* synthetic */ C2465109eY LIZ = new C2465109eY();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    public static C21247817yj LIZ() {
        return LJFF;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("channel_id", 2, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("battle_id", 3, c0a2z, null);
        LIZJ = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("reverse_info", 4, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("container", 5, c260390A2g, null);
        LJ = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattlePowerContainerMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattlePowerContainerMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IBattlePowerContainerBridget.class}[0];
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
        } while (i < 4);
        LJFF = new C21247817yj(IBattlePowerContainerMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

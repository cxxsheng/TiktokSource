package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IGameRuntimeMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IGameRuntimeMessageBridge;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09eW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2464909eW {
    public static final /* synthetic */ C2464909eW LIZ = new C2464909eW();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    public static C21247817yj LIZ() {
        return LJFF;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("runtime_type", 2, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("game_id", 5, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(Constants.APP_ID, 6, C260390A2g.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("link_game_id", 7, c0a2z, null);
        LJ = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IGameRuntimeMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameRuntimeMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IGameRuntimeMessageBridge.class}[0];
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
        LJFF = new C21247817yj(IGameRuntimeMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

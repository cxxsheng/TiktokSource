package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.vs.model.VSRoomAuthStatusExtensionImpl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AC3, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AC3 {
    public static final /* synthetic */ C0AC3 LIZ = new C0AC3();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("Seek", 32, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("InteractiveComponent", 115, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("Selection", 53, c0a2z, null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSRoomAuthStatusExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomAuthStatus");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IRoomAuthStatus.class}[0];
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
        LJ = new C21247817yj(VSRoomAuthStatusExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

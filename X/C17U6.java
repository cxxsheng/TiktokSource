package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.model.RevLivePlayerRevSmoothEnterRoomConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17U6, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17U6 {
    public static final /* synthetic */ C17U6 LIZ = new C17U6();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("total_switch", 0, c260360A2d, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("smooth_view_mock", 1, c260360A2d, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("smooth_close", 2, c260360A2d, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("remove_frame_view_mock_when_pause", 3, c260360A2d, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("remove_frame_view_mock_time_out", 4, C0A2Z.LIZJ, null);
        LJFF = c21247917yk5;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RevLivePlayerRevSmoothEnterRoomConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.model.RevLivePlayerRevSmoothEnterRoomConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(RevLivePlayerRevSmoothEnterRoomConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

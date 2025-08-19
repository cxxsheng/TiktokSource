package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.ILiveplaysHonorInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262380A9x {
    public static final /* synthetic */ C262380A9x LIZ = new C262380A9x();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("honor_scene", 1, c260330A2a, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("honor_type", 2, c260330A2a, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 4, c260330A2a, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("play_end_timestamp", 5, C0A2Z.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("body", 3, C260390A2g.LIZJ, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILiveplaysHonorInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HonorInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(ILiveplaysHonorInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

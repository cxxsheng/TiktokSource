package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfigFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AX6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AX6 {
    public static final /* synthetic */ C0AX6 LIZ = new C0AX6();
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
        C21247917yk c21247917yk = new C21247917yk("new_icon", 7, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(730));
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("scheme", 3, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("hotsoon_scheme", 4, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("open_scheme", 12, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pre_icon", 8, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(748));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("icon_back_img", 9, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(766));
        LJII = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk, c21247917yk7, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleTitleConfigFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleTitleConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(IBattleTitleConfigFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

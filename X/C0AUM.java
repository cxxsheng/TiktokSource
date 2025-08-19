package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IPkResultFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AUM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AUM {
    public static final /* synthetic */ C0AUM LIZ = new C0AUM();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    public static C21247817yj LIZ() {
        return LJFF;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("result_img", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(562));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bg_img", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(579));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("result_str", 3, C260390A2g.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("descriptions", 4, new C1607280rop(new C21247617yh("webcast.im.BattleSeasonPKResultMessage.PKResultPointsDescription")), new AObjectS15S0000000_5(597));
        LJ = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IPkResultFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleSeasonPKResultMessage.PKResult");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(IPkResultFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

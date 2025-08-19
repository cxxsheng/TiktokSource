package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListDataFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265540AMb {
    public static final /* synthetic */ C265540AMb LIZ = new C265540AMb();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247917yk LJIIJ;
    public static final C21247917yk LJIIJJI;
    public static final C21247817yj LJIIL;

    public static C21247817yj LIZ() {
        return LJIIL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C1607280rop(new C21247617yh("webcast.api.linkmic_audience.ListResponse.ListUser")), new AObjectS15S0000000_5(81));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("friends", 11, new C1607280rop(new C21247617yh("webcast.api.linkmic_audience.ListResponse.ListUser")), new AObjectS15S0000000_5(83));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("ai_guest", 12, new C1607280rop(new C21247617yh("webcast.api.linkmic_audience.ListResponse.ListUser")), new AObjectS15S0000000_5(85));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("locked_positions", 5, new C1607280rop(new C21247617yh("webcast.data.LinkmicPositionItem")), new AObjectS15S0000000_5(87));
        LJ = c21247917yk4;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("has_more", 2, c260360A2d, null);
        LJFF = c21247917yk5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("total_count", 3, c0a2z, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("next_cursor", 6, C260390A2g.LIZJ, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("now", 8, c0a2z, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("sort_strategy", 7, C260330A2a.LIZJ, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("show_paid_linkmic_guide", 9, c260360A2d, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("has_prepare_apply", 10, c260360A2d, null);
        LJIIJJI = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk7, c21247917yk9, c21247917yk10, c21247917yk6, c21247917yk4, c21247917yk8, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PlayerInfoListDataFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.ListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        LJIIL = new C21247817yj(PlayerInfoListDataFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

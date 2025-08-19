package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponseFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268040AVr {
    public static final /* synthetic */ C268040AVr LIZ = new C268040AVr();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247817yj LJIIIZ;

    public static C21247817yj LIZ() {
        return LJIIIZ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("list", 1, new C1607280rop(new C21247617yh("webcast.api.battle.BattlePanel")), new AObjectS15S0000000_5(833));
        LIZIZ = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("anchor_pk_check", 3, c260330A2a, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("self_data_switch", 2, C260360A2d.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("match_info", 6, new C21247617yh("webcast.api.battle.BattleGetPanelListResponse.AutoMatchInfo"), new AObjectS15S0000000_5(850));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("tab_list", 7, new C1607280rop(new C21247617yh("webcast.api.battle.PanelTab")), new AObjectS15S0000000_5(868));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("custom_entrance_tag", 9, C260390A2g.LIZJ, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("select_tab_type", 8, c260330A2a, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("can_not_pass_anchor_ids", 4, new C1607280rop(C0A2Z.LIZJ), null);
        LJIIIIZZ = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk8, c21247917yk7, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleGetPanelListResponseFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.BattleGetPanelListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        LJIIIZ = new C21247817yj(IBattleGetPanelListResponseFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

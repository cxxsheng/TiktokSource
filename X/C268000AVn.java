package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleRivalsWithTabFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268000AVn {
    public static final /* synthetic */ C268000AVn LIZ = new C268000AVn();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    public static C21247817yj LIZ() {
        return LJI;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("rivals", 1, new C1607280rop(new C21247617yh("webcast.data.BattleRival")), new AObjectS15S0000000_5(606));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tab", 2, new C21247617yh("webcast.api.battle.Tab"), new AObjectS15S0000000_5(622));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("group_rivals", 3, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.api.battle.RivalsRecommendResponse.GroupRivals")), new AObjectS15S0000000_5(641));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("default_group", 4, C260330A2a.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("sub_recommend_title", 5, C260390A2g.LIZJ, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleRivalsWithTabFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.TabRivals");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(IBattleRivalsWithTabFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

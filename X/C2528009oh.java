package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleContributorsRankListV2FlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2528009oh {
    public static final /* synthetic */ C2528009oh LIZ = new C2528009oh();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("team_task", 2, new C21247617yh("webcast.data.TeamTask"), new AObjectS15S0000000_5(901));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("battle_settings", 3, new C21247617yh("webcast.data.BattleSettings"), new AObjectS15S0000000_5(919));
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleContributorsRankListV2FlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleContributorsRankListV2");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(IBattleContributorsRankListV2FlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

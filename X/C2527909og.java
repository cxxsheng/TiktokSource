package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessageExtensionImpl;
import com.bytedance.android.livesdk.message.model.ILinkMicArmiesMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2527909og {
    public static final /* synthetic */ C2527909og LIZ = new C2527909og();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user_armies_list", 3, new C1607280rop(new C21247617yh("webcast.im.LinkMicArmies.UserArmies")), new AObjectS15S0000000_5(804));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rank_list_v2", 4, new C21247617yh("webcast.data.BattleContributorsRankListV2"), new AObjectS15S0000000_5(822));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("top_show_text", 5, C260390A2g.LIZJ, null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicArmiesMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicArmies");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkMicArmiesMessageBridge.class}[0];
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
        LJ = new C21247817yj(ILinkMicArmiesMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

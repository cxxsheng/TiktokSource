package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg_IRivalInfoMsgFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09uB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2562009uB {
    public static final /* synthetic */ C2562009uB LIZ = new C2562009uB();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("room", 2, new C21247617yh("webcast.data.Room"), new AObjectS15S0000000_5(663));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkAutoMatchModelMsg_IRivalInfoMsgFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleAutoMatchMessage.RivalInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(ILinkAutoMatchModelMsg_IRivalInfoMsgFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

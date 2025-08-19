package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage_InviteContentFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AV9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AV9 {
    public static final /* synthetic */ C0AV9 LIZ = new C0AV9();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("invite_string", 1, C260390A2g.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("anchor_auxiliary_score_info", 2, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.AuxiliaryScoreInfo")), new AObjectS15S0000000_5(673));
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleAuxiliaryMessage_InviteContentFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleAuxiliaryMessage.InviteContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(IBattleAuxiliaryMessage_InviteContentFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

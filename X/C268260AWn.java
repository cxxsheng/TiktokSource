package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IFeedBackInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268260AWn {
    public static final /* synthetic */ C268260AWn LIZ = new C268260AWn();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("feedback_id", 1, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("update_time", 3, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("question", 2, new C21247617yh("webcast.api.battle.RecordResponse.BattleRecord.FeedbackInfo.Question"), new AObjectS15S0000000_5(855));
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IFeedBackInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RecordResponse.BattleRecord.FeedbackInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(IFeedBackInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IFeedBackQuestionFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268270AWo {
    public static final /* synthetic */ C268270AWo LIZ = new C268270AWo();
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
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("question_key", 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("question_text", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("type", 3, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("options", 4, new C1607280rop(new C21247617yh("webcast.api.battle.RecordResponse.BattleRecord.FeedbackInfo.Option")), new AObjectS15S0000000_5(873));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("question_id", 5, c0a2z, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk4, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IFeedBackQuestionFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RecordResponse.BattleRecord.FeedbackInfo.Question");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(IFeedBackQuestionFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

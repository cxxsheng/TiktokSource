package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.EvaluationSummary")
/* renamed from: X.09qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2539909qc extends C2540009qd {
    public static final C21247717yi j;

    static {
        C21247917yk c21247917yk = new C21247917yk("avg_grade", 1, C260370A2e.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("total", 2, C0A2Z.LIZJ, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("is_evaluated", 3, c260360A2d, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("hidden_evaluation", 4, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("handle_evaluation", 5, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("hidden_comment_summary", 6, c260360A2d, null);
        C21247917yk c21247917yk7 = new C21247917yk("hidden_total", 7, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk7, c21247917yk6, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2539909qc.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.EvaluationSummary");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        j = new C21247717yi(C2539909qc.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

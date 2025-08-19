package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.UserIntroduceCardStatus")
/* renamed from: X.09WB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WB extends C09WA {
    public static final C21247717yi g;

    static {
        C21247917yk c21247917yk = new C21247917yk("is_show_card", 1, C260360A2d.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("introduce_duration", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("timer_span", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("timer_loop_cnt", 4, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09WB.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.UserIntroduceCardStatus");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        g = new C21247717yi(C09WB.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

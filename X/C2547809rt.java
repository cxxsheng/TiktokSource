package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardDisplayInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.im.IntroduceCardDisplayInfo")
/* renamed from: X.09rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2547809rt extends IntroduceCardDisplayInfo {
    public static final C21247717yi d;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("display_timer_span", 3, c0a2z, null), new C21247917yk("display_timer_loop_cnt", 4, c0a2z, null), new C21247917yk("display_duration", 1, c0a2z, null), new C21247917yk("is_open_timer_introduce_card", 2, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2547809rt.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.IntroduceCardDisplayInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        d = new C21247717yi(C2547809rt.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

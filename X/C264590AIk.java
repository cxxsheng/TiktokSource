package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.GiftMsgBoard;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@IgnoreProtoFieldCheck
/* renamed from: X.0AIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264590AIk extends GiftMsgBoard {
    public static final C21247717yi a;

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("prompt_text", 2, C260390A2g.LIZJ, null), new C21247917yk("for_msg_board", 1, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C264590AIk.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftStruct.GiftMsgBoard");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        a = new C21247717yi(C264590AIk.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

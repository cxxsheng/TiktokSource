package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.UserGiftStatus")
/* renamed from: X.09YN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09YN extends C09YM {
    public static final C21247717yi i;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("play_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("game_id", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("hint", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 4, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("login_days", 6, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("focus_index", 5, c260330A2a, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09YN.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UserGiftStatus");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 6);
        i = new C21247717yi(C09YN.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.MiniPlayMeta")
/* renamed from: X.09po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2534909po extends C2535109pq {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f1328m;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("schema", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("game_name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("icon", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("game_id", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk(Constants.APP_ID, 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("version", 7, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("game_type", 8, C260330A2a.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, new C21247917yk(MiPushMessage.KEY_EXTRA, 10, c260390A2g, null), c21247917yk3, new C21247917yk("developer", 9, c260390A2g, null), c21247917yk7, c21247917yk5, c21247917yk6, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2534909po.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MiniPlayMeta");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        f1328m = new C21247717yi(C2534909po.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

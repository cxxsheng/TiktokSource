package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.gamecp.api.SimpleGameInfo")
/* renamed from: X.09s2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2548709s2 extends C0AED {
    public static final C21247717yi z;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("android_package_size", 4, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("tags", 3, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk4 = new C21247917yk("android_package_name", 6, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("game_union_type", 8, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, new C21247917yk("game_tag_id", 10, c0a2z, null), new C21247917yk("game_category_id", 9, c0a2z, null), c21247917yk5, new C21247917yk("user_game_stats", 13, c260390A2g, null), c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2548709s2.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.SimpleGameInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        z = new C21247717yi(C2548709s2.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

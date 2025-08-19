package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.MiniGameMeta")
/* renamed from: X.09a8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2437709a8 extends C2437509a6 {
    public static final C21247717yi e;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("schema", 1, c260390A2g, null), new C21247917yk("version", 2, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2437709a8.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MiniGameMeta");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        e = new C21247717yi(C2437709a8.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

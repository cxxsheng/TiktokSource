package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.host_api.model.introducecard.AtmosphereContent;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.AtmosphereContent")
/* renamed from: X.09j1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2492809j1 extends AtmosphereContent {
    public static final C21247717yi d;

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("count", 2, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2492809j1.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AtmosphereContent");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        d = new C21247717yi(C2492809j1.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

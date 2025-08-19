package com.bytedance.android.gamecp.host_api.model.introducecard;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.FeaturedContent")
/* loaded from: classes51.dex */
public final class FeatureContentIm extends FeatureContent {
    public static final C21247717yi c;

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("rotation_time", 1, C260330A2a.LIZJ, null), new C21247917yk("contents", 2, new C1607280rop(new C21247617yh("webcast.gamecp.api.Content")), AFLambdaS301S0000000_5.get$arr$(100))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FeatureContentIm.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FeaturedContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        c = new C21247717yi(FeatureContentIm.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

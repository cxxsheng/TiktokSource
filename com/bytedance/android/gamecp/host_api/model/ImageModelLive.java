package com.bytedance.android.gamecp.host_api.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.Image")
/* loaded from: classes51.dex */
public final class ImageModelLive extends ImageModel {
    public static final C21247717yi a;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("url_list", 1, new C1607280rop(c260390A2g), null), new C21247917yk("uri", 2, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ImageModelLive.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Image");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        a = new C21247717yi(ImageModelLive.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

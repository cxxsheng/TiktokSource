package com.bytedance.android.live.base.model;

import X.C0A1H;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FlexImageModel__ProtoDecoder implements IProtoDecoder<FlexImageModel> {
    public static final C0A1H Companion;
    public static final InterfaceC21248117ym<FlexImageModel> META;
    public static final InterfaceC21252217zR meta_top_border_height;
    public static final InterfaceC21252217zR meta_uri;
    public static final InterfaceC21252217zR meta_url_list;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0A1H c0a1h = new C0A1H();
        Companion = c0a1h;
        C21247917yk c21247917yk = new C21247917yk("top_border_height", 5, C0A2Z.LIZJ, null);
        meta_top_border_height = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("uri", 2, c260390A2g, null);
        meta_uri = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("url_list", 1, new C1607280rop(c260390A2g), null);
        meta_url_list = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        FlexImageModel__ProtoDecoder$Companion$META$1 flexImageModel__ProtoDecoder$Companion$META$1 = new FlexImageModel__ProtoDecoder$Companion$META$1(c0a1h);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FlexImageStruct");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(FlexImageModel.class, c21247617yh, arrayList, flexImageModel__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FlexImageModel decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A1H.LIZ(flexDataNode);
    }
}

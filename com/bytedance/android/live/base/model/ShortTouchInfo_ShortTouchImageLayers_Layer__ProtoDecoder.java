package com.bytedance.android.live.base.model;

import X.C0AOV;
import X.C0AOW;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder implements IProtoDecoder<C0AOW> {
    public static final C0AOV Companion;
    public static final InterfaceC21248117ym<C0AOW> META;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_radius;
    public static final InterfaceC21252217zR meta_url;
    public static final InterfaceC21252217zR meta_width;
    public static final InterfaceC21252217zR meta_x;
    public static final InterfaceC21252217zR meta_y;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AOV c0aov = new C0AOV();
        Companion = c0aov;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("height", 5, c260330A2a, null);
        meta_height = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("radius", 6, c260330A2a, null);
        meta_radius = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("url", 1, C260390A2g.LIZJ, null);
        meta_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("y", 3, c260330A2a, null);
        meta_y = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("x", 2, c260330A2a, null);
        meta_x = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("width", 4, c260330A2a, null);
        meta_width = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk};
        ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder$Companion$META$1 shortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder$Companion$META$1 = new ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder$Companion$META$1(c0aov);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShortTouchImageLayers.Layer");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C0AOW.class, c21247617yh, arrayList, shortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AOW decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AOV.LIZ(flexDataNode);
    }
}

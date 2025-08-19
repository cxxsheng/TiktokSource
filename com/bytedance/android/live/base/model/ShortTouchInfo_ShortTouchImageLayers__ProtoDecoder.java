package com.bytedance.android.live.base.model;

import X.C0AOX;
import X.C0AOY;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTouchInfo_ShortTouchImageLayers__ProtoDecoder implements IProtoDecoder<C0AOY> {
    public static final C0AOX Companion;
    public static final InterfaceC21248117ym<C0AOY> META;
    public static final InterfaceC21252217zR meta_base_height;
    public static final InterfaceC21252217zR meta_base_width;
    public static final InterfaceC21252217zR meta_layers;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_layers$_anonymous_() {
        ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder.Companion.getClass();
        return ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder.META;
    }

    static {
        C0AOX c0aox = new C0AOX();
        Companion = c0aox;
        C21247917yk c21247917yk = new C21247917yk("layers", 1, new C1607280rop(new C21247617yh("webcast.data.ShortTouchImageLayers.Layer")), new AObjectS15S0000000_5(12));
        meta_layers = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("base_width", 2, c260330A2a, null);
        meta_base_width = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("base_height", 3, c260330A2a, null);
        meta_base_height = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        ShortTouchInfo_ShortTouchImageLayers__ProtoDecoder$Companion$META$1 shortTouchInfo_ShortTouchImageLayers__ProtoDecoder$Companion$META$1 = new ShortTouchInfo_ShortTouchImageLayers__ProtoDecoder$Companion$META$1(c0aox);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShortTouchImageLayers");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0AOY.class, c21247617yh, arrayList, shortTouchInfo_ShortTouchImageLayers__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AOY decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AOX.LIZ(flexDataNode);
    }
}

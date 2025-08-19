package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C956920atr;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CarouselItem__ProtoDecoder implements IProtoDecoder<CarouselItem> {
    public static final C956920atr Companion;
    public static final InterfaceC21248117ym<CarouselItem> META;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956920atr c956920atr = new C956920atr();
        Companion = c956920atr;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(Scene.SCENE_SERVICE, 2, c260390A2g, null);
        meta_scene = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        CarouselItem__ProtoDecoder$Companion$META$1 carouselItem__ProtoDecoder$Companion$META$1 = new CarouselItem__ProtoDecoder$Companion$META$1(c956920atr);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MyLiveCarouselItem.CarouselItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(CarouselItem.class, c21247617yh, arrayList, carouselItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CarouselItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956920atr.LIZ(flexDataNode);
    }
}

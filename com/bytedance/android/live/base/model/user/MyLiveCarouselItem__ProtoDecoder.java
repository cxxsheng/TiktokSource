package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C955720arv;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class MyLiveCarouselItem__ProtoDecoder implements IProtoDecoder<MyLiveCarouselItem> {
    public static final C955720arv Companion;
    public static final InterfaceC21248117ym<MyLiveCarouselItem> META;
    public static final InterfaceC21252217zR meta_backup_scene;
    public static final InterfaceC21252217zR meta_carousel_interval;
    public static final InterfaceC21252217zR meta_carousel_items;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_lynx_container;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C955720arv c955720arv = new C955720arv();
        Companion = c955720arv;
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(182));
        meta_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("carousel_items", 2, new C1607280rop(new C21247617yh("webcast.data.MyLiveCarouselItem.CarouselItem")), AFLambdaS320S0000000_22.get$arr$(181));
        meta_carousel_items = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("carousel_interval", 5, C260330A2a.LIZJ, null);
        meta_carousel_interval = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("backup_scene", 3, C260390A2g.LIZJ, null);
        meta_backup_scene = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("lynx_container", 4, new C21247617yh("webcast.data.LynxContainer"), AFLambdaS320S0000000_22.get$arr$(183));
        meta_lynx_container = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk};
        MyLiveCarouselItem__ProtoDecoder$Companion$META$1 myLiveCarouselItem__ProtoDecoder$Companion$META$1 = new MyLiveCarouselItem__ProtoDecoder$Companion$META$1(c955720arv);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MyLiveCarouselItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(MyLiveCarouselItem.class, c21247617yh, arrayList, myLiveCarouselItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MyLiveCarouselItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C955720arv.LIZ(flexDataNode);
    }
}

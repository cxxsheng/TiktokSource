package com.bytedance.android.livesdk.chatroom.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C268390AXa;
import X.C268400AXb;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BannerCollapseInfo__ProtoDecoder implements IProtoDecoder<C268400AXb> {
    public static final C268390AXa Companion;
    public static final InterfaceC21248117ym<C268400AXb> META;
    public static final InterfaceC21252217zR meta_background_color;
    public static final InterfaceC21252217zR meta_collapse_image;
    public static final InterfaceC21252217zR meta_collapse_title;
    public static final InterfaceC21252217zR meta_enable;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_collapse_image$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_collapse_title$_anonymous_() {
        return C21247217yd.LIZJ(IText.class);
    }

    static {
        C268390AXa c268390AXa = new C268390AXa();
        Companion = c268390AXa;
        C21247917yk c21247917yk = new C21247917yk("collapse_title", 1, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(104));
        meta_collapse_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("background_color", 4, C260390A2g.LIZJ, null);
        meta_background_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enable", 3, C260360A2d.LIZJ, null);
        meta_enable = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("collapse_image", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(105));
        meta_collapse_image = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk3};
        BannerCollapseInfo__ProtoDecoder$Companion$META$1 bannerCollapseInfo__ProtoDecoder$Companion$META$1 = new BannerCollapseInfo__ProtoDecoder$Companion$META$1(c268390AXa);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BannerCollapse");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C268400AXb.class, c21247617yh, arrayList, bannerCollapseInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C268400AXb decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C268390AXa.LIZ(flexDataNode);
    }
}

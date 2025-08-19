package com.bytedance.android.livesdk.chatroom.msgboard;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C268620AXx;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class DressListTextConfig__ProtoDecoder implements IProtoDecoder<DressListTextConfig> {
    public static final C268620AXx Companion;
    public static final InterfaceC21248117ym<DressListTextConfig> META;
    public static final InterfaceC21252217zR meta_badge_title;
    public static final InterfaceC21252217zR meta_dress_title;
    public static final InterfaceC21252217zR meta_input_box_badge_text;
    public static final InterfaceC21252217zR meta_input_box_cb_text;
    public static final InterfaceC21252217zR meta_input_box_cover_text;
    public static final InterfaceC21252217zR meta_purchase_text;
    public final long __Kcp__timeStamp = 1754540395305L;

    static {
        C268620AXx c268620AXx = new C268620AXx();
        Companion = c268620AXx;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("input_box_cb_text", 3, c260390A2g, null);
        meta_input_box_cb_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("input_box_cover_text", 1, c260390A2g, null);
        meta_input_box_cover_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("badge_title", 5, c260390A2g, null);
        meta_badge_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("purchase_text", 6, c260390A2g, null);
        meta_purchase_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("input_box_badge_text", 2, c260390A2g, null);
        meta_input_box_badge_text = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("dress_title", 4, c260390A2g, null);
        meta_dress_title = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk5, c21247917yk4, c21247917yk6};
        DressListTextConfig__ProtoDecoder$Companion$META$1 dressListTextConfig__ProtoDecoder$Companion$META$1 = new DressListTextConfig__ProtoDecoder$Companion$META$1(c268620AXx);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DressListTextConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(DressListTextConfig.class, c21247617yh, arrayList, dressListTextConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public DressListTextConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C268620AXx.LIZ(flexDataNode);
    }
}

package com.bytedance.android.live.base.model.data;

import X.C0A07;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class DisplayControlInfo__ProtoDecoder implements IProtoDecoder<DisplayControlInfo> {
    public static final C0A07 Companion;
    public static final InterfaceC21248117ym<DisplayControlInfo> META;
    public static final InterfaceC21252217zR meta_show_icons;
    public static final InterfaceC21252217zR meta_show_text;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C0A07 c0a07 = new C0A07();
        Companion = c0a07;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("show_text", 1, c260360A2d, null);
        meta_show_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("show_icons", 2, c260360A2d, null);
        meta_show_icons = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        DisplayControlInfo__ProtoDecoder$Companion$META$1 displayControlInfo__ProtoDecoder$Companion$META$1 = new DisplayControlInfo__ProtoDecoder$Companion$META$1(c0a07);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DisplayControlInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(DisplayControlInfo.class, c21247617yh, arrayList, displayControlInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public DisplayControlInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A07.LIZ(flexDataNode);
    }
}

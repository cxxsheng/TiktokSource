package com.bytedance.android.live.base.model.feed;

import X.C0AHK;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class WidgetGuide__ProtoDecoder implements IProtoDecoder<WidgetGuide> {
    public static final C0AHK Companion;
    public static final InterfaceC21248117ym<WidgetGuide> META;
    public static final InterfaceC21252217zR meta_button_schema_url;
    public static final InterfaceC21252217zR meta_button_text;
    public static final InterfaceC21252217zR meta_button_type;
    public static final InterfaceC21252217zR meta_guide_text;
    public static final InterfaceC21252217zR meta_guide_text_tag;
    public static final InterfaceC21252217zR meta_is_anchor;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AHK c0ahk = new C0AHK();
        Companion = c0ahk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("guide_text", 2, c260390A2g, null);
        meta_guide_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("guide_text_tag", 5, c260390A2g, null);
        meta_guide_text_tag = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_anchor", 1, C260360A2d.LIZJ, null);
        meta_is_anchor = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("button_schema_url", 4, c260390A2g, null);
        meta_button_schema_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("button_type", 6, c260390A2g, null);
        meta_button_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("button_text", 3, c260390A2g, null);
        meta_button_text = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk6};
        WidgetGuide__ProtoDecoder$Companion$META$1 widgetGuide__ProtoDecoder$Companion$META$1 = new WidgetGuide__ProtoDecoder$Companion$META$1(c0ahk);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.WidgetGuide");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(WidgetGuide.class, c21247617yh, arrayList, widgetGuide__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public WidgetGuide decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AHK.LIZ(flexDataNode);
    }
}

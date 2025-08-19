package com.bytedance.android.live.base.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C261930A8e;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PanelWidget__ProtoDecoder implements IProtoDecoder<PanelWidget> {
    public static final C261930A8e Companion;
    public static final InterfaceC21248117ym<PanelWidget> META;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_image_fallback_url;
    public static final InterfaceC21252217zR meta_image_url;
    public static final InterfaceC21252217zR meta_is_gray;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_payload;
    public static final InterfaceC21252217zR meta_scheme_url;
    public static final InterfaceC21252217zR meta_show_type;
    public static final InterfaceC21252217zR meta_toast;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C261930A8e c261930A8e = new C261930A8e();
        Companion = c261930A8e;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c260330A2a, null);
        meta_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("display_text", 3, c260390A2g, null);
        meta_display_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("type", 4, c260330A2a, null);
        meta_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("scheme_url", 15, c260390A2g, null);
        meta_scheme_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("image_url", 10, c260390A2g, null);
        meta_image_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("image_fallback_url", 11, c260390A2g, null);
        meta_image_fallback_url = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("is_gray", 12, c260330A2a, null);
        meta_is_gray = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("toast", 13, c260390A2g, null);
        meta_toast = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("show_type", 14, c260330A2a, null);
        meta_show_type = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("payload", 100, c260390A2g, null);
        meta_payload = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk10, c21247917yk5, c21247917yk11, c21247917yk6, c21247917yk7, c21247917yk2, c21247917yk, c21247917yk4, c21247917yk3, c21247917yk8};
        PanelWidget__ProtoDecoder$Companion$META$1 panelWidget__ProtoDecoder$Companion$META$1 = new PanelWidget__ProtoDecoder$Companion$META$1(c261930A8e);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PanelWidget");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(PanelWidget.class, c21247617yh, arrayList, panelWidget__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PanelWidget decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C261930A8e.LIZ(flexDataNode);
    }
}

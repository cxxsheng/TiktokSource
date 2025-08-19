package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0AS5;
import X.C0AS6;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PanelBanner__ProtoDecoder implements IProtoDecoder<C0AS6> {
    public static final C0AS5 Companion;
    public static final InterfaceC21248117ym<C0AS6> META;
    public static final InterfaceC21252217zR meta_bg_image;
    public static final InterfaceC21252217zR meta_scheme_url;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0AS5 c0as5 = new C0AS5();
        Companion = c0as5;
        C21247917yk c21247917yk = new C21247917yk("scheme_url", 2, C260390A2g.LIZJ, null);
        meta_scheme_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bg_image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(754));
        meta_bg_image = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        PanelBanner__ProtoDecoder$Companion$META$1 panelBanner__ProtoDecoder$Companion$META$1 = new PanelBanner__ProtoDecoder$Companion$META$1(c0as5);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.PanelBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0AS6.class, c21247617yh, arrayList, panelBanner__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AS6 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AS5.LIZ(flexDataNode);
    }
}

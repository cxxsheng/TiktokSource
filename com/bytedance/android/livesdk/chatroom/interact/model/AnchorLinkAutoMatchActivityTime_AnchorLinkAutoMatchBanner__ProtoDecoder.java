package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0ARM;
import X.C0ARN;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBanner__ProtoDecoder implements IProtoDecoder<C0ARN> {
    public static final C0ARM Companion;
    public static final InterfaceC21248117ym<C0ARN> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_bg_image;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARM c0arm = new C0ARM();
        Companion = c0arm;
        C21247917yk c21247917yk = new C21247917yk("action", 1, new C21247617yh("webcast.api.linkmic.RivalsResponse.PanelBanner.Action"), AFLambdaS301S0000000_5.get$arr$(714));
        meta_action = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bg_image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(715));
        meta_bg_image = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBanner__ProtoDecoder$Companion$META$1 anchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBanner__ProtoDecoder$Companion$META$1 = new AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBanner__ProtoDecoder$Companion$META$1(c0arm);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.RivalsResponse.PanelBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0ARN.class, c21247617yh, arrayList, anchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBanner__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ARN decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARM.LIZ(flexDataNode);
    }
}

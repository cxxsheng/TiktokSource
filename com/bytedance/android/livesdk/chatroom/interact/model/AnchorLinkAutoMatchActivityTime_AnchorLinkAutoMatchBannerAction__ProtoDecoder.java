package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C267060ARx;
import X.C267070ARy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBannerAction__ProtoDecoder implements IProtoDecoder<C267060ARx> {
    public static final C267070ARy Companion;
    public static final InterfaceC21248117ym<C267060ARx> META;
    public static final InterfaceC21252217zR meta_action_image;
    public static final InterfaceC21252217zR meta_scheme_url;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C267070ARy c267070ARy = new C267070ARy();
        Companion = c267070ARy;
        C21247917yk c21247917yk = new C21247917yk("action_image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(713));
        meta_action_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("scheme_url", 1, C260390A2g.LIZJ, null);
        meta_scheme_url = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBannerAction__ProtoDecoder$Companion$META$1 anchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBannerAction__ProtoDecoder$Companion$META$1 = new AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBannerAction__ProtoDecoder$Companion$META$1(c267070ARy);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.RivalsResponse.PanelBanner.Action");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C267060ARx.class, c21247617yh, arrayList, anchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBannerAction__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C267060ARx decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267070ARy.LIZ(flexDataNode);
    }
}

package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C951150akY;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveAnchorRankHonor__ProtoDecoder implements IProtoDecoder<LiveAnchorRankHonor> {
    public static final C951150akY Companion;
    public static final InterfaceC21248117ym<LiveAnchorRankHonor> META;
    public static final InterfaceC21252217zR meta_honor_title;
    public static final InterfaceC21252217zR meta_icon_url;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C951150akY c951150akY = new C951150akY();
        Companion = c951150akY;
        C21247917yk c21247917yk = new C21247917yk("honor_title", 1, C260390A2g.LIZJ, null);
        meta_honor_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("icon_url", 2, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(180));
        meta_icon_url = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LiveAnchorRankHonor__ProtoDecoder$Companion$META$1 liveAnchorRankHonor__ProtoDecoder$Companion$META$1 = new LiveAnchorRankHonor__ProtoDecoder$Companion$META$1(c951150akY);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.LiveAnchorRankHonor");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(LiveAnchorRankHonor.class, c21247617yh, arrayList, liveAnchorRankHonor__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveAnchorRankHonor decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C951150akY.LIZ(flexDataNode);
    }
}

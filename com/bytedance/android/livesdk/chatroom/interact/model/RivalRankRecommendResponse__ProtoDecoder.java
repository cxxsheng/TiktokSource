package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C265270ALa;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RivalRankRecommendResponse__ProtoDecoder implements IProtoDecoder<RivalRankRecommendResponse> {
    public static final C265270ALa Companion;
    public static final InterfaceC21248117ym<RivalRankRecommendResponse> META;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265270ALa c265270ALa = new C265270ALa();
        Companion = c265270ALa;
        META = new C21247717yi(RivalRankRecommendResponse.class, new C21247617yh("webcast.api.battle.RivalsRecommendResponse.ResponseData"), new ArrayList(), new RivalRankRecommendResponse__ProtoDecoder$Companion$META$1(c265270ALa));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RivalRankRecommendResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new RivalRankRecommendResponse();
    }
}

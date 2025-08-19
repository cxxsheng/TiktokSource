package com.bytedance.android.livesdk.interactivity.comment.frequentchat.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2581709xM;
import X.C2581809xN;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RecommendChatResponseData__ProtoDecoder implements IProtoDecoder<C2581809xN> {
    public static final C2581709xM Companion;
    public static final InterfaceC21248117ym<C2581809xN> META;
    public static final InterfaceC21252217zR meta_recommend_content_list;
    public final long __Kcp__timeStamp = 1754645393543L;

    static {
        C2581709xM c2581709xM = new C2581709xM();
        Companion = c2581709xM;
        C21247917yk c21247917yk = new C21247917yk("recommend_content_list", 1, new C1607280rop(C260390A2g.LIZJ), null);
        meta_recommend_content_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        RecommendChatResponseData__ProtoDecoder$Companion$META$1 recommendChatResponseData__ProtoDecoder$Companion$META$1 = new RecommendChatResponseData__ProtoDecoder$Companion$META$1(c2581709xM);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.GetRecommendContentResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C2581809xN.class, c21247617yh, arrayList, recommendChatResponseData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2581809xN decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2581709xM.LIZ(flexDataNode);
    }
}

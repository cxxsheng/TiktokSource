package com.bytedance.android.live.broadcast.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2551809sX;
import X.C2551909sY;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class WaitingReviewRule__ProtoDecoder implements IProtoDecoder<C2551909sY> {
    public static final C2551809sX Companion;
    public static final InterfaceC21248117ym<C2551909sY> META;
    public static final InterfaceC21252217zR meta_link_url;
    public static final InterfaceC21252217zR meta_paper_text;
    public static final InterfaceC21252217zR meta_pic_url;
    public final long __Kcp__timeStamp = 1754645549138L;

    static {
        C2551809sX c2551809sX = new C2551809sX();
        Companion = c2551809sX;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("link_url", 2, c260390A2g, null);
        meta_link_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pic_url", 3, c260390A2g, null);
        meta_pic_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("paper_text", 1, c260390A2g, null);
        meta_paper_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        WaitingReviewRule__ProtoDecoder$Companion$META$1 waitingReviewRule__ProtoDecoder$Companion$META$1 = new WaitingReviewRule__ProtoDecoder$Companion$META$1(c2551809sX);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.review.AuditResponse.RuleInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2551909sY.class, c21247617yh, arrayList, waitingReviewRule__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2551909sY decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2551809sX.LIZ(flexDataNode);
    }
}

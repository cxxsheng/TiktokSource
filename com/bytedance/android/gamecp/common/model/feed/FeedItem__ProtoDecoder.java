package com.bytedance.android.gamecp.common.model.feed;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C267460ATl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FeedItem__ProtoDecoder implements IProtoDecoder<FeedItem> {
    public static final C267460ATl Companion;
    public static final InterfaceC21248117ym<FeedItem> META;
    public static final InterfaceC21252217zR meta_banner;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_is_ad;
    public static final InterfaceC21252217zR meta_rid;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754645375772L;

    static {
        C267460ATl c267460ATl = new C267460ATl();
        Companion = c267460ATl;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rid", 2, c260390A2g, null);
        meta_rid = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("is_ad", 24, C260360A2d.LIZJ, null);
        meta_is_ad = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("banner", 6, new C21247617yh("webcast.api.feed.Banner"), AFLambdaS350S0000000_52.get$arr$(7));
        meta_banner = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tags", 4, new C1607280rop(c260390A2g), null);
        meta_tags = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("type", 1, C0A2Z.LIZJ, null);
        meta_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("data", 3, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(86));
        meta_data = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk, c21247917yk5, c21247917yk4};
        FeedItem__ProtoDecoder$Companion$META$1 feedItem__ProtoDecoder$Companion$META$1 = new FeedItem__ProtoDecoder$Companion$META$1(c267460ATl);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.FeedItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(FeedItem.class, c21247617yh, arrayList, feedItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FeedItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267460ATl.LIZ(flexDataNode);
    }
}

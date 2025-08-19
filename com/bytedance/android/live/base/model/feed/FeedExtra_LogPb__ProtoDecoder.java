package com.bytedance.android.live.base.model.feed;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263760AFf;
import X.C263770AFg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FeedExtra_LogPb__ProtoDecoder implements IProtoDecoder<C263770AFg> {
    public static final C263760AFf Companion;
    public static final InterfaceC21248117ym<C263770AFg> META;
    public static final InterfaceC21252217zR meta_impr_id;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263760AFf c263760AFf = new C263760AFf();
        Companion = c263760AFf;
        C21247917yk c21247917yk = new C21247917yk("impr_id", 1, C260390A2g.LIZJ, null);
        meta_impr_id = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        FeedExtra_LogPb__ProtoDecoder$Companion$META$1 feedExtra_LogPb__ProtoDecoder$Companion$META$1 = new FeedExtra_LogPb__ProtoDecoder$Companion$META$1(c263760AFf);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.FeedExtra.LogPb");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C263770AFg.class, c21247617yh, arrayList, feedExtra_LogPb__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C263770AFg decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263760AFf.LIZ(flexDataNode);
    }
}

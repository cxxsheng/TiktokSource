package com.bytedance.android.livesdk.feed.feed;

import X.C1IFC;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2284801EOl;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ItemTabExtra__ProtoDecoder implements IProtoDecoder<C2284801EOl> {
    public static final C1IFC Companion;
    public static final InterfaceC21248117ym<C2284801EOl> META;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754560499790L;

    static {
        C1IFC c1ifc = new C1IFC();
        Companion = c1ifc;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, C260390A2g.LIZJ, null);
        meta_title = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ItemTabExtra__ProtoDecoder$Companion$META$1 itemTabExtra__ProtoDecoder$Companion$META$1 = new ItemTabExtra__ProtoDecoder$Companion$META$1(c1ifc);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.setting.TabExtra");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C2284801EOl.class, c21247617yh, arrayList, itemTabExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2284801EOl decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFC.LIZ(flexDataNode);
    }
}

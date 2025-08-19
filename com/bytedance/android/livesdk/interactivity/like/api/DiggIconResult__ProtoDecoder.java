package com.bytedance.android.livesdk.interactivity.like.api;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C261720A7j;
import X.C261730A7k;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class DiggIconResult__ProtoDecoder implements IProtoDecoder<C261730A7k> {
    public static final C261720A7j Companion;
    public static final InterfaceC21248117ym<C261730A7k> META;
    public static final InterfaceC21252217zR meta_icons;
    public final long __Kcp__timeStamp = 1754645421275L;

    static {
        C261720A7j c261720A7j = new C261720A7j();
        Companion = c261720A7j;
        C21247917yk c21247917yk = new C21247917yk("icons", 1, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(1112));
        meta_icons = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        DiggIconResult__ProtoDecoder$Companion$META$1 diggIconResult__ProtoDecoder$Companion$META$1 = new DiggIconResult__ProtoDecoder$Companion$META$1(c261720A7j);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.GetLikeIconListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C261730A7k.class, c21247617yh, arrayList, diggIconResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C261730A7k decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C261720A7j.LIZ(flexDataNode);
    }
}

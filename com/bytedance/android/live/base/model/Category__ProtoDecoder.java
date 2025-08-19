package com.bytedance.android.live.base.model;

import X.C0A2Z;
import X.C0AG2;
import X.C0AG3;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class Category__ProtoDecoder implements IProtoDecoder<C0AG3> {
    public static final C0AG2 Companion;
    public static final InterfaceC21248117ym<C0AG3> META;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_url;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AG2 c0ag2 = new C0AG2();
        Companion = c0ag2;
        C21247917yk c21247917yk = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(164));
        meta_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("id", 1, C0A2Z.LIZJ, null);
        meta_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("url", 3, c260390A2g, null);
        meta_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("name", 4, c260390A2g, null);
        meta_name = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
        Category__ProtoDecoder$Companion$META$1 category__ProtoDecoder$Companion$META$1 = new Category__ProtoDecoder$Companion$META$1(c0ag2);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.Category");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C0AG3.class, c21247617yh, arrayList, category__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AG3 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AG2.LIZ(flexDataNode);
    }
}

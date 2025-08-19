package com.bytedance.android.live.base.model.data;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2583309xc;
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
public final class ShareItemStyle__ProtoDecoder implements IProtoDecoder<ShareItemStyle> {
    public static final C2583309xc Companion;
    public static final InterfaceC21248117ym<ShareItemStyle> META;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_item_type;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_name_color;
    public static final InterfaceC21252217zR meta_schema;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2583309xc c2583309xc = new C2583309xc();
        Companion = c2583309xc;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("item_type", 1, c260390A2g, null);
        meta_item_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("item_id", 2, c260390A2g, null);
        meta_item_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(184));
        meta_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("name", 4, c260390A2g, null);
        meta_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("name_color", 5, c260390A2g, null);
        meta_name_color = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("schema", 6, c260390A2g, null);
        meta_schema = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk5};
        ShareItemStyle__ProtoDecoder$Companion$META$1 shareItemStyle__ProtoDecoder$Companion$META$1 = new ShareItemStyle__ProtoDecoder$Companion$META$1(c2583309xc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShareItemStyle");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(ShareItemStyle.class, c21247617yh, arrayList, shareItemStyle__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShareItemStyle decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2583309xc.LIZ(flexDataNode);
    }
}

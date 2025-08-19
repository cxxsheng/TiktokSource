package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C265900ANl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ListUserContent__ProtoDecoder implements IProtoDecoder<ListUserContent> {
    public static final C265900ANl Companion;
    public static final InterfaceC21248117ym<ListUserContent> META;
    public static final InterfaceC21252217zR meta_linkmic_audience_content;
    public static final InterfaceC21252217zR meta_linkmic_content;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_linkmic_audience_content$_anonymous_$0() {
        ListUserLinkmicAudienceContent__ProtoDecoder.Companion.getClass();
        return ListUserLinkmicAudienceContent__ProtoDecoder.META;
    }

    public static final Type meta_linkmic_content$_anonymous_() {
        ListUserLinkmicContent__ProtoDecoder.Companion.getClass();
        return ListUserLinkmicContent__ProtoDecoder.META;
    }

    static {
        C265900ANl c265900ANl = new C265900ANl();
        Companion = c265900ANl;
        C21247917yk c21247917yk = new C21247917yk("linkmic_content", 2, new C21247617yh("webcast.data.ListUserLinkmicContent"), new AObjectS15S0000000_5(21));
        meta_linkmic_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linkmic_audience_content", 3, new C21247617yh("webcast.data.ListUserLinkmicAudienceContent"), new AObjectS15S0000000_5(22));
        meta_linkmic_audience_content = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ListUserContent__ProtoDecoder$Companion$META$1 listUserContent__ProtoDecoder$Companion$META$1 = new ListUserContent__ProtoDecoder$Companion$META$1(c265900ANl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListUser.Content");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(ListUserContent.class, c21247617yh, arrayList, arrayList2, listUserContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ListUserContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265900ANl.LIZ(flexDataNode);
    }
}

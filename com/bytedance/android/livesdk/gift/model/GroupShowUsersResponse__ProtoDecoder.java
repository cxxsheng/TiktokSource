package com.bytedance.android.livesdk.gift.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C264750AJa;
import X.C264760AJb;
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
public final class GroupShowUsersResponse__ProtoDecoder implements IProtoDecoder<C264760AJb> {
    public static final C264750AJa Companion;
    public static final InterfaceC21248117ym<C264760AJb> META;
    public static final InterfaceC21252217zR meta_info;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_info$_anonymous_() {
        GroupShowInfo__ProtoDecoder.Companion.getClass();
        return GroupShowInfo__ProtoDecoder.META;
    }

    static {
        C264750AJa c264750AJa = new C264750AJa();
        Companion = c264750AJa;
        C21247917yk c21247917yk = new C21247917yk("info", 1, new C21247617yh("webcast.data.GroupShowInfo"), new AObjectS15S0000000_5(152));
        meta_info = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        GroupShowUsersResponse__ProtoDecoder$Companion$META$1 groupShowUsersResponse__ProtoDecoder$Companion$META$1 = new GroupShowUsersResponse__ProtoDecoder$Companion$META$1(c264750AJa);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GroupShowUsersResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C264760AJb.class, c21247617yh, arrayList, groupShowUsersResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C264760AJb decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264750AJa.LIZ(flexDataNode);
    }
}

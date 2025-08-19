package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C0ALJ;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.base.model.user.PublicAreaBadgeInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PublicAreaBadgeInfo_WebcastDslBadgeList__ProtoDecoder implements IProtoDecoder<PublicAreaBadgeInfo.WebcastDslBadgeList> {
    public static final C0ALJ Companion;
    public static final InterfaceC21248117ym<PublicAreaBadgeInfo.WebcastDslBadgeList> META;
    public static final InterfaceC21252217zR meta_badge_list;
    public static final InterfaceC21252217zR meta_filter_dsl_rule;
    public static final InterfaceC21252217zR meta_target_dsl_rule;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_filter_dsl_rule$_anonymous_$0() {
        PublicAreaBadgeInfo_DslRule__ProtoDecoder.Companion.getClass();
        return PublicAreaBadgeInfo_DslRule__ProtoDecoder.META;
    }

    public static final Type meta_target_dsl_rule$_anonymous_() {
        PublicAreaBadgeInfo_DslRule__ProtoDecoder.Companion.getClass();
        return PublicAreaBadgeInfo_DslRule__ProtoDecoder.META;
    }

    static {
        C0ALJ c0alj = new C0ALJ();
        Companion = c0alj;
        C21247917yk c21247917yk = new C21247917yk("badge_list", 1, new C1607280rop(C0A2Z.LIZJ), null);
        meta_badge_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("target_dsl_rule", 2, new C21247617yh("webcast.data.User.PublicAreaBadgeInfo.WebcastDslBadgeList.DslRule"), new AObjectS15S0000000_5(16));
        meta_target_dsl_rule = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("filter_dsl_rule", 3, new C21247617yh("webcast.data.User.PublicAreaBadgeInfo.WebcastDslBadgeList.DslRule"), new AObjectS15S0000000_5(17));
        meta_filter_dsl_rule = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        PublicAreaBadgeInfo_WebcastDslBadgeList__ProtoDecoder$Companion$META$1 publicAreaBadgeInfo_WebcastDslBadgeList__ProtoDecoder$Companion$META$1 = new PublicAreaBadgeInfo_WebcastDslBadgeList__ProtoDecoder$Companion$META$1(c0alj);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.PublicAreaBadgeInfo.WebcastDslBadgeList");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(PublicAreaBadgeInfo.WebcastDslBadgeList.class, c21247617yh, arrayList, publicAreaBadgeInfo_WebcastDslBadgeList__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PublicAreaBadgeInfo.WebcastDslBadgeList decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALJ.LIZ(flexDataNode);
    }
}

package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C0ALI;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.PublicAreaBadgeInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PublicAreaBadgeInfo_DslRule__ProtoDecoder implements IProtoDecoder<PublicAreaBadgeInfo.DslRule> {
    public static final C0ALI Companion;
    public static final InterfaceC21248117ym<PublicAreaBadgeInfo.DslRule> META;
    public static final InterfaceC21252217zR meta_ab_params;
    public static final InterfaceC21252217zR meta_app_id;
    public static final InterfaceC21252217zR meta_version_code;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0ALI c0ali = new C0ALI();
        Companion = c0ali;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 1, new C1607280rop(c0a2z), null);
        meta_app_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("ab_params", 3, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_ab_params = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("version_code", 2, new C1607280rop(c0a2z), null);
        meta_version_code = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        PublicAreaBadgeInfo_DslRule__ProtoDecoder$Companion$META$1 publicAreaBadgeInfo_DslRule__ProtoDecoder$Companion$META$1 = new PublicAreaBadgeInfo_DslRule__ProtoDecoder$Companion$META$1(c0ali);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.PublicAreaBadgeInfo.WebcastDslBadgeList.DslRule");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(PublicAreaBadgeInfo.DslRule.class, c21247617yh, arrayList, publicAreaBadgeInfo_DslRule__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PublicAreaBadgeInfo.DslRule decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALI.LIZ(flexDataNode);
    }
}

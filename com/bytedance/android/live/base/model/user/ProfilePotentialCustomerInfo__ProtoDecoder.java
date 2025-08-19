package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C957890avQ;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfilePotentialCustomerInfo__ProtoDecoder implements IProtoDecoder<ProfilePotentialCustomerInfo> {
    public static final C957890avQ Companion;
    public static final InterfaceC21248117ym<ProfilePotentialCustomerInfo> META;
    public static final InterfaceC21252217zR meta_jump_schema;
    public static final InterfaceC21252217zR meta_sub_panel_json;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957890avQ c957890avQ = new C957890avQ();
        Companion = c957890avQ;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("jump_schema", 2, c260390A2g, null);
        meta_jump_schema = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("sub_panel_json", 3, c260390A2g, null);
        meta_sub_panel_json = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        ProfilePotentialCustomerInfo__ProtoDecoder$Companion$META$1 profilePotentialCustomerInfo__ProtoDecoder$Companion$META$1 = new ProfilePotentialCustomerInfo__ProtoDecoder$Companion$META$1(c957890avQ);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.PotentialCustomerInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ProfilePotentialCustomerInfo.class, c21247617yh, arrayList, profilePotentialCustomerInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfilePotentialCustomerInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957890avQ.LIZ(flexDataNode);
    }
}

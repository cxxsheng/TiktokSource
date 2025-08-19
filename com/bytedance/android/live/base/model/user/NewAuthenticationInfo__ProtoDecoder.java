package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C957110auA;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class NewAuthenticationInfo__ProtoDecoder implements IProtoDecoder<NewAuthenticationInfo> {
    public static final C957110auA Companion;
    public static final InterfaceC21248117ym<NewAuthenticationInfo> META;
    public static final InterfaceC21252217zR meta_verify_content;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957110auA c957110auA = new C957110auA();
        Companion = c957110auA;
        C21247917yk c21247917yk = new C21247917yk("verify_content", 1, C260390A2g.LIZJ, null);
        meta_verify_content = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        NewAuthenticationInfo__ProtoDecoder$Companion$META$1 newAuthenticationInfo__ProtoDecoder$Companion$META$1 = new NewAuthenticationInfo__ProtoDecoder$Companion$META$1(c957110auA);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.AuthenticationInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(NewAuthenticationInfo.class, c21247617yh, arrayList, newAuthenticationInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public NewAuthenticationInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957110auA.LIZ(flexDataNode);
    }
}

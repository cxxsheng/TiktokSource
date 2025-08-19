package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266460APp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AuthenticationInfo__ProtoDecoder implements IProtoDecoder<AuthenticationInfo> {
    public static final C266460APp Companion;
    public static final InterfaceC21248117ym<AuthenticationInfo> META;
    public static final InterfaceC21252217zR meta_account_type_info;
    public static final InterfaceC21252217zR meta_authentication_badge;
    public static final InterfaceC21252217zR meta_custom_verify;
    public static final InterfaceC21252217zR meta_enterprise_verify_reason;
    public static final InterfaceC21252217zR meta_level_list;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C266460APp c266460APp = new C266460APp();
        Companion = c266460APp;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("custom_verify", 1, c260390A2g, null);
        meta_custom_verify = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("authentication_badge", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(333));
        meta_authentication_badge = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enterprise_verify_reason", 2, c260390A2g, null);
        meta_enterprise_verify_reason = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("account_type_info", 10, new C21247617yh("webcast.data.User.AuthenticationInfo.AccountTypeInfo"), AFLambdaS301S0000000_5.get$arr$(332));
        meta_account_type_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("level_list", 4, new C1607280rop(C260330A2a.LIZJ), null);
        meta_level_list = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2, c21247917yk5};
        AuthenticationInfo__ProtoDecoder$Companion$META$1 authenticationInfo__ProtoDecoder$Companion$META$1 = new AuthenticationInfo__ProtoDecoder$Companion$META$1(c266460APp);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.AuthenticationInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(AuthenticationInfo.class, c21247617yh, arrayList, arrayList2, authenticationInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AuthenticationInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266460APp.LIZ(flexDataNode);
    }
}

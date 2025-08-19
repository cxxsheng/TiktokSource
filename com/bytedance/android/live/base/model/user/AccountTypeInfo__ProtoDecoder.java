package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C0A9F;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AccountTypeInfo__ProtoDecoder implements IProtoDecoder<AccountTypeInfo> {
    public static final C0A9F Companion;
    public static final InterfaceC21248117ym<AccountTypeInfo> META;
    public static final InterfaceC21252217zR meta_account_type_map;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0A9F c0a9f = new C0A9F();
        Companion = c0a9f;
        C21247917yk c21247917yk = new C21247917yk("account_type_map", 1, new C1607300ror(C0A2Z.LIZJ, C260360A2d.LIZJ), null);
        meta_account_type_map = c21247917yk;
        AccountTypeInfo__ProtoDecoder$Companion$META$1 accountTypeInfo__ProtoDecoder$Companion$META$1 = new AccountTypeInfo__ProtoDecoder$Companion$META$1(c0a9f);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.AuthenticationInfo.AccountTypeInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(AccountTypeInfo.class, c21247617yh, arrayList, arrayList2, accountTypeInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AccountTypeInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A9F.LIZ(flexDataNode);
    }
}

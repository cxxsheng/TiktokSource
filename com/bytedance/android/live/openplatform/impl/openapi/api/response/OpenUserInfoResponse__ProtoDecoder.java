package com.bytedance.android.live.openplatform.impl.openapi.api.response;

import X.C1475300oNx;
import X.C1475310oNy;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenUserInfoResponse__ProtoDecoder implements IProtoDecoder<C1475310oNy> {
    public static final C1475300oNx Companion;
    public static final InterfaceC21248117ym<C1475310oNy> META;
    public static final InterfaceC21252217zR meta_user_info;
    public final long __Kcp__timeStamp = 1754645414077L;

    static {
        C1475300oNx c1475300oNx = new C1475300oNx();
        Companion = c1475300oNx;
        C21247917yk c21247917yk = new C21247917yk("user_info", 1, new C21247617yh("webcast.open.api.GetMineInfoResponse.Data.UserInfo"), AFLambdaS328S0000000_30.get$arr$(366));
        meta_user_info = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        OpenUserInfoResponse__ProtoDecoder$Companion$META$1 openUserInfoResponse__ProtoDecoder$Companion$META$1 = new OpenUserInfoResponse__ProtoDecoder$Companion$META$1(c1475300oNx);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetMineInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1475310oNy.class, c21247617yh, arrayList, openUserInfoResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475310oNy decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475300oNx.LIZ(flexDataNode);
    }
}

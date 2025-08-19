package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2384431IFq;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class XiguaParams__ProtoDecoder implements IProtoDecoder<XiguaParams> {
    public static final C2384431IFq Companion;
    public static final InterfaceC21248117ym<XiguaParams> META;
    public static final InterfaceC21252217zR meta_avatar_large;
    public static final InterfaceC21252217zR meta_avatar_medium;
    public static final InterfaceC21252217zR meta_avatar_thumb;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_user_auth_info;
    public static final InterfaceC21252217zR meta_xigua_uid;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C2384431IFq c2384431IFq = new C2384431IFq();
        Companion = c2384431IFq;
        C21247917yk c21247917yk = new C21247917yk("avatar_medium", 11, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(68));
        meta_avatar_medium = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("xigua_uid", 8, C0A2Z.LIZJ, null);
        meta_xigua_uid = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("nick_name", 9, c260390A2g, null);
        meta_nick_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("avatar_thumb", 10, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(69));
        meta_avatar_thumb = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("user_auth_info", 1, c260390A2g, null);
        meta_user_auth_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("avatar_large", 12, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(67));
        meta_avatar_large = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk2};
        XiguaParams__ProtoDecoder$Companion$META$1 xiguaParams__ProtoDecoder$Companion$META$1 = new XiguaParams__ProtoDecoder$Companion$META$1(c2384431IFq);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.XiguaParams");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(XiguaParams.class, c21247617yh, arrayList, xiguaParams__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public XiguaParams decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384431IFq.LIZ(flexDataNode);
    }
}

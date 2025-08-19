package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C957720av9;
import X.C957730avA;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SaasBaseInfo__ProtoDecoder implements IProtoDecoder<C957720av9> {
    public static final C957730avA Companion;
    public static final InterfaceC21248117ym<C957720av9> META;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_host_nickname;
    public static final InterfaceC21252217zR meta_xigua_uid;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957730avA c957730avA = new C957730avA();
        Companion = c957730avA;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("host_nickname", 1, c260390A2g, null);
        meta_host_nickname = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("xigua_uid", 2, C0A2Z.LIZJ, null);
        meta_xigua_uid = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_EXTRA, 100, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        SaasBaseInfo__ProtoDecoder$Companion$META$1 saasBaseInfo__ProtoDecoder$Companion$META$1 = new SaasBaseInfo__ProtoDecoder$Companion$META$1(c957730avA);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.SaasBaseInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C957720av9.class, c21247617yh, arrayList, saasBaseInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C957720av9 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957730avA.LIZ(flexDataNode);
    }
}

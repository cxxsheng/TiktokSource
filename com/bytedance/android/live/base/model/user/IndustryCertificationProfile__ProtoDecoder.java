package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C0ANW;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IndustryCertificationProfile__ProtoDecoder implements IProtoDecoder<IndustryCertificationProfile> {
    public static final C0ANW Companion;
    public static final InterfaceC21248117ym<IndustryCertificationProfile> META;
    public static final InterfaceC21252217zR meta_bg_color;
    public static final InterfaceC21252217zR meta_cert_type;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_content_color;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_schema;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0ANW c0anw = new C0ANW();
        Companion = c0anw;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("content_color", 4, c260390A2g, null);
        meta_content_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(343));
        meta_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("schema", 3, c260390A2g, null);
        meta_schema = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("bg_color", 5, c260390A2g, null);
        meta_bg_color = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("cert_type", 6, C0A2Z.LIZJ, null);
        meta_cert_type = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk, c21247917yk3, c21247917yk2};
        IndustryCertificationProfile__ProtoDecoder$Companion$META$1 industryCertificationProfile__ProtoDecoder$Companion$META$1 = new IndustryCertificationProfile__ProtoDecoder$Companion$META$1(c0anw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.IndustryCertificationProfile");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(IndustryCertificationProfile.class, c21247617yh, arrayList, arrayList2, industryCertificationProfile__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public IndustryCertificationProfile decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANW.LIZ(flexDataNode);
    }
}

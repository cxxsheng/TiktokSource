package com.bytedance.android.live.base.model.user;

import X.C0AJV;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IndustryCertification__ProtoDecoder implements IProtoDecoder<IndustryCertification> {
    public static final C0AJV Companion;
    public static final InterfaceC21248117ym<IndustryCertification> META;
    public static final InterfaceC21252217zR meta_profile;
    public static final InterfaceC21252217zR meta_room;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AJV c0ajv = new C0AJV();
        Companion = c0ajv;
        C21247917yk c21247917yk = new C21247917yk("profile", 1, new C21247617yh("webcast.data.IndustryCertificationProfile"), AFLambdaS301S0000000_5.get$arr$(344));
        meta_profile = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room", 2, new C21247617yh("webcast.data.IndustryCertificationRoom"), AFLambdaS301S0000000_5.get$arr$(345));
        meta_room = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        IndustryCertification__ProtoDecoder$Companion$META$1 industryCertification__ProtoDecoder$Companion$META$1 = new IndustryCertification__ProtoDecoder$Companion$META$1(c0ajv);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.IndustryCertification");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(IndustryCertification.class, c21247617yh, arrayList, arrayList2, industryCertification__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public IndustryCertification decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AJV.LIZ(flexDataNode);
    }
}

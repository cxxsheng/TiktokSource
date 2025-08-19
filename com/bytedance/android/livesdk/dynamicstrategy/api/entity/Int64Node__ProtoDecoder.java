package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C0A2Z;
import X.C1619320s8F;
import X.C1619650s8m;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class Int64Node__ProtoDecoder implements IProtoDecoder<C1619320s8F> {
    public static final C1619650s8m Companion;
    public static final InterfaceC21248117ym<C1619320s8F> META;
    public static final InterfaceC21252217zR meta_value;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619650s8m c1619650s8m = new C1619650s8m();
        Companion = c1619650s8m;
        C21247917yk c21247917yk = new C21247917yk("value", 1, C0A2Z.LIZJ, null);
        meta_value = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        Int64Node__ProtoDecoder$Companion$META$1 int64Node__ProtoDecoder$Companion$META$1 = new Int64Node__ProtoDecoder$Companion$META$1(c1619650s8m);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Int64Node");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1619320s8F.class, c21247617yh, arrayList, int64Node__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619320s8F decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619650s8m.LIZ(flexDataNode);
    }
}

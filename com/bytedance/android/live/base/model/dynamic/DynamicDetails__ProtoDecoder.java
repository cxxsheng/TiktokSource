package com.bytedance.android.live.base.model.dynamic;

import X.C0ALX;
import X.C0AN1;
import X.C21247617yh;
import X.C21247717yi;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class DynamicDetails__ProtoDecoder implements IProtoDecoder<C0AN1> {
    public static final C0ALX Companion;
    public static final InterfaceC21248117ym<C0AN1> META;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ALX c0alx = new C0ALX();
        Companion = c0alx;
        META = new C21247717yi(C0AN1.class, new C21247617yh("webcast.api.moment.LiveDynamicDetailsForAnchorResponse"), new ArrayList(), new DynamicDetails__ProtoDecoder$Companion$META$1(c0alx));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AN1 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new C0AN1();
    }
}

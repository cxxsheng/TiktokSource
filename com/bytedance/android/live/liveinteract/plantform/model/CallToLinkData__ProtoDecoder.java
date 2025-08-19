package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0AIJ;
import X.C0AIM;
import X.C21247617yh;
import X.C21247717yi;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CallToLinkData__ProtoDecoder implements IProtoDecoder<C0AIM> {
    public static final C0AIJ Companion;
    public static final InterfaceC21248117ym<C0AIM> META;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AIJ c0aij = new C0AIJ();
        Companion = c0aij;
        META = new C21247717yi(C0AIM.class, new C21247617yh("webcast.api.linkmic_audience.CallToLinkmicResponse.ResponseData"), new ArrayList(), new CallToLinkData__ProtoDecoder$Companion$META$1(c0aij));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AIM decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new C0AIM();
    }
}

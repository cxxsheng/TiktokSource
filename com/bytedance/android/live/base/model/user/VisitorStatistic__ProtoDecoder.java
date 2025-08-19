package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C955950asI;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VisitorStatistic__ProtoDecoder implements IProtoDecoder<VisitorStatistic> {
    public static final C955950asI Companion;
    public static final InterfaceC21248117ym<VisitorStatistic> META;
    public final long __Kcp__timeStamp = 1754645359118L;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0asI, java.lang.Object] */
    static {
        ?? r0 = new Object() { // from class: X.0asI
        };
        Companion = r0;
        META = new C21247717yi(VisitorStatistic.class, new C21247617yh("webcast.api.user.DressVisitorInfo.VisitorStatistic"), new ArrayList(), new VisitorStatistic__ProtoDecoder$Companion$META$1(r0));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VisitorStatistic decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new VisitorStatistic();
    }
}

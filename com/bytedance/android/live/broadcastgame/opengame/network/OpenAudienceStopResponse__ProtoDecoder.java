package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1475830oOo;
import X.C1475850oOq;
import X.C21247617yh;
import X.C21247717yi;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenAudienceStopResponse__ProtoDecoder implements IProtoDecoder<C1475850oOq> {
    public static final C1475830oOo Companion;
    public static final InterfaceC21248117ym<C1475850oOq> META;
    public final long __Kcp__timeStamp = 1754645414176L;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0oOo, java.lang.Object] */
    static {
        ?? r0 = new Object() { // from class: X.0oOo
        };
        Companion = r0;
        META = new C21247717yi(C1475850oOq.class, new C21247617yh("webcast.open.api.AudienceStopAppletResponse"), new ArrayList(), new OpenAudienceStopResponse__ProtoDecoder$Companion$META$1(r0));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475850oOq decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new C1475850oOq();
    }
}

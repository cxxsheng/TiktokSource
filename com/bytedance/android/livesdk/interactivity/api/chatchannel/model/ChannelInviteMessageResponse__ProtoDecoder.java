package com.bytedance.android.livesdk.interactivity.api.chatchannel.model;

import X.C1579970r6m;
import X.C1580010r6q;
import X.C21247617yh;
import X.C21247717yi;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChannelInviteMessageResponse__ProtoDecoder implements IProtoDecoder<C1580010r6q> {
    public static final C1579970r6m Companion;
    public static final InterfaceC21248117ym<C1580010r6q> META;
    public final long __Kcp__timeStamp = 1754637797171L;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0r6m, java.lang.Object] */
    static {
        ?? r0 = new Object() { // from class: X.0r6m
        };
        Companion = r0;
        META = new C21247717yi(C1580010r6q.class, new C21247617yh("webcast.api.room_channel.ChannelInviteMessageResponse"), new ArrayList(), new ChannelInviteMessageResponse__ProtoDecoder$Companion$META$1(r0));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1580010r6q decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new C1580010r6q();
    }
}

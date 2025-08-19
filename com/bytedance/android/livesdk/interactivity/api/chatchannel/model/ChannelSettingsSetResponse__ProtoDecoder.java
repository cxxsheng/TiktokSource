package com.bytedance.android.livesdk.interactivity.api.chatchannel.model;

import X.C1579980r6n;
import X.C1580020r6r;
import X.C21247617yh;
import X.C21247717yi;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChannelSettingsSetResponse__ProtoDecoder implements IProtoDecoder<C1580020r6r> {
    public static final C1579980r6n Companion;
    public static final InterfaceC21248117ym<C1580020r6r> META;
    public final long __Kcp__timeStamp = 1754637797171L;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0r6n, java.lang.Object] */
    static {
        ?? r0 = new Object() { // from class: X.0r6n
        };
        Companion = r0;
        META = new C21247717yi(C1580020r6r.class, new C21247617yh("webcast.api.room_channel.ChannelSettingsSetResponse"), new ArrayList(), new ChannelSettingsSetResponse__ProtoDecoder$Companion$META$1(r0));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1580020r6r decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new C1580020r6r();
    }
}

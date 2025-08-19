package com.bytedance.android.live.liveinteract.chatroom.chatroom.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C2558709te;
import X.C2560809tz;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AdventureInviteResponse__ProtoDecoder implements IProtoDecoder<C2560809tz> {
    public static final C2558709te Companion;
    public static final InterfaceC21248117ym<C2560809tz> META;
    public final long __Kcp__timeStamp = 1754645379421L;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09te, java.lang.Object] */
    static {
        ?? r0 = new Object() { // from class: X.09te
        };
        Companion = r0;
        META = new C21247717yi(C2560809tz.class, new C21247617yh("webcast.api.linkmic_profit.AdventureInviteResponse.ResponseData"), new ArrayList(), new AdventureInviteResponse__ProtoDecoder$Companion$META$1(r0));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2560809tz decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new C2560809tz();
    }
}

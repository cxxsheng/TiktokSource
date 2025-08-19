package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C266900ARh;
import X.C266910ARi;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleRivalTags__ProtoDecoder implements IProtoDecoder<C266910ARi> {
    public static final C266900ARh Companion;
    public static final InterfaceC21248117ym<C266910ARi> META;
    public final long __Kcp__timeStamp = 1754645391782L;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ARh, java.lang.Object] */
    static {
        ?? r0 = new Object() { // from class: X.0ARh
        };
        Companion = r0;
        META = new C21247717yi(C266910ARi.class, new C21247617yh("webcast.api.linkmic.RivalsResponse.Tags"), new ArrayList(), new BattleRivalTags__ProtoDecoder$Companion$META$1(r0));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266910ARi decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new C266910ARi();
    }
}

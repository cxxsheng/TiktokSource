package com.bytedance.android.livesdk.interactivity.virtualinteract.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C261760A7n;
import X.C261770A7o;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class InteractionCommandResponse__ProtoDecoder implements IProtoDecoder<C261770A7o> {
    public static final C261760A7n Companion;
    public static final InterfaceC21248117ym<C261770A7o> META;
    public static final InterfaceC21252217zR meta_actor_id;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754645421275L;

    static {
        C261760A7n c261760A7n = new C261760A7n();
        Companion = c261760A7n;
        C21247917yk c21247917yk = new C21247917yk("display_text", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1125));
        meta_display_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 1, C260330A2a.LIZJ, null);
        meta_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("actor_id", 2, C0A2Z.LIZJ, null);
        meta_actor_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        InteractionCommandResponse__ProtoDecoder$Companion$META$1 interactionCommandResponse__ProtoDecoder$Companion$META$1 = new InteractionCommandResponse__ProtoDecoder$Companion$META$1(c261760A7n);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.VirtualGameUserCommandResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C261770A7o.class, c21247617yh, arrayList, interactionCommandResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C261770A7o decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C261760A7n.LIZ(flexDataNode);
    }
}

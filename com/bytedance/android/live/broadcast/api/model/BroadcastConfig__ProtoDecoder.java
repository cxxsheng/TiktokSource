package com.bytedance.android.live.broadcast.api.model;

import X.C1463670o5C;
import X.C1463680o5D;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastConfig__ProtoDecoder implements IProtoDecoder<C1463680o5D> {
    public static final C1463670o5C Companion;
    public static final InterfaceC21248117ym<C1463680o5D> META;
    public static final InterfaceC21252217zR meta_enable_live_audio;
    public static final InterfaceC21252217zR meta_enable_live_screenshot;
    public static final InterfaceC21252217zR meta_enable_live_third_party;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754645394370L;

    static {
        C1463670o5C c1463670o5C = new C1463670o5C();
        Companion = c1463670o5C;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("enable_live_audio", 1, c260360A2d, null);
        meta_enable_live_audio = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("enable_live_third_party", 2, c260360A2d, null);
        meta_enable_live_third_party = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("toast", 4, new C21247617yh("webcast.api.room.LiveSenarioMessage.LiveToastMessage"), AFLambdaS328S0000000_30.get$arr$(26));
        meta_toast = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("enable_live_screenshot", 3, c260360A2d, null);
        meta_enable_live_screenshot = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2};
        BroadcastConfig__ProtoDecoder$Companion$META$1 broadcastConfig__ProtoDecoder$Companion$META$1 = new BroadcastConfig__ProtoDecoder$Companion$META$1(c1463670o5C);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.LiveSenarioMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1463680o5D.class, c21247617yh, arrayList, broadcastConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1463680o5D decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1463670o5C.LIZ(flexDataNode);
    }
}

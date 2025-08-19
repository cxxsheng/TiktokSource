package com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2550009sF;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ScreenShotCheatDetectRequest__ProtoDecoder implements IProtoDecoder<ScreenShotCheatDetectRequest> {
    public static final C2550009sF Companion;
    public static final InterfaceC21248117ym<ScreenShotCheatDetectRequest> META;
    public static final InterfaceC21252217zR meta_data;
    public final long __Kcp__timeStamp = 1754645549138L;

    static {
        C2550009sF c2550009sF = new C2550009sF();
        Companion = c2550009sF;
        C21247917yk c21247917yk = new C21247917yk("data", 1, C260390A2g.LIZJ, null);
        meta_data = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ScreenShotCheatDetectRequest__ProtoDecoder$Companion$META$1 screenShotCheatDetectRequest__ProtoDecoder$Companion$META$1 = new ScreenShotCheatDetectRequest__ProtoDecoder$Companion$META$1(c2550009sF);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ScreenShotCheatDetectRequest");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ScreenShotCheatDetectRequest.class, c21247617yh, arrayList, screenShotCheatDetectRequest__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ScreenShotCheatDetectRequest decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2550009sF.LIZ(flexDataNode);
    }
}

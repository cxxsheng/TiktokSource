package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2478409gh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SyncStreamResponseData__ProtoDecoder implements IProtoDecoder<SyncStreamResponseData> {
    public static final C2478409gh Companion;
    public static final InterfaceC21248117ym<SyncStreamResponseData> META;
    public static final InterfaceC21252217zR meta_status_code;
    public final long __Kcp__timeStamp = 1754645402528L;

    static {
        C2478409gh c2478409gh = new C2478409gh();
        Companion = c2478409gh;
        C21247917yk c21247917yk = new C21247917yk("status_code", 1, C0A2Z.LIZJ, null);
        meta_status_code = c21247917yk;
        SyncStreamResponseData__ProtoDecoder$Companion$META$1 syncStreamResponseData__ProtoDecoder$Companion$META$1 = new SyncStreamResponseData__ProtoDecoder$Companion$META$1(c2478409gh);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.im.SendSyncStreamInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(SyncStreamResponseData.class, c21247617yh, arrayList, arrayList2, syncStreamResponseData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public SyncStreamResponseData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2478409gh.LIZ(flexDataNode);
    }
}

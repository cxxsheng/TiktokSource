package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C264620AIn;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VideoEqualRoomRtcInfo__ProtoDecoder implements IProtoDecoder<VideoEqualRoomRtcInfo> {
    public static final C264620AIn Companion;
    public static final InterfaceC21248117ym<VideoEqualRoomRtcInfo> META;
    public static final InterfaceC21252217zR meta_rtc_info_map;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C264620AIn c264620AIn = new C264620AIn();
        Companion = c264620AIn;
        C21247917yk c21247917yk = new C21247917yk("rtc_info_map", 1, new C1607300ror(C0A2Z.LIZJ, C260390A2g.LIZJ), null);
        meta_rtc_info_map = c21247917yk;
        VideoEqualRoomRtcInfo__ProtoDecoder$Companion$META$1 videoEqualRoomRtcInfo__ProtoDecoder$Companion$META$1 = new VideoEqualRoomRtcInfo__ProtoDecoder$Companion$META$1(c264620AIn);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VideoEqualRoomRtcInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(VideoEqualRoomRtcInfo.class, c21247617yh, arrayList, arrayList2, videoEqualRoomRtcInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VideoEqualRoomRtcInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264620AIn.LIZ(flexDataNode);
    }
}

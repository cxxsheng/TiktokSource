package X;

import com.bytedance.android.livesdk.message.model.KtvContestSupportMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2464209eP {
    public static InterfaceC21248117ym LIZIZ() {
        return KtvContestSupportMessage__ProtoDecoder.META;
    }

    public static C2464309eQ LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2464309eQ c2464309eQ = new C2464309eQ();
        KtvContestSupportMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = KtvContestSupportMessage__ProtoDecoder.meta_support_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2464309eQ.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = KtvContestSupportMessage__ProtoDecoder.meta_supportee_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2464309eQ.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = KtvContestSupportMessage__ProtoDecoder.meta_supportor_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2464309eQ.c = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = KtvContestSupportMessage__ProtoDecoder.meta_song_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2464309eQ.d = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = KtvContestSupportMessage__ProtoDecoder.meta_song_unique_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2464309eQ.e = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = KtvContestSupportMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2464309eQ.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return c2464309eQ;
    }
}

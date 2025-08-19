package X;

import com.bytedance.android.live.base.model.feed.FeedExtra_LogPb__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263760AFf {
    public static InterfaceC21248117ym LIZIZ() {
        return FeedExtra_LogPb__ProtoDecoder.META;
    }

    public static C263770AFg LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C263770AFg c263770AFg = new C263770AFg();
        FeedExtra_LogPb__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FeedExtra_LogPb__ProtoDecoder.meta_impr_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c263770AFg.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c263770AFg;
    }
}

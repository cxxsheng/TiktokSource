package X;

import com.bytedance.android.live.liveinteract.multianchor.model.BizExtra;
import com.bytedance.android.live.liveinteract.multianchor.model.BizExtra__ProtoDecoder;
import com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260410A2i {
    public static InterfaceC21248117ym LIZIZ() {
        return BizExtra__ProtoDecoder.META;
    }

    public static BizExtra LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BizExtra bizExtra = new BizExtra();
        ((ReflectiveFlexDataNode) bizExtra.getDataNode()).setupFieldValueMapFrom(dataNode);
        BizExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BizExtra__ProtoDecoder.meta_open_game;
        if (dataNode.contains(interfaceC21252217zR)) {
            bizExtra.openGameInfo = (OpenGameInfo) dataNode.get(interfaceC21252217zR);
        }
        return bizExtra;
    }
}

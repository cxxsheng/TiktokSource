package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.VSBar;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSBar__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSItemBar;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABE {
    public static VSBar LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VSBar vSBar = new VSBar();
        VSBar__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSBar__ProtoDecoder.meta_item_bar;
        if (dataNode.contains(interfaceC21252217zR)) {
            vSBar.itemBar = (VSItemBar) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSBar__ProtoDecoder.meta_item_comment;
        if (dataNode.contains(interfaceC21252217zR2)) {
            vSBar.itemComment = (VSItemBar) dataNode.get(interfaceC21252217zR2);
        }
        return vSBar;
    }
}

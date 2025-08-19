package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.MatchDrawer;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSConfigDrawer;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSConfigDrawer__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262550AAo {
    public static VSConfigDrawer LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VSConfigDrawer vSConfigDrawer = new VSConfigDrawer();
        VSConfigDrawer__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSConfigDrawer__ProtoDecoder.meta_drawer_background;
        if (dataNode.contains(interfaceC21252217zR)) {
            vSConfigDrawer.drawerBackground = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSConfigDrawer__ProtoDecoder.meta_drawer;
        if (dataNode.contains(interfaceC21252217zR2)) {
            vSConfigDrawer.drawer = (MatchDrawer) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VSConfigDrawer__ProtoDecoder.meta_drawer_label;
        if (dataNode.contains(interfaceC21252217zR3)) {
            vSConfigDrawer.drawerLabel = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        return vSConfigDrawer;
    }
}

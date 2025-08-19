package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ShopHeaderIcon;
import com.bytedance.android.live.base.model.user.ShopHeaderIcon__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953780aon {
    public static ShopHeaderIcon LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ShopHeaderIcon shopHeaderIcon = new ShopHeaderIcon();
        ShopHeaderIcon__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShopHeaderIcon__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            shopHeaderIcon.type = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShopHeaderIcon__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            shopHeaderIcon.url = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return shopHeaderIcon;
    }
}

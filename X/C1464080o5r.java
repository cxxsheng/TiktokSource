package X;

import com.bytedance.android.live.broadcast.api.model.WelfarePermissionInfo;
import com.bytedance.android.live.broadcast.api.model.WelfarePermissionInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464080o5r {
    public static WelfarePermissionInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        WelfarePermissionInfo welfarePermissionInfo = new WelfarePermissionInfo();
        WelfarePermissionInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WelfarePermissionInfo__ProtoDecoder.meta_available;
        if (dataNode.contains(interfaceC21252217zR)) {
            welfarePermissionInfo.available = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WelfarePermissionInfo__ProtoDecoder.meta_setting_page_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            welfarePermissionInfo.settingPageUrl = (String) dataNode.get(interfaceC21252217zR2);
        }
        return welfarePermissionInfo;
    }
}

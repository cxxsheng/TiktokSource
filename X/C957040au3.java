package X;

import com.bytedance.android.live.base.model.user.MyLiveUIConfig;
import com.bytedance.android.live.base.model.user.MyLiveUIConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0au3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957040au3 {
    public static MyLiveUIConfig LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MyLiveUIConfig myLiveUIConfig = new MyLiveUIConfig();
        MyLiveUIConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MyLiveUIConfig__ProtoDecoder.meta_group;
        if (dataNode.contains(interfaceC21252217zR)) {
            myLiveUIConfig.group = (String) dataNode.get(interfaceC21252217zR);
        }
        return myLiveUIConfig;
    }
}

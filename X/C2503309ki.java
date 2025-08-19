package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.stamp.PreAppStartResponse.Data")
/* renamed from: X.09ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2503309ki implements InterfaceC2508409lX {
    public static final C21247717yi b = new C21247717yi(C2503309ki.class, new C21247617yh("webcast.api.stamp.PreAppStartResponse.Data"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2503309ki.class)));
    public final transient ReflectiveFlexDataNode a = new ReflectiveFlexDataNode(this);

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }
}

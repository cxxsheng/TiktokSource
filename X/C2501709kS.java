package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.game.api.StopGameResponse.ResponseData")
/* renamed from: X.09kS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2501709kS implements InterfaceC2508409lX {
    public static final C21247717yi b = new C21247717yi(C2501709kS.class, new C21247617yh("webcast.game.api.StopGameResponse.ResponseData"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2501709kS.class)));
    public final transient ReflectiveFlexDataNode a = new ReflectiveFlexDataNode(this);

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }
}

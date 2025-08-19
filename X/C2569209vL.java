package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.gift.AudienceGiftAuthUpdateResponse.Data")
/* renamed from: X.09vL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2569209vL implements InterfaceC2508409lX {
    public static final C21247717yi b = new C21247717yi(C2569209vL.class, new C21247617yh("webcast.api.gift.AudienceGiftAuthUpdateResponse.Data"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2569209vL.class)));
    public final transient ReflectiveFlexDataNode a = new ReflectiveFlexDataNode(this);

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }
}

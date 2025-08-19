package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A8Y, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A8Y implements InterfaceC2508409lX {
    public static final C21247717yi b = new C21247717yi(C0A8Y.class, new C21247617yh("webcast.api.linkmic_audience.GetAvatarAuditResponse.ResponseData"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0A8Y.class)));
    public final transient ReflectiveFlexDataNode a = new ReflectiveFlexDataNode(this);

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{auditResult=");
        sb.append(0L);
        sb.append(", reason=");
        sb.append("null");
        sb.append(", auditId=");
        sb.append(0L);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

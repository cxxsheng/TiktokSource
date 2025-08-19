package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.CheckSellingPointRejectType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.stamp.CheckSellingPointResponse.Data")
/* renamed from: X.09xv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2585209xv implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("is_pass")
    public final boolean a;

    @SerializedName("reject_reason_type")
    public final int b;

    @SerializedName("reject_reason")
    public final String c;
    public final transient ReflectiveFlexDataNode d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2585209xv)) {
            return false;
        }
        C2585209xv c2585209xv = (C2585209xv) obj;
        return this.a == c2585209xv.a && this.b == c2585209xv.b && Intrinsics.areEqual(this.c, c2585209xv.c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final int hashCode() {
        int i = (((this.a ? 1231 : 1237) * 31) + this.b) * 31;
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckSellingPointResponse(isPass=");
        sb.append(this.a);
        sb.append(", rejectType=");
        sb.append(this.b);
        sb.append(", rejectReason=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.b;
    }

    public final boolean LIZIZ() {
        return this.a;
    }

    public final String getRejectReason() {
        return this.c;
    }

    public C2585209xv() {
        this(false, CheckSellingPointRejectType.UNKNOWN.ordinal(), null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("reject_reason_type", 3, C260330A2a.LIZJ, null), new C21247917yk("reject_reason", 2, C260390A2g.LIZJ, null), new C21247917yk("is_pass", 1, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2585209xv.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.CheckSellingPointResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2585209xv.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2585209xv(ProtoReader reader) {
        this(false, CheckSellingPointRejectType.UNKNOWN.ordinal(), null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public C2585209xv(boolean z, int i, String str) {
        this.a = z;
        this.b = i;
        this.c = str;
        this.d = new ReflectiveFlexDataNode(this);
    }
}

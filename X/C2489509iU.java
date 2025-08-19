package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("open.private.im_api.UpdatePrivateMsgTabStatusResponse.Data")
/* renamed from: X.09iU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2489509iU implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("status_code")
    public final int a;

    @SerializedName("status_msg")
    public final String b;
    public final transient ReflectiveFlexDataNode c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2489509iU)) {
            return false;
        }
        C2489509iU c2489509iU = (C2489509iU) obj;
        return this.a == c2489509iU.a && Intrinsics.areEqual(this.b, c2489509iU.b);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdatePrivateMsgTabStatusResponse(statusCode=");
        sb.append(this.a);
        sb.append(", statusMsg=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatusCode() {
        return this.a;
    }

    public C2489509iU() {
        this(0, null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("status_code", 1, C0A2Z.LIZJ, null), new C21247917yk("status_msg", 2, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2489509iU.class));
        C21247617yh c21247617yh = new C21247617yh("open.private.im_api.UpdatePrivateMsgTabStatusResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2489509iU.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2489509iU(ProtoReader reader) {
        this(0, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public C2489509iU(int i, String str) {
        this.a = i;
        this.b = str;
        this.c = new ReflectiveFlexDataNode(this);
    }
}

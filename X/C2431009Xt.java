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

@ProtoMessage("webcast.gameplay.cloudgaming.CloudgamingPayOrderResponse.Data")
/* renamed from: X.09Xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2431009Xt implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("live_payment_sdk_param")
    public String a;

    @SerializedName("is_new_payment_link")
    public boolean b;
    public final transient ReflectiveFlexDataNode c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2431009Xt)) {
            return false;
        }
        C2431009Xt c2431009Xt = (C2431009Xt) obj;
        return Intrinsics.areEqual(this.a, c2431009Xt.a) && this.b == c2431009Xt.b;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        String str = this.a;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.b ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PayOrderResponse(livePaymentSdkParam=");
        sb.append(this.a);
        sb.append(", isWalletPayment=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2431009Xt() {
        this("", true);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("is_new_payment_link", 3, C260360A2d.LIZJ, null), new C21247917yk("live_payment_sdk_param", 1, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2431009Xt.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.cloudgaming.CloudgamingPayOrderResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2431009Xt.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2431009Xt(ProtoReader reader) {
        this("", true);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public C2431009Xt(String str, boolean z) {
        this.a = str;
        this.b = z;
        this.c = new ReflectiveFlexDataNode(this);
    }
}

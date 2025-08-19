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

@ProtoMessage("open.promotion.api.IsShowSendCouponEntranceResponse.Data")
/* renamed from: X.0A4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260910A4g implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("status_code")
    public final int a;

    @SerializedName("status_msg")
    public final String b;

    @SerializedName("show_entrance_result")
    public final boolean c;

    @SerializedName("jump_url")
    public String d;

    @SerializedName("copy_writing")
    public final String e;
    public final transient ReflectiveFlexDataNode f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C260910A4g)) {
            return false;
        }
        C260910A4g c260910A4g = (C260910A4g) obj;
        return this.a == c260910A4g.a && Intrinsics.areEqual(this.b, c260910A4g.b) && this.c == c260910A4g.c && Intrinsics.areEqual(this.d, c260910A4g.d) && Intrinsics.areEqual(this.e, c260910A4g.e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.c ? 1231 : 1237)) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponEntranceInfo(statusCode=");
        sb.append(this.a);
        sb.append(", statusMsg=");
        sb.append(this.b);
        sb.append(", showEntrance=");
        sb.append(this.c);
        sb.append(", jumpUrl=");
        sb.append(this.d);
        sb.append(", description=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.c;
    }

    public final String getJumpUrl() {
        return this.d;
    }

    public final int getStatusCode() {
        return this.a;
    }

    public C260910A4g() {
        this(0, null, false, null, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("status_code", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("status_msg", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("show_entrance_result", 3, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk4 = new C21247917yk("jump_url", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("copy_writing", 5, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C260910A4g.class));
        C21247617yh c21247617yh = new C21247617yh("open.promotion.api.IsShowSendCouponEntranceResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C260910A4g.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C260910A4g(ProtoReader reader) {
        this(0, null, false, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    public C260910A4g(int i, String str, boolean z, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.e = str3;
        this.f = new ReflectiveFlexDataNode(this);
    }
}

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

@ProtoMessage("open.private.im_api.GetPrivateMsgTabInfoResponse.Data")
/* renamed from: X.0oK6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472910oK6 implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("status_code")
    public final int a;

    @SerializedName("status_msg")
    public final String b;

    @SerializedName("tab_text")
    public final String c;

    @SerializedName("tab_status")
    public final int d;

    @SerializedName("tab_desc")
    public final String e;

    @SerializedName("setting_desc")
    public final String f;
    public final transient ReflectiveFlexDataNode g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1472910oK6)) {
            return false;
        }
        C1472910oK6 c1472910oK6 = (C1472910oK6) obj;
        return this.a == c1472910oK6.a && Intrinsics.areEqual(this.b, c1472910oK6.b) && Intrinsics.areEqual(this.c, c1472910oK6.c) && this.d == c1472910oK6.d && Intrinsics.areEqual(this.e, c1472910oK6.e) && Intrinsics.areEqual(this.f, c1472910oK6.f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.d) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetPrivateMsgTabInfoResponse(statusCode=");
        sb.append(this.a);
        sb.append(", statusMsg=");
        sb.append(this.b);
        sb.append(", tabText=");
        sb.append(this.c);
        sb.append(", tabStatus=");
        sb.append(this.d);
        sb.append(", tabDesc=");
        sb.append(this.e);
        sb.append(", settingDesc=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.f;
    }

    public final String LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.c;
    }

    public final int getStatusCode() {
        return this.a;
    }

    public final boolean isEnable() {
        if (this.d == 1) {
            return true;
        }
        return false;
    }

    public C1472910oK6() {
        this(0, null, null, 0, null, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("status_code", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("status_msg", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("tab_text", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("tab_status", 5, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk5 = new C21247917yk("tab_desc", 4, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("setting_desc", 6, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk3, c21247917yk6, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C1472910oK6.class));
        C21247617yh c21247617yh = new C21247617yh("open.private.im_api.GetPrivateMsgTabInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C1472910oK6.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1472910oK6(ProtoReader reader) {
        this(0, null, null, 0, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    public C1472910oK6(int i, String str, String str2, int i2, String str3, String str4) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = str3;
        this.f = str4;
        this.g = new ReflectiveFlexDataNode(this);
    }
}

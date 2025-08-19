package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2597109zq implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("call_duration")
    public long b;

    @SerializedName("link_threshold")
    public long c;

    @SerializedName("auto_open")
    public boolean d;

    @SerializedName("is_open")
    public boolean e;

    @SerializedName("enable_setting")
    public boolean f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2597109zq(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2597109zq() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestLinkContent(callDuration=");
        sb.append(this.b);
        sb.append(", linkThreshold=");
        sb.append(this.c);
        sb.append(", isAutoOpen=");
        sb.append(this.d);
        sb.append(", isOpen=");
        sb.append(this.e);
        sb.append(", enableSetting=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("call_duration", 2, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("link_threshold", 1, c0a2z, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("auto_open", 3, c260360A2d, null);
        C21247917yk c21247917yk4 = new C21247917yk("is_open", 4, c260360A2d, null);
        C21247917yk c21247917yk5 = new C21247917yk("enable_setting", 5, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2597109zq.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GuestLinkContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2597109zq.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

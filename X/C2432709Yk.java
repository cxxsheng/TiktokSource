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

@ProtoMessage("webcast.data.AnchorAudioConf")
/* renamed from: X.09Yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2432709Yk implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("status")
    public int a;

    @SerializedName("switcher_welcome")
    public int b;

    @SerializedName("switcher_thanks")
    public int c;

    @SerializedName("switcher_congrats")
    public int d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2432709Yk(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public C2432709Yk() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorAsrSwitchStatus(status=");
        sb.append(this.a);
        sb.append(", switchWelcome=");
        sb.append(this.b);
        sb.append(", switchThanks=");
        sb.append(this.c);
        sb.append(", switchCongrats=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("switcher_welcome", 2, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("switcher_congrats", 4, c0a2z, null), new C21247917yk("switcher_thanks", 3, c0a2z, null), c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2432709Yk.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorAudioConf");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2432709Yk.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2432709Yk) {
            C2432709Yk c2432709Yk = (C2432709Yk) obj;
            if (this.a == c2432709Yk.a && this.b == c2432709Yk.b && this.c == c2432709Yk.c && this.d == c2432709Yk.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}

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

@ProtoMessage("webcast.api.stamp.GetIconBackGroundResponse.Data")
/* renamed from: X.09t7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2555409t7 implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("RGB")
    public final String a;

    @SerializedName("word_RGB")
    public final String b;
    public final transient ReflectiveFlexDataNode c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2555409t7)) {
            return false;
        }
        C2555409t7 c2555409t7 = (C2555409t7) obj;
        return Intrinsics.areEqual(this.a, c2555409t7.a) && Intrinsics.areEqual(this.b, c2555409t7.b);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetIconBackgroundResponse(iconBackgroundColor=");
        sb.append(this.a);
        sb.append(", textPosterTitleColor=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public C2555409t7() {
        this(null, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("RGB", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("word_RGB", 3, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2555409t7.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.GetIconBackGroundResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2555409t7.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2555409t7(ProtoReader reader) {
        this(null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public C2555409t7(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = new ReflectiveFlexDataNode(this);
    }
}

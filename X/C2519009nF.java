package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09nF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2519009nF implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("id")
    public Long b;

    @SerializedName("open_id")
    public String c;

    @SerializedName("avatar_thumb")
    public IImageModel d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2519009nF(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2519009nF() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        Long l = this.b;
        int iHashCode3 = 0;
        if (l != null) {
            iHashCode = l.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.c;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        IImageModel iImageModel = this.d;
        if (iImageModel != null) {
            iHashCode3 = iImageModel.hashCode();
        }
        return i2 + iHashCode3;
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null), new C21247917yk("avatar_thumb", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(259)), new C21247917yk("id", 1, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2519009nF.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RecommendRealTimeChorusShowUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2519009nF.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C2519009nF.class, obj.getClass())) {
            return false;
        }
        C2519009nF c2519009nF = (C2519009nF) obj;
        if (!Intrinsics.areEqual(this.b, c2519009nF.b) || !Intrinsics.areEqual(this.c, c2519009nF.c) || !Intrinsics.areEqual(this.d, c2519009nF.d)) {
            return false;
        }
        return true;
    }
}

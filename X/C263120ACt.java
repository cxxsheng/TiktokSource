package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.ShareListResponse.ResponseUserData")
/* renamed from: X.0ACt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263120ACt implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("UserId")
    public long b;

    @SerializedName("SecureUserID")
    public String c;

    @SerializedName("RelationType")
    public int d;

    @SerializedName("Text")
    public String e;

    @SerializedName("TextType")
    public int f;

    @SerializedName("Score")
    public float g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C263120ACt() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = "";
        this.e = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("UserId", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("SecureUserID", 2, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, new C21247917yk("Score", 6, C260370A2e.LIZJ, null), c21247917yk, new C21247917yk("RelationType", 3, c260330A2a, null), new C21247917yk("Text", 4, c260390A2g, null), new C21247917yk("TextType", 5, c260330A2a, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C263120ACt.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ShareListResponse.ResponseUserData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C263120ACt.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C263120ACt(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = "";
        this.e = "";
        reflectiveFlexDataNode.initWith(reader, h);
    }
}

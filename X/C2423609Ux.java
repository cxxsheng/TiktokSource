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

@ProtoMessage("webcast.im.OfChannelShowlistSyncData")
/* renamed from: X.09Ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2423609Ux implements InterfaceC2508409lX {
    public static final C21247717yi k;

    @SerializedName("channel_uid")
    public long a;

    @SerializedName("channel_openid")
    public String b;

    @SerializedName("channel_anchor_id")
    public long c;

    @SerializedName("channel_anchor_open_id")
    public String d;

    @SerializedName("showlist_text")
    public String e;

    @SerializedName("showlist_schema")
    public String f;

    @SerializedName("showlist_name")
    public String g;

    @SerializedName("channel_name")
    public String h;

    @SerializedName("showlist_id")
    public long i;
    public final transient ReflectiveFlexDataNode j;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.j;
    }

    public C2423609Ux() {
        this.b = "0";
        this.d = "0";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.j = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("channel_uid", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("channel_openid", 5000, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("channel_anchor_id", 2, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("channel_anchor_open_id", 5001, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("showlist_text", 3, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("showlist_schema", 4, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("showlist_name", 5, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("channel_name", 6, c260390A2g, null), c21247917yk2, c21247917yk7, c21247917yk6, c21247917yk4, c21247917yk, c21247917yk3, new C21247917yk("showlist_id", 7, c0a2z, null), c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2423609Ux.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.OfChannelShowlistSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(C2423609Ux.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2423609Ux(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "0";
        this.d = "0";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.j = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
    }
}

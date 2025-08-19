package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.OfficialAccount")
/* renamed from: X.09qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2540409qh implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName(Constants.APP_ID)
    public int a;

    @SerializedName("user_id")
    public long b;

    @SerializedName("nick_name")
    public String c;

    @SerializedName("avatar_uri")
    public String d;

    @SerializedName("sec_uid")
    public String e;

    @SerializedName("fans_num")
    public String f;

    @SerializedName("is_follow")
    public boolean g;
    public final transient ReflectiveFlexDataNode h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public C2540409qh() {
        this.c = "";
        this.d = "";
        this.f = "";
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 1, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("user_id", 2, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("nick_name", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("avatar_uri", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("sec_uid", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("fans_num", 6, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("is_follow", 7, C260360A2d.LIZJ, null), c21247917yk5, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2540409qh.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.OfficialAccount");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C2540409qh.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2540409qh(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.c = "";
        this.d = "";
        this.f = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }
}

package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09Z8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09Z8 implements InterfaceC2508409lX {
    public static final C21247717yi l;

    @SerializedName("task_id")
    public int a;

    @SerializedName("task_type")
    public int b;

    @SerializedName("reward_type")
    public int c;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String d;

    @SerializedName("sub_title")
    public String e;

    @SerializedName("icon_url")
    public String f;

    @SerializedName("bg_pic_url")
    public String g;
    public final transient ReflectiveFlexDataNode h;

    @SerializedName("reward_amount")
    public long i;

    @SerializedName("tip")
    public String j;

    @SerializedName("finish_sound")
    public String k;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public C09Z8() {
        this.h = new ReflectiveFlexDataNode(this);
        this.j = "";
        this.k = "";
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("task_id", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("task_type", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("reward_type", 3, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("reward_amount", 8, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_TITLE, 4, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("sub_title", 5, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("icon_url", 6, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("bg_pic_url", 7, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("tip", 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("finish_sound", 10, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk3, c21247917yk, c21247917yk9, c21247917yk10, c21247917yk2, c21247917yk5, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09Z8.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TaskRewardToast");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        l = new C21247717yi(C09Z8.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C09Z8(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        this.j = "";
        this.k = "";
        reflectiveFlexDataNode.initWith(reader, l);
    }
}

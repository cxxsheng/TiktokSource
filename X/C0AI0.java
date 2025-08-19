package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AI0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AI0 implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("set_status")
    public boolean a;

    @SerializedName("user_gift_switch")
    public long b;

    @SerializedName("user_gift_off_reason")
    public long c;

    @IgnoreProtoFieldCheck
    @SerializedName("fail_message")
    public String d;

    @SerializedName("anchor_user_relation_switch")
    public long e;

    @SerializedName("face_gift_switch")
    public long f;

    @SerializedName("gift_diamond_level")
    public long g;
    public final transient ReflectiveFlexDataNode h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public C0AI0() {
        this.b = 2L;
        this.e = 1L;
        this.f = 1L;
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("set_status", 1, C260360A2d.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("user_gift_switch", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("user_gift_off_reason", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("fail_message", 4, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk5 = new C21247917yk("anchor_user_relation_switch", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("face_gift_switch", 7, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("gift_diamond_level", 8, c0a2z, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk7, c21247917yk5, c21247917yk, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AI0.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.UserSettingResponse.UserSetting");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C0AI0.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AI0(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = 2L;
        this.e = 1L;
        this.f = 1L;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }
}

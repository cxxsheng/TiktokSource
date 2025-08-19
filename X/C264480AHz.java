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

/* renamed from: X.0AHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264480AHz implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("profile_style")
    public long a;

    @SerializedName("user_gift_switch")
    public long b;

    @SerializedName("user_gift_off_reason")
    public long c;

    @IgnoreProtoFieldCheck
    @SerializedName("fail_message")
    public String d;

    @SerializedName("anchor_user_relation_switch")
    public long e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public C264480AHz() {
        this.b = 2L;
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("profile_style", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("user_gift_switch", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("user_gift_off_reason", 3, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, new C21247917yk("anchor_user_relation_switch", 5, c0a2z, null), new C21247917yk("fail_message", 4, C260390A2g.LIZJ, null), c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C264480AHz.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.GetUserSettingResponse.UserSetting");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C264480AHz.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C264480AHz(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = 2L;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}

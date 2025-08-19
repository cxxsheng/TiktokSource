package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.BeSubscribedUserInfo")
/* renamed from: X.0AGR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGR implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("UserID")
    public long a;

    @SerializedName("DistributionScenes")
    public long b;

    @SerializedName("IsLiving")
    public long c;

    @SerializedName("FeedTimeMs")
    public long d;

    @SerializedName("SubscribeTimeMs")
    public long e;

    @SerializedName("RoomID")
    public long f;
    public final transient ReflectiveFlexDataNode g;

    @SerializedName("open_id")
    public String h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public C0AGR() {
        this.g = new ReflectiveFlexDataNode(this);
        this.h = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("UserID", 2, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("DistributionScenes", 3, c0a2z, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("IsLiving", 4, c0a2z, null), c21247917yk2, c21247917yk, new C21247917yk("SubscribeTimeMs", 6, c0a2z, null), new C21247917yk("RoomID", 7, c0a2z, null), new C21247917yk("FeedTimeMs", 5, c0a2z, null), c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AGR.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BeSubscribedUserInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C0AGR.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void LIZ(String uidStr) {
        Intrinsics.checkNotNullParameter(uidStr, "uidStr");
        this.a = UserIdCompat.Companion.toAwemeUserId(uidStr);
        this.h = uidStr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AGR(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        this.h = "";
        reflectiveFlexDataNode.initWith(reader, i);
    }
}

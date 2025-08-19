package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.MvVideoType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264810AJg implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("vid")
    public String b;

    @SerializedName("play_auth_token")
    public String c;

    @SerializedName("video_type")
    public int d;

    @SerializedName("frame_color_data")
    public List<C0AJX> e;

    @SerializedName("video_url")
    public List<String> f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C264810AJg() {
        this.a = new ReflectiveFlexDataNode(this);
        this.d = MvVideoType.VIDEO_TYPE_NORMAL_MATERIAL.getValue();
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("vid", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("play_auth_token", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("video_type", 3, C260330A2a.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("video_url", 5, new C1607280rop(c260390A2g), null), c21247917yk2, new C21247917yk("frame_color_data", 4, new C1607280rop(new C21247617yh("webcast.data.KtvAtmosphereVideoFrameColorData")), new AObjectS15S0000000_5(295)), c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C264810AJg.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KtvAtmosphereVideoInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C264810AJg.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C264810AJg(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.d = MvVideoType.VIDEO_TYPE_NORMAL_MATERIAL.getValue();
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.e == null) {
            this.e = new ArrayList();
        }
        if (this.f == null) {
            this.f = new ArrayList();
        }
    }
}

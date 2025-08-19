package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.PreviewStreamInfo")
/* renamed from: X.0o51, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463560o51 implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f3380m;

    @SerializedName("preschedule_key")
    public String a;

    @SerializedName("expire_time")
    public int b;

    @SerializedName("sdk_params")
    public String c;

    @SerializedName("speed_test_url")
    public String d;

    @SerializedName("speed_test_key")
    public String e;

    @SerializedName("by_push_select")
    public boolean f;

    @SerializedName("schedule_speed_test_url")
    public String g;
    public int h;
    public int i;
    public String j;
    public LiveMode k;
    public final transient ReflectiveFlexDataNode l;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.l;
    }

    public final int getHeight() {
        return this.i;
    }

    public final String getResolutionKey() {
        return this.j;
    }

    public final int getWidth() {
        return this.h;
    }

    public C1463560o51() {
        this.a = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.g = "";
        this.j = "";
        this.l = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("preschedule_key", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("expire_time", 2, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("sdk_params", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("speed_test_url", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("speed_test_key", 5, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, new C21247917yk("schedule_speed_test_url", 7, c260390A2g, null), new C21247917yk("by_push_select", 6, C260360A2d.LIZJ, null), c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C1463560o51.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PreviewStreamInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        f3380m = new C21247717yi(C1463560o51.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1463560o51(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.g = "";
        this.j = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.l = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f3380m);
    }
}

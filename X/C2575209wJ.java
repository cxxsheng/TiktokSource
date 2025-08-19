package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.ProductListRefreshMessage")
/* renamed from: X.09wJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2575209wJ extends C0OTH implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("update_ts")
    public long b;

    @SerializedName("update_toast")
    public String c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2575209wJ(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C2575209wJ() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    @Override // X.C0OTH
    public final String LIZ() {
        try {
            String json = new Gson().toJson(this);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.mo.pro250", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return toString();
        }
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("update_ts", 1, C0A2Z.LIZJ, null), new C21247917yk("update_toast", 2, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2575209wJ.class));
        C21247617yh c21247617yh = new C21247617yh("live.ProductListRefreshMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        e = new C21247717yi(C2575209wJ.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

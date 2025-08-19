package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09iW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2489709iW implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("event")
    public Long b;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2489709iW() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = 0L;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("event", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk(MiPushMessage.KEY_EXTRA, 2, new C1607300ror(c260390A2g, c260390A2g), null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2489709iW.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.HighlightAreaContainer.Trigger");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2489709iW.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2489709iW(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = 0L;
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
    }
}

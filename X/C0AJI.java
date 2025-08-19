package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AJI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJI implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("plugin_info")
    @IgnoreProtoDecode
    public String a;

    @SerializedName("card_name")
    @IgnoreProtoDecode
    public String b;

    @SerializedName("buff_level")
    @IgnoreProtoDecode
    public int c;
    public final transient ReflectiveFlexDataNode d;

    @SerializedName("valid_mask")
    public int e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AJI(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C0AJI() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    public final String LIZ() {
        if ((this.e & 1) > 0) {
            return this.a;
        }
        return null;
    }

    public final int getBuffLevel() {
        if ((this.e & 4) > 0) {
            return this.c;
        }
        return 0;
    }

    public final String getCardName() {
        if ((this.e & 2) > 0) {
            return this.b;
        }
        return null;
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("valid_mask", 1, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AJI.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.NextSendParams");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        f = new C21247717yi(C0AJI.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

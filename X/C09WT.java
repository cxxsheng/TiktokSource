package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IDynamicConfig;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.NotifyEffectMessage.DynamicConfig")
/* renamed from: X.09WT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WT implements IDynamicConfig, InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("stay_time")
    public int b;

    @SerializedName("max_stay_time")
    public int c;

    @SerializedName("display_effect_type")
    public int d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C09WT(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.IDynamicConfig
    public final int getDisplayEffectType() {
        return this.d;
    }

    @Override // com.bytedance.android.live.base.model.message.IDynamicConfig
    public final int getMaxStayTime() {
        return this.c;
    }

    @Override // com.bytedance.android.live.base.model.message.IDynamicConfig
    public final int getStayTime() {
        return this.b;
    }

    @Override // com.bytedance.android.live.base.model.message.IDynamicConfig
    public final void setDisplayEffectType(int i) {
        this.d = i;
    }

    @Override // com.bytedance.android.live.base.model.message.IDynamicConfig
    public final void setMaxStayTime(int i) {
        this.c = i;
    }

    @Override // com.bytedance.android.live.base.model.message.IDynamicConfig
    public final void setStayTime(int i) {
        this.b = i;
    }

    public C09WT() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("stay_time", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("max_stay_time", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("display_effect_type", 3, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09WT.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NotifyEffectMessage.DynamicConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C09WT.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

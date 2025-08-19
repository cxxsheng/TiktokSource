package com.bytedance.android.livesdk.interactivity.api.message.model;

import X.AbstractC1579450r5w;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC1591530rPQ;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PlatformAdviseMessage")
/* loaded from: classes27.dex */
public final class PlatformAdviseMessage extends AbstractC1579450r5w implements InterfaceC1591530rPQ, InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("advise_text")
    public Text c;

    @SerializedName("duration")
    public long d;

    @SerializedName("priority")
    public long e;

    @SerializedName("event_tracking")
    public Map<String, String> f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlatformAdviseMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC1591530rPQ
    public final Map<String, String> LJIIJ() {
        return this.f;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    @Override // X.InterfaceC1591530rPQ
    public final long getDuration() {
        return this.d;
    }

    @Override // X.InterfaceC1591530rPQ
    public final long getPriority() {
        return this.e;
    }

    @Override // X.InterfaceC1591530rPQ
    public final Text LIZLLL() {
        return this.c;
    }

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.PlatformAdvise;
    }

    public PlatformAdviseMessage() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("advise_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(143));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("duration", 3, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("priority", 4, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(253)), new C21247917yk("event_tracking", 20, new C1607300ror(c260390A2g, c260390A2g), null), c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PlatformAdviseMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PlatformAdviseMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(PlatformAdviseMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

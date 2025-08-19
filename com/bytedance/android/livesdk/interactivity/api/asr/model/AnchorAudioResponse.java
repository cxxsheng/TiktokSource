package com.bytedance.android.livesdk.interactivity.api.asr.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.interaction.AnchorAudioResponse.ResponseData")
/* loaded from: classes51.dex */
public final class AnchorAudioResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("text")
    public Text a;

    @SerializedName("rtf_content")
    public String b;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String c;

    @SerializedName("text_type")
    public int d;

    @SerializedName("is_to_all")
    public boolean e;
    public final transient ReflectiveFlexDataNode f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorAudioResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public AnchorAudioResponse() {
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("text", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1067));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("is_to_all", 5, C260360A2d.LIZJ, null), new C21247917yk("text_type", 2, C0A2Z.LIZJ, null), new C21247917yk("rtf_content", 4, c260390A2g, null), c21247917yk, new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorAudioResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.AnchorAudioResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(AnchorAudioResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

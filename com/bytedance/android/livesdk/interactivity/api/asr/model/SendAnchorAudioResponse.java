package com.bytedance.android.livesdk.interactivity.api.asr.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.interaction.SendAnchorAudioResponse.ResponseData")
/* loaded from: classes27.dex */
public final class SendAnchorAudioResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("msg_id")
    public Long a;

    @SerializedName("rtf_content")
    public Text b;

    @SerializedName("user")
    public User c;
    public final transient ReflectiveFlexDataNode d;

    @SerializedName("show_identity")
    public int e;

    @SerializedName("identity_label")
    public ImageModel f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SendAnchorAudioResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public SendAnchorAudioResponse() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_id", 1, C0A2Z.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("show_identity", 4, C260330A2a.LIZJ, null), new C21247917yk("identity_label", 5, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(124)), new C21247917yk("rtf_content", 2, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(125)), c21247917yk, new C21247917yk("user", 3, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(126))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SendAnchorAudioResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.SendAnchorAudioResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(SendAnchorAudioResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

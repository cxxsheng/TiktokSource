package com.bytedance.android.livesdk.interactivity.api.comment.data;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class AudioChatResult implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("msg_id")
    public String b;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String c;

    @SerializedName("user")
    public IBaseUser d;

    @SerializedName("show_identity")
    public int e;

    @SerializedName("identity_label")
    public IImageModel f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioChatResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public AudioChatResult() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("msg_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("show_identity", 4, C260330A2a.LIZJ, null), new C21247917yk("identity_label", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1079)), c21247917yk, new C21247917yk("user", 3, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1080)), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AudioChatResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.AudioChatResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(AudioChatResult.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

package com.bytedance.android.livesdk.interactivity.api.chatchannel.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.User;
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
public final class SecretChatMeta implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("msg_id")
    public long b;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String c;

    @SerializedName("event_time")
    public long d;

    @SerializedName("from_uid")
    public long e;

    @SerializedName("to_uid")
    public long f;

    @SerializedName("user")
    public User g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SecretChatMeta(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public SecretChatMeta() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("to_uid", 5, c0a2z, null), new C21247917yk("msg_id", 1, c0a2z, null), new C21247917yk("user", 6, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1078)), new C21247917yk(MiPushMessage.KEY_CONTENT, 2, C260390A2g.LIZJ, null), new C21247917yk("event_time", 3, c0a2z, null), new C21247917yk("from_uid", 4, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SecretChatMeta.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.SecretChatMeta");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(SecretChatMeta.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

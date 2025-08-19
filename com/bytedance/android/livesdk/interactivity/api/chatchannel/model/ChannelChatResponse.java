package com.bytedance.android.livesdk.interactivity.api.chatchannel.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class ChannelChatResponse implements InterfaceC2508409lX {
    public static final C21247717yi j;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("msg_id")
    public long b;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String c;

    @SerializedName("display_text")
    public IText d;

    @SerializedName("rtf_content")
    public IText e;

    @SerializedName("emoji_content")
    public IText f;

    @SerializedName("user")
    public IBaseUser g;

    @SerializedName("interactive_emoji_display_name")
    public String h;

    @SerializedName("show_identity")
    public int i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChannelChatResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public ChannelChatResponse() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_id", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("display_text", 3, new C21247617yh("webcast.data.Text"), AFLambdaS330S0000000_32.get$arr$(231));
        C21247917yk c21247917yk4 = new C21247917yk("rtf_content", 6, new C21247617yh("webcast.data.Text"), AFLambdaS330S0000000_32.get$arr$(233));
        C21247917yk c21247917yk5 = new C21247917yk("emoji_content", 7, new C21247617yh("webcast.data.Text"), AFLambdaS330S0000000_32.get$arr$(232));
        C21247917yk c21247917yk6 = new C21247917yk("user", 4, new C21247617yh("webcast.data.User"), AFLambdaS330S0000000_32.get$arr$(234));
        C21247917yk c21247917yk7 = new C21247917yk("interactive_emoji_display_name", 9, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("show_identity", 8, C260330A2a.LIZJ, null), c21247917yk4, c21247917yk7, c21247917yk, c21247917yk3, c21247917yk6, c21247917yk2, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelChatResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room_channel.ChannelChatResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(ChannelChatResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

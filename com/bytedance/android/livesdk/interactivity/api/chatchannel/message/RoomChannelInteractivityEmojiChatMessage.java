package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.AbstractC1579450r5w;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.RoomChannelInteractiveEmojiChatMessage")
/* loaded from: classes27.dex */
public final class RoomChannelInteractivityEmojiChatMessage extends AbstractC1579450r5w implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("user")
    public User b;

    @SerializedName("interactive_emoji_display_name")
    public String c;

    @SerializedName("default_content")
    public String d;

    @SerializedName("show_identity")
    public int e;
    public boolean f;
    public final transient ReflectiveFlexDataNode g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomChannelInteractivityEmojiChatMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelInteractivityEmojiChat;
    }

    public RoomChannelInteractivityEmojiChatMessage() {
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(135));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("show_identity", 5, C260330A2a.LIZJ, null), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(220)), new C21247917yk("interactive_emoji_display_name", 3, c260390A2g, null), c21247917yk, new C21247917yk("default_content", 4, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomChannelInteractivityEmojiChatMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelInteractiveEmojiChatMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        h = new C21247717yi(RoomChannelInteractivityEmojiChatMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

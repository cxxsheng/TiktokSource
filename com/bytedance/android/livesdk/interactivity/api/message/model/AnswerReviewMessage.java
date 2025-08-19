package com.bytedance.android.livesdk.interactivity.api.message.model;

import X.AbstractC1579450r5w;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.AnswerReviewMessage")
/* loaded from: classes27.dex */
public final class AnswerReviewMessage extends AbstractC1579450r5w implements InterfaceC2508409lX {
    public static final C21247717yi j;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("answerReviewMsgTypeEnum")
    public int c;

    @SerializedName("answer_id")
    public long d;

    @SerializedName("chat_id")
    public long e;

    @SerializedName("answerReviewResTypeEnum")
    public int f;

    @SerializedName("video_pin_id")
    public long g;

    @SerializedName("original_msg_id")
    public long h;

    @SerializedName("pin_id")
    public long i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnswerReviewMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.AnswerReview;
    }

    public AnswerReviewMessage() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("answerReviewMsgTypeEnum", 2, c260330A2a, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("answer_id", 3, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("chat_id", 4, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("answerReviewResTypeEnum", 5, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("video_pin_id", 6, c0a2z, null), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(252)), c21247917yk4, new C21247917yk("original_msg_id", 7, c0a2z, null), new C21247917yk("pin_id", 8, c0a2z, null), c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnswerReviewMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AnswerReviewMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(AnswerReviewMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

package com.bytedance.android.livesdk.interactivity.pin.business.qa.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2523509ny;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.AnswerHighlightRequest")
/* loaded from: classes51.dex */
public final class AnswerHighlightRequest implements InterfaceC2508409lX {
    public static final C2523509ny Companion = new Object() { // from class: X.09ny
    };
    public static final InterfaceC21248117ym<AnswerHighlightRequest> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_answer;
    public static final InterfaceC21252217zR meta_answer_id;
    public static final InterfaceC21252217zR meta_answer_msg_id;
    public static final InterfaceC21252217zR meta_commenter_id;
    public static final InterfaceC21252217zR meta_commenter_open_id;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_question;
    public static final InterfaceC21252217zR meta_question_msg_id;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_scene;

    @SerializedName("commenter_id")
    public long _commenterId;

    @SerializedName("commenter_open_id")
    public String _commenterOpenId;

    @SerializedName("action_type")
    public int actionType;

    @SerializedName("answer")
    public String answer;

    @SerializedName("answer_id")
    public long answerId;

    @SerializedName("answer_msg_id")
    public long answerMsgId;
    public transient FlexDataNode dataNode;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("question")
    public String question;

    @SerializedName("question_msg_id")
    public long questionMsgId;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public AnswerHighlightRequest() {
        this._commenterOpenId = "0";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final String getCommenterId() {
        return UserIdCompat.Companion.userId(Long.valueOf(this._commenterId), this._commenterOpenId);
    }

    public final HashMap<String, String> toRequestFieldMap() {
        HashMap<String, String> map = new HashMap<>();
        String str = this.scene;
        if (str != null) {
            map.put(Scene.SCENE_SERVICE, str);
        }
        map.put("action_type", String.valueOf(this.actionType));
        map.put("room_id", String.valueOf(this.roomId));
        String str2 = this.question;
        if (str2 != null) {
            map.put("question", str2);
        }
        String str3 = this.answer;
        if (str3 != null) {
            map.put("answer", str3);
        }
        String str4 = this.nickName;
        if (str4 != null) {
            map.put("nick_name", str4);
        }
        map.put("commenter_id", getCommenterId());
        map.put("answer_id", String.valueOf(this.answerId));
        map.put("question_msg_id", String.valueOf(this.questionMsgId));
        map.put("answer_msg_id", String.valueOf(this.answerMsgId));
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09ny] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, c260390A2g, null);
        meta_scene = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("action_type", 2, C260330A2a.LIZJ, null);
        meta_action_type = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("room_id", 3, c0a2z, null);
        meta_room_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("question", 4, c260390A2g, null);
        meta_question = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("answer", 5, c260390A2g, null);
        meta_answer = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("nick_name", 6, c260390A2g, null);
        meta_nick_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("commenter_id", 7, c0a2z, null);
        meta_commenter_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("commenter_open_id", 5000, c260390A2g, null);
        meta_commenter_open_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("answer_id", 8, c0a2z, null);
        meta_answer_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("question_msg_id", 9, c0a2z, null);
        meta_question_msg_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("answer_msg_id", 10, c0a2z, null);
        meta_answer_msg_id = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk7, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk8, c21247917yk10, c21247917yk9, c21247917yk, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnswerHighlightRequest.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.AnswerHighlightRequest");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(AnswerHighlightRequest.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setCommenterId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._commenterId = UserIdCompat.Companion.toAwemeUserId(value);
        this._commenterOpenId = value;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnswerHighlightRequest(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this._commenterOpenId = "0";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}

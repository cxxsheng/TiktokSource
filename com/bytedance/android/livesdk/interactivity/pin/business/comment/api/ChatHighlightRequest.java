package com.bytedance.android.livesdk.interactivity.pin.business.comment.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C261700A7h;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.ChatHighlightRequest")
/* loaded from: classes51.dex */
public final class ChatHighlightRequest implements InterfaceC2508409lX {
    public static final C261700A7h Companion = new Object() { // from class: X.0A7h
    };
    public static final InterfaceC21248117ym<ChatHighlightRequest> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_chat_id;
    public static final InterfaceC21252217zR meta_commenter_id;
    public static final InterfaceC21252217zR meta_commenter_nickname;
    public static final InterfaceC21252217zR meta_commenter_open_id;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_content_type;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_pre_id;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_scene;

    @SerializedName("commenter_id")
    public long _commenterId;

    @SerializedName("commenter_open_id")
    public String _commenterOpenId;

    @SerializedName("action_type")
    public int actionType;

    @SerializedName("chat_id")
    public long chatId;

    @SerializedName("commenter_nickname")
    public String commenterNickname;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("content_type")
    public String contentType;
    public transient FlexDataNode dataNode;

    @SerializedName("msg_id")
    public long msgId;

    @SerializedName("pre_id")
    public long preId;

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

    public ChatHighlightRequest() {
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
        map.put("pre_id", String.valueOf(this.preId));
        map.put("room_id", String.valueOf(this.roomId));
        String str2 = this.content;
        if (str2 != null) {
            map.put(MiPushMessage.KEY_CONTENT, str2);
        }
        map.put("msg_id", String.valueOf(this.msgId));
        String commenterId = getCommenterId();
        commenterId.toString();
        map.put("commenter_id", commenterId);
        String str3 = this.commenterNickname;
        if (str3 != null) {
            map.put("commenter_nickname", str3);
        }
        map.put("chat_id", String.valueOf(this.chatId));
        String str4 = this.contentType;
        if (str4 != null) {
            map.put("content_type", str4);
        }
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A7h] */
    static {
        C21247917yk c21247917yk = new C21247917yk("action_type", 1, C260330A2a.LIZJ, null);
        meta_action_type = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("pre_id", 2, c0a2z, null);
        meta_pre_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room_id", 3, c0a2z, null);
        meta_room_id = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_CONTENT, 4, c260390A2g, null);
        meta_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("msg_id", 5, c0a2z, null);
        meta_msg_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("commenter_id", 6, c0a2z, null);
        meta_commenter_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("commenter_open_id", 5000, c260390A2g, null);
        meta_commenter_open_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("commenter_nickname", 7, c260390A2g, null);
        meta_commenter_nickname = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("chat_id", 8, c0a2z, null);
        meta_chat_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk(Scene.SCENE_SERVICE, 50, c260390A2g, null);
        meta_scene = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("content_type", 51, c260390A2g, null);
        meta_content_type = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk8, c21247917yk2, c21247917yk11, c21247917yk, c21247917yk7, c21247917yk5, c21247917yk4, c21247917yk9, c21247917yk10};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChatHighlightRequest.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ChatHighlightRequest");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(ChatHighlightRequest.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setCommenterId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._commenterId = UserIdCompat.Companion.toAwemeUserId(value);
        this._commenterOpenId = value;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatHighlightRequest(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this._commenterOpenId = "0";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}

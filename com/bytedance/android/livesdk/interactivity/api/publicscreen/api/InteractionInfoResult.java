package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C1583550rCY;
import X.C1583600rCd;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.RoomInteractionInfoResponse.ResponseData")
/* loaded from: classes27.dex */
public final class InteractionInfoResult implements InterfaceC2508409lX {
    public static final C21247717yi n;

    @SerializedName("like_icon_info")
    public LikeIconInfo a;

    @SerializedName("chat_emoji_guide_info")
    public ChatEmojiGuideInfo b;

    @SerializedName("chat_image_guide_info")
    public ChatImageGuideInfo c;

    @SerializedName("match_chat_info")
    public MatchChatInfo d;

    @SerializedName("recommend_shortcut_emoji")
    public RecommendShortcutEmoji e;

    @SerializedName("frequently_chat_info")
    public C1583600rCd f;

    @SerializedName("chat_input_panel")
    public InputFunctionList g;

    @SerializedName("fusion_emoji_ban_list")
    public FusionEmojiBanList h;

    @SerializedName("ai_clone")
    public AIClone i;

    @SerializedName("msg_opt_panel")
    public MsgOptPanel j;

    @SerializedName("audience_msg_opt_panel")
    public AudienceMsgOptPanelStub k;

    @SerializedName("highlight_data")
    public C1583550rCY l;

    /* renamed from: m, reason: collision with root package name */
    public final transient ReflectiveFlexDataNode f6578m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractionInfoResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f6578m = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, n);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f6578m;
    }

    public InteractionInfoResult() {
        this.f6578m = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("like_icon_info", 1, new C21247617yh("webcast.data.LikeIconInfo"), AFLambdaS330S0000000_32.get$arr$(271));
        C21247917yk c21247917yk2 = new C21247917yk("chat_emoji_guide_info", 2, new C21247617yh("webcast.data.ChatEmojiGuideInfo"), AFLambdaS301S0000000_5.get$arr$(1091));
        C21247917yk c21247917yk3 = new C21247917yk("chat_image_guide_info", 3, new C21247617yh("webcast.data.ChatImageGuideInfo"), AFLambdaS301S0000000_5.get$arr$(1092));
        C21247917yk c21247917yk4 = new C21247917yk("match_chat_info", 4, new C21247617yh("webcast.data.MatchChatInfo"), AFLambdaS330S0000000_32.get$arr$(272));
        C21247917yk c21247917yk5 = new C21247917yk("recommend_shortcut_emoji", 5, new C21247617yh("webcast.data.RecommendShortcutEmoji"), AFLambdaS301S0000000_5.get$arr$(1093));
        C21247917yk c21247917yk6 = new C21247917yk("frequently_chat_info", 6, new C21247617yh("webcast.data.FrequentlyChatInfo"), AFLambdaS330S0000000_32.get$arr$(268));
        C21247917yk c21247917yk7 = new C21247917yk("chat_input_panel", 7, new C21247617yh("webcast.data.ChatInputPanel"), AFLambdaS330S0000000_32.get$arr$(267));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("fusion_emoji_ban_list", 8, new C21247617yh("webcast.data.FusionEmojiBanList"), AFLambdaS330S0000000_32.get$arr$(269)), c21247917yk6, new C21247917yk("ai_clone", 10, new C21247617yh("webcast.data.AIClone"), AFLambdaS301S0000000_5.get$arr$(1090)), c21247917yk7, c21247917yk4, new C21247917yk("highlight_data", 13, new C21247617yh("webcast.data.HighlightConfig"), AFLambdaS330S0000000_32.get$arr$(270)), c21247917yk5, new C21247917yk("msg_opt_panel", 9, new C21247617yh("webcast.data.MsgOptPanel"), AFLambdaS330S0000000_32.get$arr$(273)), c21247917yk, c21247917yk2, new C21247917yk("audience_msg_opt_panel", 11, new C21247617yh("webcast.data.AudienceMsgOptPanel"), AFLambdaS330S0000000_32.get$arr$(266)), c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractionInfoResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RoomInteractionInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        n = new C21247717yi(InteractionInfoResult.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}

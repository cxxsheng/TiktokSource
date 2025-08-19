package com.bytedance.android.live.base.model.feedback;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2514409mV;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.FeedbackCard")
/* loaded from: classes51.dex */
public final class FeedbackCard implements InterfaceC2508409lX {
    public static final C2514409mV Companion = new C2514409mV();
    public static final InterfaceC21248117ym<FeedbackCard> META;
    public static final InterfaceC21252217zR meta_bgm;
    public static final InterfaceC21252217zR meta_condition;
    public static final InterfaceC21252217zR meta_feedback_id;
    public static final InterfaceC21252217zR meta_feedback_type;
    public static final InterfaceC21252217zR meta_inflow_feedback_type;
    public static final InterfaceC21252217zR meta_negative_text;
    public static final InterfaceC21252217zR meta_question;
    public static final InterfaceC21252217zR meta_room_data;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_title;

    @SerializedName(Scene.SCENE_SERVICE)
    public int _scene;
    public int backToLeaveRoomAction;

    @SerializedName("bgm")
    public ImageModel bgm;

    @SerializedName("condition")
    public Condition condition;
    public transient FlexDataNode dataNode;

    @SerializedName("feedback_id")
    public Long feedbackId;

    @IgnoreProtoFieldCheck
    @SerializedName("feedback_type")
    public Integer feedbackType;
    public boolean fromPreview;
    public Integer index;

    @IgnoreProtoFieldCheck
    @SerializedName("inflow_feedback_type")
    public Integer inflowFeedbackType;
    public boolean isSlideUpToLeaveRoom;
    public final List<RoomCardStruct> likedRooms;

    @SerializedName("negative_text")
    public String negativeText;

    @SerializedName("question")
    public List<Question> question;

    @SerializedName("room_data")
    public Room room;

    @SerializedName("room_id")
    public Long roomId;
    public FeedbackStatus status;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final int getScene() {
        return this._scene;
    }

    public final int get_scene() {
        return this._scene;
    }

    public final void setScene(int i) {
        this._scene = i;
    }

    public final void set_scene(int i) {
        this._scene = i;
    }

    public final int getBackToLeaveRoomAction() {
        return this.backToLeaveRoomAction;
    }

    public final boolean getFromPreview() {
        return this.fromPreview;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final List<RoomCardStruct> getLikedRooms() {
        return this.likedRooms;
    }

    public final FeedbackStatus getStatus() {
        return this.status;
    }

    public final boolean isSlideUpToLeaveRoom() {
        return this.isSlideUpToLeaveRoom;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FeedbackStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FeedbackStatus[] $VALUES;
        public static final FeedbackStatus COMPLETE;
        public static final FeedbackStatus DEFAULT;
        public static final FeedbackStatus SHOWING;

        public static EnumEntries<FeedbackStatus> getEntries() {
            return $ENTRIES;
        }

        public static FeedbackStatus[] values() {
            return (FeedbackStatus[]) $VALUES.clone();
        }

        static {
            FeedbackStatus feedbackStatus = new FeedbackStatus("DEFAULT", 0);
            DEFAULT = feedbackStatus;
            FeedbackStatus feedbackStatus2 = new FeedbackStatus("SHOWING", 1);
            SHOWING = feedbackStatus2;
            FeedbackStatus feedbackStatus3 = new FeedbackStatus("COMPLETE", 2);
            COMPLETE = feedbackStatus3;
            FeedbackStatus[] feedbackStatusArr = {feedbackStatus, feedbackStatus2, feedbackStatus3};
            $VALUES = feedbackStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(feedbackStatusArr);
        }

        public static FeedbackStatus valueOf(String str) {
            return (FeedbackStatus) Enum.valueOf(FeedbackStatus.class, str);
        }

        public FeedbackStatus(String str, int i) {
        }
    }

    public final boolean isComplete() {
        if (this.status == FeedbackStatus.COMPLETE) {
            return true;
        }
        return false;
    }

    public final boolean isPsEmojiFeedback() {
        Integer num = this.feedbackType;
        if (num != null && num.intValue() == 10) {
            return true;
        }
        return false;
    }

    public final boolean canShowDirectly() {
        if (FeedbackStatus.DEFAULT.compareTo(this.status) < 0 && this.status.compareTo(FeedbackStatus.COMPLETE) < 0) {
            return true;
        }
        return false;
    }

    public final boolean shouldRecordIgnoreAction() {
        ClientImpression clientImpression;
        Condition condition = this.condition;
        if (condition == null || (clientImpression = condition.clientImpression) == null || clientImpression.ignoreCounts == null || clientImpression.ignoreInterval == null) {
            return false;
        }
        return true;
    }

    public FeedbackCard() {
        this.feedbackType = 1;
        this.inflowFeedbackType = 1;
        this.likedRooms = new ArrayList();
        this.index = 0;
        this.status = FeedbackStatus.DEFAULT;
        this.backToLeaveRoomAction = -1;
        this.isSlideUpToLeaveRoom = true;
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._scene = -1;
    }

    public String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{roomId:");
        sb.append(this.roomId);
        sb.append(",condition:");
        Condition condition = this.condition;
        if (condition != null) {
            string = condition.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final String getLogInfo() {
        ArrayList arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<Question> list = this.question;
        if (list != null) {
            for (Question question : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(question.questionKey);
                sb.append('_');
                sb.append(question.questionText);
                String strRelease = StringBuilderCache.release(sb);
                List<Option> list2 = question.options;
                if (list2 != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    for (Option option : list2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(option.key);
                        sb2.append('_');
                        sb2.append(option.text);
                        arrayList.add(StringBuilderCache.release(sb2));
                    }
                } else {
                    arrayList = new ArrayList();
                }
                linkedHashMap.put(strRelease, arrayList);
            }
        }
        return linkedHashMap.toString();
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("feedback_id", 2, c0a2z, null);
        meta_feedback_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("question", 3, new C1607280rop(new C21247617yh("webcast.data.FeedbackCard.Question")), AFLambdaS301S0000000_5.get$arr$(211));
        meta_question = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("condition", 4, new C21247617yh("webcast.data.FeedbackCard.Condition"), AFLambdaS301S0000000_5.get$arr$(210));
        meta_condition = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("room_id", 5, c0a2z, null);
        meta_room_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("room_data", 6, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(212));
        meta_room_data = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("negative_text", 7, c260390A2g, null);
        meta_negative_text = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("bgm", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(209));
        meta_bgm = c21247917yk8;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("feedback_type", 9, c260330A2a, null);
        meta_feedback_type = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("inflow_feedback_type", 10, c260330A2a, null);
        meta_inflow_feedback_type = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk(Scene.SCENE_SERVICE, 12, c260330A2a, null);
        meta_scene = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk7, c21247917yk6, c21247917yk2, c21247917yk8, c21247917yk, c21247917yk9, c21247917yk10, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FeedbackCard.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FeedbackCard");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(FeedbackCard.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setBackToLeaveRoomAction(int i) {
        this.backToLeaveRoomAction = i;
    }

    public final void setFromPreview(boolean z) {
        this.fromPreview = z;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setSlideUpToLeaveRoom(boolean z) {
        this.isSlideUpToLeaveRoom = z;
    }

    public final void updateFeedbackStatus(FeedbackStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackCard(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.feedbackType = 1;
        this.inflowFeedbackType = 1;
        this.likedRooms = new ArrayList();
        this.index = 0;
        this.status = FeedbackStatus.DEFAULT;
        this.backToLeaveRoomAction = -1;
        this.isSlideUpToLeaveRoom = true;
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._scene = -1;
        getDataNode().initWith(reader, META);
        if (this.question == null) {
            this.question = new ArrayList();
        }
    }
}

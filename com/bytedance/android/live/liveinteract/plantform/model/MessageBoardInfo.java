package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0A2Z;
import X.C0ALY;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.MsgBoardItemInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MessageBoardInfo extends FlexModelBase<IMessageBoardInfo> implements IMessageBoardInfo, InterfaceC2508409lX, C07WH {
    public static final C0ALY Companion = new C0ALY();
    public static final InterfaceC21248117ym<MessageBoardInfo> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_msg_disappear_time;
    public static final InterfaceC21252217zR meta_process_status;
    public static final InterfaceC21252217zR meta_sender;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("gift_id")
    public long giftId;
    public int giftMoney;

    @SerializedName("id")
    public long id;

    @SerializedName("msg_disappear_time")
    public long msgDisappearTime;

    @SerializedName("process_status")
    public int processStatus;

    @SerializedName("sender")
    public User sender;
    public NullableCachedModelProperty<User> senderDelegate;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public String getContent() {
        return (String) getDataNode().get(meta_content, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public long getGiftId() {
        return ((Long) getDataNode().get(meta_gift_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public long getId() {
        return ((Long) getDataNode().get(meta_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public long getMsgDisappearTime() {
        return ((Long) getDataNode().get(meta_msg_disappear_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public User getSender() {
        return this.senderDelegate.getValue();
    }

    public void setContent(String str) {
        getDataNode().set(meta_content, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public void setGiftId(long j) {
        getDataNode().set(meta_gift_id, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public void setId(long j) {
        getDataNode().set(meta_id, Long.valueOf(j));
    }

    public void setMsgDisappearTime(long j) {
        getDataNode().set(meta_msg_disappear_time, Long.valueOf(j));
    }

    public void setProcessStatus(int i) {
        getDataNode().set(meta_process_status, Integer.valueOf(i));
    }

    public void setSender(User user) {
        this.senderDelegate.setValue(user);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MsgBoardItemProcessStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MsgBoardItemProcessStatus[] $VALUES;
        public static final MsgBoardItemProcessStatus NOT_PROCESSED;
        public static final MsgBoardItemProcessStatus PROCESSED;
        public final int value;

        public static EnumEntries<MsgBoardItemProcessStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static MsgBoardItemProcessStatus[] values() {
            return (MsgBoardItemProcessStatus[]) $VALUES.clone();
        }

        static {
            MsgBoardItemProcessStatus msgBoardItemProcessStatus = new MsgBoardItemProcessStatus("NOT_PROCESSED", 0, 0);
            NOT_PROCESSED = msgBoardItemProcessStatus;
            MsgBoardItemProcessStatus msgBoardItemProcessStatus2 = new MsgBoardItemProcessStatus("PROCESSED", 1, 1);
            PROCESSED = msgBoardItemProcessStatus2;
            MsgBoardItemProcessStatus[] msgBoardItemProcessStatusArr = {msgBoardItemProcessStatus, msgBoardItemProcessStatus2};
            $VALUES = msgBoardItemProcessStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(msgBoardItemProcessStatusArr);
        }

        public static MsgBoardItemProcessStatus valueOf(String str) {
            return (MsgBoardItemProcessStatus) Enum.valueOf(MsgBoardItemProcessStatus.class, str);
        }

        public MsgBoardItemProcessStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public int getGiftMoney() {
        return this.giftMoney;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public String getMsgBoardContent() {
        String content = getContent();
        if (content == null) {
            return "";
        }
        return content;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public String getSenderId() {
        String idStr;
        User sender = getSender();
        if (sender == null || (idStr = sender.getIdStr()) == null) {
            return "0";
        }
        return idStr;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public String getSenderNickName() {
        String nickName;
        User sender = getSender();
        if (sender == null || (nickName = sender.getNickName()) == null) {
            return "";
        }
        return nickName;
    }

    public MessageBoardInfo() {
        super(IMessageBoardInfo.class);
        this.senderDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_sender, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public int getProcessStatus() {
        return ((Integer) getDataNode().get(meta_process_status, Integer.valueOf(MsgBoardItemProcessStatus.NOT_PROCESSED.getValue()))).intValue();
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sender", 3, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(620));
        meta_sender = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 4, C260390A2g.LIZJ, null);
        meta_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("process_status", 5, C260330A2a.LIZJ, null);
        meta_process_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("gift_id", 6, c0a2z, null);
        meta_gift_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("msg_disappear_time", 7, c0a2z, null);
        meta_msg_disappear_time = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk6, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MessageBoardInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MsgBoardItemInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(MessageBoardInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public void setGiftMoney(int i) {
        this.giftMoney = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo
    public void setMsgBoardContent(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        setContent(content);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MessageBoardInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.senderDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_sender, null);
        getDataNode().initWith(reader, META);
    }
}

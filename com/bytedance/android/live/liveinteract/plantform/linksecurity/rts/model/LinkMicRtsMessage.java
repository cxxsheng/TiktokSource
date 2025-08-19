package com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.model;

import X.C07WH;
import X.C0A2Z;
import X.C0A93;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.ILinkMicRtsMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMicRtsMessage extends FlexModelBase<ILinkMicRtsMessage> implements ILinkMicRtsMessage, InterfaceC2508409lX, C07WH {
    public static final C0A93 Companion = new Object() { // from class: X.0A93
    };
    public static final InterfaceC21248117ym<LinkMicRtsMessage> META;
    public static final InterfaceC21252217zR meta_channel_id;
    public static final InterfaceC21252217zR meta_filter_uids;
    public static final InterfaceC21252217zR meta_kick_out_content;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_update_link_status_content;

    @SerializedName("channel_id")
    public long channelId;

    @SerializedName("kick_out_content")
    public LinkmicRtsKickOutContent kickOutContent;
    public NullableCachedModelProperty<LinkmicRtsKickOutContent> kickOutContentDelegate;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int messageType;

    @SerializedName("filter_uids")
    public List<Long> mockFilterUidList;

    @SerializedName("update_link_status_content")
    public LinkmicRtsUpdateLinkStatusContent updateLinkStatusContent;
    public NullableCachedModelProperty<LinkmicRtsUpdateLinkStatusContent> updateLinkStatusContentDelegate;

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkMicRtsMessage
    public long getChannelId() {
        return ((Long) getDataNode().get(meta_channel_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkMicRtsMessage
    public LinkmicRtsKickOutContent getKickOutContent() {
        return this.kickOutContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkMicRtsMessage
    public int getMessageType() {
        Long l = (Long) getDataNode().get(meta_message_type, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkMicRtsMessage
    public List<Long> getMockFilterUidList() {
        return (List) getDataNode().get(meta_filter_uids, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkMicRtsMessage
    public LinkmicRtsUpdateLinkStatusContent getUpdateLinkStatusContent() {
        return this.updateLinkStatusContentDelegate.getValue();
    }

    public void setChannelId(long j) {
        getDataNode().set(meta_channel_id, Long.valueOf(j));
    }

    public void setKickOutContent(LinkmicRtsKickOutContent linkmicRtsKickOutContent) {
        this.kickOutContentDelegate.setValue(linkmicRtsKickOutContent);
    }

    public void setMessageType(int i) {
        getDataNode().set(meta_message_type, Long.valueOf(i));
    }

    public void setMockFilterUidList(List<Long> list) {
        getDataNode().set(meta_filter_uids, list);
    }

    public void setUpdateLinkStatusContent(LinkmicRtsUpdateLinkStatusContent linkmicRtsUpdateLinkStatusContent) {
        this.updateLinkStatusContentDelegate.setValue(linkmicRtsUpdateLinkStatusContent);
    }

    public LinkMicRtsMessage() {
        super(ILinkMicRtsMessage.class);
        this.updateLinkStatusContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_update_link_status_content, null);
        this.kickOutContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_kick_out_content, null);
    }

    public String toString() {
        String string;
        String string2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMicRtsMessage{messageType=");
        sb.append(getMessageType());
        sb.append(", channelId=");
        sb.append(getChannelId());
        sb.append(", updateLinkStatusContent=");
        LinkmicRtsUpdateLinkStatusContent updateLinkStatusContent = getUpdateLinkStatusContent();
        String str = "";
        if (updateLinkStatusContent == null || (string = updateLinkStatusContent.toString()) == null) {
            string = "";
        }
        sb.append(string);
        sb.append(", kickOutContent=");
        LinkmicRtsKickOutContent kickOutContent = getKickOutContent();
        if (kickOutContent != null && (string2 = kickOutContent.toString()) != null) {
            str = string2;
        }
        sb.append(str);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A93] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 1, c0a2z, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("channel_id", 2, c0a2z, null);
        meta_channel_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("filter_uids", CameraPositionSearchWaitTime.DEFAULT, new C1607280rop(c0a2z), null);
        meta_filter_uids = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("update_link_status_content", 3, new C21247617yh("webcast.data.LinkmicRtsUpdateLinkStatusContent"), AFLambdaS301S0000000_5.get$arr$(613));
        meta_update_link_status_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("kick_out_content", 4, new C21247617yh("webcast.data.LinkmicRtsKickOutContent"), AFLambdaS301S0000000_5.get$arr$(612));
        meta_kick_out_content = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMicRtsMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicRtsMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkMicRtsMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicRtsMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.updateLinkStatusContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_update_link_status_content, null);
        this.kickOutContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_kick_out_content, null);
        getDataNode().initWith(reader, META);
    }
}

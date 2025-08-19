package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C07WH;
import X.C0A2Z;
import X.C0A60;
import X.C0A61;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_audience.InviteResponse.Data")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMultiInviteResponse extends FlexModelBase<ILinkMultiInviteResponse> implements ILinkMultiInviteResponse, InterfaceC2508409lX, C07WH {
    public static final C0A61 Companion = new Object() { // from class: X.0A61
    };
    public static final InterfaceC21248117ym<LinkMultiInviteResponse> META;
    public static final InterfaceC21252217zR meta_invited_user_id_list;
    public static final InterfaceC21252217zR meta_notice_infos;
    public static final InterfaceC21252217zR meta_remote_linker_session_id;

    @SerializedName("invited_user_id_list")
    public List<Long> invitedUserList;

    @SerializedName("notice_infos")
    public List<NoticeInfo> noticeInfoList;

    @SerializedName("remote_linker_session_id")
    public String remoteLinkerSessionId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMultiInviteResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse
    public List<Long> getInvitedUserList() {
        return (List) getDataNode().get(meta_invited_user_id_list, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse
    public List<NoticeInfo> getNoticeInfoList() {
        return (List) getDataNode().get(meta_notice_infos, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse
    public String getRemoteLinkerSessionId() {
        return (String) getDataNode().get(meta_remote_linker_session_id, null);
    }

    public void setInvitedUserList(List<Long> list) {
        getDataNode().set(meta_invited_user_id_list, list);
    }

    public void setNoticeInfoList(List<NoticeInfo> list) {
        getDataNode().set(meta_notice_infos, list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse
    public void setRemoteLinkerSessionId(String str) {
        getDataNode().set(meta_remote_linker_session_id, str);
    }

    @ProtoMessage("webcast.api.linkmic_audience.InviteResponse.NoticeInfo")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class NoticeInfo extends FlexModelBase<INoticeInfo> implements INoticeInfo, InterfaceC2508409lX, C07WH {
        public static final C0A60 Companion = new Object() { // from class: X.0A60
        };
        public static final InterfaceC21248117ym<NoticeInfo> META;
        public static final InterfaceC21252217zR meta_action;
        public static final InterfaceC21252217zR meta_app_id;
        public static final InterfaceC21252217zR meta_need_push;
        public static final InterfaceC21252217zR meta_user_id;

        @SerializedName("action")
        public String action;

        @SerializedName(Constants.APP_ID)
        public long appId;

        @SerializedName("need_push")
        public boolean needPush;

        @SerializedName("user_id")
        public long userId;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public NoticeInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo
        public String getAction() {
            return (String) getDataNode().get(meta_action, "none");
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo
        public long getAppId() {
            return ((Long) getDataNode().get(meta_app_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo
        public boolean getNeedPush() {
            return ((Boolean) getDataNode().get(meta_need_push, Boolean.FALSE)).booleanValue();
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo
        public long getUserId() {
            return ((Long) getDataNode().get(meta_user_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo
        public void setAction(String str) {
            getDataNode().set(meta_action, str);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo
        public void setAppId(long j) {
            getDataNode().set(meta_app_id, Long.valueOf(j));
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo
        public void setNeedPush(boolean z) {
            getDataNode().set(meta_need_push, Boolean.valueOf(z));
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo
        public void setUserId(long j) {
            getDataNode().set(meta_user_id, Long.valueOf(j));
        }

        public NoticeInfo() {
            super(INoticeInfo.class);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A60] */
        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
            meta_user_id = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("need_push", 2, C260360A2d.LIZJ, null);
            meta_need_push = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk(Constants.APP_ID, 3, c0a2z, null);
            meta_app_id = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("action", 4, C260390A2g.LIZJ, null);
            meta_action = c21247917yk4;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk4, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(NoticeInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InviteResponse.NoticeInfo");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            META = new C21247817yj(NoticeInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    public LinkMultiInviteResponse() {
        super(ILinkMultiInviteResponse.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A61] */
    static {
        C21247917yk c21247917yk = new C21247917yk("invited_user_id_list", 1, new C1607280rop(C0A2Z.LIZJ), null);
        meta_invited_user_id_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("notice_infos", 2, new C1607280rop(new C21247617yh("webcast.api.linkmic_audience.InviteResponse.NoticeInfo")), AFLambdaS301S0000000_5.get$arr$(736));
        meta_notice_infos = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("remote_linker_session_id", 3, C260390A2g.LIZJ, null);
        meta_remote_linker_session_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMultiInviteResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InviteResponse.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkMultiInviteResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

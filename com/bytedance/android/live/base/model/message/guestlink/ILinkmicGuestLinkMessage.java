package com.bytedance.android.live.base.model.message.guestlink;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2488809iN;
import X.C2520309nS;
import X.C2576409wV;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ILinkmicGuestLinkMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi k;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("msg_type")
    public int b;

    @SerializedName("invitation_guide_content")
    public ILinkmicGuestLinkInvitationGuideContent c;

    @SerializedName("invite_content")
    public ILinkmicGuestLinkInviteContent d;

    @SerializedName("reply_content")
    public ILinkmicGuestLinkReplyContent e;

    @SerializedName("matchmaking_content")
    public ILinkmicGuestLinkMatchmakingContent f;

    @SerializedName("reply_matchmaking_content")
    public C2576409wV g;

    @SerializedName("join_linked_channel_content")
    public ILinkmicGuestLinkJoinLinkedChannelContent h;

    @SerializedName("finish_channel_content")
    public C2520309nS i;

    @SerializedName("channel_update_content")
    public ILinkmicGuestChannelInfoUpdateContent j;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    /* loaded from: classes52.dex */
    public enum LinkChannelMessageType {
        LinkmicGuestLink_Unknown(0),
        LinkmicGuestLink_InvitationGuide(1),
        LinkmicGuestLink_Invite(2),
        LinkmicGuestLink_Reply(3),
        LinkmicGuestLink_Matchmaking(4),
        LinkmicGuestLink_ReplyMatchmaking(6),
        LinkmicGuestLink_JoinLinkedChannel(7),
        LinkmicGuestLink_Finish(8),
        LinkmicGuestLink_ChannelFinish(101),
        LinkmicGuestLink_ChannelInfoUpdate(102);

        public int value;

        public final int getValue() {
            return this.value;
        }

        public final void setValue(int i) {
            this.value = i;
        }

        LinkChannelMessageType(int i) {
            this.value = i;
        }
    }

    public static final class ILinkmicGuestLinkInviteContent implements InterfaceC2508409lX {
        public static final C21247717yi e;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("inviter_list")
        public List<ILinkmicGuestLinkInviter> b;

        @SerializedName("call_duration")
        public long c;

        @SerializedName("link_threshold")
        public long d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ILinkmicGuestLinkInviteContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, e);
            if (this.b == null) {
                this.b = new ArrayList();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public static final class ILinkmicGuestLinkInviter implements InterfaceC2508409lX {
            public static final C21247717yi d;
            public final transient ReflectiveFlexDataNode a;

            @SerializedName("inviter_info")
            public ILinkmicGuestLinkUser b;

            @SerializedName("source")
            public String c;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public ILinkmicGuestLinkInviter(ProtoReader reader) {
                this();
                Intrinsics.checkNotNullParameter(reader, "reader");
                ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
                this.a = reflectiveFlexDataNode;
                reflectiveFlexDataNode.initWith(reader, d);
            }

            @Override // X.InterfaceC2508409lX
            public final FlexDataNode getDataNode() {
                return this.a;
            }

            public ILinkmicGuestLinkInviter() {
                this.a = new ReflectiveFlexDataNode(this);
            }

            static {
                int i = 0;
                InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("inviter_info", 1, new C21247617yh("webcast.data.LinkmicGuestLinkUser"), AFLambdaS301S0000000_5.get$arr$(316)), new C21247917yk("source", 2, C260390A2g.LIZJ, null)};
                AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicGuestLinkInviter.class));
                C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicGuestLinkInviter");
                ArrayList arrayList = new ArrayList();
                do {
                    InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                    if (interfaceC21252217zR instanceof C21247917yk) {
                        arrayList.add(interfaceC21252217zR);
                    }
                    i++;
                } while (i < 2);
                d = new C21247717yi(ILinkmicGuestLinkInviter.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
            }
        }

        public ILinkmicGuestLinkInviteContent() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("inviter_list", 1, new C1607280rop(new C21247617yh("webcast.im.LinkmicGuestLinkInviter")), AFLambdaS301S0000000_5.get$arr$(315));
            C0A2Z c0a2z = C0A2Z.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("link_threshold", 3, c0a2z, null), new C21247917yk("call_duration", 2, c0a2z, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicGuestLinkInviteContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicGuestLinkInviteContent");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            e = new C21247717yi(ILinkmicGuestLinkInviteContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class ILinkmicGuestChannelInfoUpdateContent implements InterfaceC2508409lX {
        public static final C21247717yi d;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("channel_info")
        public IGuestLinkChannelInfo b;

        @SerializedName("current_time_ms")
        public long c;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ILinkmicGuestChannelInfoUpdateContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, d);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public ILinkmicGuestChannelInfoUpdateContent() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("current_time_ms", 3, C0A2Z.LIZJ, null), new C21247917yk("channel_info", 1, new C21247617yh("webcast.data.GuestLinkChannelInfo"), AFLambdaS301S0000000_5.get$arr$(312))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicGuestChannelInfoUpdateContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicGuestChannelInfoUpdateContent");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            d = new C21247717yi(ILinkmicGuestChannelInfoUpdateContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class ILinkmicGuestLinkBannerInfo implements InterfaceC2508409lX {
        public static final C21247717yi d;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("banner_type")
        public int b;

        @SerializedName("channel_users")
        public List<? extends IBaseUser> c;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ILinkmicGuestLinkBannerInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, d);
            if (this.c == null) {
                this.c = new ArrayList();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public ILinkmicGuestLinkBannerInfo() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("channel_users", 2, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(313)), new C21247917yk("banner_type", 1, C260330A2a.LIZJ, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicGuestLinkBannerInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicGuestLinkBannerInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            d = new C21247717yi(ILinkmicGuestLinkBannerInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class ILinkmicGuestLinkInvitationGuideContent implements InterfaceC2508409lX {
        public static final C21247717yi e;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("target_link_user")
        public ILinkmicGuestLinkUser b;

        @SerializedName("call_duration")
        public long c;

        @SerializedName("link_threshold")
        public long d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ILinkmicGuestLinkInvitationGuideContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, e);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public ILinkmicGuestLinkInvitationGuideContent() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("target_link_user", 1, new C21247617yh("webcast.data.LinkmicGuestLinkUser"), AFLambdaS301S0000000_5.get$arr$(314));
            C0A2Z c0a2z = C0A2Z.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("link_threshold", 3, c0a2z, null), c21247917yk, new C21247917yk("call_duration", 2, c0a2z, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicGuestLinkInvitationGuideContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicGuestLinkInvitationGuideContent");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            e = new C21247717yi(ILinkmicGuestLinkInvitationGuideContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class ILinkmicGuestLinkJoinLinkedChannelContent implements InterfaceC2508409lX {
        public static final C21247717yi i;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("channel_id")
        public long b;

        @SerializedName("rtc_ext_info")
        public String c;

        @SerializedName("live_core_info")
        public String d;

        @SerializedName("score")
        public long e;

        @SerializedName("call_duration")
        public long f;

        @SerializedName("link_threshold")
        public long g;

        @SerializedName("channel_background")
        public IVoiceLiveTheme h;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ILinkmicGuestLinkJoinLinkedChannelContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, i);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public ILinkmicGuestLinkJoinLinkedChannelContent() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("channel_id", 1, c0a2z, null);
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("rtc_ext_info", 2, c260390A2g, null);
            C21247917yk c21247917yk3 = new C21247917yk("live_core_info", 3, c260390A2g, null);
            C21247917yk c21247917yk4 = new C21247917yk("score", 4, c0a2z, null);
            C21247917yk c21247917yk5 = new C21247917yk("call_duration", 5, c0a2z, null);
            int i2 = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, new C21247917yk("channel_background", 7, new C21247617yh("webcast.data.AudioBGData"), AFLambdaS301S0000000_5.get$arr$(317)), c21247917yk3, new C21247917yk("link_threshold", 6, c0a2z, null), c21247917yk, c21247917yk5};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicGuestLinkJoinLinkedChannelContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicGuestLinkJoinLinkedChannelContent");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i2++;
            } while (i2 < 7);
            i = new C21247717yi(ILinkmicGuestLinkJoinLinkedChannelContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class ILinkmicGuestLinkMatchmakingContent implements InterfaceC2508409lX {
        public static final C21247717yi f;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("matchmaking_users")
        public List<? extends IBaseUser> b;

        @SerializedName("user_role")
        public int c;

        @SerializedName("call_duration")
        public long d;

        @SerializedName("link_threshold")
        public long e;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ILinkmicGuestLinkMatchmakingContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, f);
            if (this.b == null) {
                this.b = new ArrayList();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public ILinkmicGuestLinkMatchmakingContent() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("matchmaking_users", 1, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(318));
            C21247917yk c21247917yk2 = new C21247917yk("user_role", 2, C260330A2a.LIZJ, null);
            C0A2Z c0a2z = C0A2Z.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, new C21247917yk("link_threshold", 4, c0a2z, null), new C21247917yk("call_duration", 3, c0a2z, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicGuestLinkMatchmakingContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicGuestLinkMatchmakingContent");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            f = new C21247717yi(ILinkmicGuestLinkMatchmakingContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class ILinkmicGuestLinkReplyContent implements InterfaceC2508409lX {
        public static final C2488809iN Companion = new C2488809iN();
        public static final InterfaceC21248117ym<ILinkmicGuestLinkReplyContent> META;
        public static final InterfaceC21252217zR meta_reply_type;
        public static final InterfaceC21252217zR meta_toast;

        @SerializedName("reply_type")
        public int _replyType;

        @SerializedName("toast")
        public String _toast;
        public transient FlexDataNode dataNode;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ILinkmicGuestLinkReplyContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public final int getReplyType() {
            return this._replyType;
        }

        public final String getToast() {
            return this._toast;
        }

        public final int get_replyType() {
            return this._replyType;
        }

        public final String get_toast() {
            return this._toast;
        }

        public final void setReplyType(int i) {
            this._replyType = i;
        }

        public final void setToast(String str) {
            this._toast = str;
        }

        public final void set_replyType(int i) {
            this._replyType = i;
        }

        public final void set_toast(String str) {
            this._toast = str;
        }

        public ILinkmicGuestLinkReplyContent() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("reply_type", 1, C260330A2a.LIZJ, null);
            meta_reply_type = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("toast", 2, C260390A2g.LIZJ, null);
            meta_toast = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicGuestLinkReplyContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicGuestLinkReplyContent");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247717yi(ILinkmicGuestLinkReplyContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public ILinkmicGuestLinkMessage() {
        this.type = MessageType.LINK_MIC_GUEST_LINK_MESSAGE;
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("invitation_guide_content", 50, new C21247617yh("webcast.im.LinkmicGuestLinkInvitationGuideContent"), AFLambdaS301S0000000_5.get$arr$(306));
        C21247917yk c21247917yk3 = new C21247917yk("invite_content", 51, new C21247617yh("webcast.im.LinkmicGuestLinkInviteContent"), AFLambdaS301S0000000_5.get$arr$(307));
        C21247917yk c21247917yk4 = new C21247917yk("reply_content", 52, new C21247617yh("webcast.im.LinkmicGuestLinkReplyContent"), AFLambdaS301S0000000_5.get$arr$(310));
        C21247917yk c21247917yk5 = new C21247917yk("matchmaking_content", 53, new C21247617yh("webcast.im.LinkmicGuestLinkMatchmakingContent"), AFLambdaS301S0000000_5.get$arr$(309));
        C21247917yk c21247917yk6 = new C21247917yk("reply_matchmaking_content", 55, new C21247617yh("webcast.im.LinkmicGuestLinkReplyMatchmakingContent"), AFLambdaS301S0000000_5.get$arr$(311));
        C21247917yk c21247917yk7 = new C21247917yk("join_linked_channel_content", 56, new C21247617yh("webcast.im.LinkmicGuestLinkJoinLinkedChannelContent"), AFLambdaS301S0000000_5.get$arr$(308));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("finish_channel_content", 57, new C21247617yh("webcast.im.LinkmicGuestChannelFinishContent"), AFLambdaS301S0000000_5.get$arr$(305)), c21247917yk3, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(304)), c21247917yk7, new C21247917yk("channel_update_content", 54, new C21247617yh("webcast.im.LinkmicGuestChannelInfoUpdateContent"), AFLambdaS301S0000000_5.get$arr$(303)), c21247917yk, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicGuestLinkMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicGuestLinkMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        k = new C21247717yi(ILinkmicGuestLinkMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicGuestLinkMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LINK_MIC_GUEST_LINK_MESSAGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
    }
}

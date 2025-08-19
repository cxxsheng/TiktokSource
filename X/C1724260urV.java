package X;

import android.app.Activity;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMHamletImageShareSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMAIChatSwitchSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMBtmLogSetting;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IThirdShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLabelStruct;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.LabelType;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.utils.message.interceptor.SchoolAwemeParamsInterceptor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0urV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724260urV extends IMMobEvent {
    public final SessionInfo LJI;
    public final Message LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final SendMsgMetrics LJIIJ;
    public final BaseContent LJIIJJI;
    public final C1724660us9 LJIIL;
    public final long LJIILIIL;
    public final Conversation LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
    public final List<String> LIZIZ() {
        if (!Intrinsics.areEqual(this.LIZIZ, "chat") && !Intrinsics.areEqual(this.LIZIZ, "chat_half")) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000e  */
    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> LJFF() {
        /*
            r2 = this;
            java.lang.String r1 = r2.LIZIZ
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1575938532: goto L50;
                case -1340115421: goto L42;
                case 3052376: goto L34;
                case 954925063: goto L26;
                case 1619737786: goto L18;
                default: goto Le;
            }
        Le:
            X.0urb r0 = new X.0urb
            r0.<init>(r1)
        L13:
            java.util.List r0 = r0.LIZ()
            return r0
        L18:
            java.lang.String r0 = "chat_half"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le
            X.0urW r0 = new X.0urW
            r0.<init>()
            goto L13
        L26:
            java.lang.String r0 = "message"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le
            X.0ura r0 = new X.0ura
            r0.<init>()
            goto L13
        L34:
            java.lang.String r0 = "chat"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le
            X.0urW r0 = new X.0urW
            r0.<init>()
            goto L13
        L42:
            java.lang.String r0 = "message_notification"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le
            X.0urc r0 = new X.0urc
            r0.<init>()
            goto L13
        L50:
            java.lang.String r0 = "chat_video_detail"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le
            X.0urd r0 = new X.0urd
            r0.<init>()
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1724260urV.LJFF():java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
    public final List<InterfaceC1727360uwV> LIZ() {
        final SessionInfo sessionInfo = this.LJI;
        final C1724660us9 c1724660us9 = this.LJIIL;
        final Message message = this.LJII;
        final BaseContent baseContent = this.LJIIJJI;
        final Conversation conversation = this.LJIILJJIL;
        final SendMsgMetrics sendMsgMetrics = this.LJIIJ;
        final Message message2 = this.LJII;
        final C1724660us9 c1724660us92 = this.LJIIL;
        final long j = this.LJIILIIL;
        final BaseContent baseContent2 = this.LJIIJJI;
        final Message message3 = this.LJII;
        final BaseContent baseContent3 = this.LJIIJJI;
        final C1724660us9 c1724660us93 = this.LJIIL;
        final BaseContent baseContent4 = this.LJIIJJI;
        final Message message4 = this.LJII;
        final C1724660us9 c1724660us94 = this.LJIIL;
        final BaseContent baseContent5 = this.LJIIJJI;
        final C1724660us9 c1724660us95 = this.LJIIL;
        final Message message5 = this.LJII;
        final BaseContent baseContent6 = this.LJIIJJI;
        final C1724660us9 c1724660us96 = this.LJIIL;
        final Message message6 = this.LJII;
        final Conversation conversation2 = this.LJIILJJIL;
        final Conversation conversation3 = this.LJIILJJIL;
        final Message message7 = this.LJII;
        final Message message8 = this.LJII;
        final C1724660us9 c1724660us97 = this.LJIIL;
        final Conversation conversation4 = this.LJIILJJIL;
        final Message message9 = this.LJII;
        final int i = this.LJIIIIZZ;
        final Message message10 = this.LJII;
        final Conversation conversation5 = this.LJIILJJIL;
        final Message message11 = this.LJII;
        final Conversation conversation6 = this.LJIILJJIL;
        final BaseContent baseContent7 = this.LJIIJJI;
        final Message message12 = this.LJII;
        final C1724660us9 c1724660us98 = this.LJIIL;
        final SessionInfo sessionInfo2 = this.LJI;
        final Message message13 = this.LJII;
        final C1724660us9 c1724660us99 = this.LJIIL;
        final BaseContent baseContent8 = this.LJIIJJI;
        final Message message14 = this.LJII;
        final Message message15 = this.LJII;
        final Conversation conversation7 = this.LJIILJJIL;
        final C1724660us9 c1724660us910 = this.LJIIL;
        final BaseContent baseContent9 = this.LJIIJJI;
        final Message message16 = this.LJII;
        final Conversation conversation8 = this.LJIILJJIL;
        final String str = this.LJIIIZ;
        final C1724660us9 c1724660us911 = this.LJIIL;
        final BaseContent baseContent10 = this.LJIIJJI;
        final SessionInfo sessionInfo3 = this.LJI;
        final int i2 = this.LJIIIIZZ;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1727340uwT[]{new AbstractC1727340uwT(sessionInfo, c1724660us9, message, baseContent) { // from class: X.0urR
            public final SessionInfo LIZ;
            public final C1724660us9 LIZIZ;
            public final Message LIZJ;
            public final BaseContent LIZLLL;

            /* JADX WARN: Code restructure failed: missing block: B:92:0x019b, code lost:
            
                if (r1 != null) goto L93;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:104:0x01bf  */
            /* JADX WARN: Removed duplicated region for block: B:128:0x0267 A[PHI: r8
              0x0267: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String) binds: [B:107:0x01c5, B:125:0x025c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:135:0x027e  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x012b A[PHI: r1
              0x012b: PHI (r1v50 java.lang.String) = (r1v24 java.lang.String), (r1v21 java.lang.String) binds: [B:64:0x0129, B:58:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC1727340uwT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZJ(X.C1727330uwS r11, java.util.Map<java.lang.String, java.lang.String> r12) {
                /*
                    Method dump skipped, instructions count: 682
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1724220urR.LIZJ(X.0uwS, java.util.Map):java.util.Map");
            }

            {
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                Intrinsics.checkNotNullParameter(message, "message");
                this.LIZ = sessionInfo;
                this.LIZIZ = c1724660us9;
                this.LIZJ = message;
                this.LIZLLL = baseContent;
            }
        }, new AbstractC1727340uwT(conversation) { // from class: X.0upA
            public final Conversation LIZ;

            {
                this.LIZ = conversation;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                boolean z;
                Object obj;
                Object obj2;
                Object obj3;
                Object obj4;
                String str2;
                Long lValueOf;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Conversation conversation9 = this.LIZ;
                if (conversation9 != null && conversation9.isGroupChat()) {
                    z = true;
                } else {
                    z = false;
                }
                String str3 = ProfileManager.VERSION;
                if (z) {
                    String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(this.LIZ);
                    if (strLJJJLZIJ.length() > 0) {
                        linkedHashMap.put("group_type", strLJJJLZIJ);
                    }
                    if (ConversationExtKt.LJZ(this.LIZ)) {
                        linkedHashMap.put("circle_name", ConversationExtKt.LJJIJ(this.LIZ));
                    }
                } else {
                    Conversation conversation10 = this.LIZ;
                    if (conversation10 != null && conversation10.isConsultChat()) {
                        if (!this.LIZ.isStickTop()) {
                            obj3 = "0";
                        } else {
                            obj3 = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("is_on_top", obj3);
                        if (!this.LIZ.isMute()) {
                            obj4 = "0";
                        } else {
                            obj4 = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("is_not_disturb", obj4);
                        int i3 = C1858710yMM.LIZ;
                        if (C1858710yMM.LIZ(this.LIZ.getRole())) {
                            str2 = "audience";
                        } else {
                            str2 = "manager";
                        }
                        linkedHashMap.put("user_role", str2);
                    } else {
                        Conversation conversation11 = this.LIZ;
                        if (conversation11 != null && ConversationExtKt.LLJJIJI(conversation11)) {
                            if (!IMExtensionsKt.isNonNullOrEmpty(C1754270vdu.LJI().LJJIIJZLJL(this.LIZ))) {
                                obj = "0";
                            } else {
                                obj = ProfileManager.VERSION;
                            }
                            linkedHashMap.put("is_box_first_label", obj);
                            if (!IMExtensionsKt.isNonNullOrEmpty(C1754270vdu.LJI().LJJIIZI(this.LIZ))) {
                                obj2 = "0";
                            } else {
                                obj2 = ProfileManager.VERSION;
                            }
                            linkedHashMap.put("is_box_second_label", obj2);
                        }
                    }
                }
                Conversation conversation12 = this.LIZ;
                Long lValueOf2 = null;
                if (conversation12 != null) {
                    lValueOf = Long.valueOf(conversation12.getConversationShortId());
                } else {
                    lValueOf = null;
                }
                linkedHashMap.put("conv_short_id", C1749990vX0.LJ(lValueOf));
                Conversation conversation13 = this.LIZ;
                if (conversation13 != null) {
                    lValueOf2 = Long.valueOf(conversation13.getConversationShortId());
                }
                linkedHashMap.put("conversation_short_id", C1749990vX0.LJ(lValueOf2));
                Conversation conversation14 = this.LIZ;
                if (conversation14 == null || true != conversation14.isStickTop()) {
                    str3 = "0";
                }
                linkedHashMap.put("is_top_chat", str3);
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(sendMsgMetrics, message2, c1724660us92, j) { // from class: X.0urT
            public final SendMsgMetrics LIZ;
            public final Message LIZIZ;
            public final C1724660us9 LIZJ;
            public final long LIZLLL;

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                long j2;
                String string;
                String str2;
                String str3;
                long jCurrentTimeMillis;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    SendMsgMetrics sendMsgMetrics2 = this.LIZ;
                    if (sendMsgMetrics2 != null) {
                        if (sendMsgMetrics2.is_ws) {
                            str2 = "ws";
                        } else {
                            str2 = "http";
                        }
                        linkedHashMap.put("last_method", str2);
                        if (sendMsgMetrics2.LJIJI) {
                            str3 = ProfileManager.VERSION;
                        } else {
                            str3 = "0";
                        }
                        linkedHashMap.put("auto_retry", str3);
                        if (this.LIZIZ.getCreatedAt() > 0) {
                            jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ.getCreatedAt();
                        } else {
                            jCurrentTimeMillis = 0;
                        }
                        linkedHashMap.put("real_delay", String.valueOf(jCurrentTimeMillis));
                    }
                    C1724660us9 c1724660us912 = this.LIZJ;
                    if (c1724660us912 != null) {
                        j2 = c1724660us912.LJ;
                    } else {
                        j2 = Long.MAX_VALUE;
                    }
                    long j3 = this.LIZLLL - j2;
                    if (j3 >= 0) {
                        linkedHashMap.put("delay_duration", String.valueOf(j3));
                    }
                    C1724660us9 c1724660us913 = this.LIZJ;
                    if (c1724660us913 == null || (string = Long.valueOf(c1724660us913.LIZLLL).toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put("user_press_send_time", string);
                    return linkedHashMap;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.mes.int2.DurationParamsInterceptor", "fil1p", "java/lang/Exception", ProfileManager.VERSION);
                    HashMap map = new HashMap();
                    map.put("error_msg", toString());
                    C568800MCl.LJIIJ("send_msg_error", map);
                    CrashlyticsWrapper.catchException(e);
                    return linkedHashMap;
                }
            }

            {
                Intrinsics.checkNotNullParameter(message2, "message");
                this.LIZ = sendMsgMetrics;
                this.LIZIZ = message2;
                this.LIZJ = c1724660us92;
                this.LIZLLL = j;
            }
        }, new AbstractC1727340uwT(message3, baseContent2) { // from class: X.0urt
            public final BaseContent LIZ;
            public final Message LIZIZ;

            {
                Intrinsics.checkNotNullParameter(message3, "message");
                this.LIZ = baseContent2;
                this.LIZIZ = message3;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
            @Override // X.AbstractC1727340uwT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZJ(X.C1727330uwS r8, java.util.Map<java.lang.String, java.lang.String> r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "engine"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
                    r5.<init>()
                    com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = r7.LIZ
                    if (r0 == 0) goto L21
                    int r0 = r0.getType()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    java.lang.String r1 = r0.toString()
                    if (r1 != 0) goto L23
                L21:
                    java.lang.String r1 = "0"
                L23:
                    java.lang.String r0 = "awetype"
                    r5.put(r0, r1)
                    com.bytedance.im.core.model.Message r0 = r7.LIZIZ
                    com.bytedance.im.core.proto.ReferenceInfo r0 = r0.getReferenceInfo()
                    java.lang.String r2 = ""
                    r6 = 0
                    if (r0 == 0) goto L75
                    X.0Mcr r1 = X.C576700Mcr.LIZ
                    com.bytedance.im.core.model.Message r0 = r7.LIZIZ
                    r1.getClass()
                    com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r4 = X.C576700Mcr.LJI(r0)
                    if (r4 == 0) goto L99
                    int r3 = r4.getRefMsgType()
                L44:
                    if (r4 == 0) goto L51
                    com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r4.getRefMsgContent()
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
                    if (r0 != 0) goto L4f
                    r1 = r6
                L4f:
                    if (r1 != 0) goto L56
                L51:
                    com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = new com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
                    r1.<init>()
                L56:
                    java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
                    java.lang.String r1 = X.C1736770vBg.LJFF(r3, r1, r0, r6)
                    java.lang.String r0 = "reply_message_type"
                    r5.put(r0, r1)
                    boolean r0 = X.C200300j8.LIZ
                    if (r0 == 0) goto L75
                    if (r4 == 0) goto L6f
                    java.lang.String r1 = r4.getRefMsgUid()
                    if (r1 != 0) goto L70
                L6f:
                    r1 = r2
                L70:
                    java.lang.String r0 = "reply_user_id"
                    r5.put(r0, r1)
                L75:
                    com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r7.LIZ
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent
                    if (r0 == 0) goto L7e
                    r6 = r1
                    com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r6 = (com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent) r6
                L7e:
                    if (r6 == 0) goto L87
                    java.lang.String r0 = r6.getText()
                    if (r0 == 0) goto L87
                    r2 = r0
                L87:
                    int r1 = r2.length()
                    int r0 = com.ss.android.ugc.aweme.im.sdk.utils.Constants.LIZLLL
                    if (r1 > r0) goto Ldf
                    com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter r3 = com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper.LJIIJJI()
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    goto L9b
                L99:
                    r3 = 0
                    goto L44
                L9b:
                    java.util.regex.Pattern r0 = com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper.LIZ     // Catch: java.lang.Exception -> Lc4
                    java.util.regex.Matcher r2 = r0.matcher(r2)     // Catch: java.lang.Exception -> Lc4
                La1:
                    boolean r0 = r2.find()     // Catch: java.lang.Exception -> Lc4
                    if (r0 == 0) goto Ld0
                    java.lang.String r0 = r2.group()     // Catch: java.lang.Exception -> Lc4
                    java.lang.String r1 = r3.LJ(r0)     // Catch: java.lang.Exception -> Lc4
                    boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> Lc4
                    if (r0 != 0) goto La1
                    int r0 = r6.length()     // Catch: java.lang.Exception -> Lc4
                    if (r0 <= 0) goto Lc0
                    java.lang.String r0 = ","
                    r6.append(r0)     // Catch: java.lang.Exception -> Lc4
                Lc0:
                    r6.append(r1)     // Catch: java.lang.Exception -> Lc4
                    goto La1
                Lc4:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.em.ut.emo"
                    java.lang.String r0 = "getEmojiNames"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                Ld0:
                    java.lang.String r1 = r6.toString()
                    boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1)
                    if (r0 == 0) goto Ldf
                    java.lang.String r0 = "emoji_name"
                    r5.put(r0, r1)
                Ldf:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1724500urt.LIZJ(X.0uwS, java.util.Map):java.util.Map");
            }
        }, new AbstractC1727340uwT(c1724660us93, baseContent3) { // from class: X.0urz
            public final BaseContent LIZ;
            public final C1724660us9 LIZIZ;

            {
                this.LIZ = baseContent3;
                this.LIZIZ = c1724660us93;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Map<String, String> map;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (this.LIZ instanceof ShareVsLiveContent) {
                    C1724660us9 c1724660us912 = this.LIZIZ;
                    if ((c1724660us912 instanceof C1724620us5) && (map = ((C1724620us5) c1724660us912).LJIJI) != null) {
                        String str2 = map.get("vs_episode_stage");
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        linkedHashMap.put("vs_episode_stage", str2);
                        String str4 = map.get("vs_episode_type");
                        if (str4 == null) {
                            str4 = "";
                        }
                        linkedHashMap.put("vs_episode_type", str4);
                        String str5 = map.get("vs_episode_sub_type");
                        if (str5 == null) {
                            str5 = "";
                        }
                        linkedHashMap.put("vs_episode_sub_type", str5);
                        String str6 = map.get("vs_play_status");
                        if (str6 != null) {
                            str3 = str6;
                        }
                        linkedHashMap.put("vs_play_status", str3);
                    }
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(baseContent3) { // from class: X.0urX
            public final BaseContent LIZ;

            {
                this.LIZ = baseContent3;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Object obj = this.LIZ;
                if ((obj instanceof IThirdShareContent) && !TextUtils.isEmpty(((IThirdShareContent) obj).getSDKClientKey())) {
                    String sDKClientKey = ((IThirdShareContent) this.LIZ).getSDKClientKey();
                    if (sDKClientKey == null) {
                        sDKClientKey = "";
                    }
                    linkedHashMap.put("client_key", sDKClientKey);
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(c1724660us94, message4, baseContent4) { // from class: X.0ugD
            public final BaseContent LIZ;
            public final Message LIZIZ;
            public final C1724660us9 LIZJ;

            /* JADX WARN: Removed duplicated region for block: B:42:0x0116  */
            @Override // X.AbstractC1727340uwT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZJ(X.C1727330uwS r11, java.util.Map<java.lang.String, java.lang.String> r12) {
                /*
                    Method dump skipped, instructions count: 287
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1717260ugD.LIZJ(X.0uwS, java.util.Map):java.util.Map");
            }

            {
                Intrinsics.checkNotNullParameter(message4, "message");
                this.LIZ = baseContent4;
                this.LIZIZ = message4;
                this.LIZJ = c1724660us94;
            }
        }, new AbstractC1727340uwT(baseContent5) { // from class: X.0us7
            public final BaseContent LIZ;

            {
                this.LIZ = baseContent5;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                String string;
                String str2;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                BaseContent baseContent11 = this.LIZ;
                if (baseContent11 instanceof IMGameShareInviteContent) {
                    Integer gameId = ((IMGameShareInviteContent) baseContent11).getGameId();
                    String str3 = "";
                    if (gameId == null || (string = gameId.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put("game_app_id", string);
                    linkedHashMap.put("params_for_special", "game_invite");
                    if (this.LIZ.getType() == 9701) {
                        Map<String, String> extra = ((IMGameShareInviteContent) this.LIZ).getExtra();
                        if (extra != null && (str2 = extra.get("link_id")) != null) {
                            str3 = str2;
                        }
                        linkedHashMap.put("link_id", str3);
                    }
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(baseContent5) { // from class: X.0urY
            public final BaseContent LIZ;

            {
                this.LIZ = baseContent5;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Object obj;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                BaseContent baseContent11 = this.LIZ;
                if (baseContent11 instanceof TextContent) {
                    String scene = ((TextContent) baseContent11).getScene();
                    String str2 = ProfileManager.VERSION;
                    if (scene != null) {
                        if (!Intrinsics.areEqual(scene, "is_urge_for_like")) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("is_urge_for_like", obj);
                    }
                    if (!((TextContent) this.LIZ).isShareText) {
                        str2 = "0";
                    }
                    linkedHashMap.put("is_share_text", str2);
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(baseContent5) { // from class: X.0urg
            public final BaseContent LIZ;

            {
                this.LIZ = baseContent5;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (this.LIZ instanceof NewShootTogetherContent) {
                    linkedHashMap.put("chat_game_type", "group_photo");
                    linkedHashMap.put("share_content_type", "group_photo_card");
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(baseContent5) { // from class: X.0us8
            public final BaseContent LIZ;

            {
                this.LIZ = baseContent5;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                BaseContent baseContent11 = this.LIZ;
                if (baseContent11 instanceof FileContent) {
                    linkedHashMap.put("file_size", String.valueOf(((FileContent) baseContent11).getFileSize()));
                    linkedHashMap.put("file_md5", String.valueOf(((FileContent) this.LIZ).getOriginMD5()));
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(baseContent5) { // from class: X.0uXd
            public final BaseContent LIZ;

            {
                this.LIZ = baseContent5;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                BaseContent baseContent11 = this.LIZ;
                if (baseContent11 instanceof AudioContent) {
                    linkedHashMap.put("voice_duration", String.valueOf(((AudioContent) baseContent11).duration));
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(c1724660us95, baseContent5) { // from class: X.0urf
            public final BaseContent LIZ;
            public final C1724660us9 LIZIZ;

            {
                this.LIZ = baseContent5;
                this.LIZIZ = c1724660us95;
            }

            /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00cd  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
            @Override // X.AbstractC1727340uwT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZJ(X.C1727330uwS r7, java.util.Map<java.lang.String, java.lang.String> r8) {
                /*
                    Method dump skipped, instructions count: 371
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1724360urf.LIZJ(X.0uwS, java.util.Map):java.util.Map");
            }
        }, new AbstractC1727340uwT(c1724660us95, message5, baseContent5) { // from class: X.0us1
            public final BaseContent LIZ;
            public final C1724660us9 LIZIZ;
            public final Message LIZJ;

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                String str2;
                Object obj;
                Object obj2;
                String string;
                String string2;
                Object obj3;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1724660us9 c1724660us912 = this.LIZIZ;
                if (c1724660us912 != null) {
                    str2 = c1724660us912.LIZIZ;
                } else {
                    str2 = null;
                }
                boolean zAreEqual = Intrinsics.areEqual("chat_panel_album", str2);
                String str3 = ProfileManager.VERSION;
                if (zAreEqual) {
                    C1724660us9 c1724660us913 = this.LIZIZ;
                    if (c1724660us913 instanceof C1724620us5) {
                        if (!((C1724620us5) c1724660us913).LJJ) {
                            obj3 = "0";
                        } else {
                            obj3 = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("is_edited", obj3);
                    }
                }
                LruCache<String, C1744800vOd> lruCache = C1727060uw1.LIZ;
                String uuid = this.LIZJ.getUuid();
                Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                C1744800vOd c1744800vOdLIZIZ = C1727060uw1.LIZIZ(uuid);
                if (c1744800vOdLIZIZ != null) {
                    Long l = c1744800vOdLIZIZ.LIZLLL;
                    String str4 = "";
                    if (l == null || (string = l.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put("resource_encode_duration", string);
                    Long l2 = c1744800vOdLIZIZ.LJ;
                    if (l2 != null && (string2 = l2.toString()) != null) {
                        str4 = string2;
                    }
                    linkedHashMap.put("resource_upload_duration", str4);
                    linkedHashMap.put("is_auto_retry", String.valueOf(c1744800vOdLIZIZ.LJIILJJIL));
                    linkedHashMap.put("resource_send_total_duration", String.valueOf(c1744800vOdLIZIZ.LJFF));
                    linkedHashMap.put("resource_size", String.valueOf(c1744800vOdLIZIZ.LJI));
                    linkedHashMap.put("resource_origin_size", String.valueOf(c1744800vOdLIZIZ.LJII));
                    linkedHashMap.put("upload_status", String.valueOf(c1744800vOdLIZIZ.LJIIIIZZ));
                    linkedHashMap.put("resource_on_screen_duration", String.valueOf(c1744800vOdLIZIZ.LIZJ));
                }
                BaseContent baseContent11 = this.LIZ;
                if (baseContent11 instanceof StoryPictureContent) {
                    if (!((StoryPictureContent) baseContent11).isSendRaw()) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("is_use_original", obj2);
                }
                BaseContent baseContent12 = this.LIZ;
                if (baseContent12 instanceof StoryVideoContent) {
                    if (!((StoryVideoContent) baseContent12).isSendRaw()) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("is_use_original", obj);
                }
                if (this.LIZJ.getMsgType() == 27) {
                    if (!CommonExtKt.LJJIIZI(this.LIZJ)) {
                        str3 = "0";
                    }
                    linkedHashMap.put("is_live_photo", str3);
                }
                return linkedHashMap;
            }

            {
                Intrinsics.checkNotNullParameter(message5, "message");
                this.LIZ = baseContent5;
                this.LIZIZ = c1724660us95;
                this.LIZJ = message5;
            }
        }, new SchoolAwemeParamsInterceptor(c1724660us96), new AbstractC1727340uwT(c1724660us96) { // from class: X.0us6
            public final C1724660us9 LIZ;

            {
                this.LIZ = c1724660us96;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                C1724620us5 c1724620us5;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1724660us9 c1724660us912 = this.LIZ;
                if ((c1724660us912 instanceof C1724620us5) && (c1724620us5 = (C1724620us5) c1724660us912) != null) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    platformAbility.getFamiliar().LJIILJJIL();
                    linkedHashMap.put("is_story", String.valueOf(c1724620us5.LJJIIZI));
                    platformAbility.getFamiliar().LJFF();
                    linkedHashMap.put("is_new_story", String.valueOf(c1724620us5.LJJIJ));
                    linkedHashMap.put("privacy_status", String.valueOf(c1724620us5.LJJIJIIJIL));
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(c1724660us96, baseContent6) { // from class: X.0us4
            public final BaseContent LIZ;
            public final C1724660us9 LIZIZ;

            {
                this.LIZ = baseContent6;
                this.LIZIZ = c1724660us96;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
            @Override // X.AbstractC1727340uwT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZJ(X.C1727330uwS r8, java.util.Map<java.lang.String, java.lang.String> r9) {
                /*
                    Method dump skipped, instructions count: 240
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1724610us4.LIZJ(X.0uwS, java.util.Map):java.util.Map");
            }
        }, new AbstractC1727340uwT(conversation2, message6) { // from class: X.0uri
            public final Message LIZ;
            public final Conversation LIZIZ;

            {
                Intrinsics.checkNotNullParameter(message6, "message");
                this.LIZ = message6;
                this.LIZIZ = conversation2;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Member member;
                GroupMemberFansValueTagModel fansValueInfo;
                List<GroupMemberLabelStruct> fansTagsList;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                long sender = this.LIZ.getSender();
                this.LIZ.getSecSender();
                String conversationId = this.LIZ.getConversationId();
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                Intrinsics.checkNotNull(conversationId);
                IMMember iMMemberLJI = GroupMemberManager.LJI(sender, conversationId, "sendMsgResponseReport");
                if (iMMemberLJI != null) {
                    Member member2 = iMMemberLJI.getMember();
                    boolean z = true;
                    if ((member2 == null || member2.getRole() != GroupRole.MANAGER.getValue()) && ((member = iMMemberLJI.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue())) {
                        z = false;
                    }
                    if (ConversationExtKt.LIZJ(this.LIZIZ)) {
                        linkedHashMap.put("is_loyal_fans", "0");
                        linkedHashMap.put("is_live_fans", "0");
                        linkedHashMap.put("is_live_member", "0");
                        linkedHashMap.put("is_shopping_member", "0");
                        if (!z && (fansValueInfo = iMMemberLJI.getFansValueInfo()) != null && (fansTagsList = fansValueInfo.getFansTagsList()) != null) {
                            Iterator<T> it = fansTagsList.iterator();
                            while (it.hasNext()) {
                                int type = ((GroupMemberLabelStruct) it.next()).getType();
                                if (type == LabelType.HighValueFan.getValue()) {
                                    linkedHashMap.put("is_loyal_fans", ProfileManager.VERSION);
                                } else if (type == LabelType.LiveFans.getValue()) {
                                    linkedHashMap.put("is_live_fans", ProfileManager.VERSION);
                                } else if (type == LabelType.WebcastSubscribe.getValue()) {
                                    linkedHashMap.put("is_live_member", ProfileManager.VERSION);
                                } else if (type == LabelType.EcomSubscribe.getValue()) {
                                    linkedHashMap.put("is_shopping_member", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT() { // from class: X.0upC
            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (ABIMBtmLogSetting.LIZ()) {
                    try {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                        Activity topActivity = ActivityStack.getTopActivity();
                        c1736950vByLIZJ.getClass();
                        PageFinder pageFinderVia = PageFinder.via(C1754270vdu.LIZIZ().LJJJIL(topActivity, false, true));
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("a1128.b17614.c0.d0", pageFinderVia);
                        Object obj = mapCreateReportParams.get("btm");
                        String str4 = null;
                        if (obj instanceof String) {
                            str2 = (String) obj;
                        } else {
                            str2 = null;
                        }
                        String str5 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        linkedHashMap.put("btm", str2);
                        Object obj2 = mapCreateReportParams.get("btm_pre");
                        if (obj2 instanceof String) {
                            str3 = (String) obj2;
                        } else {
                            str3 = null;
                        }
                        if (str3 == null) {
                            str3 = "";
                        }
                        linkedHashMap.put("btm_pre", str3);
                        Object obj3 = mapCreateReportParams.get("btm_ppre");
                        if (obj3 instanceof String) {
                            str4 = (String) obj3;
                        }
                        if (str4 != null) {
                            str5 = str4;
                        }
                        linkedHashMap.put("btm_ppre", str5);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return linkedHashMap;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ut.mes.int2.BTMParamsInterceptor", "fil1p", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(conversation3, message7) { // from class: X.0uXJ
            public final Conversation LIZ;
            public final Message LIZIZ;

            {
                Intrinsics.checkNotNullParameter(message7, "message");
                this.LIZ = conversation3;
                this.LIZIZ = message7;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Object obj;
                Object obj2;
                Object obj3;
                boolean z;
                String conversationId;
                IMUser iMUserLJIJJ;
                Object obj4;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                boolean zLIZIZ = C20456814uR.LIZIZ(this.LIZIZ);
                String str2 = ProfileManager.VERSION;
                if (!zLIZIZ || (!ConversationExtKt.LJIILL(this.LIZ) && !ConversationExtKt.LJIIL(this.LIZ))) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_have_group_chat_ai", obj);
                boolean zLJFF = SingleAIDoubleHelper.LJFF(this.LIZ);
                Boolean boolValueOf = null;
                if (ABIMAIChatSwitchSetting.LIZ()) {
                    Conversation conversation9 = this.LIZ;
                    if (conversation9 != null) {
                        iMUserLJIJJ = ConversationExtKt.LJIJJ(conversation9, "fillAIChatMobParams");
                    } else {
                        iMUserLJIJJ = null;
                    }
                    if (SingleAIDoubleHelper.LJIIIZ(iMUserLJIJJ)) {
                        if (!SingleAIDoubleHelper.LJIIJ(this.LIZ)) {
                            obj4 = "0";
                        } else {
                            obj4 = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("ai_response_status", obj4);
                    }
                    zLJFF = SingleAIDoubleHelper.LJII(iMUserLJIJJ);
                }
                if (!zLJFF) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_have_private_chat_ai", obj2);
                boolean z2 = false;
                if (!C1709040uSx.LJIILIIL(this.LIZIZ) && !C1709040uSx.LJIIL(this.LIZIZ)) {
                    obj3 = "0";
                } else {
                    obj3 = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_private_chat_with_ai", obj3);
                List<Long> mentionIds = this.LIZIZ.getMentionIds();
                if (mentionIds != null && (!mentionIds.isEmpty())) {
                    z = false;
                    for (Long l : mentionIds) {
                        Conversation conversation10 = this.LIZ;
                        Intrinsics.checkNotNull(l);
                        if (ConversationExtKt.LLFZ(l.longValue(), conversation10)) {
                            z2 = true;
                        }
                        if (ConversationExtKt.LLI(l.longValue(), this.LIZ)) {
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                if (z2) {
                    linkedHashMap.put("if_at_group_ai", ProfileManager.VERSION);
                } else {
                    linkedHashMap.put("if_at_group_ai", "0");
                }
                if (!z) {
                    str2 = "0";
                }
                linkedHashMap.put("is_mention_group_ai", str2);
                Conversation conversation11 = this.LIZ;
                if (conversation11 != null) {
                    boolValueOf = Boolean.valueOf(conversation11.isGroupChat());
                }
                if (C098S.LIZIZ(boolValueOf)) {
                    InterfaceC1717370ugO interfaceC1717370ugOLJII = C1838840xqJ.LIZIZ.LJII();
                    Conversation conversation12 = this.LIZ;
                    if (conversation12 == null || (conversationId = conversation12.getConversationId()) == null) {
                        conversationId = "";
                    }
                    linkedHashMap.put("is_open_group_chat_ai", C404380Fmb.LJFF(interfaceC1717370ugOLJII.LJI(conversationId)));
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT() { // from class: X.0uXg
            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    PlatformAbility.LIZIZ.getMobEvent().LIZJ();
                    return linkedHashMap;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.mes.int2.PadParamsInterceptor", "fil1p", "java/lang/Exception", ProfileManager.VERSION);
                    return linkedHashMap;
                }
            }
        }, new AbstractC1727340uwT(c1724660us97, conversation4, message8) { // from class: X.0urQ
            public final Message LIZ;
            public final C1724660us9 LIZIZ;
            public final Conversation LIZJ;

            /* JADX WARN: Removed duplicated region for block: B:52:0x00d4  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x00fd  */
            @Override // X.AbstractC1727340uwT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZJ(X.C1727330uwS r14, java.util.Map<java.lang.String, java.lang.String> r15) {
                /*
                    Method dump skipped, instructions count: 436
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1724210urQ.LIZJ(X.0uwS, java.util.Map):java.util.Map");
            }

            {
                Intrinsics.checkNotNullParameter(message8, "message");
                this.LIZ = message8;
                this.LIZIZ = c1724660us97;
                this.LIZJ = conversation4;
            }
        }, new AbstractC1727340uwT(message9, i) { // from class: X.0us0
            public final Message LIZ;
            public final int LIZIZ;

            {
                Intrinsics.checkNotNullParameter(message9, "message");
                this.LIZ = message9;
                this.LIZIZ = i;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                String str2;
                String str3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Map<String, String> localExt = this.LIZ.getLocalExt();
                CheckMessage checkMessage = (CheckMessage) GsonUtil.LJ(CheckMessage.class, localExt.get("s:send_response_check_msg"));
                Intrinsics.checkNotNull(localExt);
                C1724680usB c1724680usBLIZ = C1724690usC.LIZ(localExt, checkMessage);
                int i3 = c1724680usBLIZ.LIZ;
                int i4 = c1724680usBLIZ.LIZLLL;
                int i5 = c1724680usBLIZ.LJ;
                int iLIZIZ = C1724690usC.LIZIZ(this.LIZ, c1724680usBLIZ, this.LIZIZ);
                if (CommonExtKt.LJJIJIIJI(this.LIZ)) {
                    str2 = "success";
                } else {
                    str2 = "failure";
                }
                linkedHashMap.put("send_status", str2);
                String str4 = "";
                if (localExt.containsKey("s:err_msg")) {
                    String str5 = localExt.get("s:err_msg");
                    if (str5 == null) {
                        str5 = "";
                    }
                    linkedHashMap.put("error_msg", str5);
                }
                linkedHashMap.put("status_code", String.valueOf(i3));
                linkedHashMap.put("raw_check_code", String.valueOf(iLIZIZ));
                linkedHashMap.put("result_code", String.valueOf(i4));
                linkedHashMap.put("status_code_int", String.valueOf(i3));
                linkedHashMap.put("send_status_code", String.valueOf(i5));
                try {
                    if (C1729600v07.LJJIJIIJIL(this.LIZ)) {
                        linkedHashMap.put("is_risk_message", ProfileManager.VERSION);
                        String strLJIIL = C1729600v07.LJIIL(this.LIZ);
                        if (strLJIIL != null) {
                            str4 = strLJIIL;
                        }
                        linkedHashMap.put("message_risk_type", str4);
                    } else {
                        linkedHashMap.put("is_risk_message", "0");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.mes.int2.SendMessageStatusParamsInterceptor", "fil1p", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                }
                JsonObject asJsonObject = null;
                if (checkMessage == null) {
                    str3 = null;
                } else {
                    try {
                        str3 = checkMessage.extra;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.ut.mes.int2.SendMessageStatusParamsInterceptor", "fil1p", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e2, false, false, 14);
                    }
                }
                JsonObject jsonObject = (JsonObject) GsonUtil.LJ(JsonObject.class, str3);
                if (jsonObject != null) {
                    asJsonObject = jsonObject.getAsJsonObject("log_info");
                }
                if (asJsonObject != null && (setEntrySet = asJsonObject.entrySet()) != null) {
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        linkedHashMap.put(entry.getKey(), ((JsonElement) entry.getValue()).getAsString());
                    }
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(conversation5, message10) { // from class: X.0uXl
            public final Message LIZ;
            public final Conversation LIZIZ;

            @Override // X.AbstractC1727340uwT
            public final boolean LIZIZ() {
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(message10, "message");
                this.LIZ = message10;
                this.LIZIZ = conversation5;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                String str2;
                String str3;
                String str4;
                String str5;
                String str6;
                Map<String, String> localKV;
                Map<String, String> localKV2;
                Map<String, String> localKV3;
                Map<String, String> localKV4;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = ((LinkedHashMap) C1717280ugF.LIZIZ(String.valueOf(C1754620veT.LJ(this.LIZ.getConversationId())))).entrySet().iterator();
                while (true) {
                    str2 = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    try {
                        Object key = entry.getKey();
                        String str7 = (String) entry.getValue();
                        if (str7 != null) {
                            str2 = str7;
                        }
                        linkedHashMap.put(key, str2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.mes.int2.B2CParamsInterceptor", "fil1p", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                    }
                }
                Conversation conversation9 = this.LIZIZ;
                if (conversation9 != null) {
                    for (Map.Entry entry2 : C1717280ugF.LJ(conversation9).entrySet()) {
                        try {
                            if (!linkedHashMap.containsKey(entry2.getKey())) {
                                linkedHashMap.put(entry2.getKey(), entry2.getValue());
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.ut.mes.int2.B2CParamsInterceptor", "fil1p", "java/lang/Exception", ProfileManager.VERSION);
                            C559630LqQ.LJI(e2, false, false, 14);
                        }
                    }
                }
                try {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ.getConversationId());
                    IMUser iMUserFromUser = IMUser.Companion.fromUser(C0FQE.LIZIZ());
                    String str8 = null;
                    if (conversationLJII != null && (localKV4 = conversationLJII.getLocalKV()) != null) {
                        str3 = localKV4.get("enterpriseUID");
                    } else {
                        str3 = null;
                    }
                    if (conversationLJII == null || (localKV3 = conversationLJII.getLocalKV()) == null) {
                        str4 = null;
                    } else {
                        str4 = localKV3.get("customerUID");
                    }
                    if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                        if (TextUtils.equals(str3, iMUserFromUser.getUid())) {
                            str5 = "enterprise";
                        } else if (!TextUtils.equals(str4, iMUserFromUser.getUid())) {
                            str5 = "";
                        } else {
                            str5 = "customer";
                        }
                        if (conversationLJII != null && (localKV2 = conversationLJII.getLocalKV()) != null) {
                            str6 = localKV2.get("last_business_message_id_send_method");
                        } else {
                            str6 = null;
                        }
                        if (conversationLJII != null && (localKV = conversationLJII.getLocalKV()) != null) {
                            str8 = localKV.get("last_business_message_id");
                        }
                        linkedHashMap.put("send_method", "Cs_AwemeApp");
                        linkedHashMap.put("send_role", str5);
                        if (str6 == null) {
                            str6 = "";
                        }
                        linkedHashMap.put("last_business_message_id_send_method", str6);
                        if (str8 != null) {
                            str2 = str8;
                        }
                        linkedHashMap.put("last_business_message_id", str2);
                        return linkedHashMap;
                    }
                    return linkedHashMap;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.ut.mes.int2.B2CParamsInterceptor", "fil1p", "java/lang/Exception", ProfileManager.VERSION);
                    return linkedHashMap;
                }
            }
        }, new AbstractC1727340uwT(conversation6, message11) { // from class: X.0uXf
            public final Message LIZ;
            public final Conversation LIZIZ;

            @Override // X.AbstractC1727340uwT
            public final boolean LIZIZ() {
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(message11, "message");
                this.LIZ = message11;
                this.LIZIZ = conversation6;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                boolean z;
                String str2;
                String string;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = C1711950uXe.LIZ(this.LIZ.getConversationId(), null).entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    z = false;
                    str2 = ProfileManager.VERSION;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    try {
                        if (!linkedHashMap.containsKey(entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.mes.int2.GroupCommonParamsInterceptor", "fil1p", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                    }
                }
                Conversation conversation9 = this.LIZIZ;
                if (conversation9 != null && ConversationExtKt.LLILLL(conversation9)) {
                    z = true;
                }
                if (!z) {
                    str2 = "0";
                }
                linkedHashMap.put("is_public_group", str2);
                Conversation conversation10 = this.LIZIZ;
                if (conversation10 == null || (string = Integer.valueOf(conversation10.getMemberCount()).toString()) == null) {
                    string = "";
                }
                linkedHashMap.put("group_user_num", string);
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(baseContent7, message12, c1724660us98, sessionInfo2) { // from class: X.0us2
            public final BaseContent LIZ;
            public final Message LIZIZ;
            public final C1724660us9 LIZJ;
            public final SessionInfo LIZLLL;

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                String anchorSceneName;
                C1724620us5 c1724620us5;
                Map<String, String> map;
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1724660us9 c1724660us912 = this.LIZJ;
                String anchorType = null;
                if ((c1724660us912 instanceof C1724620us5) && (c1724620us5 = (C1724620us5) c1724660us912) != null && (map = c1724620us5.LJIJI) != null && (str2 = map.get("recent_share_con_ids")) != null) {
                    String conversationId = this.LIZIZ.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) conversationId, false, 2, (Object) null)) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    linkedHashMap.put("recent_share", str3);
                }
                String str4 = "";
                if (!TextUtils.isEmpty(this.LIZLLL.getShareId())) {
                    String shareId = this.LIZLLL.getShareId();
                    if (shareId == null) {
                        shareId = "";
                    }
                    linkedHashMap.put("share_id", shareId);
                }
                BaseContent baseContent11 = this.LIZ;
                if ((baseContent11 instanceof TextContent) && !TextUtils.isEmpty(((TextContent) baseContent11).getShareId())) {
                    String shareId2 = ((TextContent) this.LIZ).getShareId();
                    if (shareId2 == null) {
                        shareId2 = "";
                    }
                    linkedHashMap.put("share_id", shareId2);
                }
                BaseContent baseContent12 = this.LIZ;
                if ((baseContent12 instanceof ShareAwemeContent) && !TextUtils.isEmpty(((ShareAwemeContent) baseContent12).getShareId())) {
                    String shareId3 = ((ShareAwemeContent) this.LIZ).getShareId();
                    if (shareId3 == null) {
                        shareId3 = "";
                    }
                    linkedHashMap.put("share_id", shareId3);
                }
                BaseContent baseContent13 = this.LIZ;
                if ((baseContent13 instanceof ImBulletViewContent) && !TextUtils.isEmpty(((ImBulletViewContent) baseContent13).getShareId())) {
                    String shareId4 = ((ImBulletViewContent) this.LIZ).getShareId();
                    if (shareId4 == null) {
                        shareId4 = "";
                    }
                    linkedHashMap.put("share_id", shareId4);
                }
                if (IMHamletImageShareSetting.LIZ()) {
                    BaseContent baseContent14 = this.LIZ;
                    if (baseContent14 instanceof StoryPictureContent) {
                        StoryPictureContent.MicroGameData microGameData = ((StoryPictureContent) baseContent14).getMicroGameData();
                        if (microGameData != null && (anchorSceneName = microGameData.getAnchorSceneName()) != null) {
                            str4 = anchorSceneName;
                        }
                        linkedHashMap.put("enter_panel_method", str4);
                        if (microGameData != null) {
                            anchorType = microGameData.getAnchorType();
                        }
                        if (Intrinsics.areEqual(anchorType, "2")) {
                            linkedHashMap.put("enter_panel_from", "hamlet_world");
                            linkedHashMap.put("enter_from", "hamlet_world");
                        }
                    }
                }
                return linkedHashMap;
            }

            {
                Intrinsics.checkNotNullParameter(message12, "message");
                Intrinsics.checkNotNullParameter(sessionInfo2, "sessionInfo");
                this.LIZ = baseContent7;
                this.LIZIZ = message12;
                this.LIZJ = c1724660us98;
                this.LIZLLL = sessionInfo2;
            }
        }, new AbstractC1727340uwT(message13, c1724660us99) { // from class: X.0us3
            public final Message LIZ;
            public final C1724660us9 LIZIZ;

            {
                Intrinsics.checkNotNullParameter(message13, "message");
                this.LIZ = message13;
                this.LIZIZ = c1724660us99;
            }

            /* JADX WARN: Removed duplicated region for block: B:47:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // X.AbstractC1727340uwT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZJ(X.C1727330uwS r8, java.util.Map<java.lang.String, java.lang.String> r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "engine"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
                    r5.<init>()
                    X.0us9 r0 = r7.LIZIZ
                    r2 = 0
                    if (r0 == 0) goto L23
                    java.lang.String r0 = r0.LJIIJ
                    if (r0 == 0) goto L23
                    int r0 = r0.length()
                    r1 = 1
                    if (r0 <= 0) goto L99
                    r0 = 1
                L20:
                    if (r0 != r1) goto L23
                    r2 = 1
                L23:
                    if (r2 == 0) goto L32
                    X.0us9 r0 = r7.LIZIZ
                    java.lang.String r1 = r0.LJIIJ
                    if (r1 != 0) goto L2d
                    java.lang.String r1 = ""
                L2d:
                    java.lang.String r0 = "activity_name"
                    r5.put(r0, r1)
                L32:
                    com.bytedance.im.core.model.Message r0 = r7.LIZ
                    com.bytedance.im.core.proto.ReferenceInfo r0 = r0.getReferenceInfo()
                    r4 = 0
                    if (r0 == 0) goto L97
                    java.lang.Long r2 = r0.ref_message_type
                L3d:
                    r0 = 140(0x8c, float:1.96E-43)
                    long r0 = (long) r0
                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    java.lang.String r3 = "ug_activity"
                    java.lang.String r2 = "params_for_activity"
                    if (r0 == 0) goto L51
                    r5.put(r2, r3)
                L51:
                    X.0us9 r0 = r7.LIZIZ
                    if (r0 == 0) goto L95
                    java.lang.String r1 = r0.LIZIZ
                L57:
                    com.im.platform.PlatformAbility r6 = com.im.platform.PlatformAbility.LIZIZ
                    X.0usA r0 = r6.getPromotion()
                    r0.LJ()
                    java.lang.String r0 = "inspire_share_publish_panel"
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    if (r0 != 0) goto L9b
                    X.0us9 r0 = r7.LIZIZ
                    if (r0 == 0) goto L93
                    java.lang.String r1 = r0.LIZIZ
                L6e:
                    X.0usA r0 = r6.getPromotion()
                    r0.LIZLLL()
                    java.lang.String r0 = "sf_publish_task_inspire_share_publish"
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    if (r0 != 0) goto L9b
                    X.0us9 r0 = r7.LIZIZ
                    if (r0 == 0) goto L83
                    java.lang.String r4 = r0.LIZIZ
                L83:
                    X.0usA r0 = r6.getPromotion()
                    r0.LJI()
                    java.lang.String r0 = "flash_mob"
                    boolean r0 = android.text.TextUtils.equals(r4, r0)
                    if (r0 == 0) goto Lbc
                    goto L9b
                L93:
                    r1 = r4
                    goto L6e
                L95:
                    r1 = r4
                    goto L57
                L97:
                    r2 = r4
                    goto L3d
                L99:
                    r0 = 0
                    goto L20
                L9b:
                    X.0usA r0 = r6.getPromotion()     // Catch: java.lang.Exception -> Lad
                    r0.LIZ()     // Catch: java.lang.Exception -> Lad
                    X.0usA r0 = r6.getPromotion()     // Catch: java.lang.Exception -> Lad
                    r0.LIZJ()     // Catch: java.lang.Exception -> Lad
                    r5.put(r2, r3)     // Catch: java.lang.Exception -> Lad
                    return r5
                Lad:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.i.ut.mes.int2.ActivityParamsInterceptor"
                    java.lang.String r2 = "fil1p"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
                Lbc:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1724600us3.LIZJ(X.0uwS, java.util.Map):java.util.Map");
            }
        }, new AbstractC1727340uwT(message14, baseContent8) { // from class: X.0urU
            public final BaseContent LIZ;
            public final Message LIZIZ;

            {
                Intrinsics.checkNotNullParameter(message14, "message");
                this.LIZ = baseContent8;
                this.LIZIZ = message14;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                String str2;
                String string;
                Long l;
                Long l2;
                String string2;
                Long l3;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1717080ufv c1717080ufv = MsgRefInfoWrapper.Companion;
                Message message17 = this.LIZIZ;
                BaseContent baseContent11 = this.LIZ;
                c1717080ufv.getClass();
                if (C1717080ufv.LIZIZ(message17, baseContent11)) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                linkedHashMap.put("if_contain_quote", str2);
                ReferenceInfo referenceInfo = this.LIZIZ.getReferenceInfo();
                String str3 = "";
                if (referenceInfo == null || (l3 = referenceInfo.referenced_message_id) == null || (string = l3.toString()) == null) {
                    string = "";
                }
                linkedHashMap.put("quote_message_id", string);
                ReferenceInfo referenceInfo2 = this.LIZIZ.getReferenceInfo();
                if (referenceInfo2 != null && (l2 = referenceInfo2.ref_message_type) != null && (string2 = l2.toString()) != null) {
                    str3 = string2;
                }
                linkedHashMap.put("quote_message_type", str3);
                BaseContent baseContent12 = this.LIZ;
                if (baseContent12 instanceof RefContent) {
                    linkedHashMap.put("reply_message_id", String.valueOf(((RefContent) baseContent12).getRefMegId()));
                } else {
                    ReferenceInfo referenceInfo3 = this.LIZIZ.getReferenceInfo();
                    if (referenceInfo3 != null && (l = referenceInfo3.referenced_message_id) != null && l.longValue() != 0) {
                        linkedHashMap.put("reply_message_id", String.valueOf(l.longValue()));
                        return linkedHashMap;
                    }
                }
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(c1724660us910, conversation7, message15, baseContent9) { // from class: X.0urv
            public final Message LIZ;
            public final Conversation LIZIZ;
            public final C1724660us9 LIZJ;
            public final BaseContent LIZLLL;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:141:0x024b  */
            /* JADX WARN: Removed duplicated region for block: B:198:0x0356  */
            @Override // X.AbstractC1727340uwT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZJ(X.C1727330uwS r13, java.util.Map<java.lang.String, java.lang.String> r14) {
                /*
                    Method dump skipped, instructions count: 870
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1724520urv.LIZJ(X.0uwS, java.util.Map):java.util.Map");
            }

            {
                Intrinsics.checkNotNullParameter(message15, "message");
                this.LIZ = message15;
                this.LIZIZ = conversation7;
                this.LIZJ = c1724660us910;
                this.LIZLLL = baseContent9;
            }
        }, new AbstractC1727340uwT(message16, conversation8, str, c1724660us911, baseContent10, sessionInfo3, i2) { // from class: X.0urx
            public final Message LIZ;
            public final Conversation LIZIZ;
            public final String LIZJ;
            public final C1724660us9 LIZLLL;
            public final BaseContent LJ;
            public final SessionInfo LJFF;
            public final int LJI;

            @Override // X.AbstractC1727340uwT
            public final boolean LIZIZ() {
                return true;
            }

            public final boolean LIZLLL(Map.Entry entry, String str2) {
                if (Intrinsics.areEqual(this.LIZJ, "fast_emoji") && Intrinsics.areEqual(entry.getKey(), "enter_method")) {
                    return true;
                }
                if (Intrinsics.areEqual(entry.getKey(), "enter_from") && !Intrinsics.areEqual(str2, "")) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:172:0x0305  */
            /* JADX WARN: Removed duplicated region for block: B:184:0x0345  */
            /* JADX WARN: Removed duplicated region for block: B:231:0x041d A[PHI: r0
              0x041d: PHI (r0v69 java.lang.String) = (r0v65 java.lang.String), (r0v68 java.lang.String), (r0v71 java.lang.String) binds: [B:229:0x041a, B:226:0x0411, B:221:0x03e8] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:236:0x0437  */
            /* JADX WARN: Removed duplicated region for block: B:259:0x0492  */
            /* JADX WARN: Removed duplicated region for block: B:262:0x049a  */
            /* JADX WARN: Removed duplicated region for block: B:269:0x04af  */
            /* JADX WARN: Removed duplicated region for block: B:276:0x04c5  */
            /* JADX WARN: Removed duplicated region for block: B:278:0x04cd  */
            /* JADX WARN: Removed duplicated region for block: B:279:0x04cf  */
            /* JADX WARN: Removed duplicated region for block: B:280:0x04d1  */
            @Override // X.AbstractC1727340uwT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZJ(X.C1727330uwS r21, java.util.Map<java.lang.String, java.lang.String> r22) {
                /*
                    Method dump skipped, instructions count: 1236
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1724540urx.LIZJ(X.0uwS, java.util.Map):java.util.Map");
            }

            {
                Intrinsics.checkNotNullParameter(message16, "message");
                Intrinsics.checkNotNullParameter(sessionInfo3, "sessionInfo");
                this.LIZ = message16;
                this.LIZIZ = conversation8;
                this.LIZJ = str;
                this.LIZLLL = c1724660us911;
                this.LJ = baseContent10;
                this.LJFF = sessionInfo3;
                this.LJI = i2;
            }
        }});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1724260urV(SessionInfo sessionInfo, Message message, int i, String str, SendMsgMetrics sendMsgMetrics, BaseContent baseContent, C1724660us9 c1724660us9, long j, Conversation conversation) {
        super("send_message_response", null, null, 6);
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LJI = sessionInfo;
        this.LJII = message;
        this.LJIIIIZZ = i;
        this.LJIIIZ = str;
        this.LJIIJ = sendMsgMetrics;
        this.LJIIJJI = baseContent;
        this.LJIIL = c1724660us9;
        this.LJIILIIL = j;
        this.LJIILJJIL = conversation;
        C1711890uXY c1711890uXY = new C1711890uXY(sessionInfo);
        c1711890uXY.LIZLLL = false;
        LJ(c1711890uXY);
    }
}

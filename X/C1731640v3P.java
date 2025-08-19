package X;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.TextAppearanceSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.client.MessageModelImpl;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.IMAbAwemeDetailOptimize;
import com.ss.android.ugc.aweme.im.abtest.IMAbFixPicRefAwemeSettings;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0v3P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731640v3P implements IIMAwemeIdProvider {
    public final Message a;
    public final boolean b;
    public InterfaceC1731670v3S c;
    public final C2264421DdN d;
    public long e;
    public MessageModelImpl f;
    public Message g;

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final List<Message> LJI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final boolean LJIIJJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Message LJFF() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final C2264421DdN LJIIIZ() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Long getCurrentShowIndex() {
        return Long.valueOf(this.a.getIndex());
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void unregister() {
        this.c = null;
        C1720350ulC.LIZ = "";
        MessageModelImpl messageModelImpl = this.f;
        if (messageModelImpl != null) {
            messageModelImpl.LJJIIJZLJL();
        }
        C1866710yZG.onEventV3("chat_video_leave");
    }

    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean] */
    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void refresh() {
        String strLJIIIIZZ;
        C1731730v3Y c1731730v3Y;
        String itemId;
        C2264421DdN c2264421DdN;
        Message message = this.a;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        boolean z = 0;
        z = 0;
        z = 0;
        z = 0;
        String str = "";
        if (baseContentLIZ instanceof ShareAwemeContent) {
            ShareAwemeContent shareAwemeContent = (ShareAwemeContent) baseContentLIZ;
            String itemId2 = shareAwemeContent.getItemId();
            if (itemId2 != null) {
                str = itemId2;
            }
            c1731730v3Y = new C1731730v3Y(str, message.getIndex(), false, message.getMsgType(), shareAwemeContent.getCreateId(), shareAwemeContent.getProfileUid(), shareAwemeContent.getProfileSecUid(), IMAbAwemeDetailOptimize.LIZ(message), shareAwemeContent.getShareId(), Long.valueOf(message.getOrderIndex()), 0, 2176);
        } else if (baseContentLIZ instanceof RefContent) {
            RefContent refContent = (RefContent) baseContentLIZ;
            if (refContent.getType() != 8301 && refContent.getType() != 8304) {
                String itemId3 = refContent.getItemId();
                if (itemId3 != null) {
                    str = itemId3;
                }
                z = 0;
                c1731730v3Y = new C1731730v3Y(str, message.getIndex(), false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ(message), null, Long.valueOf(message.getOrderIndex()), 0, 2812);
            } else {
                String uuid = message.getUuid();
                if (uuid != null) {
                    str = uuid;
                }
                c1731730v3Y = new C1731730v3Y(str, message.getIndex(), true, message.getMsgType() + 10000, null, null, null, IMAbAwemeDetailOptimize.LIZ(message), null, Long.valueOf(message.getOrderIndex()), 0, 2800);
            }
        } else if (baseContentLIZ.hasExternalRef()) {
            ExternalRefInfo externalRefInfo = baseContentLIZ.getExternalRefInfo();
            if (externalRefInfo != null && (externalRefInfo.getAweType() == 8301 || externalRefInfo.getAweType() == 8304)) {
                String uuid2 = message.getUuid();
                if (uuid2 != null) {
                    str = uuid2;
                }
                c1731730v3Y = new C1731730v3Y(str, message.getIndex(), true, message.getMsgType() + 10000, null, null, null, IMAbAwemeDetailOptimize.LIZ(message), null, Long.valueOf(message.getOrderIndex()), 0, 2800);
            } else {
                if (externalRefInfo != null && (itemId = externalRefInfo.getItemId()) != null) {
                    str = itemId;
                }
                z = 0;
                c1731730v3Y = new C1731730v3Y(str, message.getIndex(), false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ(message), null, Long.valueOf(message.getOrderIndex()), 0, 2812);
            }
        } else if (baseContentLIZ instanceof CommentShareContent) {
            String awemeId = ((CommentShareContent) baseContentLIZ).getAwemeId();
            if (awemeId != null) {
                str = awemeId;
            }
            z = 0;
            c1731730v3Y = new C1731730v3Y(str, message.getIndex(), false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ(message), null, Long.valueOf(message.getOrderIndex()), 0, 2812);
        } else if (baseContentLIZ instanceof LightInteractiveReplyContent) {
            String itemId4 = ((LightInteractiveReplyContent) baseContentLIZ).getItemId();
            if (itemId4 != null) {
                str = itemId4;
            }
            z = 0;
            c1731730v3Y = new C1731730v3Y(str, message.getIndex(), false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ(message), null, Long.valueOf(message.getOrderIndex()), 0, 2812);
        } else if (baseContentLIZ instanceof ShareCloseFriendContent) {
            String itemId5 = ((ShareCloseFriendContent) baseContentLIZ).getItemId();
            if (itemId5 != null) {
                str = itemId5;
            }
            z = 0;
            c1731730v3Y = new C1731730v3Y(str, message.getIndex(), false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ(message), null, Long.valueOf(message.getOrderIndex()), 0, 2812);
        } else if (baseContentLIZ instanceof ImBulletViewContent) {
            ImBulletViewContent imBulletViewContent = (ImBulletViewContent) baseContentLIZ;
            String itemId6 = imBulletViewContent.getItemId();
            if (itemId6 != null) {
                str = itemId6;
            }
            z = 0;
            c1731730v3Y = new C1731730v3Y(str, message.getIndex(), false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ(message), imBulletViewContent.getShareId(), Long.valueOf(message.getOrderIndex()), 0, 2300);
        } else {
            if (((Boolean) IMAbFixPicRefAwemeSettings.LIZ.getValue()).booleanValue()) {
                strLJIIIIZZ = C1729600v07.LJIIJ(message);
            } else {
                strLJIIIIZZ = C1729600v07.LJIIIIZZ(message);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(strLJIIIIZZ)) {
                if (strLJIIIIZZ != null) {
                    str = strLJIIIIZZ;
                }
                z = 0;
                c1731730v3Y = new C1731730v3Y(str, message.getIndex(), false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ(message), null, Long.valueOf(message.getOrderIndex()), 0, 2812);
            } else {
                String uuid3 = message.getUuid();
                Intrinsics.checkNotNullExpressionValue(uuid3, "getUuid(...)");
                c1731730v3Y = new C1731730v3Y(uuid3, message.getIndex(), true, message.getMsgType() + 10000, null, null, null, IMAbAwemeDetailOptimize.LIZ(message), null, Long.valueOf(message.getOrderIndex()), 0, 2800);
            }
        }
        C1731650v3Q.LIZ.getClass();
        Aweme awemeLIZ = C1731650v3Q.LIZ(c1731730v3Y);
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1731730v3Y);
        if (awemeLIZ != null) {
            Aweme[] awemeArr = new Aweme[1];
            awemeArr[z] = awemeLIZ;
            c2264421DdN = new C2264421DdN(listListOf, CollectionsKt__CollectionsKt.mutableListOf(awemeArr), CollectionsKt__CollectionsKt.emptyList(), z, SetsKt__SetsJVMKt.setOf(0));
        } else {
            c1731730v3Y.LJIIIIZZ = z;
            c2264421DdN = new C2264421DdN(listListOf, new ArrayList(), listListOf, z, SetsKt__SetsJVMKt.setOf(0));
        }
        InterfaceC1731670v3S interfaceC1731670v3S = this.c;
        if (interfaceC1731670v3S != null) {
            interfaceC1731670v3S.onIMRefreshResult(c2264421DdN);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LIZ(long j) {
        InterfaceC1731670v3S interfaceC1731670v3S = this.c;
        if (interfaceC1731670v3S != null) {
            interfaceC1731670v3S.onIMLoadNewerResult(this.d);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LJII(long j) {
        InterfaceC1731670v3S interfaceC1731670v3S = this.c;
        if (interfaceC1731670v3S != null) {
            interfaceC1731670v3S.onIMLoadOlderResult(this.d);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LIZJ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (C0IRJ.LIZIZ) {
            if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
                ComponentCallbacks2C1729540v01.a.LIZIZ(aid);
            } else {
                AwemePreloadMemoryCacheModel.a.LIZJ(aid);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Message LJIIJ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (Intrinsics.areEqual(uuid, this.g.getUuid())) {
            return this.g;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Message LJIILIIL(String msgIndex) {
        Intrinsics.checkNotNullParameter(msgIndex, "msgIndex");
        if (Intrinsics.areEqual(msgIndex, String.valueOf(this.a.getIndex()))) {
            return this.a;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Message LJIILJJIL(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (Intrinsics.areEqual(uuid, this.a.getUuid())) {
            return this.a;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LLIIIZ(Aweme aweme) {
        if (C0IRJ.LIZIZ && aweme != null) {
            if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
                ComponentCallbacks2C1729540v01.a.LIZJ(aweme);
            } else {
                AwemePreloadMemoryCacheModel.LJ(aweme);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LIZIZ(long j) {
        if (!this.b && CommonExtKt.LJJIIZI(this.a)) {
            long j2 = this.e;
            String conversationId = this.a.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C1731680v3T.LJIIIZ(j2, j, conversationId);
            this.e = j;
        }
        LJIILIIL(String.valueOf(j));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void deleteItem(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (C775680UOd.LIZIZ) {
            C1731650v3Q c1731650v3Q = C1731650v3Q.LIZ;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.a);
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid);
            c1731650v3Q.getClass();
            String strLIZJ = C1731650v3Q.LIZJ(listListOf, longOrNull, aid);
            if (strLIZJ != null) {
                LIZJ(strLIZJ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LJ(InterfaceC1731670v3S callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = callback;
        String conversationId = this.a.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1731680v3T.LIZIZ(conversationId, true);
        if (!this.b && CommonExtKt.LJJIIZI(this.a)) {
            C1731680v3T.LJFF(this.a);
        }
        C1720350ulC.LIZ(this.a);
        if (C775680UOd.LIZIZ) {
            refresh();
        }
        if (this.a.getConversationId() != null) {
            String conversationId2 = this.a.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            MessageModelImpl messageModelImplLIZ = C532290KnQ.LIZ(conversationId2, false, false);
            this.f = messageModelImplLIZ;
            messageModelImplLIZ.LJIJI(new InterfaceC534120KqN() { // from class: X.0Kjn
                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                    C529980Kjh.LIZ(this, interfaceC534120KqN);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                    C529980Kjh.LIZIZ(this, str, str2, z);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                public final /* synthetic */ void onAddMessage(int i, Message message) {
                    C529980Kjh.LIZJ(this, i, message);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onClearMessage(String str, boolean z) {
                    C529980Kjh.LIZLLL(this, str, z);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onDelMessage(Message message) {
                    C529980Kjh.LJ(this, message);
                }

                @Override // com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                    IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                    C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
                    C529980Kjh.LJI(this, message, map, map2);
                }

                @Override // com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onLoadFrom(String str) {
                    IMessageObserver.CC.$default$onLoadFrom(this, str);
                }

                @Override // com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                    IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                    C529980Kjh.LJII(this, list, z);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void onLoadOlder(List list) {
                    C529980Kjh.LJIIIIZZ(this, list);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onLoadOlder(List list, boolean z) {
                    C529980Kjh.LJIIIZ(this, list, z);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void onLoading() {
                    C529980Kjh.LJIIJ(this);
                }

                @Override // com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onMinIndexUpdated() {
                    IMessageObserver.CC.$default$onMinIndexUpdated(this);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
                    C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
                    C529980Kjh.LJIIL(this, list, i, str);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onRecallMessage(Message message) {
                    C529980Kjh.LJIILIIL(this, message);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onRegisterStickObserver(List list) {
                    C529980Kjh.LJIILJJIL(this, list);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
                    C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                    C529980Kjh.LJIILLIIL(this, message, z);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                    C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
                    C529980Kjh.LJIJI(this, str, z);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                    C529980Kjh.LJIJJ(this, interfaceC534120KqN);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
                    C529980Kjh.LJIJJLI(this, str, z);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final void onUpdateMessage(List<Message> list, int i) {
                    Object next;
                    C529980Kjh.LJIJ(this, list, i);
                    if (list != null) {
                        C1731640v3P c1731640v3P = this.a;
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((Message) next).getUuid(), c1731640v3P.a.getUuid())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Message message = (Message) next;
                        if (message != null) {
                            this.a.g = message;
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Message LJIIL(Aweme aweme) {
        String aid;
        Long longOrNull;
        if (aweme == null) {
            return null;
        }
        if (C1737140vCH.LIZJ(aweme)) {
            aid = aweme.getRepostGroupId();
        } else {
            aid = aweme.getAid();
        }
        if (aid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid)) != null) {
            if (this.a.getIndex() == longOrNull.longValue()) {
                IMLog iMLog = IMLog.LIZ;
                return this.a;
            }
            if (Intrinsics.areEqual(C1729600v07.LJIIIIZZ(this.a), aweme.getAid())) {
                IMLog iMLog2 = IMLog.LIZ;
                return this.a;
            }
            IMLog iMLog3 = IMLog.LIZ;
            return null;
        }
        IMLog iMLog4 = IMLog.LIZ;
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LJIILL(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1731650v3Q c1731650v3Q = C1731650v3Q.LIZ;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.a);
        c1731650v3Q.getClass();
        C1731650v3Q.LIZIZ(i, aweme, listListOf);
    }

    public C1731640v3P(Message curMsg, boolean z) {
        Intrinsics.checkNotNullParameter(curMsg, "curMsg");
        this.a = curMsg;
        this.b = z;
        this.d = new C2264421DdN(CollectionsKt__CollectionsKt.emptyList(), new ArrayList(), CollectionsKt__CollectionsKt.emptyList(), false, SetsKt__SetsKt.emptySet());
        this.g = curMsg;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LIZLLL(TextView textView, long j) {
        boolean z;
        String strLIZ;
        Intrinsics.checkNotNullParameter(textView, "textView");
        List<Integer> list = C575280MaZ.LIZ;
        Message message = this.a;
        TextPaint paint = textView.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        String strLJ = C575280MaZ.LJ(message, paint, null);
        if (C539450Kyy.LIZLLL(this.a)) {
            if (strLJ.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String strLIZIZ = C0FEA.LIZIZ(R.string.__res_0x7f1145a7, strLJ);
                SpannableString spannableString = new SpannableString(strLIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(textView.getContext(), R.style.__res_0x7f1208ec), 0, strLJ.length(), 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(textView.getContext(), R.style.__res_0x7f1208eb), strLJ.length(), strLIZIZ.length(), 33);
                textView.setGravity(17);
                textView.setText(spannableString, TextView.BufferType.SPANNABLE);
                return;
            }
            if (C20456814uR.LIZIZ(this.a)) {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f1145a6);
            } else {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f1145a8);
            }
            SpannableString spannableString2 = new SpannableString(strLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new TextAppearanceSpan(textView.getContext(), R.style.__res_0x7f1208ec), 0, strLIZ.length(), 33);
            textView.setText(spannableString2, TextView.BufferType.SPANNABLE);
            return;
        }
        if (!CommonExtKt.LJIJI(this.a) && !CommonExtKt.LJIJJ(this.a)) {
            textView.setTextSize(14.0f);
            textView.setText(strLJ);
        } else {
            textView.setVisibility(8);
        }
    }
}

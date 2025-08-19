package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bd.im.model.IIMContact;
import com.bd.im.model.xr.XrMobParams;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyEditManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.view.ShowImFeedShareAnimHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.OpenLiveRoomServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveFetchHeartbeatChannel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0vbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752950vbm implements InterfaceC1722900upJ {
    public static final C1752950vbm LIZ = new C1752950vbm();

    @Override // X.InterfaceC1722900upJ
    public final void LJI() {
    }

    @Override // X.InterfaceC1722900upJ
    public final void LJII() {
    }

    @Override // X.InterfaceC1722900upJ
    public final Class<? extends RipsServiceLogic> LJIIL() {
        return OpenLiveRoomServiceLogic.class;
    }

    @Override // X.InterfaceC1722900upJ
    public final boolean LIZIZ() {
        return FeedLiveShareServiceImpl.LJIIL().LIZIZ();
    }

    @Override // X.InterfaceC1722900upJ
    public final boolean LIZJ() {
        return FlsExpServiceImpl.LJIIJ().LIZJ();
    }

    @Override // X.InterfaceC1722900upJ
    public final boolean canCreateFlsRoom() {
        return FlsExpServiceImpl.LJIIJ().canCreateFlsRoom();
    }

    @Override // X.InterfaceC1722900upJ
    public final boolean LJIIIIZZ(AbstractC1722200uoB abstractC1722200uoB) {
        return abstractC1722200uoB instanceof IMFeedLiveChannel;
    }

    @Override // X.InterfaceC1722900upJ
    public final void LJIIIZ(View view) {
        C2000007lj.LIZ(view);
    }

    @Override // X.InterfaceC1722900upJ
    public final boolean LJIILJJIL(String str) {
        if (str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "//im/dynamic_schema", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1722900upJ
    public final void LJIILL(Object serviceLogicAttachBlock) {
        Intrinsics.checkNotNullParameter(serviceLogicAttachBlock, "serviceLogicAttachBlock");
        ((InterfaceC1719220ujN) serviceLogicAttachBlock).LIZJ(OpenLiveRoomServiceLogic.class, RipsServiceLogic.ServiceType.Business);
    }

    @Override // X.InterfaceC1722900upJ
    public final void LJIIJ(Context context, InterfaceC375520Eh9 interfaceC375520Eh9) {
        Intrinsics.checkNotNullParameter(context, "context");
        IMFeedLiveChannel.Companion.LIZ(context, (IMUser) interfaceC375520Eh9, "chat_cell_shortcut");
    }

    @Override // X.InterfaceC1722900upJ
    public final IMFeedLiveChannel LJIIJJI(XrMobParams xrMobParams, InterfaceC1721960unn inputPanelParams) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
        return new IMFeedLiveChannel(xrMobParams, (InputPanelParams) inputPanelParams);
    }

    @Override // X.InterfaceC1722900upJ
    public final void LJIILLIIL(SharePackage sharePackage, List<? extends IIMContact> imContacts) {
        String uid;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(imContacts, "imContacts");
        Bundle extras = sharePackage.getExtras();
        String string = extras.getString("enter_from", "");
        if (string == null) {
            string = "";
        }
        long j = extras.getLong("anchor_id", 0L);
        long j2 = extras.getLong("room_id", 0L);
        long j3 = extras.getLong("privacy_status", 0L);
        String string2 = extras.getString("event_page", "");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = extras.getString("enter_from_merge", "");
        if (string3 == null) {
            string3 = "";
        }
        String string4 = extras.getString("enter_method", "");
        if (string4 == null) {
            string4 = "";
        }
        IMobService mobService = FeedLiveShareServiceImpl.LJIIL().getMobService();
        Iterator<T> it = imContacts.iterator();
        while (it.hasNext()) {
            IMContact iMContact = (IMContact) it.next();
            if (!(iMContact instanceof IMUser)) {
                uid = "";
            } else {
                uid = ((IMUser) iMContact).getUid();
            }
            mobService.LIZJ(Long.valueOf(j), string, string2, Long.valueOf(j2), Long.valueOf(j3), uid, C1748520vUd.LIZLLL(iMContact), string3, string4);
        }
    }

    @Override // X.InterfaceC1722900upJ
    public final void LJFF(Context context, InterfaceC375520Eh9 imUser, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        IMFeedLiveChannel.Companion.LIZIZ(context, (IMUser) imUser, str);
    }

    @Override // X.InterfaceC1722900upJ
    public final void LJ(Context context, IMContact group, String msg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1752960vbn interfaceC1752960vbnLJIIIIZZ = FeedLiveShareServiceImpl.LJIIL().LJIIIIZZ();
        if (interfaceC1752960vbnLJIIIIZZ != null) {
            interfaceC1752960vbnLJIIIIZZ.LJ(context, group, msg);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0v4P] */
    @Override // X.InterfaceC1722900upJ
    public final C1732260v4P LJIILIIL(View vgCommentContainer, ReplyInputManager replyInputManager, ReplyEditManager replyEditManager) {
        Intrinsics.checkNotNullParameter(vgCommentContainer, "vgCommentContainer");
        Intrinsics.checkNotNullParameter(replyInputManager, "replyInputManager");
        Intrinsics.checkNotNullParameter(replyEditManager, "replyEditManager");
        final ShowImFeedShareAnimHelper showImFeedShareAnimHelper = new ShowImFeedShareAnimHelper(vgCommentContainer, replyInputManager, replyEditManager);
        return new InterfaceC1732240v4N() { // from class: X.0v4P
            public final ShowImFeedShareAnimHelper LIZ;

            @Override // X.C15EJ
            public final Object LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1732240v4N
            public final void LJIJJ() {
                this.LIZIZ.LJ();
            }

            {
                this.LIZ = this.LIZIZ;
            }

            @Override // X.InterfaceC1732240v4N
            public final ActiveFetchHeartbeatChannel LJIILJJIL(final SessionInfo sessionInfo) {
                String secUid;
                final ShowImFeedShareAnimHelper showImFeedShareAnimHelper2 = this.LIZIZ;
                showImFeedShareAnimHelper2.getClass();
                if (sessionInfo == null) {
                    return null;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (sessionInfo instanceof SingleSessionInfo) {
                    IMUser fromUser = ((SingleSessionInfo) sessionInfo).getFromUser();
                    if (fromUser == null || (secUid = fromUser.getSecUid()) == null) {
                        secUid = "";
                    }
                    linkedHashSet.add(C1724860usT.LIZIZ(secUid));
                } else if (sessionInfo instanceof GroupSessionInfo) {
                    linkedHashSet.add(C1724860usT.LIZ(sessionInfo.getConversationId()));
                }
                return UserActiveStatusManager.LJFF(UserActiveFetchScene.CHAT_PULL, linkedHashSet, new InterfaceC1854380yFN() { // from class: X.0v4Q
                    @Override // X.InterfaceC1854380yFN
                    public final void ML(Throwable th) {
                        IMLog.e("ShowImFeedShareAnimHelper", th);
                    }

                    @Override // X.InterfaceC1854380yFN
                    public final void bF(C1733480v6N fetchResult) {
                        String secUid2;
                        long jLongValue;
                        Intrinsics.checkNotNullParameter(fetchResult, "fetchResult");
                        ShowImFeedShareAnimHelper showImFeedShareAnimHelper3 = showImFeedShareAnimHelper2;
                        SessionInfo sessionInfo2 = sessionInfo;
                        ConcurrentHashMap<String, Long> concurrentHashMap = fetchResult.LIZ;
                        ConcurrentHashMap<String, GroupActiveInfo> concurrentHashMap2 = fetchResult.LIZIZ;
                        showImFeedShareAnimHelper3.getClass();
                        if (C568800MCl.LJ()) {
                            if (sessionInfo2 instanceof SingleSessionInfo) {
                                IMUser fromUser2 = ((SingleSessionInfo) sessionInfo2).getFromUser();
                                if (fromUser2 == null || (secUid2 = fromUser2.getSecUid()) == null) {
                                    secUid2 = "";
                                }
                                Long l = concurrentHashMap.get(secUid2);
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = -1;
                                }
                                if (UserActiveStatusManager.LJJIFFI(jLongValue).getFirst().booleanValue()) {
                                    showImFeedShareAnimHelper3.LJI();
                                    return;
                                } else {
                                    showImFeedShareAnimHelper3.LJFF();
                                    return;
                                }
                            }
                            if (!(sessionInfo2 instanceof GroupSessionInfo)) {
                                return;
                            }
                            GroupActiveInfo groupActiveInfo = concurrentHashMap2.get(sessionInfo2.getConversationId());
                            if (groupActiveInfo != null) {
                                boolean online = groupActiveInfo.getOnline();
                                String toastContent = groupActiveInfo.getToastContent();
                                if (online && !TextUtils.isEmpty(toastContent)) {
                                    showImFeedShareAnimHelper3.LJI();
                                    return;
                                }
                            }
                            showImFeedShareAnimHelper3.LJFF();
                        }
                    }
                }, false, false);
            }
        };
    }

    @Override // X.InterfaceC1722900upJ
    public final void LIZLLL(Context context, List<IIMContact> memberList, boolean z, String msg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1752960vbn interfaceC1752960vbnLJIIIIZZ = FeedLiveShareServiceImpl.LJIIL().LJIIIIZZ();
        if (interfaceC1752960vbnLJIIIIZZ != null) {
            interfaceC1752960vbnLJIIIIZZ.LIZLLL(context, TypeIntrinsics.asMutableList(memberList), z, msg);
        }
    }
}

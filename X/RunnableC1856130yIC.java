package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.contact.IMUserWriteParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yIC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1856130yIC implements Runnable {
    public CallbackRunnable _d_p;
    public final Message a;
    public final SessionInfo b;
    public final AdapterController<Message> c;
    public final Context d;
    public boolean e;

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        final String roomOwnerId;
        final String roomSecOwnerId;
        boolean z;
        int i2;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(this.a);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getRelation().LJJLIIIIJ();
        platformAbility.getRelation().LJIL();
        if (baseContentLIZ instanceof ShareUserContent) {
            ShareUserContent shareUserContent = (ShareUserContent) baseContentLIZ;
            roomSecOwnerId = shareUserContent.getSecUid();
            roomOwnerId = shareUserContent.getUid();
            platformAbility.getRelation().LJJLJLI();
            platformAbility.getRelation().LJJ();
            i = 27;
            z = true;
            i2 = 66;
        } else {
            i = -1;
            if (baseContentLIZ instanceof ShareAwemeContent) {
                ShareAwemeContent shareAwemeContent = (ShareAwemeContent) baseContentLIZ;
                roomSecOwnerId = shareAwemeContent.getSecUid();
                roomOwnerId = shareAwemeContent.getUser();
            } else if (baseContentLIZ instanceof ShareLiveContent) {
                ShareLiveContent shareLiveContent = (ShareLiveContent) baseContentLIZ;
                roomSecOwnerId = shareLiveContent.getRoomSecOwnerId();
                roomOwnerId = shareLiveContent.getRoomOwnerId();
            } else {
                roomOwnerId = null;
                roomSecOwnerId = null;
            }
            z = false;
            i2 = 0;
        }
        if (baseContentLIZ != null && !TextUtils.isEmpty(roomOwnerId)) {
            HashMap map = new HashMap();
            String str = ProfileManager.VERSION;
            if (z) {
                platformAbility.getRelation().LJJIJIL();
                map.put("is_from_share_card", ProfileManager.VERSION);
            }
            new C1854550yFe();
            C1866710yZG.onEvent("follow", "chat", roomOwnerId, C1754620veT.LJ(this.b.getConversationId()));
            new C1854550yFe();
            String conversationId = this.b.getConversationId();
            long jLJ = C1754620veT.LJ(conversationId);
            HashMap map2 = new HashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jLJ);
            sb.append("");
            map2.put("to_user_id", StringBuilderCache.release(sb));
            map2.put("previous_page", "message");
            map2.put("previous_page_position", "other_places");
            map2.put("enter_from", "chat");
            map2.put("enter_method", "follow_button");
            if (!ConversationExtKt.LLJJIJI(C1723450uqC.LIZ().LJII(conversationId))) {
                str = "0";
            }
            map2.put("from_stranger_box", str);
            map2.putAll(map);
            C1866710yZG.LJFF("follow", map2);
            final String strLIZ = C0FQE.LIZ();
            C0MP8 followRelation = platformAbility.getFollowRelation();
            platformAbility.getRelation().LJJIIJ();
            boolean z2 = this.e;
            platformAbility.getRelation().LJIJ();
            followRelation.LJ(roomOwnerId, roomSecOwnerId, i2, i, 0, z2, 235, new C112N() { // from class: X.0yID
                @Override // X.C112N
                public final void onFollowFailed(Exception exc) {
                    String string = this.LIZ.d.getString(R.string.__res_0x7f113eeb);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                    if (!platformAbility2.getNetwork().LJIIJJI(this.LIZ.d)) {
                        string = this.LIZ.d.getString(R.string.network_unavailable);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    if (platformAbility2.getLegacy().LJJJJI(exc) instanceof ApiServerException) {
                        platformAbility2.getLegacy().LJJIIJZLJL(this.LIZ.d, exc, R.string.__res_0x7f114be8);
                    } else {
                        C1745020vOz.LJIIIIZZ(this.LIZ.d, string, 0, 12);
                    }
                }

                @Override // X.C112N
                public final void onFollowSuccess(FollowStatus followStatus) {
                    RunnableC1856130yIC runnableC1856130yIC = this.LIZ;
                    if (runnableC1856130yIC.c.LJIJJ(runnableC1856130yIC.a, AdapterController.TypeEnum.IN_MEMORY) < 0) {
                        return;
                    }
                    BaseContent baseContentLIZ2 = C576640Mcl.LIZ(this.LIZ.a);
                    if (baseContentLIZ2 instanceof ShareAwemeContent) {
                        ShareAwemeContent shareAwemeContent2 = (ShareAwemeContent) baseContentLIZ2;
                        this.LIZ.getClass();
                        IMUser iMUser = new IMUser();
                        iMUser.setNickName(shareAwemeContent2.getContentName());
                        iMUser.setAvatarThumb(shareAwemeContent2.getContentThumb());
                        iMUser.setSignature("");
                        iMUser.setUid(shareAwemeContent2.getUser());
                        iMUser.setFollowStatus(1);
                        String str2 = strLIZ;
                        IMContactAdaptDataLayer.LIZ.getClass();
                        if (!IMContactAdaptDataLayer.LJIIJ()) {
                            IMUserRepository.LJJJJIZL("FollowTask1", str2, null, null, CollectionsKt__CollectionsKt.mutableListOf(iMUser));
                        } else {
                            IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                            C23641098a c23641098a = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(iMUser));
                            IMUserWriteParam param = C1847850y4q.LIZ();
                            Intrinsics.checkNotNullParameter(param, "param");
                            c23641098a.LIZIZ = param;
                            c23641098a.LIZJ = "FollowTask1";
                            c23641098a.LIZLLL = str2;
                            C1849560y7b c1849560y7bLIZ = c23641098a.LIZ();
                            iMUserRepository.getClass();
                            IMUserRepository.LJJJJI(c1849560y7bLIZ);
                            if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                                IMUserRepository.LJJJJIZL("FollowTask1", str2, null, null, CollectionsKt__CollectionsKt.mutableListOf(iMUser));
                            }
                        }
                    } else if (baseContentLIZ2 instanceof ShareUserContent) {
                        ShareUserContent shareUserContent2 = (ShareUserContent) baseContentLIZ2;
                        this.LIZ.getClass();
                        IMUser iMUser2 = new IMUser();
                        iMUser2.setNickName(shareUserContent2.getName());
                        iMUser2.setAvatarThumb(shareUserContent2.getAvatar());
                        iMUser2.setSignature("");
                        iMUser2.setUid(shareUserContent2.getUid());
                        iMUser2.setFollowStatus(1);
                        String str3 = strLIZ;
                        IMContactAdaptDataLayer.LIZ.getClass();
                        if (!IMContactAdaptDataLayer.LJIIJ()) {
                            IMUserRepository.LJJJJIZL("FollowTask2", str3, null, null, CollectionsKt__CollectionsKt.mutableListOf(iMUser2));
                        } else {
                            IMUserRepository iMUserRepository2 = IMUserRepository.LIZ;
                            C23641098a c23641098a2 = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(iMUser2));
                            IMUserWriteParam param2 = C1847850y4q.LIZ();
                            Intrinsics.checkNotNullParameter(param2, "param");
                            c23641098a2.LIZIZ = param2;
                            c23641098a2.LIZJ = "FollowTask2";
                            c23641098a2.LIZLLL = str3;
                            C1849560y7b c1849560y7bLIZ2 = c23641098a2.LIZ();
                            iMUserRepository2.getClass();
                            IMUserRepository.LJJJJI(c1849560y7bLIZ2);
                            if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                                IMUserRepository.LJJJJIZL("FollowTask2", str3, null, null, CollectionsKt__CollectionsKt.mutableListOf(iMUser2));
                            }
                        }
                    } else if (baseContentLIZ2 instanceof ShareLiveContent) {
                        ShareLiveContent shareLiveContent2 = (ShareLiveContent) baseContentLIZ2;
                        this.LIZ.getClass();
                        IMUser iMUser3 = new IMUser();
                        iMUser3.setNickName(shareLiveContent2.getRoomOwnerName());
                        iMUser3.setAvatarThumb(shareLiveContent2.getRoomOwnerAvatar());
                        iMUser3.setSignature("");
                        iMUser3.setUid(shareLiveContent2.getRoomOwnerId());
                        iMUser3.setFollowStatus(1);
                        String str4 = strLIZ;
                        IMContactAdaptDataLayer.LIZ.getClass();
                        if (!IMContactAdaptDataLayer.LJIIJ()) {
                            IMUserRepository.LJJJJIZL("FollowTask3", str4, null, null, CollectionsKt__CollectionsKt.mutableListOf(iMUser3));
                        } else {
                            IMUserRepository iMUserRepository3 = IMUserRepository.LIZ;
                            C23641098a c23641098a3 = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(iMUser3));
                            IMUserWriteParam param3 = C1847850y4q.LIZ();
                            Intrinsics.checkNotNullParameter(param3, "param");
                            c23641098a3.LIZIZ = param3;
                            c23641098a3.LIZJ = "FollowTask3";
                            c23641098a3.LIZLLL = str4;
                            C1849560y7b c1849560y7bLIZ3 = c23641098a3.LIZ();
                            iMUserRepository3.getClass();
                            IMUserRepository.LJJJJI(c1849560y7bLIZ3);
                            if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                                IMUserRepository.LJJJJIZL("FollowTask3", str4, null, null, CollectionsKt__CollectionsKt.mutableListOf(iMUser3));
                            }
                        }
                    }
                    AdapterController<Message> adapterController = this.LIZ.c;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1856140yID.class.getSimpleName());
                    sb2.append("_run");
                    adapterController.LIZ(StringBuilderCache.release(sb2), -1, null);
                    final String str5 = roomOwnerId;
                    final String str6 = roomSecOwnerId;
                    final String str7 = strLIZ;
                    final RunnableC1856130yIC runnableC1856130yIC2 = this.LIZ;
                    Worker.postWorker(new Runnable() { // from class: X.0yIG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                C0FF8 c0ff8 = new C0FF8();
                                c0ff8.LIZIZ(UserRequestParam.Scene.NET);
                                UserRequestParam userRequestParam = c0ff8.LIZ;
                                userRequestParam.LJ = "FollowTask-run";
                                userRequestParam.LIZ = str5;
                                userRequestParam.LIZIZ = str6;
                                IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                                if (iMUserLJJ != null) {
                                    String str8 = str5;
                                    String str9 = str6;
                                    String str10 = str7;
                                    IMContactAdaptDataLayer.LIZ.getClass();
                                    if (!IMContactAdaptDataLayer.LJIIJ()) {
                                        IMUserRepository.LJJJJIZL("FollowTask4", str10, "profile_scene", null, CollectionsKt__CollectionsKt.mutableListOf(iMUserLJJ));
                                    } else if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                                        C0FF8 c0ff82 = new C0FF8();
                                        c0ff82.LIZIZ(UserRequestParam.Scene.NET);
                                        UserRequestParam userRequestParam2 = c0ff82.LIZ;
                                        userRequestParam2.LJ = "FollowTask-run";
                                        userRequestParam2.LIZ = str8;
                                        userRequestParam2.LIZIZ = str9;
                                        userRequestParam2.LJFF = true;
                                        IMUser iMUserLJJ2 = IMUserRepository.LJJ(userRequestParam2);
                                        if (iMUserLJJ2 != null) {
                                            IMUserRepository.LJJJJIZL("FollowTask4", str10, "profile_scene", null, CollectionsKt__CollectionsKt.mutableListOf(iMUserLJJ2));
                                        }
                                    }
                                    if (iMUserLJJ.getFollowStatus() == 4) {
                                        final RunnableC1856130yIC runnableC1856130yIC3 = runnableC1856130yIC2;
                                        Worker.postMain(new Runnable() { // from class: X.0yIH
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                UIUtils.displayToast(runnableC1856130yIC3.d, R.string.__res_0x7f114003);
                                            }
                                        });
                                        return;
                                    } else {
                                        final RunnableC1856130yIC runnableC1856130yIC4 = runnableC1856130yIC2;
                                        Worker.postMain(new Runnable() { // from class: X.0yII
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                UIUtils.displayToast(runnableC1856130yIC4.d, R.string.__res_0x7f114001);
                                            }
                                        });
                                        return;
                                    }
                                }
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ut.FollowTask$run$1$onFollowSuccess$7", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            } catch (ExecutionException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ut.FollowTask$run$1$onFollowSuccess$7", "ru", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            final RunnableC1856130yIC runnableC1856130yIC5 = runnableC1856130yIC2;
                            Worker.postMain(new Runnable() { // from class: X.0yIJ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    UIUtils.displayToast(runnableC1856130yIC5.d, R.string.__res_0x7f114001);
                                }
                            });
                        }
                    });
                }
            });
        }
    }

    public RunnableC1856130yIC(Message chatMessage, SessionInfo mSessionInfo, AdapterController<Message> adapterController, Context ctx) {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(mSessionInfo, "mSessionInfo");
        Intrinsics.checkNotNullParameter(adapterController, "adapterController");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = chatMessage;
        this.b = mSessionInfo;
        this.c = adapterController;
        this.d = ctx;
    }
}

package X;

import Y.AConsumerS139S0100000_52;
import Y.AFunctionS474S0100000_42;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.channel.api.IChannelLinkApi;
import com.bytedance.android.live.liveinteract.channel.business.ChannelLinkConnectManager;
import com.bytedance.android.live.liveinteract.channel.business.ChannelLinkService$initLinkService$pair$1;
import com.bytedance.android.live.liveinteract.channel.linkcore.ChannelLinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUserKt;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.wrds.ChannelRoomLinkSyncData;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.ChannelLinkSingleUserLinkmicConfig;
import com.bytedance.android.livesdk.interactivity.base.im.RoomChannelIMManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.IRoomChannelRtcExtInfo;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.RoomChannelRtcExtInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.bytertc.engine.IWTNStream;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomImpl;
import com.ss.bytertc.engine.data.AudioPropertiesConfig;
import com.ss.bytertc.engine.data.EngineConfig;
import com.xiaomi.push.BuildConfig;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS0S0000300_52;
import kotlin.jvm.internal.ALambdaS0S1110300_52;
import kotlin.jvm.internal.ALambdaS1S0100300_52;
import kotlin.jvm.internal.ALambdaS1S1100300_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1I5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381751I5i implements InterfaceC2381841I5r {
    public boolean LIZ;
    public final BehaviorSubject<C2381711I5e> LIZIZ;
    public C1E2J LIZJ;
    public Context LIZLLL;
    public long LJ;
    public long LJFF;
    public ChannelLinkConnectManager LJI;
    public C2381761I5j LJII;
    public C1I5Z LJIIIIZZ;
    public ChannelLinkSecurityManager LJIIIZ;
    public Disposable LJIIJ;
    public final C2381741I5h LJIIJJI;
    public final C2381731I5g LJIIL;
    public final C2381671I5a LJIILIIL;
    public final StringBuilder LJIILJJIL;

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final long LJII() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final BehaviorSubject<IChannelLinkService.ICurrentUserLinkStatus> LJIIIZ() {
        BehaviorSubject<C2381711I5e> behaviorSubject = this.LIZIZ;
        Intrinsics.checkNotNull(behaviorSubject, "null cannot be cast to non-null type io.reactivex.subjects.BehaviorSubject<com.bytedance.android.live.fifa.core.IChannelLinkService.ICurrentUserLinkStatus>");
        return behaviorSubject;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final int LJFF() {
        C2381761I5j c2381761I5j = this.LJII;
        if (c2381761I5j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            c2381761I5j = null;
        }
        return c2381761I5j.LIZJ();
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final boolean LJIILL() {
        C2381761I5j c2381761I5j = this.LJII;
        if (c2381761I5j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            c2381761I5j = null;
        }
        return c2381761I5j.g;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final BehaviorSubject<List<IChannelLinkUser>> LJJ() {
        C1I5Z c1i5z = this.LJIIIIZZ;
        if (c1i5z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkUserInfoCenter");
            c1i5z = null;
        }
        return c1i5z.d;
    }

    @Override // X.InterfaceC2381841I5r
    public final C1I5Z LJJII() {
        C1I5Z c1i5z = this.LJIIIIZZ;
        if (c1i5z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkUserInfoCenter");
            return null;
        }
        return c1i5z;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final boolean LJIIL() {
        C2381761I5j c2381761I5j = this.LJII;
        if (c2381761I5j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            c2381761I5j = null;
        }
        int iLIZJ = c2381761I5j.LIZJ();
        boolean zLIZIZ = c2381761I5j.LIZIZ();
        if (iLIZJ != 0 && zLIZIZ) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final BehaviorSubject<List<IChannelLinkService.IOnlineUserLinkerStatus>> LJIILJJIL() {
        C1I5Z c1i5z = this.LJIIIIZZ;
        if (c1i5z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkUserInfoCenter");
            c1i5z = null;
        }
        BehaviorSubject<List<C2381691I5c>> behaviorSubject = c1i5z.c;
        Intrinsics.checkNotNull(behaviorSubject, "null cannot be cast to non-null type io.reactivex.subjects.BehaviorSubject<kotlin.collections.List<com.bytedance.android.live.fifa.core.IChannelLinkService.IOnlineUserLinkerStatus>>");
        return behaviorSubject;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJIJJ() {
        ChannelLinkConnectManager channelLinkConnectManager = this.LJI;
        if (channelLinkConnectManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectManager");
            channelLinkConnectManager = null;
        }
        channelLinkConnectManager.LJII(this.LJ, this.LJFF);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1I5a] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1I5h] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1I5g] */
    public C2381751I5i() {
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        BehaviorSubject<C2381711I5e> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new C2381711I5e(currentUser, "", IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.Unknown, IChannelLinkService.ICurrentUserLinkStatus.AudioCaptureState.CLOSE, IChannelLinkService.ICurrentUserLinkStatus.AudioPublishState.CLOSE, 0, -1, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZIZ = behaviorSubjectCreateDefault;
        this.LJ = -1L;
        this.LJFF = -1L;
        this.LJIIJJI = new C1I5Y() { // from class: X.1I5h
            @Override // X.C1I5Y
            public final void LJII() {
            }

            @Override // X.C1I5Y
            public final void LIZIZ() {
                this.LIZ.getClass();
            }

            @Override // X.C1I5Y
            public final void LIZLLL(boolean z) {
                if (!z) {
                    ChannelLinkConnectManager channelLinkConnectManager = this.LIZ.LJI;
                    if (channelLinkConnectManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("connectManager");
                        channelLinkConnectManager = null;
                    }
                    C2381751I5i c2381751I5i = this.LIZ;
                    channelLinkConnectManager.LJII(c2381751I5i.LJ, c2381751I5i.LJFF);
                    return;
                }
                this.LIZ.getClass();
            }

            @Override // X.C1I5Y
            public final void LIZ(IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole rtcUserRole) {
                Intrinsics.checkNotNullParameter(rtcUserRole, "rtcUserRole");
                C1E2J c1e2j = this.LIZ.LIZJ;
                if (c1e2j == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                    c1e2j = null;
                }
                c1e2j.cl1().setValue(rtcUserRole);
                C2381701I5d.LIZ(this.LIZ.LIZIZ, null, null, null, null, rtcUserRole, 30);
            }

            @Override // X.C1I5Y
            public final void LJ(boolean z) {
                if (z) {
                    ChannelLinkSecurityManager channelLinkSecurityManager = this.LIZ.LJIIIZ;
                    C1E2J c1e2j = null;
                    if (channelLinkSecurityManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linkSecurityManager");
                        channelLinkSecurityManager = null;
                    }
                    if (!channelLinkSecurityManager.LJI) {
                        channelLinkSecurityManager.LIZ();
                        channelLinkSecurityManager.LJI = true;
                    }
                    C1E2J c1e2j2 = this.LIZ.LIZJ;
                    if (c1e2j2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                    } else {
                        c1e2j = c1e2j2;
                    }
                    ((InterfaceC1162304Zu) c1e2j.i.LIZ(c1e2j, C1E2J.f4762m[7])).setValue(Long.valueOf(System.currentTimeMillis()));
                    MiddlewareLiveLogger.inst().sendLog("livesdk_match_chat_member_voice_success", new HashMap(), C274780Aj3.class, IRoom.class, ILiveChatChannelLogger.class);
                }
            }

            @Override // X.C1I5Y
            public final void LIZJ(boolean z) {
                long jCurrentTimeMillis;
                if (z) {
                    ChannelLinkSecurityManager channelLinkSecurityManager = this.LIZ.LJIIIZ;
                    C1E2J c1e2j = null;
                    if (channelLinkSecurityManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linkSecurityManager");
                        channelLinkSecurityManager = null;
                    }
                    if (channelLinkSecurityManager.LIZLLL) {
                        channelLinkSecurityManager.LIZJ.clear();
                        channelLinkSecurityManager.LIZLLL = false;
                    }
                    ChannelLinkSecurityManager channelLinkSecurityManager2 = this.LIZ.LJIIIZ;
                    if (channelLinkSecurityManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linkSecurityManager");
                        channelLinkSecurityManager2 = null;
                    }
                    if (channelLinkSecurityManager2.LJI) {
                        channelLinkSecurityManager2.LJFF.clear();
                        channelLinkSecurityManager2.LJI = false;
                    }
                    C1E2J c1e2j2 = this.LIZ.LIZJ;
                    if (c1e2j2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                        c1e2j2 = null;
                    }
                    C951570alE c951570alE = c1e2j2.i;
                    KProperty<?>[] kPropertyArr = C1E2J.f4762m;
                    long jLongValue = ((Number) ((InterfaceC1162304Zu) c951570alE.LIZ(c1e2j2, kPropertyArr[7])).getValue()).longValue();
                    HashMap map = new HashMap();
                    if (jLongValue == 0) {
                        jCurrentTimeMillis = 0;
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                    }
                    map.put("duration", String.valueOf(jCurrentTimeMillis));
                    MiddlewareLiveLogger.inst().sendLog("livesdk_match_chat_member_voice_duration", map, C274780Aj3.class, IRoom.class, ILiveChatChannelLogger.class);
                    C1E2J c1e2j3 = this.LIZ.LIZJ;
                    if (c1e2j3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                    } else {
                        c1e2j = c1e2j3;
                    }
                    ((InterfaceC1162304Zu) c1e2j.i.LIZ(c1e2j, kPropertyArr[7])).setValue(0L);
                }
            }
        };
        this.LJIIL = new InterfaceC2381681I5b() { // from class: X.1I5g
            @Override // X.InterfaceC2381681I5b
            public final void LIZ(IChannelLinkUser selfLinkUser) {
                Intrinsics.checkNotNullParameter(selfLinkUser, "selfLinkUser");
                final ChannelLinkConnectManager channelLinkConnectManager = this.LIZ.LJI;
                if (channelLinkConnectManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("connectManager");
                    channelLinkConnectManager = null;
                }
                int linkStatus = selfLinkUser.getLinkStatus();
                final int silenceStatus = selfLinkUser.getSilenceStatus();
                channelLinkConnectManager.getClass();
                if (linkStatus == 2) {
                    channelLinkConnectManager.LIZIZ(OperateType.RESUME, new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.1I5m
                        @Override // X.InterfaceC315710CJa
                        public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                            boolean z = true;
                            C2381771I5k.LJIIZILJ(true, null);
                            if (silenceStatus == 0) {
                                z = false;
                            }
                            channelLinkConnectManager.LJIIJ(z);
                        }

                        @Override // X.InterfaceC315710CJa
                        public final void LIZ(BaseCheckException exception) throws JSONException {
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            C2381771I5k.LJIIZILJ(false, exception);
                            ChannelLinkConnectManager channelLinkConnectManager2 = channelLinkConnectManager;
                            channelLinkConnectManager2.LJII(channelLinkConnectManager2.a.dl1().getValue().longValue(), channelLinkConnectManager.a.getChannelId().getValue().longValue());
                        }
                    });
                }
            }

            @Override // X.InterfaceC2381681I5b
            public final void LIZJ(C2381691I5c c2381691I5c, int i) {
                if (i != 1 && i != 2) {
                    C2381701I5d.LIZ(this.LIZ.LIZIZ, null, Integer.valueOf(i), null, null, null, 58);
                } else {
                    C2381701I5d.LIZ(this.LIZ.LIZIZ, c2381691I5c, null, null, null, null, 60);
                }
            }

            @Override // X.InterfaceC2381681I5b
            public final void LIZIZ(IChannelLinkUser newReporter, IChannelLinkUser iChannelLinkUser) {
                String idString;
                String idString2;
                IBaseUser user;
                Intrinsics.checkNotNullParameter(newReporter, "newReporter");
                ChannelLinkSecurityManager channelLinkSecurityManager = null;
                if (iChannelLinkUser != null && (user = iChannelLinkUser.getUser()) != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                    ChannelLinkSecurityManager channelLinkSecurityManager2 = this.LIZ.LJIIIZ;
                    if (channelLinkSecurityManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linkSecurityManager");
                        channelLinkSecurityManager2 = null;
                    }
                    if (channelLinkSecurityManager2.LIZLLL) {
                        channelLinkSecurityManager2.LIZJ.clear();
                        channelLinkSecurityManager2.LIZLLL = false;
                    }
                }
                if (newReporter.getLinkStatus() == 2) {
                    IBaseUser user2 = newReporter.getUser();
                    if (user2 != null) {
                        idString2 = user2.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString2, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                        ChannelLinkSecurityManager channelLinkSecurityManager3 = this.LIZ.LJIIIZ;
                        if (channelLinkSecurityManager3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("linkSecurityManager");
                        } else {
                            channelLinkSecurityManager = channelLinkSecurityManager3;
                        }
                        channelLinkSecurityManager.LIZJ();
                    }
                }
            }
        };
        this.LJIILIIL = new C1I5V() { // from class: X.1I5a
            @Override // X.C1I5V
            public final void LIZIZ(boolean z) {
                C2381701I5d.LIZ(this.LIZ.LIZIZ, null, null, null, Boolean.valueOf(z), null, 46);
            }

            @Override // X.C1I5V
            public final void LIZLLL(boolean z) {
                C2381701I5d.LIZ(this.LIZ.LIZIZ, null, null, Boolean.valueOf(z), null, null, 54);
            }

            @Override // X.C1I5V
            public final void LJ(long j, boolean z) {
                List<IChannelLinkUser> channelLinkUsers;
                String idString;
                C1I5Z c1i5z = this.LIZ.LJIIIIZZ;
                if (c1i5z == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linkUserInfoCenter");
                    c1i5z = null;
                }
                C1580660r7t c1580660r7t = c1i5z.h;
                Intrinsics.checkNotNull(c1580660r7t);
                ChannelRoomLinkSyncData channelRoomLinkSyncDataLIZJ = c1580660r7t.al1().LIZJ();
                if (channelRoomLinkSyncDataLIZJ != null && (channelLinkUsers = channelRoomLinkSyncDataLIZJ.getChannelLinkUsers()) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(channelLinkUsers, 10));
                    boolean z2 = false;
                    for (IChannelLinkUser iChannelLinkUserCopy : channelLinkUsers) {
                        IBaseUser user = iChannelLinkUserCopy.getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr()) && iChannelLinkUserCopy.getLinkStatus() == 2) {
                            iChannelLinkUserCopy = IChannelLinkUserKt.copy(iChannelLinkUserCopy);
                            iChannelLinkUserCopy.setSilenceStatus(z ? 1 : 0);
                            z2 = true;
                        }
                        arrayList.add(iChannelLinkUserCopy);
                    }
                    if (z2) {
                        c1i5z.LIZ(j, 1001L, arrayList);
                    }
                }
            }
        };
        this.LJIILJJIL = new StringBuilder();
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJ() throws JSONException {
        ChannelLinkConnectManager channelLinkConnectManager = this.LJI;
        if (channelLinkConnectManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectManager");
            channelLinkConnectManager = null;
        }
        long j = this.LJ;
        long j2 = this.LJFF;
        if (channelLinkConnectManager.LIZJ() && !channelLinkConnectManager.i) {
            C2381771I5k.LJII(j, j2, LiveAudienceAvatarConfig.DEFAULT, LinkMonitorData.ChannelApiStartLinkApplyCancel);
            long jCurrentTimeMillis = System.currentTimeMillis();
            channelLinkConnectManager.i = true;
            Single<C941030aUE<Void>> singleLinkMicApplyCancel = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicApplyCancel(j, j2);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            channelLinkConnectManager.e.add(singleLinkMicApplyCancel.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS1S0100300_52(j, j2, jCurrentTimeMillis, channelLinkConnectManager, 2), 0), new AConsumerS139S0100000_52((Function1) new ALambdaS1S0100300_52(j, j2, jCurrentTimeMillis, channelLinkConnectManager, 3), 0)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJIJ() {
        PropertyOwner memberCount;
        final ChannelLinkConnectManager channelLinkConnectManager = this.LJI;
        if (channelLinkConnectManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectManager");
            channelLinkConnectManager = null;
        }
        final long j = this.LJ;
        final long j2 = this.LJFF;
        InterfaceC2381851I5s value = channelLinkConnectManager.a.Zk1().getValue();
        if (value == null || (memberCount = value.getMemberCount()) == null || ((Number) memberCount.c).longValue() <= 1) {
            ReadOnlyProperty readOnlyProperty = C668970Q5s.E0;
            KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
            if (!((ChannelLinkSingleUserLinkmicConfig) readOnlyProperty.getValue(null, kPropertyArr[315])).getEnable()) {
                ToastUtil.centerToast(((ChannelLinkSingleUserLinkmicConfig) readOnlyProperty.getValue(null, kPropertyArr[315])).getToast());
                return;
            }
        }
        channelLinkConnectManager.LIZIZ(OperateType.APPLY, new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.1I5q
            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(exception, "exception");
                C2381771I5k.LJIIJ(OperateType.APPLY, exception);
            }

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                C2381771I5k.LJIIJJI(OperateType.APPLY);
                channelLinkConnectManager.LJ(j, j2);
            }
        });
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LIZ(int i) {
        C2381761I5j c2381761I5j = this.LJII;
        if (c2381761I5j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            c2381761I5j = null;
        }
        c2381761I5j.d.LIZ(i);
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJIJJLI(String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C2381771I5k.LJIILIIL("enterForeground", reason);
    }

    @Override // X.InterfaceC2381841I5r
    public final IChannelLinkUser LIZIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        C1I5Z c1i5z = this.LJIIIIZZ;
        if (c1i5z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkUserInfoCenter");
            c1i5z = null;
        }
        return c1i5z.LIZLLL(userId);
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LIZJ(int i) {
        C2381761I5j c2381761I5j = this.LJII;
        if (c2381761I5j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            c2381761I5j = null;
        }
        c2381761I5j.LJIIIZ(i);
        c2381761I5j.LJIIIIZZ(true);
        c2381761I5j.d.LIZJ(i);
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final boolean LJIIJJI(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        C1I5Z c1i5z = this.LJIIIIZZ;
        if (c1i5z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkUserInfoCenter");
            c1i5z = null;
        }
        c1i5z.getClass();
        IChannelLinkUser iChannelLinkUserLIZLLL = c1i5z.LIZLLL(userId);
        if (iChannelLinkUserLIZLLL != null && iChannelLinkUserLIZLLL.getLinkStatus() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJIILIIL(boolean z) throws JSONException {
        C2381761I5j c2381761I5j = this.LJII;
        if (c2381761I5j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            c2381761I5j = null;
        }
        c2381761I5j.LJIIIIZZ(!z);
        if (z) {
            c2381761I5j.d.LIZJ(0);
        } else if (c2381761I5j.LIZJ() == 0) {
            int iLJJ = C0Q6W.LJJ();
            c2381761I5j.d.LIZJ(iLJJ);
            c2381761I5j.LJIIIZ(iLJJ);
        } else {
            c2381761I5j.d.LIZJ(c2381761I5j.LIZJ());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_mute", z);
        C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelMuteRtcAudioVolume, jSONObject);
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJJI(String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C2381771I5k.LJIILIIL("enterBackground", reason);
        C1E2J c1e2j = this.LIZJ;
        C2381761I5j c2381761I5j = null;
        if (c1e2j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
            c1e2j = null;
        }
        if (c1e2j.cl1().getValue() == IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcVisibleUser) {
            IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
            Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
            if (!C0Q6W.LJJI()) {
                C2381761I5j c2381761I5j2 = this.LJII;
                if (c2381761I5j2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioManager");
                    c2381761I5j2 = null;
                }
                c2381761I5j2.d.LJIIJ(false);
            }
            C2381761I5j c2381761I5j3 = this.LJII;
            if (c2381761I5j3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            } else {
                c2381761I5j = c2381761I5j3;
            }
            c2381761I5j.LJFF(currentUser.getIdString(), currentUser.getSecUid(), reason);
        }
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJIJI(IChannelLinkService.ReleaseReason reason) throws JSONException {
        IChannelLinkUser iChannelLinkUserLIZIZ;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C2381771I5k.LJIILIIL(BuildConfig.BUILD_TYPE, reason.name());
        ChannelLinkSecurityManager channelLinkSecurityManager = this.LJIIIZ;
        if (channelLinkSecurityManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkSecurityManager");
            channelLinkSecurityManager = null;
        }
        channelLinkSecurityManager.LIZJ.clear();
        channelLinkSecurityManager.LJFF.clear();
        C1I5Z c1i5z = this.LJIIIIZZ;
        if (c1i5z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkUserInfoCenter");
            c1i5z = null;
        }
        InterfaceC1580420r7V interfaceC1580420r7V = c1i5z.g;
        if (interfaceC1580420r7V != null) {
            interfaceC1580420r7V.removeMessageListener(c1i5z);
        }
        Disposable disposable = c1i5z.j;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = c1i5z.i;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        c1i5z.k.clear();
        SimpleDateFormat simpleDateFormat = C212667184g.LIZ;
        C1GI2.LIZJ("ChannelLinkUserInfoCenter call release");
        C2381761I5j c2381761I5j = this.LJII;
        if (c2381761I5j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            c2381761I5j = null;
        }
        IRoomEventHub iRoomEventHub = c2381761I5j.p;
        if (iRoomEventHub != null) {
            InterfaceC2381841I5r value = c2381761I5j.a.el1().getValue();
            if (value != null) {
                value.LJIILLIIL("AudioManager", "--------- playerClient unRegisterLivePlayerEvent");
            }
            iRoomEventHub.getPlayPrepared().removeObserver(c2381761I5j.r);
            iRoomEventHub.getStartPullStream().removeObserver(c2381761I5j.q);
            iRoomEventHub.getFirstFrame().removeObserver(c2381761I5j.s);
            iRoomEventHub.getPlaying().removeObserver(c2381761I5j.f5023t);
            iRoomEventHub.getStopped().removeObserver(c2381761I5j.u);
            iRoomEventHub.getReset().removeObserver(c2381761I5j.v);
            iRoomEventHub.getReleased().removeObserver(c2381761I5j.w);
        }
        InterfaceC1580420r7V interfaceC1580420r7V2 = c2381761I5j.h;
        if (interfaceC1580420r7V2 != null) {
            interfaceC1580420r7V2.removeMessageListener(c2381761I5j);
        }
        ILivePlayerClient iLivePlayerClient = c2381761I5j.l;
        if (iLivePlayerClient != null) {
            c2381761I5j.LJII(iLivePlayerClient);
        }
        Disposable disposable3 = c2381761I5j.f5022m;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        c2381761I5j.f.clear();
        C1GI2.LIZJ("ChannelLinkAudioManager call release");
        ChannelLinkConnectManager channelLinkConnectManager = this.LJI;
        if (channelLinkConnectManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectManager");
            channelLinkConnectManager = null;
        }
        channelLinkConnectManager.getClass();
        if (channelLinkConnectManager.a.cl1().getValue() == IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcGoneUser || channelLinkConnectManager.a.cl1().getValue() == IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcVisibleUser) {
            channelLinkConnectManager.LJIIIZ(2, false);
            channelLinkConnectManager.c.LJII();
        }
        if (reason == IChannelLinkService.ReleaseReason.Normal) {
            InterfaceC2381841I5r value2 = channelLinkConnectManager.a.el1().getValue();
            if (value2 != null && value2.LJIIJJI(channelLinkConnectManager.LJIIIIZZ())) {
                long jLongValue = channelLinkConnectManager.a.dl1().getValue().longValue();
                long jLongValue2 = channelLinkConnectManager.a.getChannelId().getValue().longValue();
                if (channelLinkConnectManager.LIZJ()) {
                    C2381771I5k.LJI(jLongValue, jLongValue2, "when_release");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Single<C941030aUE<Void>> singleLinkMicExitChannel = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicExitChannel(jLongValue, jLongValue2);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    singleLinkMicExitChannel.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS0S0000300_52(jLongValue, jLongValue2, jCurrentTimeMillis, 2), 0), new AConsumerS139S0100000_52((Function1) new ALambdaS0S0000300_52(jLongValue, jLongValue2, jCurrentTimeMillis, 3), 0));
                }
            } else {
                InterfaceC2381841I5r value3 = channelLinkConnectManager.a.el1().getValue();
                if (value3 != null && (iChannelLinkUserLIZIZ = value3.LIZIZ(channelLinkConnectManager.LJIIIIZZ())) != null && iChannelLinkUserLIZIZ.getApplyType() == 1) {
                    long jLongValue3 = channelLinkConnectManager.a.dl1().getValue().longValue();
                    long jLongValue4 = channelLinkConnectManager.a.getChannelId().getValue().longValue();
                    if (channelLinkConnectManager.LIZJ()) {
                        C2381771I5k.LJII(jLongValue3, jLongValue4, "when_release", LinkMonitorData.ChannelApiStartLinkApplyCancel);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        Single<C941030aUE<Void>> singleLinkMicApplyCancel = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicApplyCancel(jLongValue3, jLongValue4);
                        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                        singleLinkMicApplyCancel.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS0S0000300_52(jLongValue3, jLongValue4, jCurrentTimeMillis2, 0), 0), new AConsumerS139S0100000_52((Function1) new ALambdaS0S0000300_52(jLongValue3, jLongValue4, jCurrentTimeMillis2, 1), 0));
                    }
                }
            }
        }
        InterfaceC2381841I5r value4 = channelLinkConnectManager.a.el1().getValue();
        if (value4 != null && value4.LJIIJJI(channelLinkConnectManager.LJIIIIZZ())) {
            channelLinkConnectManager.d.LIZJ(true);
        }
        InterfaceC1580420r7V interfaceC1580420r7V3 = channelLinkConnectManager.g;
        if (interfaceC1580420r7V3 != null) {
            interfaceC1580420r7V3.removeMessageListener(channelLinkConnectManager);
        }
        channelLinkConnectManager.e.clear();
        channelLinkConnectManager.c.destroyEngine();
        C1GI2.LIZJ("ChannelLinkConnectManager call release");
        C1E2J c1e2j = this.LIZJ;
        if (c1e2j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
            c1e2j = null;
        }
        Disposable disposable4 = null;
        c1e2j.al1().setValue(null);
        C1E2J c1e2j2 = this.LIZJ;
        if (c1e2j2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
            c1e2j2 = null;
        }
        c1e2j2.Zk1().setValue(null);
        Disposable disposable5 = this.LJIIJ;
        if (disposable5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataContextDisposable");
        } else {
            disposable4 = disposable5;
        }
        disposable4.dispose();
        this.LIZ = false;
        C1GI2.LIZJ("ChannelLinkService call release");
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJIIJ(String toUserId, String toUserSecId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserSecId, "toUserSecId");
        ChannelLinkConnectManager channelLinkConnectManager = this.LJI;
        if (channelLinkConnectManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectManager");
            channelLinkConnectManager = null;
        }
        long j = this.LJ;
        long j2 = this.LJFF;
        channelLinkConnectManager.getClass();
        if (channelLinkConnectManager.LIZJ() && !channelLinkConnectManager.k) {
            C2381771I5k.LJIIIIZZ(j, j2, toUserId, LinkMonitorData.ChannelApiStartLinkInvite);
            long jCurrentTimeMillis = System.currentTimeMillis();
            channelLinkConnectManager.k = true;
            Single<C941030aUE<Void>> singleLinkMicInvite = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicInvite(j, j2, toUserSecId);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            channelLinkConnectManager.e.add(singleLinkMicInvite.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS1S1100300_52(j, j2, toUserId, jCurrentTimeMillis, channelLinkConnectManager, 0), 0), new AConsumerS139S0100000_52((Function1) new ALambdaS1S1100300_52(j, j2, toUserId, jCurrentTimeMillis, channelLinkConnectManager, 1), 0)));
        }
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJIL(String toUserId, String toUserSecId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserSecId, "toUserSecId");
        ChannelLinkConnectManager channelLinkConnectManager = this.LJI;
        if (channelLinkConnectManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectManager");
            channelLinkConnectManager = null;
        }
        long j = this.LJ;
        long j2 = this.LJFF;
        channelLinkConnectManager.getClass();
        if (channelLinkConnectManager.LIZJ() && !channelLinkConnectManager.l) {
            C2381771I5k.LJIIIIZZ(j, j2, toUserId, LinkMonitorData.ChannelApiStartLinkInviteCancel);
            long jCurrentTimeMillis = System.currentTimeMillis();
            channelLinkConnectManager.l = true;
            Single<C941030aUE<Void>> singleLinkMicInviteCancel = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicInviteCancel(j, j2, toUserSecId);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            channelLinkConnectManager.e.add(singleLinkMicInviteCancel.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS1S1100300_52(j, j2, toUserId, jCurrentTimeMillis, channelLinkConnectManager, 2), 0), new AConsumerS139S0100000_52((Function1) new ALambdaS1S1100300_52(j, j2, toUserId, jCurrentTimeMillis, channelLinkConnectManager, 3), 0)));
        }
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJI(String toUserId, String toUserSecId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserSecId, "toUserSecId");
        ChannelLinkConnectManager channelLinkConnectManager = this.LJI;
        if (channelLinkConnectManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectManager");
            channelLinkConnectManager = null;
        }
        long j = this.LJ;
        long j2 = this.LJFF;
        channelLinkConnectManager.getClass();
        if (channelLinkConnectManager.LIZJ() && !channelLinkConnectManager.p) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("target_room_id", j);
            jSONObject.put("target_channel_id", j2);
            C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelApiStartKickOut, jSONObject);
            long jCurrentTimeMillis = System.currentTimeMillis();
            channelLinkConnectManager.p = true;
            Single<C941030aUE<Void>> singleLinkMicKickOut = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicKickOut(j, j2, toUserSecId);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            channelLinkConnectManager.e.add(singleLinkMicKickOut.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS1S1100300_52(j, j2, toUserId, jCurrentTimeMillis, channelLinkConnectManager, 4), 0), new AConsumerS139S0100000_52((Function1) new ALambdaS1S1100300_52(j, j2, toUserId, jCurrentTimeMillis, channelLinkConnectManager, 5), 0)));
        }
    }

    @Override // X.InterfaceC2381841I5r
    public final void LJIILLIIL(String tag, String content) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(content, "content");
        SimpleDateFormat simpleDateFormat = C212667184g.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag: ");
        sb.append(tag);
        sb.append(" | content: ");
        sb.append(content);
        C1GI2.LIZJ(StringBuilderCache.release(sb));
        if (!((Boolean) C0Q6W.e2.getValue(null, C0Q6W.LIZ[392])).booleanValue()) {
            return;
        }
        String str = C212667184g.LIZ.format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        StringBuilder sb2 = this.LJIILJJIL;
        sb2.append("\n");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append(" | ");
        sb2.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("tag: ");
        sb4.append(tag);
        sb4.append(", content: ");
        sb4.append(content);
        sb2.append(StringBuilderCache.release(sb4));
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJJIFFI(String toUserId, String toUserSecId, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserSecId, "toUserSecId");
        ChannelLinkConnectManager channelLinkConnectManager = this.LJI;
        if (channelLinkConnectManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectManager");
            channelLinkConnectManager = null;
        }
        channelLinkConnectManager.LIZ(this.LJ, this.LJFF, toUserId, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LIZLLL(String targetUserId, String targetSecUserId, boolean z) throws JSONException {
        PropertyOwner propertyOwnerLIZ;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(targetSecUserId, "targetSecUserId");
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        C2381761I5j c2381761I5j = null;
        if (Intrinsics.areEqual(targetUserId, currentUserIdStr)) {
            C1E2J c1e2j = this.LIZJ;
            if (c1e2j == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j = null;
            }
            if (c1e2j.cl1().getValue() == IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcVisibleUser) {
                if (z) {
                    C2381761I5j c2381761I5j2 = this.LJII;
                    if (c2381761I5j2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("audioManager");
                    } else {
                        c2381761I5j = c2381761I5j2;
                    }
                    c2381761I5j.LJFF(targetUserId, targetSecUserId, "silence self");
                    return;
                }
                C2381761I5j c2381761I5j3 = this.LJII;
                if (c2381761I5j3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioManager");
                } else {
                    c2381761I5j = c2381761I5j3;
                }
                c2381761I5j.LJI(targetUserId, targetSecUserId, "unsilence self");
                return;
            }
            return;
        }
        C1E2J c1e2j2 = this.LIZJ;
        if (c1e2j2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
            c1e2j2 = null;
        }
        InterfaceC2381851I5s value = c1e2j2.Zk1().getValue();
        if (value == null || (propertyOwnerLIZ = value.LIZ()) == null || !((Boolean) propertyOwnerLIZ.c).booleanValue()) {
            return;
        }
        if (z) {
            C2381761I5j c2381761I5j4 = this.LJII;
            if (c2381761I5j4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            } else {
                c2381761I5j = c2381761I5j4;
            }
            c2381761I5j.LJFF(targetUserId, targetSecUserId, "silence others");
            return;
        }
        C2381761I5j c2381761I5j5 = this.LJII;
        if (c2381761I5j5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
        } else {
            c2381761I5j = c2381761I5j5;
        }
        c2381761I5j.LJI(targetUserId, targetSecUserId, "unsilence others");
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJIIZILJ(String toUserId, String toUserSecId, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserSecId, "toUserSecId");
        ChannelLinkConnectManager channelLinkConnectManager = this.LJI;
        if (channelLinkConnectManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectManager");
            channelLinkConnectManager = null;
        }
        long j = this.LJ;
        long j2 = this.LJFF;
        channelLinkConnectManager.getClass();
        if (channelLinkConnectManager.LIZJ()) {
            if (channelLinkConnectManager.j) {
                ToastUtil.centerToast(R.string.__res_0x7f11ae22);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("target_room_id", j);
            jSONObject.put("target_channel_id", j2);
            jSONObject.put("target_user_id", toUserId);
            jSONObject.put("is_permit", z);
            C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelApiStartLinkApplyReply, jSONObject);
            long jCurrentTimeMillis = System.currentTimeMillis();
            channelLinkConnectManager.j = true;
            Single<C941030aUE<Void>> singleLinkMicApplyReply = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicApplyReply(j, j2, toUserSecId, z);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            channelLinkConnectManager.e.add(singleLinkMicApplyReply.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS0S1110300_52(j, j2, toUserId, z, jCurrentTimeMillis, channelLinkConnectManager, 0), 0), new AConsumerS139S0100000_52((Function1) new ALambdaS0S1110300_52(channelLinkConnectManager, j, j2, toUserId, z, jCurrentTimeMillis, 1), 0)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v92, types: [X.1I5S] */
    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService
    public final void LJIIIIZZ(Context context, InterfaceC1579000r5D chatChannelManager, InterfaceC1579180r5V chatChannel, RoomChannelRtcExtInfo rtcInfo) throws Exception {
        String rtcExtInfo;
        String publicStreamId;
        String rtcStrategy;
        long channelId;
        C1580660r7t c1580660r7t;
        RoomChannelIMManager roomChannelIMManagerVl;
        IWTNStream wTNStream;
        String rtcExtInfo2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatChannelManager, "chatChannelManager");
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        Intrinsics.checkNotNullParameter(rtcInfo, "rtcInfo");
        String str = "";
        C2381771I5k.LJIILIIL("init", "");
        if (!this.LIZ) {
            this.LJ = chatChannelManager.getRoomId();
            this.LJFF = chatChannel.getChannelId();
            this.LIZLLL = context;
            Pair pairLIZ = C183P.LIZ(ChannelLinkService$initLinkService$pair$1.INSTANCE);
            C1E2J c1e2j = (C1E2J) pairLIZ.getFirst();
            c1e2j.el1().LIZLLL(this);
            c1e2j.Zk1().setValue(chatChannel);
            C183Q.LIZ(C1E2J.class, c1e2j);
            this.LJIIJ = (Disposable) pairLIZ.getSecond();
            this.LIZJ = c1e2j;
            c1e2j.al1().setValue(chatChannelManager);
            InterfaceC1162704Zy<IRoomChannelRtcExtInfo> interfaceC1162704ZyBl1 = c1e2j.bl1();
            Intrinsics.checkNotNull(rtcInfo, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.roomchannel.IRoomChannelRtcExtInfo");
            interfaceC1162704ZyBl1.setValue(rtcInfo);
            c1e2j.dl1().setValue(Long.valueOf(this.LJ));
            c1e2j.getChannelId().setValue(Long.valueOf(this.LJFF));
            C1E2J c1e2j2 = this.LIZJ;
            RoomChannelIMManager roomChannelIMManagerVl2 = null;
            if (c1e2j2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j2 = null;
            }
            long jLongValue = c1e2j2.dl1().getValue().longValue();
            C1E2J c1e2j3 = this.LIZJ;
            if (c1e2j3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j3 = null;
            }
            long jLongValue2 = c1e2j3.getChannelId().getValue().longValue();
            C1E2J c1e2j4 = this.LIZJ;
            if (c1e2j4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j4 = null;
            }
            IRoomChannelRtcExtInfo value = c1e2j4.bl1().getValue();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("room_id", jLongValue);
            jSONObject.put("room_channel_id", jLongValue2);
            if (value != null) {
                jSONObject.put("rtc_ext_info", value.getRtcExtInfo());
                jSONObject.put("public_stream_id", value.getPublicStreamId());
                jSONObject.put("rtc_strategy", value.getRtcStrategy());
            }
            C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelInitLinkService, jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init channel link service, roomId: ");
            C1E2J c1e2j5 = this.LIZJ;
            if (c1e2j5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j5 = null;
            }
            sb.append(c1e2j5.dl1().getValue().longValue());
            sb.append(", channelId: ");
            C1E2J c1e2j6 = this.LIZJ;
            if (c1e2j6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j6 = null;
            }
            sb.append(c1e2j6.getChannelId().getValue().longValue());
            sb.append(", rtcExtInfo: ");
            C1E2J c1e2j7 = this.LIZJ;
            if (c1e2j7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j7 = null;
            }
            IRoomChannelRtcExtInfo value2 = c1e2j7.bl1().getValue();
            if (value2 != null) {
                rtcExtInfo = value2.getRtcExtInfo();
            } else {
                rtcExtInfo = null;
            }
            sb.append(rtcExtInfo);
            sb.append(", publicStreamId: ");
            C1E2J c1e2j8 = this.LIZJ;
            if (c1e2j8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j8 = null;
            }
            IRoomChannelRtcExtInfo value3 = c1e2j8.bl1().getValue();
            if (value3 != null) {
                publicStreamId = value3.getPublicStreamId();
            } else {
                publicStreamId = null;
            }
            sb.append(publicStreamId);
            sb.append(", rtrStrategy: ");
            C1E2J c1e2j9 = this.LIZJ;
            if (c1e2j9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j9 = null;
            }
            IRoomChannelRtcExtInfo value4 = c1e2j9.bl1().getValue();
            if (value4 != null) {
                rtcStrategy = value4.getRtcStrategy();
            } else {
                rtcStrategy = null;
            }
            sb.append(rtcStrategy);
            LJIILLIIL("ChannelLinkService", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("channel link service setting, live_chat_channel_audio_downgrade_switch = ");
            sb2.append(((Number) C0Q6Z.LJ.getValue(null, C0Q6Z.LIZ[3])).intValue());
            sb2.append(", live_chat_channel_single_user_linkmic_enable = ");
            sb2.append(((ChannelLinkSingleUserLinkmicConfig) C668970Q5s.E0.getValue(null, C668970Q5s.LIZ[315])).getEnable());
            sb2.append(", live_chat_channel_enable_audio_trace_upload = ");
            sb2.append(((Boolean) C0Q6W.LJJJIL.getValue(null, C0Q6W.LIZ[40])).booleanValue());
            sb2.append(", live_chat_channel_stop_audio_capture_after_mute = ");
            sb2.append(C0Q6W.LJJI());
            LJIILLIIL("ChannelLinkService", StringBuilderCache.release(sb2));
            Context context2 = this.LIZLLL;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            C1I5Q c1i5q = new C1I5Q(context2, new Object() { // from class: X.1I5S
            });
            C1E2J c1e2j10 = this.LIZJ;
            if (c1e2j10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j10 = null;
            }
            Context context3 = this.LIZLLL;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            this.LJI = new ChannelLinkConnectManager(c1e2j10, context3, c1i5q, this.LJIIJJI);
            C1E2J c1e2j11 = this.LIZJ;
            if (c1e2j11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j11 = null;
            }
            Context context4 = this.LIZLLL;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            this.LJII = new C2381761I5j(c1e2j11, context4, this, c1i5q, this.LJIILIIL);
            C1E2J c1e2j12 = this.LIZJ;
            if (c1e2j12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j12 = null;
            }
            this.LJIIIIZZ = new C1I5Z(c1e2j12, c1i5q, this.LJIIL);
            C1E2J c1e2j13 = this.LIZJ;
            if (c1e2j13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j13 = null;
            }
            this.LJIIIZ = new ChannelLinkSecurityManager(c1e2j13);
            C1E2J c1e2j14 = this.LIZJ;
            if (c1e2j14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                c1e2j14 = null;
            }
            IRoomChannelRtcExtInfo value5 = c1e2j14.bl1().getValue();
            if (value5 != null && (rtcExtInfo2 = value5.getRtcExtInfo()) != null) {
                str = rtcExtInfo2;
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    C1I5W c1i5w = new C1I5W();
                    JSONObject jSONObject2 = new JSONObject(str);
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("live_rtc_engine_config");
                    if (jSONObjectOptJSONObject != null) {
                        c1i5w.LIZ = jSONObjectOptJSONObject.optString("rtc_app_id");
                        c1i5w.LIZIZ = jSONObjectOptJSONObject.optString("rtc_token");
                        jSONObjectOptJSONObject.optInt("rtc_vendor");
                        Base64.decode(jSONObjectOptJSONObject.optString("rtc_app_sign"), 0);
                        c1i5w.LIZJ = jSONObjectOptJSONObject.optString("rtc_channel_id");
                        c1i5w.LIZLLL = jSONObjectOptJSONObject.optString("rtc_user_id");
                        jSONObjectOptJSONObject.optInt("rtc_user_id_mode");
                        jSONObjectOptJSONObject.optString("user_id");
                    }
                    c1i5w.LJ = jSONObject2.optString("rtc_business_id");
                    String json = GsonProtectorUtils.toJson(GsonHelper.get(), c1i5w);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("rtc_ext_info", json);
                    C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelInitRtcEngine, jSONObject3);
                    c1i5q.LJ = c1i5w;
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("rtc.device_id", ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getServerDeviceId());
                    EngineConfig engineConfig = new EngineConfig();
                    engineConfig.context = c1i5q.LIZ;
                    engineConfig.appID = c1i5w.LIZ;
                    engineConfig.parameters = jSONObject4;
                    RTCEngine rTCEngineCreateRTCEngine = RTCEngine.createRTCEngine(engineConfig, c1i5q.LJIIL);
                    c1i5q.LIZJ = rTCEngineCreateRTCEngine;
                    if (rTCEngineCreateRTCEngine != null && (wTNStream = rTCEngineCreateRTCEngine.getWTNStream()) != null) {
                        wTNStream.setWTNStreamEventHandler(c1i5q.LJIILIIL);
                    }
                    if (c1i5q.LIZJ != null) {
                        RTCRoomImpl rTCRoomImpl = c1i5q.LIZLLL;
                        if (rTCRoomImpl != null) {
                            Intrinsics.checkNotNull(rTCRoomImpl);
                            rTCRoomImpl.destroy();
                            c1i5q.LIZLLL = null;
                        }
                        RTCEngine rTCEngine = c1i5q.LIZJ;
                        Intrinsics.checkNotNull(rTCEngine);
                        RTCRoom rTCRoomCreateRTCRoom = rTCEngine.createRTCRoom(c1i5w.LIZJ);
                        Intrinsics.checkNotNull(rTCRoomCreateRTCRoom, "null cannot be cast to non-null type com.ss.bytertc.engine.RTCRoomImpl");
                        RTCRoomImpl rTCRoomImpl2 = (RTCRoomImpl) rTCRoomCreateRTCRoom;
                        c1i5q.LIZLLL = rTCRoomImpl2;
                        if (rTCRoomImpl2 != null) {
                            rTCRoomImpl2.setRTCRoomEventHandler(c1i5q.LJIILJJIL);
                        }
                    }
                    RTCEngine rTCEngine2 = c1i5q.LIZJ;
                    if (rTCEngine2 != null) {
                        rTCEngine2.setBusinessId(c1i5w.LJ);
                    }
                    RTCEngine rTCEngine3 = c1i5q.LIZJ;
                    if (rTCEngine3 != null) {
                        rTCEngine3.enableAudioPropertiesReport(new AudioPropertiesConfig(600));
                    }
                    C1E2J c1e2j15 = this.LIZJ;
                    if (c1e2j15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("channelLinkDataContext");
                        c1e2j15 = null;
                    }
                    ((InterfaceC1162304Zu) c1e2j15.f.LIZ(c1e2j15, C1E2J.f4762m[4])).setValue(c1i5w);
                    ChannelLinkConnectManager channelLinkConnectManager = this.LJI;
                    if (channelLinkConnectManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("connectManager");
                        channelLinkConnectManager = null;
                    }
                    channelLinkConnectManager.LIZLLL();
                    C2381761I5j c2381761I5j = this.LJII;
                    if (c2381761I5j == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("audioManager");
                        c2381761I5j = null;
                    }
                    c2381761I5j.LIZLLL();
                    C1I5Z c1i5z = this.LJIIIIZZ;
                    if (c1i5z == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linkUserInfoCenter");
                        c1i5z = null;
                    }
                    InterfaceC2381851I5s value6 = c1i5z.a.Zk1().getValue();
                    if (value6 != null) {
                        channelId = value6.getChannelId();
                    } else {
                        channelId = 0;
                    }
                    InterfaceC1580430r7W value7 = c1i5z.a.al1().getValue();
                    if (value7 != null && (roomChannelIMManagerVl = value7.vl()) != null) {
                        c1580660r7t = (C1580660r7t) roomChannelIMManagerVl.LIZJ(channelId, AFLambdaS330S0000000_32.get$arr$(6));
                    } else {
                        c1580660r7t = null;
                    }
                    c1i5z.h = c1580660r7t;
                    Disposable disposable = c1i5z.j;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    c1i5z.j = C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).take(2L).map(new AFunctionS474S0100000_42(AFLambdaS385S0000000_27.get$arr$(1), 0)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(c1i5z, 8), 1));
                    InterfaceC1580430r7W value8 = c1i5z.a.al1().getValue();
                    if (value8 != null) {
                        roomChannelIMManagerVl2 = value8.vl();
                    }
                    c1i5z.g = roomChannelIMManagerVl2;
                    if (roomChannelIMManagerVl2 != null) {
                        roomChannelIMManagerVl2.LIZIZ(channelId, MessageType.CHANNEL_LINKER.getIntType(), c1i5z);
                    }
                    this.LIZ = true;
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.cha1.lin12.ut.rtc6", "partengcon", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            "RtcEngineConfig shouldn't be null".toString();
            throw new IllegalArgumentException("RtcEngineConfig shouldn't be null");
        }
        throw new Exception("channelLinkManager already initialized.");
    }
}

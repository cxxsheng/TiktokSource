package X;

import android.content.Context;
import com.bytedance.android.live.base.model.message.IHotGatherMessage;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.message.LiveImUnifyMessageConfig;
import com.bytedance.android.livesdk.message.interceptor.CommonFilterInterceptor;
import com.bytedance.android.livesdk.unify.business.UnifyLiveMessageManagerProvider;
import com.bytedance.android.livesdk.utils.RoomMessageParams;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.test.ILiveTestService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interceptor.IInterceptorWithName;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSConfig;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSMessagePlugin;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1407680mct {
    public static IInterceptor LIZLLL() {
        if (ServiceManager.getService(ILiveTestService.class) == null) {
            return null;
        }
        return ((ILiveTestService) ServiceManager.getService(ILiveTestService.class)).getMsgInterceptor();
    }

    public static C1DHJ LIZ(Context context, RoomMessageParams roomMessageParams) {
        long roomId = roomMessageParams.getRoomId();
        final boolean zIsAnchor = roomMessageParams.isAnchor();
        boolean zIsMedia = roomMessageParams.isMedia();
        boolean zIsEpisode = roomMessageParams.isEpisode();
        String roomTag = roomMessageParams.getRoomTag();
        final String str = roomMessageParams.LIZIZ;
        final String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        IInterceptor iInterceptorLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1606410rnQ(roomId));
        arrayList.add(new C1447210nee());
        arrayList.add(new IInterceptorWithName() { // from class: X.0md9
            @Override // com.ss.ugc.live.sdk.message.interceptor.IInterceptorWithName
            public final String getName() {
                return "HotChatInterceptor";
            }

            @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
            public final boolean onMessage(IMessage iMessage) {
                if (iMessage instanceof IHotGatherMessage) {
                    IHotGatherMessage iHotGatherMessage = (IHotGatherMessage) iMessage;
                    if (iHotGatherMessage.getChatContentType() == 2 && !new SettingKey<Boolean>() { // from class: X.082h
                        {
                            Boolean bool = Boolean.FALSE;
                        }
                    }.getValue().booleanValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("intercept hot message due to setting, chat type: ");
                        sb.append(iHotGatherMessage.getChatContentType());
                        ALogger.i("HotChatInterceptor", StringBuilderCache.release(sb));
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
        arrayList.add(new C267260ASr());
        arrayList.add(new C267250ASq());
        arrayList.add(new C1447200ned());
        arrayList.add(new C267240ASp());
        arrayList.add(new IInterceptor(str) { // from class: X.07ah
            public final String a;

            {
                Intrinsics.checkNotNullParameter(str, "anchorId");
                this.a = str;
            }

            public static Pair LIZ(String str2) throws NumberFormatException {
                long j = 0;
                int i = 0;
                try {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() >= 2) {
                        j = Long.parseLong((String) listSplit$default.get(0));
                        i = Integer.parseInt((String) listSplit$default.get(1));
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.mes.int2.roo55", "gtiandcou", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    ALogger.e("RoomMessageInterceptor", e);
                }
                return new Pair(Long.valueOf(j), Integer.valueOf(i));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:59:0x015d A[PHI: r12
              0x015d: PHI (r12v1 java.util.HashMap<java.lang.String, java.lang.String>) = 
              (r12v0 java.util.HashMap<java.lang.String, java.lang.String>)
              (r12v3 java.util.HashMap<java.lang.String, java.lang.String>)
             binds: [B:58:0x015b, B:56:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onMessage(com.ss.ugc.live.sdk.message.data.IMessage r19) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 631
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1931607ah.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):boolean");
            }
        });
        arrayList.add(new IInterceptor(zIsAnchor, currentUserIdStr) { // from class: X.0ncA
            public final boolean a;
            public final String b;

            @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
            public final boolean onMessage(IMessage iMessage) {
                C2483709hY c2483709hY;
                String idStr = null;
                if (iMessage instanceof C2483709hY) {
                    c2483709hY = (C2483709hY) iMessage;
                } else {
                    c2483709hY = null;
                }
                if (c2483709hY == null) {
                    return false;
                }
                User user = ((C2483709hY) iMessage).a;
                if (user != null) {
                    idStr = user.getIdStr();
                }
                boolean zAreEqual = Intrinsics.areEqual(idStr, this.b);
                if (this.a || zAreEqual || !Intrinsics.areEqual("donation", c2483709hY.b) || !LIVE_WELFARE_CONFIG.INSTANCE.getValue().isUserEnterMessage()) {
                    return false;
                }
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(currentUserIdStr, "currentUserId");
                this.a = zIsAnchor;
                this.b = currentUserIdStr;
            }
        });
        arrayList.add(CommonFilterInterceptor.a);
        arrayList.add(new C1603000rhv());
        if (iInterceptorLIZLLL != null) {
            arrayList.add(iInterceptorLIZLLL);
        }
        ArrayList arrayList2 = new ArrayList();
        if (iInterceptorLIZLLL instanceof OnInterceptListener) {
            arrayList2.add(iInterceptorLIZLLL);
        }
        C1DLE c1dle = new C1DLE(context, roomId, currentUserIdStr, zIsAnchor, roomTag, zIsMedia, zIsEpisode, arrayList, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        WRDSManager wrdsManager = roomMessageParams.getWrdsManager();
        if (wrdsManager != null) {
            arrayList3.add(new WRDSMessagePlugin(MessageType.ROOM_DATA_SYNC_MESSAGE.getIntType(), new C1621530sBo(), wrdsManager, new C1407690mcu(), "WebcastRoomDataSyncMessage"));
            if (iInterceptorLIZLLL instanceof OnRoomDataSyncListener) {
                wrdsManager.addAllRoomDataSyncListener((OnRoomDataSyncListener) iInterceptorLIZLLL);
            }
        }
        if (roomMessageParams.isSupportDispatchControl()) {
            C1DGN.LIZ("create message manager with dispatch control");
            return new C1618480s6t(c1dle, arrayList3);
        }
        return C1408970mey.LIZIZ(c1dle, arrayList3);
    }

    public static IMessageManager LIZJ(int i, int i2, Map map) {
        ArrayList arrayList = new ArrayList();
        IInterceptor iInterceptorLIZLLL = LIZLLL();
        if (iInterceptorLIZLLL != null) {
            arrayList.add(iInterceptorLIZLLL);
        }
        ArrayList arrayList2 = new ArrayList();
        if (iInterceptorLIZLLL instanceof OnInterceptListener) {
            arrayList2.add(iInterceptorLIZLLL);
        }
        return UnifyLiveMessageManagerProvider.LIZ(i, i2, map, arrayList, arrayList2, null);
    }

    public static IMessageManager LIZIZ(String str, long j, Context context, Map<String, String> map) {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        ArrayList arrayList = new ArrayList();
        IInterceptor iInterceptorLIZLLL = LIZLLL();
        arrayList.add(new C1606410rnQ(j));
        if (iInterceptorLIZLLL != null) {
            arrayList.add(iInterceptorLIZLLL);
        }
        ArrayList arrayList2 = new ArrayList();
        if (iInterceptorLIZLLL instanceof OnInterceptListener) {
            arrayList2.add(iInterceptorLIZLLL);
        }
        C1DLI c1dli = new C1DLI(context, str, j, currentUserIdStr, map, arrayList, arrayList2);
        LiveImUnifyMessageConfig outer = LiveImUnifyMessageConfig.getOuter(str);
        if (outer != null && outer.useUnify() && outer.getService() > 0 && outer.getMethod() > 0) {
            return UnifyLiveMessageManagerProvider.LIZ(outer.getService(), outer.getMethod(), c1dli.LIZIZ(), arrayList, arrayList2, Collections.emptyList());
        }
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Onp
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue()) {
            WRDSManager wRDSManager = new WRDSManager(j, new WRDSConfig(), new C937390aOM());
            ArrayList arrayList3 = new ArrayList();
            MessageType messageType = MessageType.ROOM_DATA_SYNC_MESSAGE;
            arrayList3.add(new WRDSMessagePlugin(messageType.getIntType(), new C1621530sBo(), wRDSManager, new C1408130mdc("Preview"), messageType.getWsMethod()));
            if (iInterceptorLIZLLL instanceof OnRoomDataSyncListener) {
                wRDSManager.addAllRoomDataSyncListener((OnRoomDataSyncListener) iInterceptorLIZLLL);
            }
            return new C1602550rhC(C1408970mey.LIZIZ(c1dli, arrayList3), wRDSManager);
        }
        return C1408970mey.LIZ(c1dli);
    }
}

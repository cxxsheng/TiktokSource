package com.bytedance.android.live.room.share.jsbridge;

import X.AbstractC1421510mzC;
import X.C04YF;
import X.C0PHY;
import X.C1452920nnr;
import X.C1483850obk;
import X.C1483860obl;
import X.C1748406mF;
import X.C1873907Fm;
import X.C1EMS;
import X.C1HO4;
import X.C20675715oe;
import X.C274780Aj3;
import X.C940080aSh;
import X.C941030aUE;
import X.InterfaceC1093570eSG;
import X.InterfaceC940090aSi;
import X.InterfaceC940100aSj;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.jsbridge.base.ShareLiveResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.api.screenrotation.api.IMiddlewareScreenRotateService;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod;
import com.bytedance.android.live.room.share.jsbridge.UseReturnDataCallbackHandler;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.LiveAnnouncementShareConfig;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS271S0300000_49;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class ShareLiveMethod extends AbstractC1421510mzC<C0PHY, ShareLiveResultModel> {
    public Disposable a;
    public Room c;
    public boolean e;
    public LiveAnnouncementShareConfig f;
    public HashMap<String, String> g;
    public CallContext b = getCallContext();
    public String d = "";
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 633));

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final UseReturnDataCallbackHandler LJIIIIZZ() {
        return (UseReturnDataCallbackHandler) this.h.getValue();
    }

    public final void LJIIJ(boolean z, final C20675715oe c20675715oe) {
        LiveMode streamType;
        Boolean value;
        Room room = this.c;
        Activity activity = null;
        if (room != null) {
            streamType = room.getStreamType();
        } else {
            streamType = null;
        }
        if (streamType == LiveMode.MEDIA) {
            value = C1748406mF.LIZ.getValue();
        } else {
            value = Boolean.TRUE;
        }
        Intrinsics.checkNotNull(value);
        c20675715oe.LJJIJIL = value.booleanValue();
        c20675715oe.LJJJJZ = new InterfaceC1093570eSG() { // from class: X.0oc8
            @Override // X.InterfaceC1093570eSG
            public final void f() {
            }

            @Override // X.InterfaceC1093570eSG
            public final void k() {
                this.LIZ.LJIIIIZZ().LJFF();
            }
        };
        Room room2 = this.c;
        if (room2 != null) {
            ALogger.d("ShareLiveMethod", "room not null,start build upon visibility param");
            C04YF c04yf = MiddlewareRoomContext.y8;
            long roomId = room2.getRoomId();
            c04yf.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(roomId, null);
            if (middlewareRoomContextLIZ != null) {
                Intrinsics.checkNotNull(c20675715oe);
                C1452920nnr.LIZ(middlewareRoomContextLIZ, c20675715oe);
            }
        }
        ILiveMiddlewareShareService iLiveMiddlewareShareService = (ILiveMiddlewareShareService) ServiceManager.LJIIJ(ILiveMiddlewareShareService.class);
        C1873907Fm c1873907Fm = new C1873907Fm(null);
        c1873907Fm.LIZLLL = c20675715oe.LIZ();
        Context context = this.b.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        c1873907Fm.LIZIZ = activity;
        c1873907Fm.LJIIJJI = z;
        iLiveMiddlewareShareService.share(c1873907Fm.LIZ(), "ShareLiveMethod", LiveShareType.SHARE_DIALOG, new C1483850obk(c20675715oe) { // from class: X.0oc4
            @Override // X.C1483850obk
            public final void LIZLLL(String channel) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                this.LIZ.LJIIIIZZ().LIZLLL(channel);
            }

            @Override // X.C1483850obk, X.C14NT
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.LIZ.LJIIIIZZ().LIZ(throwable);
                ALogger.e("ShareLiveMethod", throwable);
            }

            @Override // X.C1483850obk, X.C14NT
            public final void onSuccess(String platform, String shareType) {
                Intrinsics.checkNotNullParameter(platform, "platform");
                Intrinsics.checkNotNullParameter(shareType, "shareType");
                LIZIZ(platform, shareType, null);
            }

            @Override // X.C1483850obk, X.InterfaceC1440310nTW
            public final void LIZIZ(String platform, String shareType, Map<String, ? extends List<String>> map) throws JSONException {
                String labels;
                Intrinsics.checkNotNullParameter(platform, "platform");
                Intrinsics.checkNotNullParameter(shareType, "shareType");
                this.LIZ.LJIIIIZZ().LJIIIZ(platform, map);
                if (C1HO4.LIZ(platform, map)) {
                    return;
                }
                ShareLiveMethod shareLiveMethod = this.LIZ;
                Room room3 = shareLiveMethod.c;
                Long lValueOf = null;
                if (room3 != null) {
                    lValueOf = Long.valueOf(room3.getRoomId());
                }
                Room room4 = this.LIZ.c;
                if (room4 == null) {
                    labels = "";
                } else {
                    labels = room4.getLabels();
                }
                shareLiveMethod.LJIIL(1, lValueOf, platform, labels);
                ShareLiveMethod shareLiveMethod2 = this.LIZ;
                if (shareLiveMethod2.e) {
                    if (shareLiveMethod2.f != null) {
                        HashMap map2 = new HashMap();
                        HashMap<String, String> map3 = shareLiveMethod2.g;
                        if (map3 != null) {
                            map2.putAll(map3);
                        }
                        map2.put("platform", platform);
                        if (map != null) {
                            List list = (List) ((HashMap) map).get("to_user_ids");
                            if (list != null && (!list.isEmpty())) {
                                map2.put("to_user_id", list.toString());
                                map2.put("to_user_cnt", String.valueOf(list.size()));
                                map2.put("platform", "single_chat");
                                MiddlewareLiveLogger.inst().sendLog("livesdk_prelive_share_success", map2, new Object[0]);
                            }
                            List list2 = (List) ((HashMap) map).get("conversation_ids");
                            if (list2 != null && (true ^ list2.isEmpty())) {
                                map2.remove("to_user_id");
                                map2.remove("to_user_cnt");
                                map2.put("chat_group_id", list2.toString());
                                map2.put("platform", "group_chat");
                                MiddlewareLiveLogger.inst().sendLog("livesdk_prelive_share_success", map2, new Object[0]);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                shareLiveMethod2.LJIIIZ(shareLiveMethod2.c, platform, shareType, shareLiveMethod2.d);
            }
        });
    }

    public final void LJIIJJI(final LiveWebShareParams liveWebShareParams, C20675715oe c20675715oe) {
        String strLJJIJIIJIL;
        String strLJFF;
        String strLJIILJJIL;
        Boolean value;
        ILiveMiddlewareShareService iLiveMiddlewareShareService = (ILiveMiddlewareShareService) ServiceManager.LJIIJ(ILiveMiddlewareShareService.class);
        LiveMode streamType = null;
        C1873907Fm c1873907Fm = new C1873907Fm(null);
        if (liveWebShareParams != null) {
            strLJJIJIIJIL = liveWebShareParams.LJJIJIIJIL();
        } else {
            strLJJIJIIJIL = null;
        }
        c20675715oe.LJIILL = String.valueOf(strLJJIJIIJIL);
        if (liveWebShareParams != null) {
            strLJFF = liveWebShareParams.LJFF();
        } else {
            strLJFF = null;
        }
        c20675715oe.LJIIZILJ = String.valueOf(strLJFF);
        if (liveWebShareParams != null) {
            strLJIILJJIL = liveWebShareParams.LJIILJJIL();
        } else {
            strLJIILJJIL = null;
        }
        c20675715oe.LJIJ = String.valueOf(strLJIILJJIL);
        Room room = this.c;
        if (room != null) {
            streamType = room.getStreamType();
        }
        if (streamType == LiveMode.MEDIA) {
            value = C1748406mF.LIZ.getValue();
        } else {
            value = Boolean.TRUE;
        }
        Intrinsics.checkNotNull(value);
        c20675715oe.LJJIJIL = value.booleanValue();
        c20675715oe.LIZIZ = liveWebShareParams.LJJIII();
        liveWebShareParams.LJJJJZ(String.valueOf(liveWebShareParams.LJJIJIIJIL()));
        liveWebShareParams.LJJJJIZL(String.valueOf(liveWebShareParams.LJFF()));
        liveWebShareParams.LJJJJJL(String.valueOf(liveWebShareParams.LJIILJJIL()));
        c20675715oe.LJJJJLL = liveWebShareParams;
        c1873907Fm.LIZLLL = c20675715oe.LIZ();
        Context context = this.b.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        c1873907Fm.LIZIZ = (Activity) context;
        c1873907Fm.LJIIJJI = liveWebShareParams.LJIL();
        iLiveMiddlewareShareService.share(c1873907Fm.LIZ(), "ShareLiveMethod", LiveShareType.SHARE_DIALOG, new C1483860obl() { // from class: X.0oc5
            @Override // X.C1483860obl
            public final void LJII() {
            }

            @Override // X.C1483860obl
            public final void LJFF() {
                this.LIZ.LJIIIIZZ().LJFF();
            }

            @Override // X.C1483860obl
            public final void LJI() {
                UseReturnDataCallbackHandler useReturnDataCallbackHandlerLJIIIIZZ = this.LIZ.LJIIIIZZ();
                useReturnDataCallbackHandlerLJIIIIZZ.getClass();
                useReturnDataCallbackHandlerLJIIIIZZ.LIZIZ = UseReturnDataCallbackHandler.SelectType.IM_USER_ING;
            }

            @Override // X.C1483850obk, X.C14NT
            public final void LIZ(Throwable th) {
                this.LIZ.LJIIIIZZ().LIZ(th);
                ALogger.e("ShareLiveMethod", th);
            }

            @Override // X.C1483860obl, X.C1483850obk
            public final void LIZLLL(String channel) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                this.LIZ.LJIIIIZZ().LIZLLL(channel);
            }

            @Override // X.C1483860obl
            public final void LJ(boolean z) {
                this.LIZ.LJIIIIZZ().LJ(z);
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
            @Override // X.C1483850obk, X.C14NT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.lang.String r5, java.lang.String r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "platform"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "shareType"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod r0 = r4.LIZ
                    com.bytedance.android.live.room.share.jsbridge.UseReturnDataCallbackHandler r0 = r0.LJIIIIZZ()
                    r0.onSuccess(r5, r6)
                    java.lang.String r0 = "chat_merge"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r0 != 0) goto L4d
                    com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod r3 = r4.LIZ
                    com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams r0 = r2
                    boolean r0 = r0.LJJJJI()
                    r2 = 0
                    if (r0 == 0) goto L53
                    com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod r0 = r4.LIZ
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.c
                    if (r0 == 0) goto L34
                    long r0 = r0.getRoomId()
                L30:
                    java.lang.Long r2 = java.lang.Long.valueOf(r0)
                L34:
                    r0 = 1
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod r0 = r4.LIZ
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.c
                    if (r0 != 0) goto L4e
                    java.lang.String r0 = ""
                L41:
                    r3.LJIIL(r1, r2, r5, r0)
                    com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod r2 = r4.LIZ
                    com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r2.c
                    java.lang.String r0 = r2.d
                    r2.LJIIIZ(r1, r5, r6, r0)
                L4d:
                    return
                L4e:
                    java.lang.String r0 = r0.getLabels()
                    goto L41
                L53:
                    r0 = 0
                    goto L30
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1484060oc5.onSuccess(java.lang.String, java.lang.String):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
            @Override // X.C1483850obk, X.InterfaceC1440310nTW
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(java.lang.String r5, java.lang.String r6, java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r7) throws org.json.JSONException {
                /*
                    r4 = this;
                    java.lang.String r0 = "platform"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "shareType"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod r0 = r4.LIZ
                    com.bytedance.android.live.room.share.jsbridge.UseReturnDataCallbackHandler r0 = r0.LJIIIIZZ()
                    r0.LJIIIZ(r5, r7)
                    boolean r0 = X.C1HO4.LIZ(r5, r7)
                    if (r0 == 0) goto L1a
                    return
                L1a:
                    com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod r3 = r4.LIZ
                    com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams r0 = r2
                    boolean r0 = r0.LJJJJI()
                    if (r0 == 0) goto L53
                    com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod r0 = r4.LIZ
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.c
                    if (r0 == 0) goto L51
                    long r0 = r0.getRoomId()
                L2e:
                    java.lang.Long r2 = java.lang.Long.valueOf(r0)
                L32:
                    r0 = 1
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod r0 = r4.LIZ
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.c
                    if (r0 != 0) goto L4c
                    java.lang.String r0 = ""
                L3f:
                    r3.LJIIL(r1, r2, r5, r0)
                    com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod r2 = r4.LIZ
                    com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r2.c
                    java.lang.String r0 = r2.d
                    r2.LJIIIZ(r1, r5, r6, r0)
                    return
                L4c:
                    java.lang.String r0 = r0.getLabels()
                    goto L3f
                L51:
                    r2 = 0
                    goto L32
                L53:
                    r0 = 0
                    goto L2e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1484060oc5.LIZIZ(java.lang.String, java.lang.String, java.util.Map):void");
            }
        });
    }

    public final void LJIILIIL(LiveWebShareParams liveWebShareParams, C20675715oe c20675715oe) {
        Activity activity;
        if (liveWebShareParams.isPreLive()) {
            if (liveWebShareParams.LJIJJLI() && !((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isLogin()) {
                ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().login(this.b.getContext(), MiddlewareLoginParams.builder().build()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, liveWebShareParams, c20675715oe, 40), 438));
                return;
            } else {
                LJIIJ(liveWebShareParams.LJIL(), c20675715oe);
                return;
            }
        }
        if (!liveWebShareParams.LJJJJI() && !TextUtils.isEmpty(liveWebShareParams.LJJIL())) {
            IMiddlewareScreenRotateService iMiddlewareScreenRotateService = (IMiddlewareScreenRotateService) ServiceManager.getService(IMiddlewareScreenRotateService.class);
            if (iMiddlewareScreenRotateService != null) {
                Context context = this.b.getContext();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                if (OrientationUtils.LJI(activity)) {
                    iMiddlewareScreenRotateService.rotation().LIZIZ(C1EMS.LIZ, new ALambdaS271S0300000_49(this, liveWebShareParams, c20675715oe, 9));
                    return;
                }
            }
            LJIIJJI(liveWebShareParams, c20675715oe);
            return;
        }
        if (this.c != null) {
            if (liveWebShareParams.LJIJJLI() && !((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isLogin()) {
                ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().login(this.b.getContext(), MiddlewareLoginParams.builder().build()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, liveWebShareParams, c20675715oe, 41), 438));
                return;
            } else {
                LJIIJ(liveWebShareParams.LJIL(), c20675715oe);
                return;
            }
        }
        finishWithFailure();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f7 A[PHI: r5
      0x01f7: PHI (r5v1 java.util.Map<java.lang.String, java.lang.String>) = (r5v0 java.util.Map<java.lang.String, java.lang.String>), (r5v5 java.util.Map<java.lang.String, java.lang.String>) binds: [B:51:0x00f9, B:61:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r13, com.bytedance.ies.web.jsbridge2.CallContext r14) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }

    public final void LJIILJJIL(String str, Uri.Builder builder, Map map) {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        if (builder != null) {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            builder.appendQueryParameter("share_ht_uid", currentUserIdStr);
        }
        if (str != null && map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (builder != null) {
                    builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
    }

    public final void LJIIL(Integer num, Long l, String str, String str2) {
        int iLIZIZ = C1HO4.LIZIZ(str);
        IService service = ServiceManager.getService(IMiddlewareRoomService.class);
        Intrinsics.checkNotNull(service);
        InterfaceC940100aSj interfaceC940100aSjRoomInteractService = ((IMiddlewareRoomService) service).roomInteractService();
        InterfaceC940090aSi<C941030aUE<ShareReportResult>> interfaceC940090aSi = new InterfaceC940090aSi() { // from class: X.05xu
            @Override // X.InterfaceC940090aSi
            public final void invoke(Object obj) {
                ShareReportResult shareReportResult;
                C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                if (c1430760nE7 != null && c1430760nE7.data != null && (shareReportResult = (ShareReportResult) c1430760nE7.data) != null && shareReportResult.getDeltaIntimacy() > 0) {
                    RxBus.LIZJ().LIZ(new C1533005sb((ShareReportResult) c1430760nE7.data));
                }
            }
        };
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        Intrinsics.checkNotNull(num);
        this.a = ((C940080aSh) interfaceC940100aSjRoomInteractService).LIZ(interfaceC940090aSi, jLongValue, iLIZIZ, num.intValue(), str2);
    }

    public final void LJIIIZ(Room room, String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("share_platform", str);
        map.put("is_pyramid_sale", "0");
        map.put("share_type", str2);
        if (room != null) {
            map.put("log_pb", room.getLog_pb());
        }
        map.put("share_content", str3);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LJI = "click";
        c274780Aj3.LIZIZ = "H5";
        middlewareLiveLoggerInst.sendLog("share", map, c274780Aj3, Room.class);
    }
}

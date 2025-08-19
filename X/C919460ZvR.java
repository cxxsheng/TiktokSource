package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.event.EndRoomReasonEvent;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager;
import com.bytedance.android.livesdk.chatroom.room.engine.RoomEngine$lifecycleObserver$1;
import com.bytedance.android.livesdk.chatroom.room.log.EndLogHelper;
import com.bytedance.android.livesdk.chatroom.ui.HintKickedOutDialog;
import com.bytedance.android.livesdk.config.LIVE_AUDIENCE_KICK_OUT_FILTER;
import com.bytedance.android.livesdk.config.LIVE_PRE_ENTER_ROOM_LOGIC_OPT;
import com.bytedance.android.livesdk.dirty.UserCloseLiveEvent;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C919460ZvR extends AbstractC919760Zvv implements InterfaceC1139504Ra {
    public final IRoomEngine b;
    public final AbstractC904960ZVj c;
    public final IRoomLifecycleObserver d;
    public Context e;
    public long f;
    public boolean g;
    public boolean h;
    public boolean i;
    public EndReason j;
    public boolean k;
    public final Map<String, Object> l;

    /* renamed from: m, reason: collision with root package name */
    public final String f2692m;
    public Map<String, ? extends Object> n;

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public String getSpm() {
        return "EndRoomTaskV1";
    }

    public final Context LJFF() {
        Context context = this.e;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final boolean LJI() {
        if (C634290OnY.LIZ.getValue().booleanValue()) {
            return this.c.LJII;
        }
        return this.h;
    }

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        this.l.put("room_id", Long.valueOf(this.c.LJIIL));
        this.l.put("end_reason", String.valueOf(this.j));
        return this.l;
    }

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        EndReason endReason = this.j;
        if (endReason == null) {
            return false;
        }
        if (Intrinsics.areEqual(endReason, EndReason.FINAL_CLEANUP.INSTANCE) && this.i) {
            return true;
        }
        this.i = true;
        return false;
    }

    public final void LJIIJJI() {
        if (LIVE_PRE_ENTER_ROOM_LOGIC_OPT.INSTANCE.getValue().booleanValue()) {
            Lazy<PreEnterRoomManager> lazy = PreEnterRoomManager.LJII;
            PreEnterRoomManager preEnterRoomManagerLIZ = C919500ZvV.LIZ();
            IEnterRoomController.EnterListener enterListener = this.c.LJJJIL;
            if (preEnterRoomManagerLIZ.LIZ != null && Intrinsics.areEqual(enterListener, preEnterRoomManagerLIZ.LIZIZ)) {
                preEnterRoomManagerLIZ.LIZIZ = null;
                preEnterRoomManagerLIZ.LIZ = null;
            }
        }
        IEnterRoomController iEnterRoomController = this.c.LJIJ;
        if (iEnterRoomController != null) {
            iEnterRoomController.stop();
        }
        AbstractC904960ZVj abstractC904960ZVj = this.c;
        abstractC904960ZVj.LJIJ = null;
        abstractC904960ZVj.LJJJIL = null;
        IEnterRoomController iEnterRoomController2 = abstractC904960ZVj.LJIIZILJ;
        if (iEnterRoomController2 != null) {
            iEnterRoomController2.stop();
        }
        this.c.LJIIZILJ = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C919460ZvR.LIZIZ():void");
    }

    public final void LIZJ(C1139604Rb c1139604Rb) {
        if (!Intrinsics.areEqual(c1139604Rb.LIZJ, EndReason.FINAL_CLEANUP.INSTANCE) || !LJI()) {
            RoomError roomError = c1139604Rb.LIZLLL;
            if (roomError == null) {
                roomError = null;
            }
            LJIIIIZZ(roomError, c1139604Rb.LIZJ, this.n);
        }
        if (C634290OnY.LIZ.getValue().booleanValue()) {
            this.c.LJII = true;
        } else {
            this.h = true;
        }
    }

    public final void LJIIIZ(C1139604Rb c1139604Rb) {
        String string;
        LIZIZ();
        EndReason endReason = c1139604Rb.LIZJ;
        RoomError roomError = c1139604Rb.LIZLLL;
        if (roomError == null || (string = roomError.LIZLLL) == null || string.length() <= 0) {
            string = LJFF().getString(R.string.__res_0x7f11a110);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        LIZLLL(endReason, string);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(boolean r7) {
        /*
            r6 = this;
            X.0ZVj r0 = r6.c
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r0.LJI
            r1 = 0
            if (r2 == 0) goto Ld
            java.lang.String r0 = "data_member_count"
            java.lang.Object r1 = r2.get(r0)
        Ld:
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L7b
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L7b
            int r2 = r1.intValue()
        L19:
            X.0ZVj r0 = r6.c
            android.content.Context r1 = r0.LIZ
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L7a
            android.app.Activity r1 = (android.app.Activity) r1
            if (r1 == 0) goto L7a
            android.content.Intent r5 = r1.getIntent()
            if (r5 == 0) goto L7a
            java.lang.String r4 = "host_room_status_event"
            android.os.Parcelable r3 = r5.getParcelableExtra(r4)
            com.bytedance.android.live.base.event.RoomStatusEvent r3 = (com.bytedance.android.live.base.event.RoomStatusEvent) r3
            if (r3 != 0) goto L3a
            com.bytedance.android.live.base.event.RoomStatusEvent r3 = new com.bytedance.android.live.base.event.RoomStatusEvent
            r3.<init>()
        L3a:
            r3.d = r7
            r3.e = r2
            com.bytedance.android.live.base.model.user.UserIdCompat$Companion r1 = com.bytedance.android.live.base.model.user.UserIdCompat.Companion
            X.0ZVj r0 = r6.c
            java.lang.String r0 = r0.LJIILJJIL
            long r0 = r1.toAwemeUserId(r0)
            r3.b = r0
            X.0ZVj r0 = r6.c
            long r0 = r0.LJIIL
            r3.a = r0
            if (r7 == 0) goto L77
            java.util.List<java.lang.Long> r0 = r3.f
            if (r0 == 0) goto L6b
            java.util.Set r2 = kotlin.collections.CollectionsKt.toMutableSet(r0)
            if (r2 == 0) goto L6b
            long r0 = r6.f
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.add(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r2)
            if (r0 != 0) goto L75
        L6b:
            long r0 = r6.f
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
        L75:
            r3.f = r0
        L77:
            r5.putExtra(r4, r3)
        L7a:
            return
        L7b:
            r2 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C919460ZvR.LJIIJ(boolean):void");
    }

    @Override // X.AbstractC919760Zvv
    public final void LIZ(Map<String, ? extends Object> extra) {
        RoomError roomError;
        EndReason endReason;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Context context = this.c.LIZ;
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.e = context;
        this.f = this.c.LJIIL;
        this.n = extra;
        boolean z = extra.get("key_live_end_source") instanceof String;
        Object obj = extra.get("key_error");
        if (obj instanceof RoomError) {
            roomError = (RoomError) obj;
        } else {
            roomError = null;
        }
        Object obj2 = extra.get("key_end_reason");
        if ((!(obj2 instanceof EndReason) || (endReason = (EndReason) obj2) == null) && (roomError == null || (endReason = roomError.LJ) == null)) {
            return;
        }
        this.j = endReason;
        this.c.LJIJI();
        C919510ZvW c919510ZvW = C919510ZvW.LJFF;
        if (C919490ZvU.LIZ().LIZJ()) {
            AbstractC904960ZVj abstractC904960ZVj = this.c;
            ILivePlayerClient iLivePlayerClientPlayer = LivePlatformPlayerManager.curRoomPlayer(abstractC904960ZVj.LJIIL, abstractC904960ZVj.LJJLIIIIJ).player();
            if (iLivePlayerClientPlayer != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClientPlayer.extraRenderController()) != null) {
                iLivePlayerExtraRenderControllerExtraRenderController.LJIILJJIL(null);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b.getEndRoomInterceptorsV2());
        arrayList.add(this);
        new C1139604Rb(0, arrayList, endReason, roomError, extra).LIZ();
        C277790Anu.LIZIZ().getClass();
        if (C277790Anu.LIZLLL) {
            C277790Anu.LIZIZ().getClass();
            C277790Anu.LIZLLL = false;
        }
    }

    public final void LJ(EndReason reason) {
        C0B36 liveOntologyRecord;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.c.LJJLIIIJL) {
            if (!this.k) {
                LJIIL(true, 77, reason);
            }
            IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
            FragmentActivity fragmentActivity = null;
            if (iMiddlewareLiveService != null) {
                liveOntologyRecord = iMiddlewareLiveService.getLiveOntologyRecord();
            } else {
                liveOntologyRecord = null;
            }
            if (reason instanceof EndReason.BACK_TO_PREVIEW) {
                if (ServiceManager.getService(IMiddlewareHostBusiness.class) != null) {
                    if (liveOntologyRecord != null) {
                        Context contextLJFF = LJFF();
                        if (contextLJFF instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) contextLJFF;
                        }
                        liveOntologyRecord.LIZ(fragmentActivity);
                    }
                    IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
                    if (iMiddlewareHostBusiness != null) {
                        iMiddlewareHostBusiness.callRemoveRoom("toLiveTab");
                        return;
                    }
                    return;
                }
                return;
            }
            if ((reason instanceof EndReason.PREVIEW_LIVE_MIX_SCROLL) || (reason instanceof EndReason.JUMP_TO_OTHER) || (reason instanceof EndReason.JUMP_TO_OTHER_MIX_ROOM)) {
                if (ServiceManager.getService(IMiddlewareHostBusiness.class) != null) {
                    if (liveOntologyRecord != null) {
                        Context contextLJFF2 = LJFF();
                        if (contextLJFF2 instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) contextLJFF2;
                        }
                        liveOntologyRecord.LIZ(fragmentActivity);
                    }
                    IMiddlewareHostBusiness iMiddlewareHostBusiness2 = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
                    if (iMiddlewareHostBusiness2 != null) {
                        iMiddlewareHostBusiness2.callRemoveRoom("disableOtherAction");
                        return;
                    }
                    return;
                }
                return;
            }
        }
        C078C c078c = this.c.LJJIIJZLJL;
        if (c078c != null && c078c.Yb() && !this.k) {
            LJIIL(true, 81, reason);
        }
        this.c.LJ.LIZLLL.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC1139504Ra
    public void Yc(C1139604Rb chain) {
        String string;
        C078C c078c;
        C1118904Jc c1118904Jc;
        C1118904Jc c1118904Jc2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        AbstractC904960ZVj abstractC904960ZVj = this.c;
        if (abstractC904960ZVj != null && (c078c = abstractC904960ZVj.LJJIIJZLJL) != null && c078c.Yb()) {
            C1118904Jc c1118904Jc3 = this.c.LJJIIZ;
            if (c1118904Jc3 != null && !c1118904Jc3.LIZ()) {
                return;
            }
            EndReason endReason = chain.LIZJ;
            if (endReason instanceof EndReason.LIVE_DISTRIBUTION_EXIT) {
                String type = ((EndReason.LIVE_DISTRIBUTION_EXIT) endReason).getType();
                if (Intrinsics.areEqual(type, "splitStopPart") && (c1118904Jc2 = this.c.LJJIIZ) != null && c1118904Jc2.LIZIZ() && (!c1118904Jc2.LIZJ() || Intrinsics.areEqual(c1118904Jc2.LIZIZ, "start"))) {
                    LJIIIZ(chain);
                    C1118904Jc c1118904Jc4 = this.c.LJJIIZ;
                    if (c1118904Jc4 != null && c1118904Jc4.LIZIZ() && Intrinsics.areEqual(c1118904Jc4.LIZIZ, "start")) {
                        c1118904Jc4.LIZIZ = "part_finish";
                    }
                }
                if (!Intrinsics.areEqual(type, "splitStopContinue") || (c1118904Jc = this.c.LJJIIZ) == null || !c1118904Jc.LIZIZ()) {
                    return;
                }
                if (c1118904Jc.LIZJ() && !Intrinsics.areEqual(c1118904Jc.LIZIZ, "part_finish")) {
                    return;
                }
                LIZJ(chain);
                C1118904Jc c1118904Jc5 = this.c.LJJIIZ;
                if (c1118904Jc5 == null) {
                    return;
                }
                c1118904Jc5.LIZLLL();
                return;
            }
            C1118904Jc c1118904Jc6 = this.c.LJJIIZ;
            if (c1118904Jc6 != null && c1118904Jc6.LIZIZ() && c1118904Jc6.LIZJ() && Intrinsics.areEqual(c1118904Jc6.LIZIZ, "part_finish")) {
                return;
            }
            LJIIIZ(chain);
            LIZJ(chain);
            C1118904Jc c1118904Jc7 = this.c.LJJIIZ;
            if (c1118904Jc7 == null) {
                return;
            }
            c1118904Jc7.LIZLLL();
            return;
        }
        if (Intrinsics.areEqual(chain.LIZJ, EndReason.NEW_ROOM_CREATE.INSTANCE) && C279740Ar3.LIZ(this.c.LIZIZ(), LiveRoomState.IDLE, LiveRoomState.INITIALIZED, LiveRoomState.LIVE_FINISHED)) {
            return;
        }
        AbstractC904960ZVj abstractC904960ZVj2 = this.c;
        if (abstractC904960ZVj2 != null && abstractC904960ZVj2.LJJLIIIJL && LJI() && Intrinsics.areEqual(chain.LIZJ, EndReason.FINAL_CLEANUP.INSTANCE)) {
            return;
        }
        if (!LJI()) {
            LIZIZ();
        }
        EndReason endReason2 = chain.LIZJ;
        RoomError roomError = chain.LIZLLL;
        RoomError roomError2 = null;
        if (roomError == null || (string = roomError.LIZLLL) == null || string.length() <= 0) {
            string = LJFF().getString(R.string.__res_0x7f11a110);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        LIZLLL(endReason2, string);
        if (!Intrinsics.areEqual(chain.LIZJ, EndReason.FINAL_CLEANUP.INSTANCE) || !LJI()) {
            RoomError roomError3 = chain.LIZLLL;
            if (roomError3 != null) {
                roomError2 = roomError3;
            }
            LJIIIIZZ(roomError2, chain.LIZJ, this.n);
        }
        if (C634290OnY.LIZ.getValue().booleanValue()) {
            this.c.LJII = true;
        } else {
            this.h = true;
        }
    }

    public final void LIZLLL(final EndReason reason, String prompt) {
        IMiddlewareHostAction iMiddlewareHostAction;
        IMiddlewareHostAction iMiddlewareHostAction2;
        IMiddlewareHostAction iMiddlewareHostAction3;
        C919820Zw1 c919820Zw1;
        Room room;
        User owner;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        MutableLiveData<Boolean> mutableLiveData = this.c.LJ.LIZJ;
        Boolean bool = Boolean.TRUE;
        mutableLiveData.setValue(bool);
        this.c.LJ.LJFF.setValue(reason);
        boolean z = false;
        if (!Intrinsics.areEqual(reason, EndReason.ENTER_FAILED.INSTANCE) && !Intrinsics.areEqual(reason, EndReason.PLAYER_ERROR.INSTANCE) && !Intrinsics.areEqual(reason, EndReason.AUDIENCE_BAN.INSTANCE)) {
            if (reason instanceof EndReason.LIVE_END) {
                DataCenter dataCenter = this.c.LJI;
                if (dataCenter != null && Intrinsics.areEqual(dataCenter.get("DATA_PICTURE_MODE", (String) Boolean.FALSE), bool)) {
                    EndLogHelper.markEndRoomSync(this.l, 2);
                    LJ(reason);
                    return;
                }
                LJII(reason, ((EndReason.LIVE_END) reason).getShowEndPage(), true);
            } else if (reason instanceof EndReason.LIVE_END_NO_INTERCEPT) {
                LJII(reason, ((EndReason.LIVE_END_NO_INTERCEPT) reason).getShowEndPage(), false);
            } else if (reason instanceof EndReason.PREVIEW_LIVE_MIX_SCROLL) {
                LJIIL(true, 77, reason);
            } else if (reason instanceof EndReason.FETCH_FAILED) {
                if (this.c.LJFF.getFromNotification()) {
                    EndLogHelper.markEndRoomSync(this.l, 11);
                    C078C c078c = this.c.LJJIIJZLJL;
                    if (c078c != null && c078c.Yb()) {
                        LJ(reason);
                    } else {
                        ToastUtil.systemToast(LJFF(), R.string.__res_0x7f11a0f6);
                        AbstractC904960ZVj abstractC904960ZVj = this.c;
                        abstractC904960ZVj.LJ.LJIJ.setValue(abstractC904960ZVj.LJIILJJIL);
                    }
                } else {
                    EndLogHelper.markEndRoomSync(this.l, 12);
                    ToastUtil.centerToastBySdk(R.string.__res_0x7f11a0f8, 1);
                    LJ(reason);
                }
                LJIIJ(true);
            } else if (Intrinsics.areEqual(reason, EndReason.EMPTY_URL.INSTANCE)) {
                EndLogHelper.markEndRoomSync(this.l, 13);
                ToastUtil.centerToastBySdk(R.string.__res_0x7f11a110, 1);
                LJ(reason);
            } else if (Intrinsics.areEqual(reason, EndReason.PING_KICK_OUT.INSTANCE)) {
                EndLogHelper.markEndRoomSync(this.l, 14);
                ToastUtil.systemToast(LJFF(), R.string.__res_0x7f11a2fe, 1);
                this.c.LJ.LJ.setValue(bool);
                LJIIL(true, 14, reason);
                this.c.LJIIJJI(LiveRoomState.LIVE_FINISHED);
            } else if (!Intrinsics.areEqual(reason, EndReason.PING_LOST_FOCUS.INSTANCE) && !Intrinsics.areEqual(reason, EndReason.BACKGROUND_TIMEOUT.INSTANCE)) {
                if (Intrinsics.areEqual(reason, EndReason.MEDIA_END.INSTANCE)) {
                    EndLogHelper.markEndRoomSync(this.l, 16);
                    this.c.LJ.LJ.setValue(bool);
                    LJIIL(true, 16, reason);
                    this.c.LJIIJJI(LiveRoomState.LIVE_FINISHED);
                } else {
                    Object result = null;
                    if (Intrinsics.areEqual(reason, EndReason.USER_CLOSE.INSTANCE)) {
                        EndLogHelper.markEndRoomSync(this.l, 17);
                        if (C1423605ax.LIZIZ().isLogin()) {
                            IEnterRoomController iEnterRoomController = this.c.LJIIZILJ;
                            if (iEnterRoomController != null) {
                                result = iEnterRoomController.getResult();
                            }
                            if ((result instanceof C919820Zw1) && (c919820Zw1 = (C919820Zw1) result) != null && (room = c919820Zw1.LIZ) != null && (owner = room.getOwner()) != null && owner.isFollowing()) {
                                RxBus.LIZJ().LIZ(new UserCloseLiveEvent());
                            }
                        }
                        if (this.c.LIZIZ() == LiveRoomState.LIVE_FINISHED) {
                            z = true;
                        }
                        LJIIJ(z);
                        LJIIL(true, 17, reason);
                        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(LJFF());
                        if (C285200Azr.LIZ() && sharedPrefHelperLIZIZ.LJFF("live.pref.SHOW_ENTRANCE_GUIDE", 1) == 1) {
                            sharedPrefHelperLIZIZ.LJIIIZ(2, "live.pref.SHOW_ENTRANCE_GUIDE");
                            sharedPrefHelperLIZIZ.LIZ();
                        }
                        LJ(reason);
                    } else if (Intrinsics.areEqual(reason, EndReason.USER_KICK_OUT.INSTANCE)) {
                        EndLogHelper.markEndRoomSync(this.l, 18);
                        LJIIL(true, 18, reason);
                        ToastUtil.centerToastBySdk(R.string.__res_0x7f11a527, 1);
                        LJ(reason);
                    } else if (Intrinsics.areEqual(reason, EndReason.WATCHER_KIT_OUT.INSTANCE)) {
                        DataCenter dataCenter2 = this.c.LJI;
                        if (dataCenter2 != null && Intrinsics.areEqual(dataCenter2.get("DATA_PICTURE_MODE", (String) Boolean.FALSE), bool)) {
                            EndLogHelper.markEndRoomSync(this.l, 19);
                            LJ(reason);
                            if (LIVE_AUDIENCE_KICK_OUT_FILTER.INSTANCE.getValue().booleanValue() && (iMiddlewareHostAction3 = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)) != null) {
                                iMiddlewareHostAction3.handleFeedKickOut(this.c.LJIIL);
                                return;
                            }
                            return;
                        }
                        final HintKickedOutDialog hintKickedOutDialog = new HintKickedOutDialog(LJFF());
                        InterfaceC919800Zvz taskGraphV2 = getTaskGraphV2();
                        if (taskGraphV2 != null && !taskGraphV2.isDestroyed() && !hintKickedOutDialog.isShowing()) {
                            EndLogHelper.markEndRoomSync(this.l, 20);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(hintKickedOutDialog);
                        }
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "EndRoomTaskV1_endRoom");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0ZvT
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Activity activity;
                                if (hintKickedOutDialog.isShowing()) {
                                    Context context = this.c.LIZ;
                                    if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isDestroyed() && !activity.isFinishing()) {
                                        hintKickedOutDialog.dismiss();
                                    } else {
                                        return;
                                    }
                                }
                                this.LJ(reason);
                            }
                        }, 2500L);
                        if (LIVE_AUDIENCE_KICK_OUT_FILTER.INSTANCE.getValue().booleanValue() && (iMiddlewareHostAction2 = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)) != null) {
                            iMiddlewareHostAction2.handleFeedKickOut(this.c.LJIIL);
                        }
                    } else if (reason instanceof EndReason.BACK_TO_PREVIEW) {
                        AbstractC904960ZVj abstractC904960ZVj2 = this.c;
                        if (abstractC904960ZVj2 != null && abstractC904960ZVj2.LJJLIIIJL) {
                            LJIIL(true, 78, reason);
                            LJ(reason);
                        }
                    } else if (reason instanceof EndReason.LIVE_DISTRIBUTION_EXIT) {
                        LJIIL(true, 79, reason);
                    } else if (Intrinsics.areEqual(reason, EndReason.NEW_ROOM_CREATE.INSTANCE)) {
                        LJIIL(true, 80, reason);
                    } else if (!Intrinsics.areEqual(reason, EndReason.JUMP_TO_OTHER.INSTANCE) && !Intrinsics.areEqual(reason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE) && !Intrinsics.areEqual(reason, EndReason.FINAL_CLEANUP.INSTANCE)) {
                        if (Intrinsics.areEqual(reason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE)) {
                            EndLogHelper.markEndRoomSync(this.l, 22);
                            LJIIL(false, 22, reason);
                        } else if (Intrinsics.areEqual(reason, EndReason.SECRET_KICK_OUT.INSTANCE)) {
                            EndLogHelper.markEndRoomSync(this.l, 71);
                            LJIIL(true, 71, reason);
                            LJ(reason);
                        } else if (Intrinsics.areEqual(reason, EndReason.PAD_SPLIT_REPEAT.INSTANCE)) {
                            EndLogHelper.markEndRoomSync(this.l, 76);
                            LJIIL(true, 76, reason);
                            ToastUtil.centerToastBySdk(R.string.__res_0x7f11963e, 1);
                            LJ(reason);
                        } else if (Intrinsics.areEqual(reason, EndReason.FORCE_LOGIN_CANCEL.INSTANCE)) {
                            EndLogHelper.markEndRoomSync(this.l, 72);
                            LJIIL(true, 72, reason);
                            LJ(reason);
                        } else if (Intrinsics.areEqual(reason, EndReason.KICK_OUT_AFTER_LOGIN.INSTANCE)) {
                            EndLogHelper.markEndRoomSync(this.l, 73);
                            LJIIL(true, 73, null);
                            LJ(reason);
                        } else if (Intrinsics.areEqual(reason, EndReason.SLIDE_OUT.INSTANCE)) {
                            EndLogHelper.markEndRoomSync(this.l, 74);
                            LJIIL(true, 74, null);
                        } else if (Intrinsics.areEqual(reason, EndReason.DETAIL_SCROLL.INSTANCE)) {
                            EndLogHelper.markEndRoomSync(this.l, 75);
                            if (this.c.LJJLIIIJLJLI) {
                                LJIIL(false, 75, null);
                            } else {
                                LJIIL(true, 75, null);
                            }
                        }
                    } else {
                        EndLogHelper.markEndRoomSync(this.l, 21);
                        LJIIL(true, 21, reason);
                        AbstractC904960ZVj abstractC904960ZVj3 = this.c;
                        if (abstractC904960ZVj3 != null && abstractC904960ZVj3.LJJLIIIJL) {
                            LJ(reason);
                        }
                    }
                }
            }
        } else {
            EndLogHelper.markEndRoomSync(this.l, 1);
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("end room task ");
            sb.append(this.c.LJIIL);
            sb.append(", exit room");
            String strRelease = StringBuilderCache.release(sb);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LIZ("ttlive_room", strRelease);
            if (this.g) {
                ToastUtil.centerToastBySdk(prompt, 1);
            }
            this.g = false;
            LJ(reason);
        }
        if (this.c.LJJLIIIJJIZ && (iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)) != null) {
            iMiddlewareHostAction.handleEndRoomReasonEvent(new EndRoomReasonEvent(this.c.LJIIL, reason));
        }
    }

    public C919460ZvR(IRoomEngine engine, AbstractC904960ZVj session, RoomEngine$lifecycleObserver$1 lifecycleObserver) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(lifecycleObserver, "lifecycleObserver");
        this.b = engine;
        this.c = session;
        this.d = lifecycleObserver;
        this.g = true;
        this.l = new LinkedHashMap();
        this.f2692m = "";
        this.n = MapsKt__MapsKt.emptyMap();
    }

    public final void LJII(EndReason endReason, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        if (this.c.LJFF.getFromNotification()) {
            Map<String, Object> map = this.l;
            if (z2) {
                i3 = 5;
            } else {
                i3 = 8;
            }
            EndLogHelper.markEndRoomSync(map, i3);
            C078C c078c = this.c.LJJIIJZLJL;
            if (c078c != null && c078c.Yb()) {
                LJ(endReason);
            } else {
                ToastUtil.systemToast(LJFF(), R.string.__res_0x7f11a0f6);
                AbstractC904960ZVj abstractC904960ZVj = this.c;
                abstractC904960ZVj.LJ.LJIJ.setValue(abstractC904960ZVj.LJIILJJIL);
            }
        } else if (z) {
            if (z2) {
                i2 = 6;
            } else {
                i2 = 9;
            }
            EndLogHelper.markEndRoomSync(this.l, i2);
            this.c.LJ.LJ.setValue(Boolean.TRUE);
            LJIIL(true, i2, endReason);
            this.c.LJIIJJI(LiveRoomState.LIVE_FINISHED);
        } else {
            Map<String, Object> map2 = this.l;
            if (z2) {
                i = 7;
            } else {
                i = 10;
            }
            EndLogHelper.markEndRoomSync(map2, i);
            ToastUtil.systemToast(LJFF(), R.string.__res_0x7f11a0f8);
            LJ(endReason);
        }
        LJIIJ(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.android.livesdk.room.data.RoomError r10, com.bytedance.android.livesdk.room.data.EndReason r11, java.util.Map<java.lang.String, ? extends java.lang.Object> r12) {
        /*
            r9 = this;
            r7 = r10
            java.lang.String r0 = "reason"
            r8 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.bytedance.android.livesdk.log.LiveTraceLogger r3 = com.bytedance.android.livesdk.log.LiveTraceLogger.inst()
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "end room task "
            r2.append(r0)
            X.0ZVj r0 = r9.c
            long r0 = r0.LJIIL
            r2.append(r0)
            java.lang.String r0 = ", end reason "
            r2.append(r0)
            r2.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.getClass()
            java.lang.String r0 = "ttlive_room"
            X.AbstractC212611182c.LIZ(r0, r1)
            com.bytedance.android.livesdk.config.LIVE_ROOM_SLARDAR_EXTENSION r0 = com.bytedance.android.livesdk.config.LIVE_ROOM_SLARDAR_EXTENSION.INSTANCE
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Laf
            if (r7 == 0) goto Laf
            com.bytedance.android.livesdk.room.data.EndReason r0 = r7.LJ
            if (r0 != 0) goto L4a
            r7.LJ = r8
        L4a:
            java.util.Set r0 = r12.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L52:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Ld8
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.util.Set r1 = com.bytedance.android.livesdk.room.api.IRoomTaskKt.getKEYS_SOURCE()
            java.lang.Object r0 = r2.getKey()
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L52
            java.lang.Object r0 = r2.getKey()
            java.lang.String r0 = (java.lang.String) r0
        L72:
            r7.LJFF = r0
            r3 = 0
            if (r7 == 0) goto Laf
            java.lang.String r0 = r7.LJFF
            if (r0 == 0) goto Ld6
            int r1 = r0.length()
            r0 = 1
            if (r1 <= 0) goto Ld6
        L82:
            r2 = 0
            if (r0 == 0) goto Ld3
            java.lang.String r0 = r7.LJFF
            java.lang.Object r1 = r12.get(r0)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto Ld1
            java.lang.String r1 = (java.lang.String) r1
        L91:
            r7.LJI = r1
        L93:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r9.l
            java.lang.String r0 = "endRoom"
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto La9
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto La9
            int r3 = r1.intValue()
        La9:
            r7.LJII = r3
            java.lang.String r0 = r9.f2692m
            r7.LJIIIIZZ = r0
        Laf:
            com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver r1 = r9.d
            X.0ZVj r0 = r9.c
            long r2 = r0.LJIIL
            java.lang.String r4 = r0.LJIILJJIL
            com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo r0 = r0.LJFF
            boolean r5 = r0.getFromNotification()
            X.0ZVj r0 = r9.c
            com.bytedance.android.livesdkapi.depend.model.live.Room r6 = r0.LJI()
            if (r7 != 0) goto Lcd
            com.bytedance.android.livesdk.room.data.RoomError r7 = new com.bytedance.android.livesdk.room.data.RoomError
            r0 = -1
            r7.<init>(r0)
            r7.LJ = r8
        Lcd:
            r1.onRoomExitV2(r2, r4, r5, r6, r7, r8)
            return
        Ld1:
            r1 = r2
            goto L91
        Ld3:
            if (r7 == 0) goto Laf
            goto L93
        Ld6:
            r0 = 0
            goto L82
        Ld8:
            java.lang.String r0 = ""
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C919460ZvR.LJIIIIZZ(com.bytedance.android.livesdk.room.data.RoomError, com.bytedance.android.livesdk.room.data.EndReason, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(boolean r13, int r14, com.bytedance.android.livesdk.room.data.EndReason r15) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C919460ZvR.LJIIL(boolean, int, com.bytedance.android.livesdk.room.data.EndReason):void");
    }
}

package X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.message.LiveLocalLifeMessage;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342131GfQ extends AbstractC2340251GcO {
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final BehaviorSubject<IRoomState> f4898m;
    public boolean n;
    public C2342161GfT o;
    public Disposable p;

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onActivityCreated() {
        ILiveMergeRoomController.DefaultImpls.onActivityCreated(this);
        this.j = true;
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() {
        ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
        LJIIZILJ();
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroy() {
        ILiveMergeRoomController.DefaultImpls.onDestroy(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code =");
        sb.append(this.h);
        sb.append(" roomID=");
        sb.append(this.g);
        sb.append(" destoryed ");
        sb.append(LJIIIIZZ());
        ALogger.i("currentRoomState", StringBuilderCache.release(sb));
        LJIIZILJ();
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStart() {
        C2341021Gdd c2341021GddFl1;
        long roomId;
        ILiveMergeRoomController.DefaultImpls.onStart(this);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ.fl1()) != null && c2341021GddFl1.LJIIIZ) {
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
            InterfaceC1511230pJu interfaceC1511230pJu = (InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class);
            Room roomLIZJ = C2340481Gcl.LIZJ(c2341021GddFl1.LIZ);
            if (roomLIZJ != null) {
                roomId = roomLIZJ.getRoomId();
            } else {
                roomId = 0;
            }
            interfaceC1511230pJu.LIZLLL("update", roomId, "preview_re_check", null, c2341021GddFl1.LIZ, "");
            c2341021GddFl1.LJIIIZ = false;
        }
    }

    public final void LJIIZILJ() {
        C2341021Gdd c2341021GddFl1;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ.fl1()) != null) {
            c2341021GddFl1.LIZJ = false;
            c2341021GddFl1.LJIIIIZZ = null;
            ((ArrayList) c2341021GddFl1.LJI).clear();
            ((ArrayList) c2341021GddFl1.LJII).clear();
            c2341021GddFl1.LIZLLL = 0L;
            String str = c2341021GddFl1.LJFF;
            if (str != null) {
                C2340451Gci.LIZLLL(str);
            }
            String str2 = c2341021GddFl1.LJFF;
            if (str2 != null) {
                C2340451Gci.LIZLLL(str2);
            }
            c2341021GddFl1.LJFF = null;
        }
        this.l = false;
        Disposable disposable = this.p;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.p;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.p = null;
        }
        C2342161GfT c2342161GfT = this.o;
        if (c2342161GfT != null) {
            MsgCenter msgCenter = MsgCenter.a;
            MsgCenter.LJII(c2342161GfT.h);
            C2342861Ggb c2342861Ggb = c2342161GfT.g;
            c2342861Ggb.LIZIZ = null;
            c2342861Ggb.LJ = null;
            if (!(c2342861Ggb.LJII instanceof C2342891Gge)) {
                C2342161GfT c2342161GfT2 = c2342861Ggb.LIZ;
                c2342161GfT2.c.requestDismiss(c2342161GfT2);
            }
            c2342861Ggb.LJII = null;
            c2342861Ggb.LJIIIIZZ = null;
            c2342861Ggb.LJIIIZ = null;
            c2342861Ggb.LJIIJ = null;
            c2342861Ggb.LJIIJJI = null;
        }
        this.o = null;
        this.n = false;
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onWidgetLoadFinished() {
        C2341021Gdd c2341021GddFl1;
        C2341021Gdd c2341021GddFl12;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2341021Gdd c2341021GddFl13;
        C2343331GhM c2343331GhM;
        C2341321Ge7 c2341321Ge7;
        ILiveMergeRoomController.DefaultImpls.onWidgetLoadFinished(this);
        if (this.i && this.j && this.k) {
            LJIILLIIL();
            if (!LJI().isAnchor() && LJIIL() && LJIIJJI()) {
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.h);
                if ((liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.l) || this.n) {
                    return;
                }
                C2342161GfT c2342161GfT = new C2342161GfT(LJIIIZ(), LJIIJ(), this.f4898m, this.h);
                this.o = c2342161GfT;
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(c2342161GfT.a);
                if (liveLocalLifeViewModelLIZ3 != null && (c2341021GddFl12 = liveLocalLifeViewModelLIZ3.fl1()) != null && C2321321Fmx.LJI(c2341021GddFl12.LIZLLL, c2342161GfT.a) && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(c2342161GfT.a)) != null && (c2341021GddFl13 = liveLocalLifeViewModelLIZ.fl1()) != null && (c2343331GhM = c2341021GddFl13.LJIIIIZZ) != null && (c2341321Ge7 = c2343331GhM.LIZIZ) != null) {
                    c2342161GfT.g.LIZJ(c2341321Ge7, c2342161GfT.f);
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(c2342161GfT.a);
                if (liveLocalLifeViewModelLIZ4 != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ4.fl1()) != null) {
                    ((ArrayList) c2341021GddFl1.LJII).add(c2342161GfT);
                }
                this.n = true;
            }
        }
    }

    public final void LJIILLIIL() {
        int iIntValue;
        boolean z;
        C2341021Gdd c2341021GddFl1;
        C2341021Gdd c2341021GddFl12;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2341021Gdd c2341021GddFl13;
        C2343331GhM c2343331GhM;
        C2341021Gdd c2341021GddFl14;
        C2341021Gdd c2341021GddFl15;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2;
        C2341021Gdd c2341021GddFl16;
        C2343331GhM c2343331GhM2;
        Integer num;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code =");
        sb.append(this.h);
        sb.append(", loadGroupPurchaseCard, roomId=");
        sb.append(this.g);
        ALogger.i("currentRoomState", StringBuilderCache.release(sb));
        if (LJIIL() && LJIIJJI() && LJIIIIZZ() && !LJI().isAnchor() && !this.l) {
            try {
                num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "live_local_life_expound_card_refactor");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv682", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C2343171Gh6 c2343171Gh6 = new C2343171Gh6(LJIIIZ(), LJIIJ(), this.f4898m, this.h);
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(c2343171Gh6.d);
                if (liveLocalLifeViewModelLIZ3 != null && (c2341021GddFl15 = liveLocalLifeViewModelLIZ3.fl1()) != null && C2321321Fmx.LJI(c2341021GddFl15.LIZLLL, c2343171Gh6.d) && (liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(c2343171Gh6.d)) != null && (c2341021GddFl16 = liveLocalLifeViewModelLIZ2.fl1()) != null && (c2343331GhM2 = c2341021GddFl16.LJIIIIZZ) != null) {
                    c2343331GhM2.LJIIIZ = c2343171Gh6.g - c2343331GhM2.LJIIIIZZ;
                    c2343171Gh6.LJII(c2343331GhM2);
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(c2343171Gh6.d);
                if (liveLocalLifeViewModelLIZ4 != null && (c2341021GddFl14 = liveLocalLifeViewModelLIZ4.fl1()) != null) {
                    ((ArrayList) c2341021GddFl14.LJI).add(c2343171Gh6);
                }
                this.l = true;
                return;
            }
            C2342901Ggf c2342901Ggf = new C2342901Ggf(LJIIIZ(), LJIIJ(), this.f4898m, this.h);
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ5 = C1511300pK1.LIZ(c2342901Ggf.d);
            if (liveLocalLifeViewModelLIZ5 != null && (c2341021GddFl12 = liveLocalLifeViewModelLIZ5.fl1()) != null && C2321321Fmx.LJI(c2341021GddFl12.LIZLLL, c2342901Ggf.d) && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(c2342901Ggf.d)) != null && (c2341021GddFl13 = liveLocalLifeViewModelLIZ.fl1()) != null && (c2343331GhM = c2341021GddFl13.LJIIIIZZ) != null) {
                c2342901Ggf.LJIJJ(0, c2343331GhM.LIZ, c2343331GhM.LIZIZ, c2343331GhM);
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ6 = C1511300pK1.LIZ(c2342901Ggf.d);
            if (liveLocalLifeViewModelLIZ6 != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ6.fl1()) != null) {
                ((ArrayList) c2341021GddFl1.LJI).add(c2342901Ggf);
            }
            this.l = true;
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onContextAttached(context);
        this.k = true;
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJFF(IRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.LJFF(state);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code =");
        sb.append(this.h);
        sb.append(", onRoomStatusChanged, roomId=");
        sb.append(this.g);
        ALogger.i("currentRoomState", StringBuilderCache.release(sb));
        this.i = true;
        this.f4898m.onNext(state);
    }

    public final int LJIILL(String str) {
        LiveData factor$default;
        Integer num;
        Integer num2 = 0;
        if (Intrinsics.areEqual(str, "draw")) {
            return 0;
        }
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_life_card_load_delay_strategy", num2, false, false, 12, null)) != null && (num = (Integer) factor$default.getValue()) != null) {
            num2 = num;
        }
        return num2.intValue();
    }

    @Override // X.AbstractC2340251GcO
    public final void LJIILIIL(LiveLocalLifeMessage message) {
        List<String> listLIZIZ;
        List<String> listLIZIZ2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2341021Gdd c2341021GddFl1;
        C967860bBV c967860bBVLJI;
        List<LiveGoodsShelvesCard> listLIZ;
        C2341021Gdd c2341021GddFl12;
        Intrinsics.checkNotNullParameter(message, "message");
        int i = message.type;
        int i2 = 1;
        int i3 = 0;
        if (i != 3) {
            if (i == 101) {
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.h);
                if (liveLocalLifeViewModelLIZ2 != null && (c2341021GddFl12 = liveLocalLifeViewModelLIZ2.fl1()) != null && c2341021GddFl12.LIZIZ()) {
                    i3 = 2;
                }
                C2341851Gey c2341851Gey = message.messageBody;
                if (c2341851Gey != null && (c967860bBVLJI = c2341851Gey.LJI()) != null && (listLIZ = c967860bBVLJI.LIZ()) != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        LJIILJJIL(i3, ((LiveGoodsShelvesCard) it.next()).getCardId());
                    }
                    return;
                }
                return;
            }
            return;
        }
        C2341851Gey c2341851Gey2 = message.messageBody;
        if (c2341851Gey2 != null && (listLIZIZ = c2341851Gey2.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
            if (4 != message.getUpdateType() || (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h)) == null || (c2341021GddFl1 = liveLocalLifeViewModelLIZ.fl1()) == null || !c2341021GddFl1.LIZIZ()) {
                i2 = 0;
            }
            C2341851Gey c2341851Gey3 = message.messageBody;
            if (c2341851Gey3 != null && (listLIZIZ2 = c2341851Gey3.LIZIZ()) != null) {
                Iterator<T> it2 = listLIZIZ2.iterator();
                while (it2.hasNext()) {
                    LJIILJJIL(i2, (String) it2.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0098  */
    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSpecificWidgetLoadFinished(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "widgetClassName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController.DefaultImpls.onSpecificWidgetLoadFinished(r7, r8)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "code ="
            r1.append(r0)
            java.lang.String r0 = r7.h
            r1.append(r0)
            java.lang.String r0 = "  roomID="
            r1.append(r0)
            java.lang.String r0 = r7.g
            r1.append(r0)
            java.lang.String r0 = " onSpecificWidgetLoadFinished "
            r1.append(r0)
            boolean r0 = r7.LJIIIIZZ()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "currentRoomState"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            java.lang.String r0 = r7.h
            com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r0 = X.C1511300pK1.LIZ(r0)
            if (r0 == 0) goto L47
            com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo r0 = r0.il1()
            java.lang.String r5 = r0.getActionType()
            if (r5 != 0) goto L49
        L47:
            java.lang.String r5 = ""
        L49:
            java.lang.String r0 = "3"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto Lc6
            com.bytedance.android.livesdkapi.service.ILiveService r2 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            r6 = 0
            r4 = 0
            if (r2 == 0) goto Lc6
            java.lang.String r1 = "live_local_life_card_enable"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object r1 = r2.getLiveSettingValue(r1, r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r3 = 1
            if (r1 == 0) goto Lc6
            int r0 = r1.intValue()
            if (r0 == r3) goto L75
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto Lc6
        L75:
            java.lang.String r2 = "local_life_sdk_card_preload"
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L8c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r0 = com.bytedance.locallife.live.util.LiveLifeSaaSUtil.LJII(r1, r0, r2)     // Catch: java.lang.Throwable -> L8c
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L8c
            if (r0 == 0) goto L98
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L8c
            if (r3 != r0) goto L98
            goto La6
        L8c:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.l.ex.liv653"
            java.lang.String r2 = "gva"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L98:
            int r0 = r7.LJIILL(r6)
            if (r0 > 0) goto La6
            java.lang.String r0 = "draw"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Lc6
        La6:
            int r0 = r7.LJIILL(r5)
            long r1 = (long) r0
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            io.reactivex.Single r1 = io.reactivex.Single.timer(r1, r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Single r2 = r1.observeOn(r0)
            Y.AConsumerS138S0100000_51 r1 = new Y.AConsumerS138S0100000_51
            r0 = 31
            r1.<init>(r7, r0)
            io.reactivex.disposables.Disposable r0 = r2.subscribe(r1)
            r7.p = r0
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2342131GfQ.onSpecificWidgetLoadFinished(java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2342131GfQ(String roomId, String uniqueKey) {
        super(roomId, uniqueKey);
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        BehaviorSubject<IRoomState> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create<IRoomState>()");
        this.f4898m = behaviorSubjectCreate;
    }

    public final void LJIILJJIL(int i, String str) {
        String str2;
        long roomId;
        C2341021Gdd c2341021GddFl1;
        C2343331GhM c2343331GhM;
        C2341321Ge7 c2341321Ge7;
        C2343141Gh3 c2343141Gh3LIZ;
        C2341021Gdd c2341021GddFl12;
        boolean z = false;
        if (str != null && str.length() != 0) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
            if (liveLocalLifeViewModelLIZ != null && (c2341021GddFl12 = liveLocalLifeViewModelLIZ.fl1()) != null && !c2341021GddFl12.LIZJ) {
                z = true;
            }
            String strLJI = null;
            if (z) {
                if (i != 1) {
                    if (i != 2) {
                        return;
                    } else {
                        str2 = "only_update_sticker_for_user";
                    }
                } else {
                    str2 = "only_update_sticker_for_attr";
                }
            } else {
                str2 = null;
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.h);
            if (liveLocalLifeViewModelLIZ2 != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ2.fl1()) != null && (c2343331GhM = c2341021GddFl1.LJIIIIZZ) != null && (c2341321Ge7 = c2343331GhM.LIZIZ) != null && (c2343141Gh3LIZ = c2341321Ge7.LIZ()) != null) {
                strLJI = c2343141Gh3LIZ.LJI();
            }
            if (!Intrinsics.areEqual(str, strLJI)) {
                return;
            }
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
            InterfaceC1511230pJu interfaceC1511230pJu = (InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class);
            Room roomLIZJ = C2340481Gcl.LIZJ(this.h);
            if (roomLIZJ != null) {
                roomId = roomLIZJ.getRoomId();
            } else {
                roomId = 0;
            }
            interfaceC1511230pJu.LIZLLL("update", roomId, str2, null, this.h, "");
        }
    }
}

package X;

import Y.AConsumerS138S0100000_51;
import android.content.Context;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.message.LiveLocalLifeMessage;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveService;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342141GfR extends AbstractC2340261GcP {
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final BehaviorSubject<IRoomState> f4899m;
    public boolean n;
    public C2342171GfU o;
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
        C2341011Gdc c2341011GdcFl1;
        long roomId;
        ILiveMergeRoomController.DefaultImpls.onStart(this);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ.fl1()) != null && c2341011GdcFl1.LJIIIZ) {
            IPoiLiveService iPoiLiveServiceLJIL = PoiLiveServiceDelegate.LJIL();
            Room roomLIZLLL = LiveLocalLifeUtil.LIZLLL(c2341011GdcFl1.LIZ);
            if (roomLIZLLL != null) {
                roomId = roomLIZLLL.getRoomId();
            } else {
                roomId = 0;
            }
            iPoiLiveServiceLJIL.LIZLLL("update", roomId, "preview_re_check", null, c2341011GdcFl1.LIZ, "");
            c2341011GdcFl1.LJIIIZ = false;
        }
    }

    public final void LJIIZILJ() {
        C2341011Gdc c2341011GdcFl1;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ.fl1()) != null) {
            c2341011GdcFl1.LIZJ = false;
            c2341011GdcFl1.LJIIIIZZ = null;
            ((ArrayList) c2341011GdcFl1.LJI).clear();
            ((ArrayList) c2341011GdcFl1.LJII).clear();
            c2341011GdcFl1.LIZLLL = 0L;
            String str = c2341011GdcFl1.LJFF;
            if (str != null) {
                C2340441Gch.LIZLLL(str);
            }
            String str2 = c2341011GdcFl1.LJFF;
            if (str2 != null) {
                C2340441Gch.LIZLLL(str2);
            }
            c2341011GdcFl1.LJFF = null;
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
        C2342171GfU c2342171GfU = this.o;
        if (c2342171GfU != null) {
            MsgCenter msgCenter = MsgCenter.a;
            MsgCenter.LJII(c2342171GfU.h);
            C2342871Ggc c2342871Ggc = c2342171GfU.g;
            c2342871Ggc.LIZIZ = null;
            c2342871Ggc.LJ = null;
            if (!(c2342871Ggc.LJII instanceof C2342881Ggd)) {
                C2342171GfU c2342171GfU2 = c2342871Ggc.LIZ;
                c2342171GfU2.c.requestDismiss(c2342171GfU2);
            }
            c2342871Ggc.LJII = null;
            c2342871Ggc.LJIIIIZZ = null;
            c2342871Ggc.LJIIIZ = null;
            c2342871Ggc.LJIIJ = null;
            c2342871Ggc.LJIIJJI = null;
        }
        this.o = null;
        this.n = false;
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onWidgetLoadFinished() {
        C2341011Gdc c2341011GdcFl1;
        C2341011Gdc c2341011GdcFl12;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2341011Gdc c2341011GdcFl13;
        C2343341GhN c2343341GhN;
        C2341331Ge8 c2341331Ge8;
        ILiveMergeRoomController.DefaultImpls.onWidgetLoadFinished(this);
        if (this.i && this.j && this.k) {
            LJIILLIIL();
            if (!LJI().isAnchor() && LJIIL() && LJIIJJI()) {
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.h);
                if ((liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.l) || this.n) {
                    return;
                }
                C2342171GfU c2342171GfU = new C2342171GfU(LJIIIZ(), LJIIJ(), this.f4899m, this.h);
                this.o = c2342171GfU;
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(c2342171GfU.a);
                if (liveLocalLifeViewModelLIZ3 != null && (c2341011GdcFl12 = liveLocalLifeViewModelLIZ3.fl1()) != null && C1FZO.LJI(c2341011GdcFl12.LIZLLL, c2342171GfU.a) && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(c2342171GfU.a)) != null && (c2341011GdcFl13 = liveLocalLifeViewModelLIZ.fl1()) != null && (c2343341GhN = c2341011GdcFl13.LJIIIIZZ) != null && (c2341331Ge8 = c2343341GhN.LIZIZ) != null) {
                    c2342171GfU.g.LIZJ(c2341331Ge8, c2342171GfU.f);
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(c2342171GfU.a);
                if (liveLocalLifeViewModelLIZ4 != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ4.fl1()) != null) {
                    ((ArrayList) c2341011GdcFl1.LJII).add(c2342171GfU);
                }
                this.n = true;
            }
        }
    }

    public final void LJIILLIIL() {
        boolean z;
        C2341011Gdc c2341011GdcFl1;
        C2341011Gdc c2341011GdcFl12;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2341011Gdc c2341011GdcFl13;
        C2343341GhN c2343341GhN;
        C2341011Gdc c2341011GdcFl14;
        C2341011Gdc c2341011GdcFl15;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2;
        C2341011Gdc c2341011GdcFl16;
        C2343341GhN c2343341GhN2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code =");
        sb.append(this.h);
        sb.append(", loadGroupPurchaseCard, roomId=");
        sb.append(this.g);
        ALogger.i("currentRoomState", StringBuilderCache.release(sb));
        if (LJIIL() && LJIIJJI() && LJIIIIZZ() && !LJI().isAnchor() && !this.l) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv682", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (ABManager.getInstance().getIntValue(true, "live_local_life_expound_card_refactor", 31744, 0) != 1) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                C2343181Gh7 c2343181Gh7 = new C2343181Gh7(LJIIIZ(), LJIIJ(), this.f4899m, this.h);
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(c2343181Gh7.d);
                if (liveLocalLifeViewModelLIZ3 != null && (c2341011GdcFl15 = liveLocalLifeViewModelLIZ3.fl1()) != null && C1FZO.LJI(c2341011GdcFl15.LIZLLL, c2343181Gh7.d) && (liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(c2343181Gh7.d)) != null && (c2341011GdcFl16 = liveLocalLifeViewModelLIZ2.fl1()) != null && (c2343341GhN2 = c2341011GdcFl16.LJIIIIZZ) != null) {
                    c2343341GhN2.LJIIIZ = c2343181Gh7.g - c2343341GhN2.LJIIIIZZ;
                    c2343181Gh7.LJII(c2343341GhN2);
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(c2343181Gh7.d);
                if (liveLocalLifeViewModelLIZ4 != null && (c2341011GdcFl14 = liveLocalLifeViewModelLIZ4.fl1()) != null) {
                    ((ArrayList) c2341011GdcFl14.LJI).add(c2343181Gh7);
                }
                this.l = true;
                return;
            }
            C2342911Ggg c2342911Ggg = new C2342911Ggg(LJIIIZ(), LJIIJ(), this.f4899m, this.h);
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ5 = C857530Xdk.LIZ(c2342911Ggg.d);
            if (liveLocalLifeViewModelLIZ5 != null && (c2341011GdcFl12 = liveLocalLifeViewModelLIZ5.fl1()) != null && C1FZO.LJI(c2341011GdcFl12.LIZLLL, c2342911Ggg.d) && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(c2342911Ggg.d)) != null && (c2341011GdcFl13 = liveLocalLifeViewModelLIZ.fl1()) != null && (c2343341GhN = c2341011GdcFl13.LJIIIIZZ) != null) {
                c2342911Ggg.LJIJJ(0, c2343341GhN.LIZ, c2343341GhN.LIZIZ, c2343341GhN);
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ6 = C857530Xdk.LIZ(c2342911Ggg.d);
            if (liveLocalLifeViewModelLIZ6 != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ6.fl1()) != null) {
                ((ArrayList) c2341011GdcFl1.LJI).add(c2342911Ggg);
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
        this.f4899m.onNext(state);
    }

    public final int LJIILL(String str) {
        IStrategyService iStrategyService;
        LiveData factor$default;
        Integer num;
        if (Intrinsics.areEqual(str, "draw") || (iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class)) == null || (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_life_card_load_delay_strategy", 0, false, false, 12, null)) == null || (num = (Integer) factor$default.getValue()) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // X.AbstractC2340261GcP
    public final void LJIILIIL(LiveLocalLifeMessage message) {
        List<String> listLIZIZ;
        List<String> listLIZIZ2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2341011Gdc c2341011GdcFl1;
        C967870bBW c967870bBWLJI;
        List<LiveGoodsShelvesCard> listLIZ;
        C2341011Gdc c2341011GdcFl12;
        Intrinsics.checkNotNullParameter(message, "message");
        int i = message.type;
        int i2 = 1;
        int i3 = 0;
        if (i != 3) {
            if (i == 101) {
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.h);
                if (liveLocalLifeViewModelLIZ2 != null && (c2341011GdcFl12 = liveLocalLifeViewModelLIZ2.fl1()) != null && c2341011GdcFl12.LIZIZ()) {
                    i3 = 2;
                }
                C2341861Gez c2341861Gez = message.messageBody;
                if (c2341861Gez != null && (c967870bBWLJI = c2341861Gez.LJI()) != null && (listLIZ = c967870bBWLJI.LIZ()) != null) {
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
        C2341861Gez c2341861Gez2 = message.messageBody;
        if (c2341861Gez2 != null && (listLIZIZ = c2341861Gez2.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
            if (4 != message.getUpdateType() || (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h)) == null || (c2341011GdcFl1 = liveLocalLifeViewModelLIZ.fl1()) == null || !c2341011GdcFl1.LIZIZ()) {
                i2 = 0;
            }
            C2341861Gez c2341861Gez3 = message.messageBody;
            if (c2341861Gez3 != null && (listLIZIZ2 = c2341861Gez3.LIZIZ()) != null) {
                Iterator<T> it2 = listLIZIZ2.iterator();
                while (it2.hasNext()) {
                    LJIILJJIL(i2, (String) it2.next());
                }
            }
        }
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificWidgetLoadFinished(String widgetClassName) {
        String actionType;
        ILiveService liveService;
        Integer num;
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        ILiveMergeRoomController.DefaultImpls.onSpecificWidgetLoadFinished(this, widgetClassName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code =");
        sb.append(this.h);
        sb.append("  roomID=");
        sb.append(this.g);
        sb.append(" onSpecificWidgetLoadFinished ");
        sb.append(LJIIIIZZ());
        ALogger.i("currentRoomState", StringBuilderCache.release(sb));
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ == null || (actionType = liveLocalLifeViewModelLIZ.il1().getActionType()) == null) {
            actionType = "";
        }
        if (Intrinsics.areEqual(widgetClassName, "3") && (liveService = TTLiveService.getLiveService()) != null && (num = (Integer) liveService.getLiveSettingValue("live_local_life_card_enable", 0)) != null) {
            if (num.intValue() == 1 || num.intValue() == 2) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv653", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (1 != ABManager.getInstance().getIntValue(true, "local_life_sdk_card_preload", 31744, 0)) {
                    if (LJIILL(null) <= 0 && !Intrinsics.areEqual(actionType, "draw")) {
                        return;
                    }
                }
                this.p = Single.timer(LJIILL(actionType), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 209), 36));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2342141GfR(String roomId, String uniqueKey) {
        super(roomId, uniqueKey);
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        BehaviorSubject<IRoomState> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.f4899m = behaviorSubjectCreate;
    }

    public final void LJIILJJIL(int i, String str) {
        String str2;
        long roomId;
        C2341011Gdc c2341011GdcFl1;
        C2343341GhN c2343341GhN;
        C2341331Ge8 c2341331Ge8;
        C2343151Gh4 c2343151Gh4LIZ;
        C2341011Gdc c2341011GdcFl12;
        boolean z = false;
        if (str != null && str.length() != 0) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
            if (liveLocalLifeViewModelLIZ != null && (c2341011GdcFl12 = liveLocalLifeViewModelLIZ.fl1()) != null && !c2341011GdcFl12.LIZJ) {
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
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.h);
            if (liveLocalLifeViewModelLIZ2 != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ2.fl1()) != null && (c2343341GhN = c2341011GdcFl1.LJIIIIZZ) != null && (c2341331Ge8 = c2343341GhN.LIZIZ) != null && (c2343151Gh4LIZ = c2341331Ge8.LIZ()) != null) {
                strLJI = c2343151Gh4LIZ.LJI();
            }
            if (!Intrinsics.areEqual(str, strLJI)) {
                return;
            }
            IPoiLiveService iPoiLiveServiceLJIL = PoiLiveServiceDelegate.LJIL();
            Room roomLIZLLL = LiveLocalLifeUtil.LIZLLL(this.h);
            if (roomLIZLLL != null) {
                roomId = roomLIZLLL.getRoomId();
            } else {
                roomId = 0;
            }
            iPoiLiveServiceLJIL.LIZLLL("update", roomId, str2, null, this.h, "");
        }
    }
}

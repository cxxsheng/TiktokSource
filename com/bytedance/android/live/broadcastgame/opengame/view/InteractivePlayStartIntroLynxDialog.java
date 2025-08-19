package com.bytedance.android.live.broadcastgame.opengame.view;

import X.AbstractC1443570nYm;
import X.C1428370nAG;
import X.C1462970o44;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1464290o6C;
import X.C1464310o6E;
import X.C1464330o6G;
import X.C1464350o6I;
import X.C1464380o6L;
import X.C1464610o6i;
import X.C1465090o7U;
import X.C1465660o8P;
import X.C1467060oAf;
import X.C1929407aL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1464390o6M;
import X.InterfaceC1464760o6x;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.GameCastStrategy;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.StartInteractivePlayEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class InteractivePlayStartIntroLynxDialog {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final /* synthetic */ C1428370nAG LIZ;
    public final Context LIZIZ;
    public final DataCenter LIZJ;
    public final C1463530o4y LIZLLL;
    public final InterfaceC1464760o6x LJ;
    public final CompositeDisposable LJFF;
    public HybridDialog LJI;
    public boolean LJII;
    public InterfaceC1464390o6M LJIIIIZZ;

    public static String LIZIZ() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        String str;
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462970o44LIZ.f3372O.LIZ(c1462970o44LIZ, C1462970o44.Q[26])) != null && (str = (String) interfaceC1162304Zu.getValue()) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1768820280) {
                if (iHashCode != -1659249440) {
                    if (iHashCode == -906336856 && str.equals("search")) {
                        return "function_panel_search";
                    }
                    return "";
                }
                if (str.equals("use_recently")) {
                    return "function_panel_recently";
                }
                return "";
            }
            if (str.equals("game_tab")) {
                return "function_panel_barrage";
            }
            return "";
        }
        return "";
    }

    public final void LJ(C1464330o6G authCallback) {
        Intrinsics.checkNotNullParameter(authCallback, "authCallback");
        LJFF(AFLambdaS328S0000000_30.get$arr$(233), authCallback);
    }

    public static String LIZ(String str) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMl1;
        if (str != null) {
            String str2 = "";
            try {
                int i = JSONObjectProtectorUtils.getInt(LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str), "default_status");
                boolean z = true;
                if (i == 1) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "2";
                    if (i != 1) {
                        z = false;
                    }
                }
                C1462970o44.P.getClass();
                C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
                if (c1462970o44LIZ != null && (interfaceC1162204ZtMl1 = c1462970o44LIZ.ml1()) != null) {
                    interfaceC1162204ZtMl1.setValue(Boolean.valueOf(z));
                    return str2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.v.int46", "gexp13carcon", "java/lang/Exception", ProfileManager.VERSION);
            }
            return str2;
        }
        return "0";
    }

    public final void LIZJ(HybridDialog hybridDialog) {
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Observable observableObserveOn;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<C1465090o7U> interfaceC1162704ZyEl1;
        Observable<AbstractC1443570nYm<C1465090o7U>> observableOnValueChanged2;
        Observable<AbstractC1443570nYm<C1465090o7U>> observableObserveOn2;
        Disposable disposableSubscribe2;
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162704ZyEl1 = interactGameContextLIZJ.el1()) != null && (observableOnValueChanged2 = interfaceC1162704ZyEl1.onValueChanged()) != null && (observableObserveOn2 = observableOnValueChanged2.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe2 = observableObserveOn2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, hybridDialog, 73), 299))) != null) {
            this.LIZ.LIZ(disposableSubscribe2);
        }
        InteractGameContext interactGameContextLIZJ2 = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ2 != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) interactGameContextLIZJ2.f.LIZ(interactGameContextLIZJ2, InteractGameContext.p[4])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, hybridDialog, 74), 299))) != null) {
            this.LIZ.LIZ(disposableSubscribe);
        }
    }

    public final void onEvent(StartInteractivePlayEvent startInteractivePlayEvent) {
        String strLJJI;
        String str;
        boolean z;
        boolean z2;
        long jLJIILL;
        boolean z3;
        String strLIZIZ;
        XplayScene xplayScene;
        boolean z4;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMl1;
        boolean z5 = true;
        GameCastStrategy gameCastStrategyLIZ = C1464350o6I.LIZ(this.LIZJ, true);
        C1464280o6B c1464280o6BLIZ = this.LIZLLL.LIZ();
        String str2 = "";
        if (c1464280o6BLIZ == null || (strLJJI = c1464280o6BLIZ.LJJI()) == null) {
            strLJJI = "";
        }
        if (this.LIZLLL.c.isEmpty()) {
            str = "";
        } else {
            str = this.LIZLLL.c.get(0);
        }
        if (gameCastStrategyLIZ != GameCastStrategy.NONE && Intrinsics.areEqual(startInteractivePlayEvent.isCastScreenChecked(), "true")) {
            z = true;
        } else {
            z = false;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.isTalkRoomLoaded() && C1467060oAf.LJI(this.LIZLLL.LIZ())) {
            z2 = false;
        } else {
            z2 = true;
        }
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162204ZtMl1 = c1462970o44LIZ.ml1()) != null) {
            interfaceC1162204ZtMl1.setValue(Boolean.valueOf(Intrinsics.areEqual(startInteractivePlayEvent.isExplainCardChecked(), "true")));
        }
        if (C1467060oAf.LJI(this.LIZLLL.LIZ())) {
            C1464380o6L c1464380o6L = new C1464380o6L();
            String str3 = startInteractivePlayEvent.LIZLLL;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c1464380o6L.LIZ = str3;
            String str4 = startInteractivePlayEvent.LJ;
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            c1464380o6L.LIZIZ = str4;
            Context context = this.LIZIZ;
            long roomId = DataCenterExtensionsKt.room(this.LIZJ).getRoomId();
            String anchorId = DataCenterExtensionsKt.room(this.LIZJ).getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(this.LIZJ, false);
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 != null && iInteractService2.isTalkRoomLoaded()) {
                xplayScene = XplayScene.TalkRoom;
            } else {
                xplayScene = XplayScene.Video;
            }
            C1464310o6E c1464310o6ELIZ = C1464290o6C.LIZ(this.LIZLLL);
            DataCenter dataCenter = this.LIZJ;
            IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService3 != null && iInteractService3.isTalkRoomLoaded()) {
                z4 = true;
            } else {
                z4 = false;
            }
            C1465660o8P.LIZIZ.LJFF(new C1464610o6i(context, roomId, anchorId, zIsAnchor, currentUserIdStr, xplayScene, null, c1464310o6ELIZ, dataCenter, null, c1464380o6L, z4, 576));
        } else {
            InterfaceC1464760o6x interfaceC1464760o6x = this.LJ;
            C1464280o6B c1464280o6BLIZ2 = this.LIZLLL.LIZ();
            if (c1464280o6BLIZ2 != null) {
                jLJIILL = c1464280o6BLIZ2.LJIILL();
            } else {
                jLJIILL = 0;
            }
            C1464280o6B c1464280o6BLIZ3 = this.LIZLLL.LIZ();
            if (c1464280o6BLIZ3 != null && (strLIZIZ = c1464280o6BLIZ3.LIZIZ()) != null) {
                str2 = strLIZIZ;
            }
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("game", this.LIZLLL);
            pairArr[1] = TuplesKt.to("OPEN_APP_ICON_URL", str);
            if (gameCastStrategyLIZ == GameCastStrategy.VIDEO_SINGLE) {
                z3 = true;
            } else {
                z3 = false;
            }
            pairArr[2] = TuplesKt.to("is_support_single_game_cast", Boolean.valueOf(z3));
            pairArr[3] = TuplesKt.to("auto_cast_game", Boolean.valueOf(z));
            pairArr[4] = TuplesKt.to("listener", this.LIZLLL.o);
            interfaceC1464760o6x.LJIIIZ(jLJIILL, str2, strLJJI, MapsKt__MapsKt.mutableMapOf(pairArr), false, z2);
        }
        InterfaceC1464390o6M interfaceC1464390o6M = this.LJIIIIZZ;
        if (interfaceC1464390o6M != null && startInteractivePlayEvent.isAuthorized() != null) {
            Integer numIsAuthorized = startInteractivePlayEvent.isAuthorized();
            if (numIsAuthorized == null || numIsAuthorized.intValue() != 1) {
                z5 = false;
            }
            interfaceC1464390o6M.LIZ(z5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final kotlin.jvm.functions.Function0 r13, final X.C1464330o6G r14) {
        /*
            Method dump skipped, instructions count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.view.InteractivePlayStartIntroLynxDialog.LJFF(kotlin.jvm.functions.Function0, X.0o6G):void");
    }

    public static void LIZLLL(HybridDialog hybridDialog, int i, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", "InteractivePlayLaunchProgress");
        jSONObject.put("launch_status", i);
        if (str != null) {
            jSONObject.put("error_msg", str);
        }
        hybridDialog.sendJsEvent("H5_webcastNotification", jSONObject);
    }

    public InteractivePlayStartIntroLynxDialog(Context context, C1463530o4y gameItem, InterfaceC1464760o6x gameManager, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(gameItem, "gameItem");
        Intrinsics.checkNotNullParameter(gameManager, "gameManager");
        this.LIZ = new C1428370nAG();
        this.LIZIZ = context;
        this.LIZJ = dataCenter;
        this.LIZLLL = gameItem;
        this.LJ = gameManager;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJFF = compositeDisposable;
        compositeDisposable.add(RxBus.LIZJ().LIZIZ(StartInteractivePlayEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 661), 299)));
    }
}

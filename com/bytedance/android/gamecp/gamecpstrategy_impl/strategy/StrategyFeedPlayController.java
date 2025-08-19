package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy;

import X.AnonymousClass1208;
import X.C12CK;
import X.C1302860jtp;
import X.C19596811f1;
import X.C19608011gp;
import X.C19705111wU;
import X.C19706811wl;
import X.C19708111wy;
import X.C19759412Cn;
import X.InterfaceC19710211xJ;
import X.InterfaceC19710911xQ;
import X.InterfaceC19717711yW;
import X.InterfaceC20233513zW;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.api.GamePromoteStrategyApi;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GetGameFeedResponse;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor.StrategyMonitor;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor.StrategyMonitorConstants$EventScene;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLiveService;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS25S0300100_39;
import kotlin.jvm.internal.ALambdaS46S0200100_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class StrategyFeedPlayController implements InterfaceC19717711yW, InterfaceC20233513zW {
    public final String LIZ;
    public final int LIZIZ;
    public final IFeedPlayerController LIZJ;
    public C19708111wy LIZLLL;
    public String LJ;
    public CompositeDisposable LJFF;
    public Disposable LJI;
    public final ArrayList<String> LJII;
    public GameFeedTabInfo LJIIIIZZ;
    public C19706811wl LJIIIZ;
    public final CompositeDisposable LJIIJ;
    public InterfaceC19710911xQ LJIIJJI;
    public long LJIIL;

    @Override // X.InterfaceC19717711yW
    public final boolean hasMore() {
        Boolean bool;
        Boolean bool2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasMore =  ");
        C19708111wy c19708111wy = this.LIZLLL;
        if (c19708111wy != null) {
            bool = c19708111wy.LJ;
        } else {
            bool = null;
        }
        sb.append(bool);
        sb.append("  ");
        GameCPLogger.LIZJ("StrategyFeedPlayController", StringBuilderCache.release(sb));
        C19708111wy c19708111wy2 = this.LIZLLL;
        if (c19708111wy2 != null && (bool2 = c19708111wy2.LJ) != null) {
            return bool2.booleanValue();
        }
        return false;
    }

    public final void LJFF() {
        ArrayList<InterfaceC19710211xJ> arrayList;
        C19706811wl c19706811wl;
        C19706811wl c19706811wl2;
        C19706811wl c19706811wl3;
        C19706811wl c19706811wl4;
        C19706811wl c19706811wl5 = this.LJIIIZ;
        if (c19706811wl5 == null) {
            return;
        }
        C19708111wy c19708111wy = this.LIZLLL;
        if (c19708111wy != null) {
            arrayList = c19708111wy.LIZIZ;
        } else {
            arrayList = null;
        }
        InterfaceC19710211xJ interfaceC19710211xJLJI = LJI(c19706811wl5.LIZ, arrayList);
        if (interfaceC19710211xJLJI != null) {
            C19706811wl c19706811wl6 = this.LJIIIZ;
            if (c19706811wl6 != null) {
                int iLIZJ = interfaceC19710211xJLJI.LIZJ();
                Integer num = c19706811wl6.LIZIZ;
                if (num != null && iLIZJ == num.intValue() && (c19706811wl = this.LJIIIZ) != null) {
                    long diggCount = interfaceC19710211xJLJI.getDiggCount();
                    Long l = c19706811wl.LIZJ;
                    if (l != null && diggCount == l.longValue() && (c19706811wl2 = this.LJIIIZ) != null) {
                        long commentCount = interfaceC19710211xJLJI.getCommentCount();
                        Long l2 = c19706811wl2.LIZLLL;
                        if (l2 != null && commentCount == l2.longValue() && (c19706811wl3 = this.LJIIIZ) != null) {
                            int collectState = interfaceC19710211xJLJI.getCollectState();
                            Integer num2 = c19706811wl3.LJ;
                            if (num2 != null && collectState == num2.intValue() && (c19706811wl4 = this.LJIIIZ) != null) {
                                long jLIZIZ = interfaceC19710211xJLJI.LIZIZ();
                                Long l3 = c19706811wl4.LJFF;
                                if (l3 != null && jLIZIZ == l3.longValue()) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            InterfaceC19710911xQ interfaceC19710911xQ = this.LJIIJJI;
            if (interfaceC19710911xQ == null) {
                return;
            }
            interfaceC19710911xQ.LIZJ(new C19706811wl(Long.valueOf(interfaceC19710211xJLJI.getDiggCount()), interfaceC19710211xJLJI.getAid(), Long.valueOf(interfaceC19710211xJLJI.getCommentCount()), Long.valueOf(interfaceC19710211xJLJI.LIZIZ()), Integer.valueOf(interfaceC19710211xJLJI.LIZJ()), Integer.valueOf(interfaceC19710211xJLJI.getCollectState())));
        }
    }

    public static boolean LJ(Activity activity) {
        List<String> listLIZ;
        if (activity == null) {
            return false;
        }
        String name = activity.getClass().getName();
        if (name.length() != 0 && (listLIZ = new SettingKey<C1302860jtp>() { // from class: X.11xZ
            {
                new C1302860jtp();
                new C1302860jtp();
            }
        }.getValue().LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int LJII(String str) {
        C19708111wy c19708111wy;
        ArrayList<InterfaceC19710211xJ> arrayList;
        if (str != null && (c19708111wy = this.LIZLLL) != null && (arrayList = c19708111wy.LIZIZ) != null) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                Object obj = arrayList2.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                if (Intrinsics.areEqual(((InterfaceC19710211xJ) obj).getAid(), str)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void LJIIIIZZ(String str) {
        ArrayList<InterfaceC19710211xJ> arrayList;
        C19708111wy c19708111wy = this.LIZLLL;
        if (c19708111wy != null) {
            arrayList = c19708111wy.LIZIZ;
        } else {
            arrayList = null;
        }
        InterfaceC19710211xJ interfaceC19710211xJLJI = LJI(str, arrayList);
        if (interfaceC19710211xJLJI != null) {
            Integer numValueOf = Integer.valueOf(interfaceC19710211xJLJI.LIZJ());
            this.LJIIIZ = new C19706811wl(Long.valueOf(interfaceC19710211xJLJI.getDiggCount()), str, Long.valueOf(interfaceC19710211xJLJI.getCommentCount()), Long.valueOf(interfaceC19710211xJLJI.LIZIZ()), numValueOf, Integer.valueOf(interfaceC19710211xJLJI.getCollectState()));
        }
    }

    public final void LJIIIZ(ArrayList<InterfaceC19710211xJ> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        GameCPLogger.LIZJ("StrategyFeedPlayController", "setAwemeList ");
        C19708111wy c19708111wy = this.LIZLLL;
        if (c19708111wy != null) {
            c19708111wy.LIZIZ = awemeList;
        }
        IFeedPlayerController iFeedPlayerController = this.LIZJ;
        if (iFeedPlayerController != null) {
            iFeedPlayerController.setAwemeList(awemeList);
        }
        C19706811wl c19706811wl = this.LJIIIZ;
        if (c19706811wl != null) {
            LJIIIIZZ(c19706811wl.LIZ);
        }
    }

    public final void LJIIJ(String str) {
        String str2;
        IHostLiveService liveService = HostProxy.getHostService().getLiveService();
        HashMap<String, String> map = new HashMap<>();
        map.put("enter_from", this.LIZ);
        String str3 = C19705111wU.LIZLLL;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        map.put("promote_game_id", str3);
        String str5 = C19705111wU.LJ;
        if (str5 == null) {
            str5 = "";
        }
        map.put("promote_game_name", str5);
        map.put("promote_scene", C19608011gp.LIZ(C19705111wU.LIZ));
        map.put("order", String.valueOf(LJII(str)));
        GameFeedTabInfo gameFeedTabInfo = this.LJIIIIZZ;
        if (gameFeedTabInfo != null && (str2 = gameFeedTabInfo.b) != null) {
            str4 = str2;
        }
        map.put("label", str4);
        liveService.setLiveLogData(map);
    }

    @Override // X.InterfaceC20233513zW
    public final void LIZIZ(String aid) {
        ArrayList<InterfaceC19710211xJ> arrayList;
        Intrinsics.checkNotNullParameter(aid, "aid");
        C19708111wy c19708111wy = this.LIZLLL;
        String str = null;
        if (c19708111wy != null) {
            arrayList = c19708111wy.LIZIZ;
        } else {
            arrayList = null;
        }
        InterfaceC19710211xJ interfaceC19710211xJLJI = LJI(aid, arrayList);
        if (interfaceC19710211xJLJI != null) {
            if (this.LIZIZ == 0 && interfaceC19710211xJLJI.getAwemeType() == 101) {
                try {
                    Activity previousActivity = HostProxy.getHostService().getHostAppService().getPreviousActivity();
                    if (LJ(previousActivity) && previousActivity != null) {
                        previousActivity.finish();
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.gam18.str.str20", "clorowhscr1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            InterfaceC19710911xQ interfaceC19710911xQ = this.LJIIJJI;
            if (interfaceC19710911xQ != null) {
                C19706811wl c19706811wl = this.LJIIIZ;
                if (c19706811wl != null) {
                    str = c19706811wl.LIZ;
                }
                interfaceC19710911xQ.LIZIZ(LJII(str), this.LJIIL);
            }
            LJFF();
            this.LJIIIZ = new C19706811wl(Long.valueOf(interfaceC19710211xJLJI.getDiggCount()), aid, Long.valueOf(interfaceC19710211xJLJI.getCommentCount()), Long.valueOf(interfaceC19710211xJLJI.LIZIZ()), Integer.valueOf(interfaceC19710211xJLJI.LIZJ()), Integer.valueOf(interfaceC19710211xJLJI.getCollectState()));
            LJIIJ(interfaceC19710211xJLJI.getAid());
        }
    }

    public static InterfaceC19710211xJ LJI(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            InterfaceC19710211xJ interfaceC19710211xJ = (InterfaceC19710211xJ) next;
            if (Intrinsics.areEqual(interfaceC19710211xJ.getAid(), str)) {
                return interfaceC19710211xJ;
            }
        }
        return null;
    }

    @Override // X.InterfaceC20233513zW
    public final void LIZJ(int i, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LJFF();
        this.LJIIIZ = null;
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJI = null;
        this.LJII.clear();
        InterfaceC19710911xQ interfaceC19710911xQ = this.LJIIJJI;
        if (interfaceC19710911xQ != null) {
            interfaceC19710911xQ.LJ(i);
        }
    }

    public StrategyFeedPlayController(String mEnterFrom, int i) {
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        this.LIZ = mEnterFrom;
        this.LIZIZ = i;
        IFeedPlayerController iFeedPlayerControllerLIZ = HostProxy.getHostService().getStrategyService().LIZ();
        if (iFeedPlayerControllerLIZ != null) {
            iFeedPlayerControllerLIZ.setEnterFrom(mEnterFrom);
            iFeedPlayerControllerLIZ.LJ(i);
        } else {
            iFeedPlayerControllerLIZ = null;
        }
        this.LIZJ = iFeedPlayerControllerLIZ;
        this.LJFF = new CompositeDisposable();
        this.LJII = new ArrayList<>();
        this.LJIIJ = new CompositeDisposable();
        if (iFeedPlayerControllerLIZ != null) {
            iFeedPlayerControllerLIZ.LIZIZ(this);
            iFeedPlayerControllerLIZ.LJII(this);
            iFeedPlayerControllerLIZ.LJ(i);
        }
    }

    @Override // X.InterfaceC20233513zW
    public final void LIZ(String aid, boolean z) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LJIIIIZZ(aid);
        if (this.LIZIZ == 0 && z) {
            try {
                Activity activityLIZLLL = C19596811f1.LIZLLL();
                if (LJ(activityLIZLLL) && activityLIZLLL != null) {
                    activityLIZLLL.finish();
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.gam18.str.str20", "clorowhen", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.LJII.clear();
        int iLJII = LJII(aid);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Scheduler schedulerComputation = Schedulers.computation();
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(schedulerComputation, "scheduler is null");
        ObservableInterval observableInterval = new ObservableInterval(Math.max(0L, 0L), Math.max(0L, 1L), timeUnit, schedulerComputation);
        RxJavaPlugins.onAssembly(observableInterval);
        Disposable disposableSubscribe = observableInterval.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 295), 70), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(145), 70));
        this.LJI = disposableSubscribe;
        if (disposableSubscribe != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, this.LJIIJ);
        }
        InterfaceC19710911xQ interfaceC19710911xQ = this.LJIIJJI;
        if (interfaceC19710911xQ != null) {
            interfaceC19710911xQ.LIZLLL(iLJII);
        }
        LJIIJ(aid);
    }

    @Override // X.InterfaceC19717711yW
    public final void LIZLLL(int i, Function1<? super List<? extends InterfaceC19710211xJ>, Unit> callback) {
        String str;
        Integer num;
        Integer num2;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(callback, "callback");
        GameCPLogger.LIZJ("StrategyFeedPlayController", "loadMore ");
        long jUptimeMillis = SystemClock.uptimeMillis();
        StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene = StrategyMonitorConstants$EventScene.STRATEGY_TAB_FEEDS_LOAD_MORE;
        String str2 = this.LJ;
        C19708111wy c19708111wy = this.LIZLLL;
        String str3 = null;
        if (c19708111wy != null) {
            str = c19708111wy.LJFF;
        } else {
            str = null;
        }
        Map mapLIZ = StrategyMonitor.LIZ(strategyMonitorConstants$EventScene, str2, str, 1);
        StrategyMonitor.LJII(mapLIZ);
        CompositeDisposable compositeDisposable = this.LJFF;
        if (compositeDisposable != null) {
            GamePromoteStrategyApi gamePromoteStrategyApi = (GamePromoteStrategyApi) C12CK.LIZ().LIZIZ(GamePromoteStrategyApi.class);
            String str4 = this.LJ;
            C19708111wy c19708111wy2 = this.LIZLLL;
            if (c19708111wy2 != null) {
                str3 = c19708111wy2.LJFF;
                num = c19708111wy2.LIZJ;
                num2 = c19708111wy2.LIZLLL;
            } else {
                num = null;
                num2 = null;
            }
            Observable<C19759412Cn<GetGameFeedResponse>> observableObserveOn = gamePromoteStrategyApi.getGameFeed(str4, str3, num, num2, Integer.valueOf(i), 1, 0).observeOn(AndroidSchedulers.mainThread());
            if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS25S0300100_39(jUptimeMillis, (long) mapLIZ, (Map<String, String>) this, (StrategyFeedPlayController) callback, (Function1<? super List<? extends InterfaceC19710211xJ>, Unit>) 0), 70), new AConsumerS126S0100000_39((Function1) new ALambdaS46S0200100_39(jUptimeMillis, (long) mapLIZ, (Map<String, String>) callback, (Function1<? super List<? extends InterfaceC19710211xJ>, Unit>) 0), 70))) != null) {
                AnonymousClass1208.LIZ(disposableSubscribe, compositeDisposable);
                return;
            }
        }
        callback.invoke(CollectionsKt__CollectionsKt.emptyList());
    }
}

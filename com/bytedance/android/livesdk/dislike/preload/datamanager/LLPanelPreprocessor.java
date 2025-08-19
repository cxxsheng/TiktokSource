package com.bytedance.android.livesdk.dislike.preload.datamanager;

import X.AbstractC1891307Me;
import X.C07MS;
import X.C1295704vQ;
import X.C1892107Mm;
import X.C1892707Ms;
import X.InterfaceC1787506sY;
import X.InterfaceC1892007Ml;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.DislikeOptionsBottomDialog;
import com.bytedance.android.livesdk.dislike.preload.loader.LLPanelIMLoader;
import com.bytedance.android.livesdk.dislike.preload.loader.LPPanelOriginDataLoader;
import com.bytedance.android.livesdk.dislike.preload.loader.watchlater.LLPanelWatchLaterLoader;
import com.bytedance.android.livesdk.utils.LivePanelsOptUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LLPanelPreprocessor {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final Room LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public boolean LJFF;
    public final Bundle LJI;
    public final Fragment LJII;
    public final Lazy LJIIIIZZ;
    public final ActionsManager LJIIIZ;
    public final Lazy LJIIJ;
    public final LPPanelOriginDataLoader LJIIJJI;
    public final LLPanelIMLoader LJIIL;
    public final LLPanelWatchLaterLoader LJIILIIL;
    public final CompositeDisposable LJIILJJIL;
    public final Lazy LJIILL;

    public final DislikeOptionsBottomDialog LIZIZ() {
        return (DislikeOptionsBottomDialog) this.LJIIIIZZ.getValue();
    }

    public final void LIZLLL() {
        Iterator it = ((List) this.LJIILL.getValue()).iterator();
        while (it.hasNext()) {
            ((AbstractC1891307Me) it.next()).LIZJ();
        }
        this.LJIILJJIL.clear();
    }

    public final void LIZ() {
        long jLIZLLL;
        C1892107Mm c1892107MmLIZ = ((C1892707Ms) LivePanelsOptUtil.LIZJ.getValue()).LIZ();
        if (c1892107MmLIZ != null) {
            jLIZLLL = c1892107MmLIZ.LIZLLL();
            if (jLIZLLL <= 0) {
                return;
            }
        } else {
            jLIZLLL = 10;
        }
        Observable<Long> observableTimer = Observable.timer(jLIZLLL, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(this, 113), 497)), this.LJIILJJIL);
    }

    public final void LIZJ() {
        FragmentManager supportFragmentManager;
        if (!LIZIZ().isShowing() && !LIZIZ().isAdded()) {
            this.LJIIJJI.LJ = false;
            DislikeOptionsBottomDialog dislikeOptionsBottomDialogLIZIZ = LIZIZ();
            LPPanelOriginDataLoader lPPanelOriginDataLoader = this.LJIIJJI;
            lPPanelOriginDataLoader.LJFF();
            dislikeOptionsBottomDialogLIZIZ.setPreloadButtons(lPPanelOriginDataLoader.LJI);
            LIZIZ().setPreloadImContacts(this.LJIIL.LIZLLL());
            LIZIZ().setWatchLaterItem((C07MS) CollectionsKt___CollectionsKt.firstOrNull((List) this.LJIILIIL.LIZLLL()));
            ((InterfaceC1892007Ml) this.LJIIJ.getValue()).LIZJ(true);
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.LIZ);
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                try {
                    LIZIZ().showNow(supportFragmentManager, LIZIZ().getClass().getCanonicalName());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.dis1.pre1.dat49.ll", "sdi", "java/lang/Exception", ProfileManager.VERSION);
                    SafetyGuard.ensureNotReachHere(e, "长按面板打开失败");
                }
            }
        }
    }

    public LLPanelPreprocessor(Context context, DataCenter dataCenter, Room room, String str, String str2, boolean z, Bundle bundle, Fragment fragment) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = room;
        this.LIZLLL = str3;
        this.LJ = str2;
        this.LJFF = z;
        this.LJI = bundle;
        this.LJII = fragment;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 342));
        this.LJIIIZ = new ActionsManager(new InterfaceC1787506sY() { // from class: X.07Mh
            @Override // X.InterfaceC1787506sY
            public final Context getContext() {
                return this.LIZ.LIZ;
            }

            @Override // X.InterfaceC1787506sY
            public final void LIZ() {
                this.LIZ.LIZIZ().showAdFeedbackOptions();
            }

            @Override // X.InterfaceC1787506sY
            public final boolean LIZIZ() {
                return this.LIZ.LIZIZ().enableAdFeedbackStyle();
            }

            @Override // X.InterfaceC1787506sY
            public final void dismiss() {
                this.LIZ.LIZIZ().dismiss();
            }

            @Override // X.InterfaceC1787506sY
            public final void refreshData() {
                LPPanelOriginDataLoader lPPanelOriginDataLoader = this.LIZ.LJIIJJI;
                lPPanelOriginDataLoader.LJ = true;
                lPPanelOriginDataLoader.LJFF();
            }
        }, room, str3 == null ? "" : str3, str2 != null ? str2 : "", dataCenter);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 344));
        this.LJIIJ = lazy;
        this.LJIIJJI = new LPPanelOriginDataLoader((InterfaceC1892007Ml) lazy.getValue());
        this.LJIIL = new LLPanelIMLoader((InterfaceC1892007Ml) lazy.getValue());
        this.LJIILIIL = new LLPanelWatchLaterLoader((InterfaceC1892007Ml) lazy.getValue());
        this.LJIILJJIL = new CompositeDisposable();
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 343));
    }
}

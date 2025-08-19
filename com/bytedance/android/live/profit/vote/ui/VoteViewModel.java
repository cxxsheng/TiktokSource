package com.bytedance.android.live.profit.vote.ui;

import X.C07VH;
import X.C0AQE;
import X.C0PBC;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C17CZ;
import X.C17OH;
import X.C17OI;
import X.C17OJ;
import X.C17OM;
import X.C17ON;
import X.C17OO;
import X.C17QT;
import X.C19907612o3;
import X.C20878916gK;
import X.C20936016pX;
import X.C21060717Na;
import X.C658270Pl8;
import X.InterfaceC20867216eR;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.vote.VoteUtilsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS266S0300000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes39.dex */
public final class VoteViewModel implements C07VH {
    public final C17QT a;
    public final C21060717Na b;
    public final CompositeDisposable c;
    public final CompositeDisposable d;
    public final CompositeDisposable e;
    public final PropertyOwner<C17OM> f;
    public final PropertyOwner g;

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
        this.d.dispose();
        this.e.dispose();
        this.f.onComplete();
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(C0PBC.LIZJ(this.a.a).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 265), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), this.c);
        RxUtilKt.LIZIZ(this.f.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), this.c);
    }

    /* renamed from: com.bytedance.android.live.profit.vote.ui.VoteViewModel$onStart$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C17OM, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, VoteViewModel.class, "onIconStateChanged", "onIconStateChanged(Lcom/bytedance/android/live/profit/vote/ui/VoteViewModel$IconState;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C17OM c17om) {
            invoke2(c17om);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C17OM p0) {
            String str;
            Intrinsics.checkNotNullParameter(p0, "p0");
            VoteViewModel voteViewModel = (VoteViewModel) this.receiver;
            voteViewModel.e.clear();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("icon state changed to ");
            sb.append(p0);
            C20878916gK.LIZ("VoteViewModel", StringBuilderCache.release(sb));
            if (p0 instanceof C17OH) {
                C17OH c17oh = (C17OH) p0;
                C17OO c17oo = c17oh.LIZ;
                long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(c17oo.LIZ(), 0L) % 1000;
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                observableCompat.getClass();
                Observable observableStartWith = ObservableCompat.LIZ(0L, 1L, timeUnit).delay(jCoerceAtLeast, TimeUnit.MILLISECONDS).startWith((Observable) 0L);
                Intrinsics.checkNotNullExpressionValue(observableStartWith, "startWith(...)");
                RxUtilKt.LIZIZ(RxUtilKt.LJ(observableStartWith).map(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(c17oo, 266), 36)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS266S0300000_43(c17oh, voteViewModel, c17oo, 20), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), voteViewModel.e);
                return;
            }
            if (p0 instanceof C17OI) {
                Observable<Long> observableTimer = Observable.timer(9L, TimeUnit.SECONDS);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(voteViewModel, p0, 59), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), voteViewModel.e);
                return;
            }
            if (!(p0 instanceof C17OJ)) {
                return;
            }
            Observable<Long> observableTimer2 = Observable.timer(5L, TimeUnit.SECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer2, "timer(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer2).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(voteViewModel, 264), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), voteViewModel.e);
            C17OJ c17oj = (C17OJ) p0;
            if (!VoteUtilsKt.LJFF(c17oj.LIZ) || !((C17CZ) C658270Pl8.LIZ(C17CZ.class)).JY0()) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C21060717Na c21060717Na = voteViewModel.b;
            c21060717Na.LIZIZ(linkedHashMap);
            c21060717Na.LIZ(linkedHashMap);
            c21060717Na.LIZJ(linkedHashMap);
            VoteUtilsKt.LJI(linkedHashMap);
            List<C0AQE> list = c17oj.LIZ.LIZLLL.c;
            if (list.size() < 2) {
                list = null;
            }
            List<C0AQE> list2 = list;
            if (list2 != null) {
                C0AQE c0aqe = list2.get(0);
                C0AQE c0aqe2 = list2.get(1);
                int i = C19907612o3.LIZIZ[VoteUtilsKt.LIZ(c0aqe, c0aqe2).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            str = "positive";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        str = "negative";
                    }
                } else {
                    str = "equal";
                }
                linkedHashMap.put("poll_result", str);
                linkedHashMap.put("positive_score", String.valueOf(c0aqe2.LIZ));
                linkedHashMap.put("negative_score", String.valueOf(c0aqe.LIZ));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c0aqe2.LIZ);
                sb2.append(c0aqe.LIZ);
                linkedHashMap.put("score", StringBuilderCache.release(sb2));
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_ksong_poll_end", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public VoteViewModel(C17QT repo, C21060717Na etHelper) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(etHelper, "etHelper");
        this.a = repo;
        this.b = etHelper;
        this.c = new CompositeDisposable();
        this.d = new CompositeDisposable();
        this.e = new CompositeDisposable();
        PropertyOwner<C17OM> propertyOwner = new PropertyOwner<>(C17ON.LIZ);
        this.f = propertyOwner;
        this.g = propertyOwner;
    }
}

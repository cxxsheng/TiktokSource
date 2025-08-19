package com.bytedance.android.livesdk.chatroom.replay.paid;

import X.AnonymousClass0759;
import X.C075F;
import X.C075G;
import X.C07TO;
import X.C07TQ;
import X.C1704906fE;
import X.C1HSX;
import X.InterfaceC1429805bx;
import X.InterfaceC1530005s7;
import X.InterfaceC1819206xf;
import X.InterfaceC18401072m;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.Rect;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayPresenter;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayPaidApi;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.replay.PaidReplayCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.xiaomi.push.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidReplayPresenter implements InterfaceC18401072m, InterfaceC1429805bx, PaidReplayCallback {
    public InterfaceC1530005s7 a;
    public ReplayPaidInfo c;
    public IMessageManager d;
    public FrameLayout e;
    public String f;
    public Map<String, String> g;
    public ConstraintLayout i;
    public Function0<Unit> j;
    public Disposable k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6306m;
    public Disposable n;
    public C075F p;
    public final MutableLiveData<Long> b = new MutableLiveData<>();
    public final C07TQ h = new C07TQ();
    public PaidSceneViewEntry o = PaidSceneViewEntry.UNKNOWN;
    public final ConcurrentHashMap<String, Boolean> q = new ConcurrentHashMap<>();
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 139));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(131));

    /* renamed from: t, reason: collision with root package name */
    public final C07TO f6307t = new C1HSX() { // from class: X.07TO
        /* JADX WARN: Type inference failed for: r0v11, types: [X.07TW, androidx.constraintlayout.widget.ConstraintLayout] */
        @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
        public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
            FrameLayout frameLayout;
            long freeDuration;
            VideoContext videoContextLJFF;
            Integer value;
            boolean z;
            IMainEpisode iMainEpisodeLIZ;
            InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
            if (interfaceC1819206xfLIZJ != null) {
                C1819006xd c1819006xdLIZ = C06JH.LIZ();
                if (c1819006xdLIZ != null && (iMainEpisodeLIZ = c1819006xdLIZ.LIZ()) != null && iMainEpisodeLIZ.subscribeReplayInfo() != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (interfaceC1819206xfLIZJ.LJJII(null, Boolean.valueOf(z))) {
                    return;
                }
            }
            PaidReplayPresenter paidReplayPresenter = this.a;
            FrameLayout frameLayout2 = paidReplayPresenter.e;
            if (frameLayout2 != null && frameLayout2.getLocalVisibleRect(new Rect()) && (frameLayout = paidReplayPresenter.e) != null && frameLayout.isShown()) {
                ReplayPaidInfo replayPaidInfo = this.a.c;
                if (replayPaidInfo != null) {
                    freeDuration = replayPaidInfo.getFreeDuration();
                } else {
                    freeDuration = -1;
                }
                long j = 1000 * freeDuration;
                if (1 <= j && j <= i && (value = this.a.h.LIZ.getValue()) != null && value.intValue() == 1) {
                    String logTag = this.a.getLogTag();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("temp watch timeout，free duration: ");
                    sb.append(freeDuration);
                    ALogger.i(logTag, StringBuilderCache.release(sb));
                    this.a.h.LIZJ(2);
                    this.a.b.setValue(0L);
                } else {
                    this.a.b.setValue(Long.valueOf(j - i));
                }
                ?? r0 = this.a.i;
                if (r0 != 0 && r0.isShowing()) {
                    VideoContext videoContextLJFF2 = this.a.LJFF();
                    if ((videoContextLJFF2 != null && !videoContextLJFF2.isPlaying()) || (videoContextLJFF = this.a.LJFF()) == null) {
                        return;
                    }
                    videoContextLJFF.pause();
                }
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
        @Override // X.C1HSX
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJIIJJI(com.ss.android.videoshop.api.VideoStateInquirer r17, com.ss.android.videoshop.entity.PlayEntity r18, long r19, long r21) {
            /*
                Method dump skipped, instructions count: 458
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C07TO.LJIIJJI(com.ss.android.videoshop.api.VideoStateInquirer, com.ss.android.videoshop.entity.PlayEntity, long, long):void");
        }
    };

    @Override // X.InterfaceC18401072m
    public final MutableLiveData<Long> getReplayPaidCountDown() {
        return this.b;
    }

    @Override // X.InterfaceC18401072m
    public final MutableLiveData<Integer> LIZ() {
        return this.h.LIZ;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    public final VideoContext LJFF() {
        Context context;
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            context = frameLayout.getContext();
        } else {
            context = null;
        }
        return VideoContext.getVideoContext(context);
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return (Lifecycle) this.r.getValue();
    }

    public final C075G LJ() {
        if (this.p == null) {
            String str = this.f;
            if (str == null) {
                str = "";
            }
            this.p = new C075F(str);
        }
        return this.p;
    }

    public final String getLogTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayLogTag PaidReplayPresenter");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC18401072m
    public final void release() {
        ALogger.i(getLogTag(), BuildConfig.BUILD_TYPE);
        if (((Lifecycle) this.r.getValue()).getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            ((LifecycleRegistry) this.r.getValue()).setCurrentState(Lifecycle.State.DESTROYED);
        }
        LJII();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.07TW, androidx.constraintlayout.widget.ConstraintLayout] */
    public final void LJII() {
        ALogger.i(getLogTag(), "reset variables");
        ALogger.i(getLogTag(), "stopProgressMonitor");
        VideoContext videoContextLJFF = LJFF();
        if (videoContextLJFF != null) {
            videoContextLJFF.unregisterVideoPlayListener(this.f6307t);
        }
        this.c = null;
        this.e = null;
        this.f = null;
        this.g = null;
        ((LinkedHashMap) this.h.LIZJ).clear();
        ?? r0 = this.i;
        if (r0 != 0) {
            r0.release();
        }
        this.i = null;
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k = null;
        Disposable disposable2 = this.l;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.l = null;
        Disposable disposable3 = this.f6306m;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.f6306m = null;
        Disposable disposable4 = this.n;
        if (disposable4 != null) {
            disposable4.dispose();
        }
        this.n = null;
        this.j = null;
        ((LinkedHashMap) this.h.LIZJ).clear();
        this.h.LIZJ(-1);
        InterfaceC1530005s7 interfaceC1530005s7 = this.a;
        if (interfaceC1530005s7 != null) {
            InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
            if (interfaceC1819206xfLIZJ != null) {
                interfaceC1819206xfLIZJ.LIZIZ(interfaceC1530005s7, this.o);
            }
            this.a = null;
        }
    }

    public final void LJIIIZ() {
        ReplayPaidInfo replayPaidInfo;
        ReplayPaidInfo replayPaidInfo2 = this.c;
        if (replayPaidInfo2 != null && replayPaidInfo2.isDelivery() && (replayPaidInfo = this.c) != null && replayPaidInfo.hasViewRight()) {
            this.h.LIZJ(0);
            return;
        }
        ReplayPaidInfo replayPaidInfo3 = this.c;
        if (replayPaidInfo3 != null && replayPaidInfo3.needDelivery()) {
            this.h.LIZJ(3);
            return;
        }
        Integer value = this.h.LIZ.getValue();
        if (value != null && value.intValue() == 2) {
            return;
        }
        this.h.LIZJ(1);
    }

    public final void LJIIIIZZ() {
        ReplayPaidInfo replayPaidInfo;
        TicketData ticketData;
        String string;
        ReplayPaidInfo replayPaidInfo2 = this.c;
        if (replayPaidInfo2 != null && replayPaidInfo2.needDelivery() && (replayPaidInfo = this.c) != null && (ticketData = replayPaidInfo.getTicketData()) != null && (string = Long.valueOf(ticketData.ticketId).toString()) != null) {
            String logTag = getLogTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start delivery ping, ticketId: ");
            sb.append(string);
            ALogger.i(logTag, StringBuilderCache.release(sb));
            Disposable disposable = this.l;
            if (disposable != null) {
                disposable.dispose();
            }
            this.l = AnonymousClass0759.LIZ((ReplayPaidApi) this.s.getValue(), string, 5, System.currentTimeMillis() / 1000, 0, 0L, 97).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 322), 176), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 323), 176));
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
    public final void onFreePlayCountDown(long j) {
        this.b.setValue(Long.valueOf(j));
    }

    @Override // X.InterfaceC18401072m
    public final long LIZLLL(long j) {
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("computeProgressForPaid initProgress: ");
        sb.append(j);
        ALogger.i(logTag, StringBuilderCache.release(sb));
        return j;
    }

    @Override // X.InterfaceC18401072m
    public final void LLIFFJFJJ(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.j = action;
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ != null) {
            interfaceC1819206xfLIZJ.LJIJJ(this.a, action);
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
    public final void onStateUpdate(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.h.LIZJ(0);
                    return;
                }
                return;
            }
            this.h.LIZJ(2);
            return;
        }
        this.h.LIZJ(1);
    }

    public final void LJI(String str) {
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ping  ticket id : ");
        sb.append(str);
        ALogger.i(logTag, StringBuilderCache.release(sb));
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k = AnonymousClass0759.LIZ((ReplayPaidApi) this.s.getValue(), str, 4, System.currentTimeMillis() / 1000, 0, 0L, 97).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 326), 176), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 327), 176));
    }

    public final void LJIIJ(int i, int i2) {
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateReplayPaidInfo, viewRight: ");
        sb.append(i);
        sb.append(", delivery: ");
        sb.append(i2);
        ALogger.i(logTag, StringBuilderCache.release(sb));
        ReplayPaidInfo replayPaidInfo = this.c;
        if (replayPaidInfo != null) {
            replayPaidInfo.setViewRight(i);
            replayPaidInfo.setDelivery(i2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01f5  */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.07TW, androidx.constraintlayout.widget.ConstraintLayout] */
    @Override // X.InterfaceC18401072m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.widget.FrameLayout r12, com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo r13, java.lang.String r14, java.util.Map<java.lang.String, java.lang.String> r15, com.ss.ugc.live.sdk.message.interfaces.IMessageManager r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayPresenter.LIZIZ(android.widget.FrameLayout, com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo, java.lang.String, java.util.Map, com.ss.ugc.live.sdk.message.interfaces.IMessageManager, boolean):void");
    }
}

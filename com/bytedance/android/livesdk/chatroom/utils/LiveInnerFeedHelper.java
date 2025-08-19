package com.bytedance.android.livesdk.chatroom.utils;

import X.C275330Ajw;
import X.C935280aKx;
import X.C935350aL4;
import X.InterfaceC2257751DIk;
import X.RunnableC275080AjX;
import X.RunnableC275100AjZ;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.livesdk.chatroom.utils.LiveInnerFeedHelper;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.PublisherInfo;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS78S1300000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes52.dex */
public final class LiveInnerFeedHelper {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public DrawRoomListProvider LJIIIZ;
    public LiveVerticalViewPager LJIIJ;
    public final TransmitHandler LJIIJJI;
    public final Lazy LJIIL;
    public final RunnableC275100AjZ LJIILIIL;
    public final RunnableC275080AjX LJIILJJIL;

    public final IHostCheckLive LIZLLL() {
        return (IHostCheckLive) this.LJIIL.getValue();
    }

    public final boolean LIZIZ() {
        if (C275330Ajw.LIZ.getValue().getHotUpdateEnable() && this.LJ && !this.LJFF) {
            return true;
        }
        return false;
    }

    public final void LIZJ() {
        if (!LIZIZ()) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJIILJJIL);
        long j = this.LJII * 60000;
        long j2 = this.LIZJ;
        if (j <= j2) {
            this.LJIIJJI.post(this.LJIILJJIL);
        } else {
            this.LJIIJJI.postDelayed(this.LJIILJJIL, j - j2);
        }
    }

    public final void LJ() {
        if (LIZIZ()) {
            QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJIILIIL);
            QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJIILJJIL);
            this.LIZIZ = System.currentTimeMillis() - this.LIZ;
            this.LIZJ = System.currentTimeMillis() - this.LIZLLL;
        }
    }

    public final void LJIIIZ() {
        if (!LIZIZ()) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJIILIIL);
        long j = this.LJII * 60000;
        long j2 = this.LIZIZ;
        if (j <= j2) {
            this.LJIIJJI.post(this.LJIILIIL);
        } else {
            this.LJIIJJI.postDelayed(this.LJIILIIL, j - j2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0AjZ] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0AjX] */
    public LiveInnerFeedHelper() {
        C275330Ajw c275330Ajw = C275330Ajw.LIZ;
        this.LJII = c275330Ajw.getValue().getHotUpdateInterval();
        this.LJIIIIZZ = c275330Ajw.getValue().LIZLLL();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveInnerFeedHelper_<init>_handler");
        this.LJIIJJI = transmitHandler;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(232));
        this.LJIILIIL = new Runnable() { // from class: X.0AjZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                final LiveInnerFeedHelper liveInnerFeedHelper = this.a;
                normalExecutor.submit(new Runnable() { // from class: X.0Aja
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        liveInnerFeedHelper.LJIIJ(1);
                    }
                });
            }
        };
        this.LJIILJJIL = new Runnable() { // from class: X.0AjX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                final LiveInnerFeedHelper liveInnerFeedHelper = this.a;
                normalExecutor.submit(new Runnable() { // from class: X.0AjY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        liveInnerFeedHelper.LJIIJ(2);
                    }
                });
            }
        };
    }

    public final void LJIIIIZZ() {
        if (!LIZIZ()) {
            return;
        }
        if (this.LIZ == 0) {
            this.LIZ = System.currentTimeMillis();
            this.LIZIZ = 0L;
        } else {
            this.LIZIZ = System.currentTimeMillis() - this.LIZ;
        }
        if (this.LIZLLL == 0) {
            this.LIZLLL = System.currentTimeMillis();
        } else {
            this.LIZJ = System.currentTimeMillis() - this.LIZLLL;
        }
        long j = this.LIZIZ;
        int i = this.LJII;
        if (j < i * 60000 && this.LIZJ < i * 60000) {
            LJIIIZ();
            LIZJ();
        } else if (j >= i * 60000) {
            LJIIJ(1);
        } else {
            LJIIJ(2);
        }
    }

    public final void LJI(final SubscribeRequest request) {
        final String str = "inner_draw";
        Intrinsics.checkNotNullParameter(request, "request");
        final String str2 = "force_http";
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.livesdk.chatroom.utils.LiveInnerFeedHelper$report$reportFunction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                IHostCheckLive iHostCheckLiveLIZLLL = this.this$0.LIZLLL();
                if (iHostCheckLiveLIZLLL != null) {
                    iHostCheckLiveLIZLLL.LJIILL(str, request, str2);
                    return Unit.INSTANCE;
                }
                return null;
            }
        };
        C935280aKx c935280aKx = C935280aKx.LIZ;
        C935350aL4.LIZ("LiveInnerFeedHelper", new Runnable() { // from class: X.0AkR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        }, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.chatroom.utils.LiveInnerFeedHelper$report$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final Function0<Unit> function02 = function0;
                Task.callInBackground(new Callable() { // from class: X.01jp
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return function02.invoke();
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJIIJ(int i) {
        DrawRoomListProvider drawRoomListProvider;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LIZLLL;
        HashMap map = new HashMap();
        map.put("report_reason", Long.valueOf(i));
        long j = 1000;
        map.put("current_feed_stay_time", Long.valueOf(jCurrentTimeMillis / j));
        map.put("feed_refresh_time_gap", Long.valueOf(jCurrentTimeMillis2 / j));
        map.put("check_interval", Long.valueOf(this.LJII));
        this.LIZ = System.currentTimeMillis();
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = System.currentTimeMillis();
        LiveVerticalViewPager liveVerticalViewPager = this.LJIIJ;
        if (liveVerticalViewPager != null && (drawRoomListProvider = this.LJIIIZ) != null) {
            drawRoomListProvider.LJIIJ(liveVerticalViewPager.getCurrentItem(), this.LJIIIIZZ);
        }
        LJIIIZ();
        LIZJ();
    }

    public final void LJII(String str, String str2) {
        boolean z;
        if (Intrinsics.areEqual(str, "homepage_hot") && (Intrinsics.areEqual(str2, "live_cell") || Intrinsics.areEqual(str2, "video_head"))) {
            z = true;
        } else {
            z = false;
        }
        this.LJ = z;
    }

    public final void LJFF(TenantPublishers publishers, InterfaceC2257751DIk callback) {
        Intrinsics.checkNotNullParameter(publishers, "publishers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ALambdaS78S1300000_6 aLambdaS78S1300000_6 = new ALambdaS78S1300000_6(this, "inner_feed", publishers, callback, 0);
        C935280aKx c935280aKx = C935280aKx.LIZ;
        C935350aL4.LIZ("LiveInnerFeedHelper", new Runnable() { // from class: X.0AkQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                aLambdaS78S1300000_6.invoke();
            }
        }, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.chatroom.utils.LiveInnerFeedHelper$registerPublisher$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final Function0<Unit> function0 = aLambdaS78S1300000_6;
                Task.callInBackground(new Callable() { // from class: X.01jo
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return function0.invoke();
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    public static TenantPublishers LIZ(String triggerReason, List checkList) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
        Intrinsics.checkNotNullParameter(checkList, "checkList");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) checkList).iterator();
        while (it.hasNext()) {
            Room room = (Room) it.next();
            String ownerUserIdString = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            String ownerUserIdString2 = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString2, "getOwnerUserIdString(...)");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(ownerUserIdString2);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            arrayList.add(new PublisherInfo(ownerUserIdString, Long.valueOf(jLongValue), 3, Long.valueOf(room.getCreateTime()), Long.valueOf(room.getRoomId()), new HashMap()));
        }
        return new TenantPublishers(arrayList, triggerReason, "inner_feed", "inner_feed", Long.valueOf(System.currentTimeMillis()));
    }
}

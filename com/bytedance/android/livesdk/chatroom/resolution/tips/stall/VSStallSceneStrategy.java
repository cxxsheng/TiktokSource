package com.bytedance.android.livesdk.chatroom.resolution.tips.stall;

import X.C04YG;
import X.C07H4;
import X.C1947407dF;
import X.C1947507dG;
import X.C1947807dJ;
import X.C1948107dM;
import X.InterfaceC1665506Xi;
import X.InterfaceC1947907dK;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.resolution.tips.TipsScene;
import com.bytedance.android.livesdk.chatroom.ui.ResolutionDowngradeView;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS75S1300000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class VSStallSceneStrategy implements InterfaceC1947907dK {
    public final DataCenter LIZIZ;
    public final C1947507dG LIZJ;
    public final ConcurrentLinkedQueue<C1947807dJ> LIZLLL;
    public LambdaSubscriber LJ;
    public long LJFF;
    public long LJI;
    public int LJII;
    public final long LJIIIIZZ;
    public RoomContext LJIIIZ;

    @Override // X.InterfaceC1947907dK
    public final void LIZJ() {
        ALogger.d("PlayerTipsLog", "handleStallStart");
        this.LJI = System.currentTimeMillis();
    }

    @Override // X.InterfaceC1947907dK
    public final void LIZLLL() {
        LambdaSubscriber lambdaSubscriber = this.LJ;
        if (lambdaSubscriber != null) {
            lambdaSubscriber.dispose();
        }
        this.LJII = 0;
        this.LJI = -1L;
    }

    @Override // X.InterfaceC1947907dK
    public final void LIZIZ(boolean z) {
        ALogger.d("PlayerTipsLog", "handleStallEnd");
        if (this.LJI <= 0) {
            return;
        }
        C1947807dJ c1947807dJ = new C1947807dJ(this.LJI, System.currentTimeMillis());
        this.LJI = -1L;
        this.LIZLLL.add(c1947807dJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    @Override // X.InterfaceC1947907dK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final android.content.Context r5) {
        /*
            r4 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            io.reactivex.internal.subscribers.LambdaSubscriber r0 = r4.LJ
            if (r0 == 0) goto L12
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isDisposed()
            if (r0 == 0) goto L46
        L12:
            r1 = 5000(0x1388, double:2.4703E-320)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            io.reactivex.internal.operators.flowable.FlowableInterval r1 = io.reactivex.Flowable.LJIJJ(r1, r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Flowable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Flowable r0 = r1.observeOn(r0)
            r0.getClass()
            io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop r3 = new io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop
            r3.<init>(r0)
            com.bytedance.android.livesdk.chatroom.resolution.tips.stall.VSStallSceneStrategy$startMonitorTask$1 r2 = new com.bytedance.android.livesdk.chatroom.resolution.tips.stall.VSStallSceneStrategy$startMonitorTask$1
            r2.<init>()
            Y.AConsumerS91S0100000_3 r1 = new Y.AConsumerS91S0100000_3
            r0 = 209(0xd1, float:2.93E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.LJJIJ(r1)
            io.reactivex.internal.subscribers.LambdaSubscriber r0 = (io.reactivex.internal.subscribers.LambdaSubscriber) r0
            r4.LJ = r0
        L46:
            long r0 = java.lang.System.currentTimeMillis()
            r4.LJFF = r0
            r0 = 0
            r4.LJII = r0
            r0 = -1
            r4.LJI = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.tips.stall.VSStallSceneStrategy.LIZ(android.content.Context):void");
    }

    public VSStallSceneStrategy(DataCenter dataCenter, C1947507dG stallTipsConfig) {
        Intrinsics.checkNotNullParameter(stallTipsConfig, "stallTipsConfig");
        this.LIZIZ = dataCenter;
        this.LIZJ = stallTipsConfig;
        this.LIZLLL = new ConcurrentLinkedQueue<>();
        this.LJFF = -1L;
        this.LJI = -1L;
        this.LJIIIIZZ = PageSessionHandleDelay.DEFAULT;
    }

    public final void LJ(int i, int i2, Context context) {
        LiveCoreSDKData.Quality quality;
        String strRelease;
        int i3 = this.LJII;
        C1948107dM c1948107dM = C1948107dM.LIZ;
        if (i3 >= c1948107dM.getValue().LIZLLL()) {
            return;
        }
        RoomContext roomContextLIZLLL = this.LJIIIZ;
        long jCurrentTimeMillis = 0;
        if (roomContextLIZLLL == null) {
            roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZIZ, 0L, 2);
        }
        this.LJIIIZ = roomContextLIZLLL;
        DataCenter dataCenter = this.LIZIZ;
        Room room = null;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        }
        ALogger.d("PlayerTipsLog", "showResolutionDowngradeTip");
        if (C07H4.LIZ(this.LIZIZ, true, this.LIZJ.LIZJ()) != TipsScene.VS) {
            return;
        }
        AudienceVideoResolutionManager.LIZ.getClass();
        ArrayList<LiveCoreSDKData.Quality> arrayList = AudienceVideoResolutionManager.LIZJ;
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends LiveCoreSDKData.Quality>) arrayList, AudienceVideoResolutionManager.LIZIZ());
        if (iIndexOf >= 0 && iIndexOf < arrayList.size() - 1 && (quality = arrayList.get(iIndexOf + 1)) != null) {
            String str = quality.name;
            String str2 = quality.subName;
            if (str2 != null && str2.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(' ');
                sb.append(str2);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = str;
            }
            ResolutionDowngradeView resolutionDowngradeView = new ResolutionDowngradeView(context);
            Intrinsics.checkNotNull(strRelease);
            resolutionDowngradeView.setResolutionText(strRelease);
            resolutionDowngradeView.setOnSelectResolutionDowngrade(new ALambdaS75S1300000_3(str, this, quality, room, 1));
            if (resolutionDowngradeView.getParent() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(resolutionDowngradeView, resolutionDowngradeView);
            }
            this.LJII++;
            InterfaceC1665506Xi interfaceC1665506XiProvideVSPlayerTipService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerTipService(this.LIZIZ);
            if (interfaceC1665506XiProvideVSPlayerTipService != null) {
                interfaceC1665506XiProvideVSPlayerTipService.showPlayerTipWithCustomView("resolution_downgrade", resolutionDowngradeView);
            }
            TimonTransmit.android_view_View_postDelayed(resolutionDowngradeView, new Runnable() { // from class: X.07dH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1665506Xi interfaceC1665506XiProvideVSPlayerTipService2 = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerTipService(this.a.LIZIZ);
                    if (interfaceC1665506XiProvideVSPlayerTipService2 != null) {
                        interfaceC1665506XiProvideVSPlayerTipService2.hidePlayerTip("resolution_downgrade");
                    }
                }
            }, this.LJIIIIZZ);
            if (c1948107dM.getValue().LJ() <= 0) {
                return;
            }
            if (this.LJFF > 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
            }
            LiveCoreSDKData.Quality quality2 = AudienceVideoResolutionManager.LIZLLL;
            Intrinsics.checkNotNull(str);
            C1947407dF.LIZIZ(quality2, str, i, i2, i2 / c1948107dM.getValue().LJ(), jCurrentTimeMillis);
        }
    }
}

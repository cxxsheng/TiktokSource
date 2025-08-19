package X;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.android.gamecp_business_impl.service.strategy.player.AwemeDetailDataExtension;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.watson.assist.utils.DebugLog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.mix.service.ActivityStartService;
import com.ss.android.ugc.aweme.mix.service.IMixActivityStartService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.13zR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20233013zR implements IFeedPlayerController {
    public final C20232213zJ LIZ;
    public C1690670tzK LIZIZ;
    public InterfaceC20233313zU LIZJ;
    public InterfaceC20233313zU LIZLLL;
    public List<? extends InterfaceC19710211xJ> LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public InterfaceC19717711yW LJIIJJI;
    public InterfaceC20233513zW LJIIL;
    public String LJIILIIL;
    public int LJIILJJIL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJI;
    public final TransmitHandler LJIJJ;
    public final C20233113zS LJIJJLI;
    public final C20233213zT LJIL;
    public boolean LJ = true;
    public final LinkedList<InterfaceC20233313zU> LJFF = new LinkedList<>();
    public final LinkedList<InterfaceC20233313zU> LJI = new LinkedList<>();
    public final int LJIILL = 10;
    public int LJIJ = -1;

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final String LIZLLL() {
        String str = this.LJIILLIIL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void pause() {
        InterfaceC20233313zU interfaceC20233313zU = this.LIZJ;
        if (interfaceC20233313zU != null) {
            interfaceC20233313zU.stop();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final long LIZJ() {
        C1690670tzK c1690670tzK = this.LIZIZ;
        if (c1690670tzK != null) {
            return c1690670tzK.getWatchedDuration();
        }
        return 0L;
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final boolean isMute() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMute = ");
        sb.append(this.LJ);
        DebugLog.LIZLLL("FeedPlayerController", StringBuilderCache.release(sb));
        return this.LJ;
    }

    public final void LJIIJJI() {
        ILiveFloatViewService liveFloatViewService;
        if (this.LJIIIIZZ == 0 && (liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService()) != null && liveFloatViewService.isFloatViewShowing()) {
            if (HostProxy.getHostService().getLiveService().isLivePlayerClientMute()) {
                unMute();
            } else {
                mute();
            }
            if (this.LJ) {
                this.LJIJJ.postDelayed(new Runnable() { // from class: X.11yY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.LJ && HostProxy.getHostService().getLiveService().isLivePlayerClientMute()) {
                            HostProxy.getHostService().getLiveService().unMuteLivePlayerClient();
                        }
                    }
                }, 50L);
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void mute() {
        if (this.LJ) {
            return;
        }
        DebugLog.LIZLLL("FeedPlayerController", "mute ");
        this.LJ = true;
        Iterator<InterfaceC20233313zU> it = this.LJI.iterator();
        while (it.hasNext()) {
            it.next().mute();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void resume() {
        ILive live;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        if (this.LJIIIIZZ == 0 && !this.LJ && this.LIZJ != null && (live = LiveOuterService.LLLLLLIL().getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null) {
            iGamecpDependServiceGamecpDependService.muteLivePlayerClient();
        }
        InterfaceC20233313zU interfaceC20233313zU = this.LIZJ;
        if (interfaceC20233313zU != null) {
            interfaceC20233313zU.play();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void unMute() {
        if (!this.LJ) {
            return;
        }
        DebugLog.LIZLLL("FeedPlayerController", "unMute ");
        this.LJ = false;
        Iterator<InterfaceC20233313zU> it = this.LJI.iterator();
        while (it.hasNext()) {
            it.next().unMute();
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.13zT] */
    public C20233013zR() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedPlayerController_<init>_uiHandler");
        this.LJIJJ = transmitHandler;
        this.LIZ = new C20232213zJ();
        this.LJIJJLI = new C20233113zS(this);
        this.LJIL = new InterfaceC1296530jjc() { // from class: X.13zT
            @Override // X.InterfaceC1296530jjc
            public final void LJIIJ(Aweme aweme) {
                String aid;
                String mixId;
                C20233013zR c20233013zR = this.LIZ;
                if (c20233013zR.LJIJ == -1) {
                    if (aweme != null) {
                        aid = aweme.getAid();
                        mixId = aweme.getMixId();
                    } else {
                        aid = null;
                        mixId = null;
                    }
                    c20233013zR.LJIIIZ(aid, mixId);
                }
                if (aweme != null) {
                    this.LIZ.LJIJJLI.LJIIJ(aweme);
                }
                C20233013zR c20233013zR2 = this.LIZ;
                c20233013zR2.LJIILLIIL = null;
                c20233013zR2.LJIIZILJ = false;
                c20233013zR2.LJIJ = -1;
            }

            @Override // X.InterfaceC1296530jjc
            public final void H4(int i, Aweme aweme) {
                C20233013zR c20233013zR;
                InterfaceC19717711yW interfaceC19717711yW;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                boolean z = true;
                int i2 = (i + 1) / 10;
                C20233013zR c20233013zR2 = this.LIZ;
                int i3 = c20233013zR2.LJIILJJIL;
                int i4 = i3 + 3;
                if (i2 > i3) {
                    int i5 = i2 - i3;
                    if (i5 > 3) {
                        i5 = 3;
                    }
                    InterfaceC19717711yW interfaceC19717711yW2 = c20233013zR2.LJIIJJI;
                    if (interfaceC19717711yW2 != null && interfaceC19717711yW2.hasMore() && (interfaceC19717711yW = (c20233013zR = this.LIZ).LJIIJJI) != null) {
                        interfaceC19717711yW.LIZLLL(c20233013zR.LJIILL * i5, AFLambdaS398S0000000_40.get$arr$(1));
                    }
                    this.LIZ.LJIILJJIL += i5;
                }
                C20233013zR c20233013zR3 = this.LIZ;
                if (i2 <= i4) {
                    z = false;
                }
                c20233013zR3.LJIJI = z;
                c20233013zR3.LJIIIZ(aweme.getAid(), aweme.getMixId());
                this.LIZ.LJIJJLI.LJLIIL(aweme);
            }
        };
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void onDestroy() {
        boolean z = DebugLog.LIZ;
        Iterator<InterfaceC20233313zU> it = this.LJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC20233313zU next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.release();
        }
        this.LJI.clear();
        C20232213zJ c20232213zJ = this.LIZ;
        if (c20232213zJ != null) {
            Iterator<C1690670tzK> it2 = c20232213zJ.LIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                C1690670tzK next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                try {
                    next2.release();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.str.pl.pla56", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void LIZ() {
        ILiveFloatViewService liveFloatViewService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteChange to ");
        sb.append(!this.LJ);
        sb.append(' ');
        DebugLog.LIZLLL("FeedPlayerController", StringBuilderCache.release(sb));
        this.LJ = !this.LJ;
        Iterator<InterfaceC20233313zU> it = this.LJI.iterator();
        while (it.hasNext()) {
            InterfaceC20233313zU next = it.next();
            if (this.LJ) {
                next.mute();
            } else {
                next.unMute();
            }
        }
        if (this.LJIIIIZZ == 0 && (liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService()) != null && liveFloatViewService.isFloatViewShowing()) {
            if (this.LJ) {
                if (HostProxy.getHostService().getLiveService().isLivePlayerClientMute()) {
                    HostProxy.getHostService().getLiveService().unMuteLivePlayerClient();
                }
            } else {
                if (HostProxy.getHostService().getLiveService().isLivePlayerClientMute()) {
                    return;
                }
                HostProxy.getHostService().getLiveService().muteLivePlayerClient();
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void LJ(int i) {
        this.LJIIIIZZ = i;
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void LIZIZ(InterfaceC19717711yW moreloader) {
        Intrinsics.checkNotNullParameter(moreloader, "moreloader");
        this.LJIIJJI = moreloader;
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void LJII(InterfaceC20233513zW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIL = listener;
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LJIIIZ = enterFrom;
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void setEnterMethod(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LJIIJ = enterMethod;
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void LJFF(InterfaceC20233313zU item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.LJI.contains(item)) {
            return;
        }
        this.LJI.add(item);
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void setAwemeList(List<? extends InterfaceC19710211xJ> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LJII = list;
        String str = this.LJIILIIL;
        if (str != null) {
            LJIIIZ(str, this.LJIILLIIL);
        }
    }

    public final int LJIIJ(String str) {
        List<? extends InterfaceC19710211xJ> list;
        if (str != null && (list = this.LJII) != null) {
            ArrayList arrayList = new ArrayList(list);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                Object obj = arrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                if (Intrinsics.areEqual(((InterfaceC19710211xJ) obj).getAid(), str)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController
    public final void LJI(boolean z, InterfaceC20233313zU item) {
        Intrinsics.checkNotNullParameter(item, "item");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onItemVisibilityChange : ");
        sb.append(z);
        DebugLog.LIZLLL("FeedPlayerController", StringBuilderCache.release(sb));
        if (z) {
            if (Intrinsics.areEqual(this.LIZJ, item)) {
                return;
            }
            if (this.LIZJ == null) {
                this.LIZJ = item;
                item.play();
                LJIIJJI();
                return;
            }
            this.LJFF.offerLast(item);
            return;
        }
        if (Intrinsics.areEqual(this.LIZJ, item)) {
            item.stop();
            this.LIZJ = null;
            InterfaceC20233313zU interfaceC20233313zUPollFirst = this.LJFF.pollFirst();
            if (interfaceC20233313zUPollFirst != null) {
                this.LIZJ = interfaceC20233313zUPollFirst;
                interfaceC20233313zUPollFirst.play();
                LJIIJJI();
                return;
            }
            return;
        }
        this.LJFF.remove(item);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            boolean r0 = r6.LJIIZILJ
            r5 = -1
            if (r0 == 0) goto L52
            if (r7 == 0) goto L3e
            java.util.List<? extends X.11xJ> r0 = r6.LJII
            if (r0 == 0) goto L3e
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r0)
            int r3 = r4.size()
            r2 = 0
        L15:
            if (r2 >= r3) goto L3e
            java.lang.Object r1 = r4.get(r2)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.11xJ r1 = (X.InterfaceC19710211xJ) r1
            java.lang.String r0 = r1.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L3b
            java.lang.String r0 = r1.getMixId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto L3b
        L36:
            if (r2 == r5) goto L3e
            r6.LJIJ = r2
        L3a:
            return
        L3b:
            int r2 = r2 + 1
            goto L15
        L3e:
            boolean r0 = r6.LJIJI
            if (r0 == 0) goto L3a
            java.util.List<? extends X.11xJ> r0 = r6.LJII
            if (r0 == 0) goto L4f
            int r0 = r0.size()
            int r0 = r0 + (-1)
        L4c:
            r6.LJIJ = r0
            return
        L4f:
            int r0 = r6.LJIJ
            goto L4c
        L52:
            int r2 = r6.LJIIJ(r7)
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20233013zR.LJIIIZ(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIIZZ(C20233013zR c20233013zR, Context context, String str, InterfaceC20233313zU item, C1690670tzK c1690670tzK, Boolean bool, boolean z, String str2, int i, Integer num, boolean z2, HashMap map, int i2) {
        ArrayList arrayList;
        IMixActivityStartService iMixActivityStartServiceLIZIZ;
        int iIntValue;
        InterfaceC20233513zW interfaceC20233513zW;
        C20232213zJ c20232213zJ;
        Aweme aweme;
        boolean z3 = z;
        String str3 = str2;
        int i3 = i;
        HashMap map2 = map;
        boolean z4 = z2;
        if ((i2 & 8) != 0) {
            c1690670tzK = null;
        }
        if ((i2 & 16) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i2 & 32) != 0) {
            z3 = false;
        }
        if ((i2 & 64) != 0) {
            str3 = null;
        }
        if ((i2 & 128) != 0) {
            i3 = 0;
        }
        if ((i2 & 256) != 0) {
            num = null;
        }
        if ((i2 & 512) != 0) {
            z4 = false;
        }
        if ((i2 & 1024) != 0) {
            map2 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        c20233013zR.LJIILLIIL = str3;
        c20233013zR.LJIIZILJ = z4;
        c20233013zR.LJIILIIL = str;
        List<? extends InterfaceC19710211xJ> list = c20233013zR.LJII;
        if (list != null) {
            Iterator<? extends InterfaceC19710211xJ> it = list.iterator();
            while (it.hasNext()) {
                C405370FoC c405370FoC = (C405370FoC) ModelUtilsKt.LIZ(C405370FoC.class, it.next());
                if (c405370FoC != null && (aweme = c405370FoC.LIZ) != null) {
                    C2333821GGz.LJ().LJII(aweme, aweme.getAid());
                }
            }
        }
        c20233013zR.LIZLLL = item;
        c20233013zR.LIZIZ = c1690670tzK;
        if (c1690670tzK != null && (c20232213zJ = c20233013zR.LIZ) != null) {
            c20232213zJ.LIZLLL = c1690670tzK;
            TypeIntrinsics.asMutableCollection(c20232213zJ.LIZ).remove(c1690670tzK);
        }
        if (str != null && (interfaceC20233513zW = c20233013zR.LJIIL) != null) {
            interfaceC20233513zW.LIZ(str, z3);
        }
        if (z4) {
            C0Y1L.LIZIZ().LIZLLL(c1690670tzK);
            C20233213zT listener = c20233013zR.LJIL;
            Intrinsics.checkNotNullParameter(listener, "listener");
            C1296670jjq.LIZ = new WeakReference<>(listener);
            List<? extends InterfaceC19710211xJ> list2 = c20233013zR.LJII;
            if (list2 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list2) {
                    if (Intrinsics.areEqual(((InterfaceC19710211xJ) obj).getMixId(), c20233013zR.LJIILLIIL)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String aid = ((InterfaceC19710211xJ) it2.next()).getAid();
                    if (aid != null) {
                        arrayList.add(aid);
                    }
                }
            } else {
                arrayList = null;
            }
            if (map2 != null) {
                map2.put("item_id_list", String.valueOf(arrayList));
                map2.put("need_auto_spread_desc", String.valueOf(bool));
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMixActivityStartService.class, false);
            if (serviceFromMap != null) {
                iMixActivityStartServiceLIZIZ = (IMixActivityStartService) serviceFromMap;
            } else {
                iMixActivityStartServiceLIZIZ = ActivityStartService.LIZIZ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://mix_video/panel_table?hide_panel=1&previous_page=");
            sb.append(c20233013zR.LJIIIZ);
            sb.append('_');
            sb.append(c20233013zR.LJIIJ);
            sb.append("&from_order=");
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 1;
            }
            sb.append(iIntValue);
            sb.append("&mix_id=");
            sb.append(str3);
            sb.append("&group_id=");
            sb.append(str);
            sb.append("&mix_type=");
            sb.append(i3);
            iMixActivityStartServiceLIZIZ.LIZ(context, Uri.parse(StringBuilderCache.release(sb)), map2);
            return;
        }
        C20233413zV c20233413zV = new C20233413zV();
        c20233413zV.LIZ = c20233013zR.LJII;
        c20233413zV.LIZIZ = c20233013zR.LJIIJJI;
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute.dataExtension(AwemeDetailDataExtension.class, c20233413zV);
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        if (str != null) {
            detailFeedParam.setAid(str);
        }
        if (detailFeedParam.getEnterFrom() != null) {
            if (z3) {
                detailFeedParam.setEnterFrom(c20233013zR.LJIIIZ);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c20233013zR.LJIIIZ);
                sb2.append('_');
                sb2.append(c20233013zR.LJIIJ);
                detailFeedParam.setEnterFrom(StringBuilderCache.release(sb2));
            }
        }
        detailFeedParam.extra.put("need_auto_spread_desc", String.valueOf(bool));
        detailFeedParam.setLiveEnterMethodValue(c20233013zR.LJIIJ);
        if (map2 != null) {
            detailFeedParam.logExtra.putAll(map2);
        }
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        if (c1690670tzK != null) {
            detailFeedRouterBuildRoute.continuePlay(c1690670tzK, -1L);
        }
        detailFeedRouterBuildRoute.listener(c20233013zR.LJIJJLI, (LifecycleOwner) context);
        detailFeedRouterBuildRoute.open();
    }
}

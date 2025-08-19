package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer;

import X.AbstractC1597600rZD;
import X.C07OK;
import X.C1414510mnu;
import X.C1589730rMW;
import X.C1590780rOD;
import X.C1597540rZ7;
import X.C1597610rZE;
import X.C1597680rZL;
import X.C1597700rZN;
import X.C1597760rZT;
import X.C1597770rZU;
import X.C1597790rZW;
import X.C1674706aM;
import X.C1756906nc;
import X.C2430809Xr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1591810rPs;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597630rZG;
import X.InterfaceC1597720rZP;
import X.InterfaceC1597730rZQ;
import X.InterfaceC1597740rZR;
import X.InterfaceC1758406nr;
import X.InterfaceC1773006qD;
import X.RunnableC1597640rZH;
import X.RunnableC1597660rZJ;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BizAdMsgPanelViewManager;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.PSHighlightType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.CleanStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ConflictStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.DiscardReason;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ShowFinishType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.PSTopContainer;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.DanmakuCarnivalTrayManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.MatchMsgViewManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes27.dex */
public final class PSTopContainer implements InterfaceC1597590rZC {
    public final FrameLayout LIZ;
    public final DataCenter LIZIZ;
    public InterfaceC1597630rZG LIZJ;
    public boolean LIZLLL;
    public final Map<String, InterfaceC1597720rZP> LJ;
    public final Map<InterfaceC1597740rZR, FrameLayout> LJFF;
    public final Map<String, Disposable> LJI;
    public final Map<String, C1597680rZL> LJII;
    public final Lazy LJIIIIZZ;
    public final List<InterfaceC1597730rZQ> LJIIIZ;
    public Disposable LJIIJ;
    public final Lazy LJIIJJI;
    public final long LJIIL;
    public long LJIILIIL;
    public final RunnableC1597640rZH LJIILJJIL;
    public final Context LJIILL;
    public final Map<InterfaceC1597630rZG, AbsPSHighlightComp> LJIILLIIL;

    @Override // X.InterfaceC1597590rZC
    public final Context getContext() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC1597590rZC
    public final DataCenter getDataCenter() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1597590rZC
    public final ViewGroup getRoot() {
        return this.LIZ;
    }

    public final Handler LJIIL() {
        return (Handler) this.LJIIIIZZ.getValue();
    }

    @Override // X.InterfaceC1597590rZC
    public final InterfaceC1591810rPs getRoomContext() {
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            return iRoomContextService.getRoomDataContext(this.LIZIZ, 0L);
        }
        return null;
    }

    @Override // X.InterfaceC1597590rZC
    public final void onDestroy() {
        if (!this.LIZLLL) {
            return;
        }
        C1597700rZN.LIZ("onDestroy");
        this.LIZLLL = false;
        Disposable disposable = this.LJIIJ;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC1597630rZG interfaceC1597630rZG = this.LIZJ;
        if (interfaceC1597630rZG != null) {
            LJI(interfaceC1597630rZG, interfaceC1597630rZG.LJIIL(this, null));
            LJIILL(interfaceC1597630rZG, ShowFinishType.DESTROY);
            this.LIZJ = null;
        }
        Iterator it = ((HashMap) this.LJ).entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC1597720rZP) ((Map.Entry) it.next()).getValue()).onUnload();
        }
        ((HashMap) this.LJ).clear();
        QmiHandler.removeCallbacksAndMessages2(LJIIL(), null);
        ((HashMap) this.LJII).clear();
        ((ArrayList) this.LJIIIZ).clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
        ((HashMap) this.LJFF).clear();
        Iterator it2 = ((HashMap) this.LJI).entrySet().iterator();
        while (it2.hasNext()) {
            ((Disposable) ((Map.Entry) it2.next()).getValue()).dispose();
        }
        ((HashMap) this.LJI).clear();
        ((LinkedHashMap) this.LJIILLIIL).clear();
    }

    @Override // X.InterfaceC1597590rZC
    public final void onCreate() {
        IRoom value;
        IRoom value2;
        Object likeEggTopViewManager;
        InterfaceC1162704Zy<ViewGroup> interfaceC1162704ZyTi1;
        ViewGroup value3;
        InterfaceC1162204Zt<IRoom> room;
        InterfaceC1162204Zt<IRoom> room2;
        if (this.LIZLLL) {
            return;
        }
        C1597700rZN.LIZ("onCreate");
        this.LIZLLL = true;
        this.LJIIJ = RxBus.LIZJ().LIZIZ(C1597760rZT.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 855), 380));
        ArrayList arrayList = new ArrayList();
        InterfaceC1591810rPs roomContext = getRoomContext();
        BizAdMsgPanelViewManager bizAdMsgPanelViewManagerLJII = null;
        if (roomContext != null && (room2 = roomContext.getRoom()) != null) {
            value = room2.getValue();
        } else {
            value = null;
        }
        if (PublicScreenABHelper.LIZ(value) && !PublicScreenABHelper.LJJIIJ) {
            arrayList.add(new C1597790rZW());
        }
        InterfaceC1591810rPs roomContext2 = getRoomContext();
        if (roomContext2 != null && (room = roomContext2.getRoom()) != null) {
            value2 = room.getValue();
        } else {
            value2 = null;
        }
        if (PublicScreenABHelper.LIZ(value2) && PublicScreenABHelper.LJJIIJ) {
            arrayList.add(new C1597540rZ7());
        }
        arrayList.add(new DanmakuCarnivalTrayManager());
        InterfaceC1758406nr interfaceC1758406nr = (InterfaceC1758406nr) VSScopeUtil.INSTANCE.provideService(InterfaceC1758406nr.class);
        if (interfaceC1758406nr != null) {
            likeEggTopViewManager = interfaceC1758406nr.getLikeEggTopViewManager(this.LJIILL, this.LIZIZ);
        } else {
            likeEggTopViewManager = null;
        }
        if ((likeEggTopViewManager instanceof InterfaceC1597720rZP) && likeEggTopViewManager != null) {
            arrayList.add(likeEggTopViewManager);
        }
        if (C07OK.LIZ.getValue().getEnableBusinessBarrage()) {
            InterfaceC1773006qD interfaceC1773006qDLJIIJ = C1756906nc.LJIIJ();
            if (interfaceC1773006qDLJIIJ != null) {
                bizAdMsgPanelViewManagerLJII = interfaceC1773006qDLJIIJ.LJII(this.LJIILL, this.LIZ, this.LIZIZ);
            }
            if ((bizAdMsgPanelViewManagerLJII instanceof InterfaceC1597720rZP) && bizAdMsgPanelViewManagerLJII != null) {
                arrayList.add(bizAdMsgPanelViewManagerLJII);
            }
        }
        if (C1414510mnu.LIZ.getValue().booleanValue()) {
            arrayList.add(new C1597770rZU());
        }
        if (new SettingKey<Boolean>() { // from class: X.0rZO
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.LIZIZ, null);
            if (interfaceC1583400rCJLIZ != null && (interfaceC1162704ZyTi1 = interfaceC1583400rCJLIZ.Ti1()) != null && (value3 = interfaceC1162704ZyTi1.getValue()) != null) {
                arrayList.add(new MatchMsgViewManager(value3));
            } else {
                SafetyGuard.ensureNotReachHere("matchTrayRootView is null");
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LIZJ((InterfaceC1597720rZP) it.next());
        }
    }

    public static void LJIILJJIL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.e("PSTopContainer", msg);
    }

    @Override // X.InterfaceC1597590rZC
    public final void LIZIZ(final AbstractC1597600rZD view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJIIL().post(new Runnable() { // from class: X.0rZF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PSTopContainer pSTopContainer = this.a;
                InterfaceC1597630rZG interfaceC1597630rZG = view;
                if (!pSTopContainer.LIZLLL) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request show after destroy. ");
                    sb.append(PSTopContainer.LJIIJJI(interfaceC1597630rZG));
                    PSTopContainer.LJIILJJIL(StringBuilderCache.release(sb));
                    return;
                }
                if (interfaceC1597630rZG.LJ() == ConflictStrategy.INTERRUPT) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("priorityLowerStrategy cannot be INTERRUPT. ");
                    sb2.append(PSTopContainer.LJIIJJI(interfaceC1597630rZG));
                    PSTopContainer.LJIILJJIL(StringBuilderCache.release(sb2));
                } else if (interfaceC1597630rZG.LJIIIIZZ() == ConflictStrategy.DISCARD) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("priorityHigherStrategy cannot be DISCARD. ");
                    sb3.append(PSTopContainer.LJIIJJI(interfaceC1597630rZG));
                    PSTopContainer.LJIILJJIL(StringBuilderCache.release(sb3));
                } else if (interfaceC1597630rZG.LIZLLL() <= 0 && interfaceC1597630rZG.getDuration() < 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("neither endTimestamp nor duration is provided. ");
                    sb4.append(PSTopContainer.LJIIJJI(interfaceC1597630rZG));
                    PSTopContainer.LJIILJJIL(StringBuilderCache.release(sb4));
                } else {
                    int priority = interfaceC1597630rZG.getType().getPriority();
                    if (priority >= 0 && priority < 101) {
                        if (pSTopContainer.LJFF(interfaceC1597630rZG)) {
                            InterfaceC1597630rZG interfaceC1597630rZG2 = pSTopContainer.LIZJ;
                            if (interfaceC1597630rZG2 == null) {
                                return;
                            }
                            interfaceC1597630rZG2.LJIIIZ(pSTopContainer, interfaceC1597630rZG);
                            return;
                        }
                        if (interfaceC1597630rZG.LJIIJ() > 0) {
                            long jLJIIJ = interfaceC1597630rZG.LJIIJ() - System.currentTimeMillis();
                            if (jLJIIJ > 0) {
                                pSTopContainer.LJII(interfaceC1597630rZG, interfaceC1597630rZG.LJIIJ(), jLJIIJ);
                                return;
                            }
                            if ((-jLJIIJ) / 1000 <= interfaceC1597630rZG.LJIILIIL()) {
                                pSTopContainer.LJIJJLI(new C1597680rZL(interfaceC1597630rZG, interfaceC1597630rZG.LJIIJ()));
                                return;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("view is expired. ");
                            sb5.append(PSTopContainer.LJIIJJI(interfaceC1597630rZG));
                            C1597700rZN.LIZ(StringBuilderCache.release(sb5));
                            interfaceC1597630rZG.LIZIZ(DiscardReason.EXPIRED);
                            return;
                        }
                        if (interfaceC1597630rZG.getDelayTime() > 0) {
                            long delayTime = 1000 * interfaceC1597630rZG.getDelayTime();
                            pSTopContainer.LJII(interfaceC1597630rZG, System.currentTimeMillis() + delayTime, delayTime);
                            return;
                        } else {
                            pSTopContainer.LJIJJLI(new C1597680rZL(interfaceC1597630rZG, System.currentTimeMillis()));
                            return;
                        }
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("invalid priority ");
                    sb6.append(interfaceC1597630rZG.getType().getPriority());
                    sb6.append(". ");
                    sb6.append(PSTopContainer.LJIIJJI(interfaceC1597630rZG));
                    PSTopContainer.LJIILJJIL(StringBuilderCache.release(sb6));
                }
                interfaceC1597630rZG.LIZIZ(DiscardReason.INVALID);
            }
        });
    }

    public static String LJIIJJI(InterfaceC1597630rZG interfaceC1597630rZG) {
        if (interfaceC1597630rZG == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id=");
        sb.append(interfaceC1597630rZG.getId());
        sb.append(" type=");
        sb.append(interfaceC1597630rZG.getType());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1597590rZC
    public final void LIZ(InterfaceC1597730rZQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZLLL) {
            LJIILJJIL("register show listener after destroy");
        } else if (!((ArrayList) this.LJIIIZ).contains(listener)) {
            ((ArrayList) this.LJIIIZ).add(listener);
        }
    }

    public final boolean LJFF(InterfaceC1597630rZG interfaceC1597630rZG) {
        InterfaceC1597630rZG interfaceC1597630rZG2 = this.LIZJ;
        if (interfaceC1597630rZG2 == null || !Intrinsics.areEqual(interfaceC1597630rZG2.getType(), interfaceC1597630rZG.getType()) || !interfaceC1597630rZG2.LJFF() || !interfaceC1597630rZG.LJFF() || !interfaceC1597630rZG2.LJI(interfaceC1597630rZG)) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ(InterfaceC1597630rZG interfaceC1597630rZG) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceShow ");
        sb.append(LJIIJJI(interfaceC1597630rZG));
        sb.append(". cur ");
        sb.append(LJIIJJI(this.LIZJ));
        C1597700rZN.LIZ(StringBuilderCache.release(sb));
        LJIIJ(interfaceC1597630rZG, false);
        LJIIIIZZ(interfaceC1597630rZG);
    }

    public final FrameLayout LJIILIIL(InterfaceC1597740rZR interfaceC1597740rZR) {
        FrameLayout frameLayout = (FrameLayout) ((HashMap) this.LJFF).get(interfaceC1597740rZR);
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(this.LIZ.getContext());
            this.LIZ.addView(frameLayout2, new ViewGroup.LayoutParams(-1, -1));
            ((HashMap) this.LJFF).put(interfaceC1597740rZR, frameLayout2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create wrap view for ");
            sb.append(interfaceC1597740rZR);
            C1597700rZN.LIZ(StringBuilderCache.release(sb));
            return frameLayout2;
        }
        return frameLayout;
    }

    public final void LJIJI(C1597680rZL c1597680rZL) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queue ");
        sb.append(LJIIJJI(c1597680rZL.LIZ));
        C1597700rZN.LIZ(StringBuilderCache.release(sb));
        ((PriorityQueue) this.LJIIJJI.getValue()).add(c1597680rZL);
    }

    @Override // X.InterfaceC1597590rZC
    public final void LIZJ(InterfaceC1597720rZP manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!this.LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register view manger ");
            sb.append(manager.getId());
            sb.append(" after destroy");
            LJIILJJIL(StringBuilderCache.release(sb));
            return;
        }
        if (((HashMap) this.LJ).containsKey(manager.getId())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register view manager ");
            sb2.append(manager.getId());
            sb2.append(" twice");
            LJIILJJIL(StringBuilderCache.release(sb2));
            return;
        }
        ((HashMap) this.LJ).put(manager.getId(), manager);
        manager.LIZIZ(this);
    }

    @Override // X.InterfaceC1597590rZC
    public final void LJ(final InterfaceC1597630rZG view) {
        String id;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.LIZLLL) {
            InterfaceC1597630rZG interfaceC1597630rZG = this.LIZJ;
            String id2 = null;
            if (interfaceC1597630rZG != null) {
                id = interfaceC1597630rZG.getId();
            } else {
                id = null;
            }
            if (!Intrinsics.areEqual(id, view.getId())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyShowFinish failed. curId=");
                InterfaceC1597630rZG interfaceC1597630rZG2 = this.LIZJ;
                if (interfaceC1597630rZG2 != null) {
                    id2 = interfaceC1597630rZG2.getId();
                }
                sb.append(id2);
                sb.append(". viewId=");
                sb.append(view.getId());
                LJIILJJIL(StringBuilderCache.release(sb));
                return;
            }
            if (view.LIZLLL() <= 0 && view.getDuration() <= 0) {
                if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    LJIIL().post(new Runnable() { // from class: X.0rZM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJ(view);
                        }
                    });
                } else {
                    LJIJ(view, ShowFinishType.NORMAL);
                }
            }
        }
    }

    public final void LJIIIIZZ(InterfaceC1597630rZG interfaceC1597630rZG) {
        final long j;
        if (C1589730rMW.LIZ(this.LIZIZ)) {
            IPublicScreenService iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class);
            if (iPublicScreenService != null) {
                String id = interfaceC1597630rZG.getId();
                C2430809Xr c2430809XrLIZJ = interfaceC1597630rZG.LIZJ();
                final long j2 = 100;
                if (c2430809XrLIZJ != null) {
                    j = c2430809XrLIZJ.c;
                } else {
                    j = 100;
                }
                C2430809Xr c2430809XrLIZJ2 = interfaceC1597630rZG.LIZJ();
                if (c2430809XrLIZJ2 != null) {
                    j2 = c2430809XrLIZJ2.b;
                }
                AbsPSHighlightComp absPSHighlightCompCreateFastHighlightComp = iPublicScreenService.createFastHighlightComp(id, new PSHighlightType(j, j2) { // from class: X.0rUX
                    public final long LIZIZ;
                    public final long LIZJ;

                    @Override // X.InterfaceC1594660rUT
                    public final long LIZIZ() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC1594660rUT
                    public final long LIZJ() {
                        return this.LIZJ;
                    }

                    {
                        this.LIZIZ = j;
                        this.LIZJ = j2;
                    }
                }, this.LJIILL, this.LIZIZ, new ALambdaS505S0200000_32(this, interfaceC1597630rZG, 222));
                if (absPSHighlightCompCreateFastHighlightComp != null) {
                    this.LJIILLIIL.put(interfaceC1597630rZG, absPSHighlightCompCreateFastHighlightComp);
                    absPSHighlightCompCreateFastHighlightComp.LJIIZILJ();
                    return;
                }
                return;
            }
            return;
        }
        LJIIZILJ(interfaceC1597630rZG);
    }

    public final void LJIIZILJ(InterfaceC1597630rZG interfaceC1597630rZG) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do show ");
        sb.append(LJIIJJI(interfaceC1597630rZG));
        C1597700rZN.LIZ(StringBuilderCache.release(sb));
        this.LIZJ = interfaceC1597630rZG;
        UtilityKotlinExtentionsKt.LJIL(LJIILIIL(interfaceC1597630rZG.getType()));
        Iterator it = ((ArrayList) this.LJIIIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1597730rZQ) it.next()).LJIIIIZZ(interfaceC1597630rZG);
        }
        interfaceC1597630rZG.LJII(this);
        if (this.LJIILIIL <= 0) {
            this.LJIILIIL = System.currentTimeMillis() + this.LJIIL;
            LJIIL().postDelayed(this.LJIILJJIL, this.LJIIL);
        } else {
            this.LJIILIIL = System.currentTimeMillis() + this.LJIIL;
        }
        if (interfaceC1597630rZG.LIZLLL() > 0) {
            long jLIZLLL = interfaceC1597630rZG.LIZLLL() - System.currentTimeMillis();
            if (jLIZLLL <= 0) {
                LJIJ(interfaceC1597630rZG, ShowFinishType.TIMEOUT);
                return;
            } else {
                LJIJJ(interfaceC1597630rZG, jLIZLLL);
                return;
            }
        }
        if (interfaceC1597630rZG.getDuration() <= 0) {
            return;
        }
        LJIJJ(interfaceC1597630rZG, interfaceC1597630rZG.getDuration() * 1000);
    }

    public final void LJIJJLI(C1597680rZL c1597680rZL) {
        InterfaceC1597630rZG interfaceC1597630rZG = c1597680rZL.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShow ");
        sb.append(LJIIJJI(interfaceC1597630rZG));
        sb.append(". cur: ");
        sb.append(LJIIJJI(this.LIZJ));
        C1597700rZN.LIZ(StringBuilderCache.release(sb));
        InterfaceC1597630rZG interfaceC1597630rZG2 = this.LIZJ;
        if (interfaceC1597630rZG2 != null) {
            int priority = interfaceC1597630rZG.getType().getPriority() - interfaceC1597630rZG2.getType().getPriority();
            if (priority > 0) {
                int i = C1597610rZE.LIZ[interfaceC1597630rZG.LJIIIIZZ().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            SafetyGuard.ensureNotReachHere("priority higher. discard");
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    LJIIIZ(interfaceC1597630rZG);
                    return;
                }
                LJIJI(c1597680rZL);
                return;
            }
            if (priority == 0) {
                int i2 = C1597610rZE.LIZ[interfaceC1597630rZG.LJIIJJI().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            C1597700rZN.LIZ("priority equal. discard");
                            interfaceC1597630rZG.LIZIZ(DiscardReason.CONFLICT);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    LJIIIZ(interfaceC1597630rZG);
                    return;
                }
                LJIJI(c1597680rZL);
                return;
            }
            int i3 = C1597610rZE.LIZ[interfaceC1597630rZG.LJ().ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        C1597700rZN.LIZ("priority lower. discard");
                        interfaceC1597630rZG.LIZIZ(DiscardReason.CONFLICT);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                SafetyGuard.ensureNotReachHere("priority lower. interrupt");
                return;
            }
            LJIJI(c1597680rZL);
            return;
        }
        LJIIIIZZ(interfaceC1597630rZG);
    }

    public final void LJIILL(InterfaceC1597630rZG interfaceC1597630rZG, ShowFinishType showFinishType) {
        Iterator<InterfaceC1597730rZQ> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            it.next().LJII(interfaceC1597630rZG, showFinishType);
        }
    }

    public final void LJI(InterfaceC1597630rZG interfaceC1597630rZG, CleanStrategy cleanStrategy) {
        InterfaceC1597740rZR type = interfaceC1597630rZG.getType();
        ViewGroup viewGroup = (ViewGroup) ((HashMap) this.LJFF).get(type);
        if (viewGroup == null) {
            return;
        }
        int i = C1597610rZE.LIZIZ[cleanStrategy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ((HashMap) this.LJFF).remove(type);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, viewGroup);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
        }
        UtilityKotlinExtentionsKt.LJIJI(viewGroup);
    }

    public final void LJIIJ(InterfaceC1597630rZG interfaceC1597630rZG, boolean z) {
        InterfaceC1597630rZG interfaceC1597630rZG2 = this.LIZJ;
        if (interfaceC1597630rZG2 != null) {
            Disposable disposable = (Disposable) ((HashMap) this.LJI).remove(interfaceC1597630rZG2.getId());
            if (disposable != null) {
                disposable.dispose();
            }
            LJI(interfaceC1597630rZG2, interfaceC1597630rZG2.LJIIL(this, interfaceC1597630rZG));
            this.LIZJ = null;
            LJIILL(interfaceC1597630rZG2, ShowFinishType.INTERRUPT);
        }
        if (z) {
            LJIIL().post(new RunnableC1597660rZJ(this));
        }
    }

    public final void LJIILLIIL(InterfaceC1597630rZG interfaceC1597630rZG, ShowFinishType showFinishType) {
        this.LJIILLIIL.remove(interfaceC1597630rZG);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowFinish ");
        sb.append(LJIIJJI(interfaceC1597630rZG));
        sb.append(" finishType=");
        sb.append(showFinishType);
        C1597700rZN.LIZ(StringBuilderCache.release(sb));
        LJI(interfaceC1597630rZG, interfaceC1597630rZG.LIZ(this));
        this.LIZJ = null;
        LJIILL(interfaceC1597630rZG, showFinishType);
        LJIIL().post(new RunnableC1597660rZJ(this));
    }

    public final void LJIJ(InterfaceC1597630rZG interfaceC1597630rZG, ShowFinishType showFinishType) {
        if (C1589730rMW.LIZ(this.LIZIZ)) {
            AbsPSHighlightComp absPSHighlightComp = (AbsPSHighlightComp) ((LinkedHashMap) this.LJIILLIIL).get(interfaceC1597630rZG);
            if (absPSHighlightComp != null) {
                absPSHighlightComp.LJIILLIIL("finish_type", showFinishType);
                absPSHighlightComp.LIZIZ();
                return;
            }
            return;
        }
        LJIILLIIL(interfaceC1597630rZG, showFinishType);
    }

    public final void LJIJJ(InterfaceC1597630rZG interfaceC1597630rZG, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start countdown ");
        sb.append(j);
        sb.append("ms. ");
        sb.append(LJIIJJI(interfaceC1597630rZG));
        C1597700rZN.LIZ(StringBuilderCache.release(sb));
        Disposable disposable = (Disposable) ((HashMap) this.LJI).get(interfaceC1597630rZG.getId());
        if (disposable != null) {
            disposable.dispose();
        }
        ((HashMap) this.LJI).put(interfaceC1597630rZG.getId(), Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, interfaceC1597630rZG, 223), 380)));
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0rZH] */
    public PSTopContainer(FrameLayout rootView, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = rootView;
        this.LIZIZ = dataCenter;
        this.LJ = new HashMap();
        this.LJFF = new HashMap();
        this.LJI = new HashMap();
        this.LJII = new HashMap();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy((PSTopContainer$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.PSTopContainer$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PSTopContainer$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJIIIZ = new ArrayList();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(345));
        Intrinsics.checkNotNullExpressionValue(C1590780rOD.LIZ.getValue(), "getValue(...)");
        this.LJIIL = RangesKt___RangesKt.coerceAtLeast(r1.LIZIZ(), 1) * 1000;
        this.LJIILIIL = -1L;
        this.LJIILJJIL = new Runnable() { // from class: X.0rZH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = this.a.LJIILIIL - System.currentTimeMillis();
                if (jCurrentTimeMillis <= 0) {
                    PSTopContainer pSTopContainer = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(PSTopContainer.LJIIJJI(this.a.LIZJ));
                    sb.append(" timeout, force stop. maxShowDuration=");
                    sb.append(this.a.LJIIL);
                    String strRelease = StringBuilderCache.release(sb);
                    pSTopContainer.getClass();
                    C1597700rZN.LIZ(strRelease);
                    PSTopContainer pSTopContainer2 = this.a;
                    pSTopContainer2.LJIILIIL = -1L;
                    pSTopContainer2.LJIIJ(null, true);
                    return;
                }
                this.a.LJIIL().postDelayed(this, jCurrentTimeMillis);
            }
        };
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJIILL = context;
        this.LJIILLIIL = new LinkedHashMap();
    }

    @Override // X.InterfaceC1597590rZC
    public final void LIZLLL(InterfaceC1597630rZG source, View view, ViewGroup.LayoutParams layoutParams) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.LIZLLL) {
            return;
        }
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        FrameLayout frameLayoutLJIILIIL = LJIILIIL(source.getType());
        if (layoutParams != null) {
            frameLayoutLJIILIIL.addView(view, layoutParams);
        } else {
            frameLayoutLJIILIIL.addView(view);
        }
        if (!Intrinsics.areEqual(source, this.LIZJ)) {
            UtilityKotlinExtentionsKt.LJIJI(frameLayoutLJIILIIL);
        }
    }

    public final void LJII(final InterfaceC1597630rZG interfaceC1597630rZG, long j, long j2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delay show. delayMillis=");
        sb.append(j2);
        sb.append(' ');
        sb.append(LJIIJJI(interfaceC1597630rZG));
        C1597700rZN.LIZ(StringBuilderCache.release(sb));
        ((HashMap) this.LJII).put(interfaceC1597630rZG.getId(), new C1597680rZL(interfaceC1597630rZG, j));
        LJIIL().postDelayed(new Runnable() { // from class: X.0rZI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJFF(interfaceC1597630rZG)) {
                    PSTopContainer pSTopContainer = this.a;
                    InterfaceC1597630rZG interfaceC1597630rZG2 = pSTopContainer.LIZJ;
                    if (interfaceC1597630rZG2 != null) {
                        interfaceC1597630rZG2.LJIIIZ(pSTopContainer, interfaceC1597630rZG);
                        return;
                    }
                    return;
                }
                C1597680rZL c1597680rZL = (C1597680rZL) ((HashMap) this.a.LJII).remove(interfaceC1597630rZG.getId());
                if (c1597680rZL == null) {
                    return;
                }
                this.a.LJIJJLI(c1597680rZL);
            }
        }, j2);
    }
}

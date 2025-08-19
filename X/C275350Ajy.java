package X;

import Y.ACListenerS43S0100000_6;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.TimeCostUtil;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.connect.PlatformPlayerInnerDrawOptimizer;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.chatroom.utils.PlayLayoutSeiCache;
import com.bytedance.android.livesdk.config.LIVE_PLAYER_SMOOTH_ENTER_ROOM;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.performance.event.EventType;
import com.bytedance.android.livesdk.performance.fwatchdog.RenderFrameOptManager;
import com.bytedance.android.livesdk.popup.manager.LivePopupWindow;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.live.EntryType;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Ajy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C275350Ajy implements LiveVerticalViewPager.IExtPageChangeListener {
    public int a = -1;
    public InterfaceC275220Ajl b;
    public InterfaceC275220Ajl c;
    public final C276660Am5 d;
    public final SparseBooleanArray e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f1358m;
    public int n;
    public long o;
    public long p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C271440Adf f1359t;

    /* JADX WARN: Removed duplicated region for block: B:158:0x04bb  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C275350Ajy.onPageSelected(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x08ab  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0908  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r36, X.InterfaceC275220Ajl r37, long r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C275350Ajy.LJ(int, X.0Ajl, long):void");
    }

    public final boolean LJIIL() {
        return ((PlayerSurfaceRenderConfig) LivePlayer.playerService().getConfig(PlayerSurfaceRenderConfig.class)).LIZJ();
    }

    public final void LIZIZ() {
        InterfaceC275220Ajl interfaceC275220Ajl = this.b;
        if (interfaceC275220Ajl != null && interfaceC275220Ajl.getFragment() != null) {
            String strGenRoomIdentify = CMCIdentifyGen.genRoomIdentify(this.p, this.b.getFragment().hashCode());
            GlobalHandler.cmcUnloadTasksAndPauseDispatch(strGenRoomIdentify);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearMainThreadTasks end identify=");
            sb.append(strGenRoomIdentify);
            ALogger.i("InteractionShowScheduler", StringBuilderCache.release(sb));
        }
    }

    public final void LJIIJ() {
        ALogger.e("wujl", "releaseFarawayPlayer");
        int currentItem = this.f1359t.v2.getCurrentItem();
        ArrayList arrayList = new ArrayList();
        int count = this.f1359t.V2.getCount();
        for (int i = 0; i < this.e.size(); i++) {
            int iKeyAt = this.e.keyAt(i);
            if (iKeyAt >= 0 && iKeyAt < count && Math.abs(iKeyAt - currentItem) > 1) {
                arrayList.add(Integer.valueOf(iKeyAt));
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            this.e.delete(iIntValue);
            InterfaceC275220Ajl interfaceC275220AjlLJJII = this.f1359t.V2.LJJII(iIntValue);
            if (interfaceC275220AjlLJJII != null) {
                if (!interfaceC275220AjlLJJII.getRealAction().isInWormhole()) {
                    interfaceC275220AjlLJJII.getRealAction().stopPlayerForNextRoomPrePullStream();
                }
                if (!LJIIL()) {
                    interfaceC275220AjlLJJII.getRealAction().detachSurfaceView();
                }
            }
        }
        InterfaceC275220Ajl interfaceC275220AjlLJJII2 = this.f1359t.V2.LJJII(currentItem);
        if (interfaceC275220AjlLJJII2 != null && !LJIIL()) {
            interfaceC275220AjlLJJII2.getRealAction().attachSurfaceView();
        }
        this.r = currentItem;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseFarawayPlayer index ");
        sb.append(currentItem);
        ALogger.e("MultiPlayerPrePullStream", StringBuilderCache.release(sb));
    }

    public final ILivePlayerClient LJFF(int i) {
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        if (i < 0 || i >= this.f1359t.V2.getCount() || (interfaceC275220AjlLJJII = this.f1359t.V2.LJJII(i)) == null || interfaceC275220AjlLJJII.getRealAction() == null || (iLivePlatformPlayerRoomPlayerContext = interfaceC275220AjlLJJII.getRealAction().roomPlayerContext()) == null) {
            return null;
        }
        return iLivePlatformPlayerRoomPlayerContext.player();
    }

    public final void LJIIJJI(int i) {
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        ILivePlayerClient iLivePlayerClientLJFF = LJFF(i);
        if (iLivePlayerClientLJFF != null) {
            iLivePlayerClientLJFF.unmute("OnPageChangeListener.stopOtherPlayer");
        }
        HashSet hashSet = new HashSet();
        ILivePlayerClient iLivePlayerClientLJFF2 = LJFF(i + 1);
        if (C277910Ao6.LIZ.getValue().booleanValue() && iLivePlayerClientLJFF2 != null) {
            iLivePlayerClientLJFF2.mute("OnPageChangeListener.stopOtherPlayer");
            hashSet.add(iLivePlayerClientLJFF2);
        }
        InterfaceC275220Ajl interfaceC275220AjlJV = this.f1359t.JV();
        if (interfaceC275220AjlJV != null && interfaceC275220AjlJV.getRealAction() != null && (iLivePlatformPlayerRoomPlayerContext = interfaceC275220AjlJV.getRealAction().roomPlayerContext()) != null && iLivePlatformPlayerRoomPlayerContext.player() != null && iLivePlatformPlayerRoomPlayerContext.player().isPrePrepare() && iLivePlayerClientLJFF2 != null) {
            hashSet.add(iLivePlayerClientLJFF2);
        }
        ILivePlayerClient iLivePlayerClientLJFF3 = LJFF(this.f1359t.R4.LJFF());
        if (iLivePlayerClientLJFF3 != null) {
            iLivePlayerClientLJFF3.mute("OnPageChangeListener.stopOtherPlayer1");
            hashSet.add(iLivePlayerClientLJFF3);
        }
        LivePlatformPlayerManager.stopOtherRoomPlayerClient(iLivePlayerClientLJFF, hashSet);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveVerticalViewPager.IExtPageChangeListener
    public final void Zg(boolean z) {
        String str;
        Room nextFeedRoom;
        if (C275530AkG.LIZ.getValue().booleanValue() && (str = this.f1359t.P0) != null && str.startsWith("homepage_hot") && z) {
            C271440Adf c271440Adf = this.f1359t;
            if ((c271440Adf.P2 instanceof DrawRoomListProvider) && c271440Adf.g5 == 0 && c271440Adf.V2.getCount() == 1) {
                DrawRoomListProvider drawRoomListProvider = (DrawRoomListProvider) this.f1359t.P2;
                IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                if (iHostBusiness != null) {
                    nextFeedRoom = iHostBusiness.getNextFeedRoom();
                } else {
                    nextFeedRoom = null;
                }
                drawRoomListProvider.LJJLIIIJJI(nextFeedRoom);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveVerticalViewPager.IExtPageChangeListener
    public final boolean handleDetermineTargetPage(int i) {
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        InterfaceC275220Ajl interfaceC275220AjlLJJII2;
        InterfaceC275220Ajl interfaceC275220AjlLJJII3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchFarawayPlayer index ");
        sb.append(i);
        sb.append("curent：");
        sb.append(this.r);
        ALogger.e("LiveRoomFragment", StringBuilderCache.release(sb));
        ILivePlayerClient iLivePlayerClientLJFF = LJFF(i);
        if ((iLivePlayerClientLJFF != null && !Boolean.TRUE.equals(iLivePlayerClientLJFF.getEventHub().getFirstFrame().getValue())) || (interfaceC275220AjlLJJII = this.f1359t.V2.LJJII(i)) == null) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0 && (interfaceC275220AjlLJJII3 = this.f1359t.V2.LJJII(i2)) != null) {
            interfaceC275220AjlLJJII3.getRealAction().ensureMute(true);
            interfaceC275220AjlLJJII3.getRealAction().detachSurfaceView();
        }
        int i3 = i + 1;
        if (i3 < this.f1359t.V2.getCount() && (interfaceC275220AjlLJJII2 = this.f1359t.V2.LJJII(i3)) != null) {
            interfaceC275220AjlLJJII2.getRealAction().ensureMute(true);
            interfaceC275220AjlLJJII2.getRealAction().detachSurfaceView();
        }
        interfaceC275220AjlLJJII.getRealAction().attachSurfaceView();
        this.r = i;
        return true;
    }

    public final void LJIIIZ(int i) {
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        boolean zIsPrePrepare;
        int i2;
        ALogger.e("wujl", "releaseAllUselessPlayer");
        C274650Aiq c274650Aiq = this.f1359t.V2;
        if (c274650Aiq != null && i >= 0 && i < c274650Aiq.getCount()) {
            InterfaceC275220Ajl interfaceC275220AjlLJJII2 = this.f1359t.V2.LJJII(i);
            if (C277910Ao6.LIZ.getValue().booleanValue() && (i2 = i + 1) < this.f1359t.V2.getCount()) {
                interfaceC275220AjlLJJII = this.f1359t.V2.LJJII(i2);
            } else {
                interfaceC275220AjlLJJII = null;
            }
            Collection<InterfaceC275220Ajl> collectionValues = this.f1359t.V2.g.values();
            if (collectionValues != null) {
                for (InterfaceC275220Ajl interfaceC275220Ajl : collectionValues) {
                    if (interfaceC275220Ajl != null && interfaceC275220Ajl != interfaceC275220AjlLJJII2 && interfaceC275220Ajl.getRealAction() != null) {
                        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext = interfaceC275220Ajl.getRealAction().roomPlayerContext();
                        if (C277910Ao6.LIZ.getValue().booleanValue() && interfaceC275220Ajl == interfaceC275220AjlLJJII) {
                            if (iLivePlatformPlayerRoomPlayerContext == null || iLivePlatformPlayerRoomPlayerContext.player() == null || iLivePlatformPlayerRoomPlayerContext.player().isPreloading() == null || !iLivePlatformPlayerRoomPlayerContext.player().isPreloading().booleanValue()) {
                                if (this.f1359t.l.booleanValue() && (interfaceC275220Ajl instanceof LivePlayFragment)) {
                                    if (((LivePlayFragment) interfaceC275220Ajl).isPrePullStream().booleanValue()) {
                                        C271440Adf c271440Adf = this.f1359t;
                                        QmiHandler.removeCallbacks2(c271440Adf.x5, c271440Adf.C1);
                                        c271440Adf.l = Boolean.FALSE;
                                        interfaceC275220Ajl.getFragment().getArguments().putInt("rts_preload_state", 4);
                                    }
                                }
                            }
                        }
                        if (iLivePlatformPlayerRoomPlayerContext != null && iLivePlatformPlayerRoomPlayerContext.player() != null) {
                            zIsPrePrepare = iLivePlatformPlayerRoomPlayerContext.player().isPrePrepare();
                        } else {
                            zIsPrePrepare = false;
                        }
                        if (!interfaceC275220Ajl.getRealAction().isInWormhole() && !zIsPrePrepare) {
                            interfaceC275220Ajl.getRealAction().stopPlayerForNextRoomPrePullStream();
                        }
                        if (!LJIIL()) {
                            interfaceC275220Ajl.getRealAction().detachSurfaceView();
                        }
                    }
                }
            }
            if (interfaceC275220AjlLJJII2 != null && !LJIIL()) {
                interfaceC275220AjlLJJII2.getRealAction().attachSurfaceView();
            }
            LJI(i, true);
            this.f1359t.getContext();
            LJIIJJI(i);
            this.e.clear();
            this.e.put(i, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseAllUselessPlayer index ");
            sb.append(i);
            ALogger.e("LiveRoomFragment", StringBuilderCache.release(sb));
            if (C273550Ah4.LIZ.getValue().LIZIZ()) {
                this.s = -1;
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        IHostPerformanceHelper iHostPerformanceHelperLJII;
        InterfaceC275220Ajl interfaceC275220Ajl;
        int iLIZJ;
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        int i2;
        boolean z4;
        ILivePlayerClient iLivePlayerClientLJFF;
        long roomId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageScrollStateChanged state ");
        sb.append(i);
        ALogger.i("MultiPlayerPrePullStream", StringBuilderCache.release(sb));
        C275860Akn c275860Akn = this.f1359t.V;
        boolean z5 = false;
        if (c275860Akn != null && c275860Akn.LIZ() && this.f1359t.U != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC275220Ajl interfaceC275220Ajl2 = this.b;
            if (interfaceC275220Ajl2 != null && interfaceC275220Ajl2.getRealAction() != null && this.b.getRealAction().getCurRoom() != null) {
                roomId = this.b.getRealAction().getCurRoom().getRoomId();
            } else {
                roomId = 0;
            }
            this.f1359t.U.LIZ(i, this.i, roomId);
        }
        C276660Am5 c276660Am5 = this.d;
        if (c276660Am5.LIZ) {
            if (c276660Am5.LJFF && i == 0 && (iLivePlayerClientLJFF = LJFF(this.i)) != null) {
                C276670Am6.LIZIZ().LJFF(this.i, iLivePlayerClientLJFF.getEventHub().getPlaying().getValue().booleanValue());
            }
            C276670Am6.LIZIZ().LJI(i);
        }
        RenderFrameOptManager.LIZJ(i);
        C275360Ajz c275360Ajz = this.f1359t.S;
        if (c275360Ajz != null) {
            c275360Ajz.LIZ(i);
        }
        if (i == 2) {
            if (((C04T5) ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).getLivePlayerOptimizer()).LIZ()) {
                LJIIJ();
            }
            this.o = SystemClock.elapsedRealtime();
            this.f1359t.f5 = System.currentTimeMillis();
        }
        if (i == 0) {
            if (((C04T5) ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).getLivePlayerOptimizer()).LIZ() && this.f1359t.S4 != 1) {
                ALogger.e("MultiPlayerPrePullStream", "onPageScrollStateChanged -> curScrollState != LiveVerticalViewPager.SCROLL_STATE_DRAGGING");
                ALogger.e("wujl", "releaseAllUselessPlayer");
                LJIIIZ(this.f1359t.v2.getCurrentItem());
            }
            C271440Adf c271440Adf = this.f1359t;
            int i3 = c271440Adf.S4;
            if (i3 == 2) {
                InterfaceC275220Ajl interfaceC275220AjlLJJII2 = c271440Adf.V2.LJJII(c271440Adf.v2.getCurrentItem());
                if (interfaceC275220AjlLJJII2 != null && this.f1359t.f5 > 0) {
                    interfaceC275220AjlLJJII2.getRealAction().updateStartTimeForLog(this.f1359t.f5);
                }
            } else if (i3 == 1) {
                c271440Adf.f5 = System.currentTimeMillis();
                int i4 = this.j;
                if (i4 >= 0 && i4 < this.f1359t.V2.getCount() && (interfaceC275220AjlLJJII = this.f1359t.V2.LJJII(this.j)) != null && this.f1359t.f5 > 0) {
                    interfaceC275220AjlLJJII.getRealAction().updateStartTimeForLog(this.f1359t.f5);
                }
            }
            C271440Adf c271440Adf2 = this.f1359t;
            c271440Adf2.getClass();
            if (C277830Any.LJFF()) {
                c271440Adf2.v2.setDampingFactor(1.0f, true);
            }
            this.o = 0L;
            if (!this.d.LIZ || C276670Am6.LIZIZ().LIZJ()) {
                this.f1359t.f5 = 0L;
                ALogger.i("SlideTaskDelay", "IDLE mUserStartSettlingTime reset");
            }
            if (C274370AiO.LIZ() && this.l && this.i == 1) {
                C274370AiO.LIZJ(1, this.f1359t.H5);
            }
            this.f1359t.R4.LJIIJJI(this.i);
            if (C275690AkW.LIZ.getValue().LIZJ() && ServiceManager.getService(ILivePlatformPlayerService.class) != null && (i2 = this.f1358m) >= 0 && i2 < this.f1359t.V2.getCount()) {
                PlatformPlayerInnerDrawOptimizer platformPlayerInnerDrawOptimizer = PlatformPlayerInnerDrawOptimizer.LIZ;
                if (i2 > this.i) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                platformPlayerInnerDrawOptimizer.optimizePlayer(i2, z4, (Room) this.f1359t.uF(i2));
            }
            this.f1358m = -1;
        }
        C271440Adf c271440Adf3 = this.f1359t;
        int i5 = c271440Adf3.S4;
        if (i != i5 && i == 1) {
            C275610AkO c275610AkO = c271440Adf3.T;
            if (c275610AkO != null && c275610AkO.LIZ() && this.f1359t.T.LIZIZ() == 1 && (iLIZJ = this.f1359t.T.LIZJ()) > 0) {
                boolean z6 = C18CQ.LIZ;
                C275410Ak4.LIZ(iLIZJ);
            }
            PublishSubject<Boolean> publishSubject = this.f1359t.D4;
            Boolean bool = Boolean.TRUE;
            publishSubject.onNext(bool);
            if (this.i == 0) {
                this.f1359t.h7();
            }
            ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap = C18CU.LIZ;
            C18CU.LIZ(C18CG.LIZLLL, bool);
        } else if (i != i5 && i == 0) {
            PublishSubject<Boolean> publishSubject2 = c271440Adf3.D4;
            Boolean bool2 = Boolean.FALSE;
            publishSubject2.onNext(bool2);
            ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap2 = C18CU.LIZ;
            C18CU.LIZ(C18CG.LIZLLL, bool2);
        }
        if (i == 1) {
            ALogger.i("ttlive_widget", "start scroll");
            C271440Adf c271440Adf4 = this.f1359t;
            if (c271440Adf4.q5) {
                int iLIZ = C18510076r.LIZ(c271440Adf4.getCurrentFragment());
                if (iLIZ == 0 || iLIZ == ClearScreenConst$InteractType.SCROLL_CLEAR.getId()) {
                    z5 = true;
                }
                C271440Adf c271440Adf5 = this.f1359t;
                c271440Adf5.getClass();
                boolean zLIZIZ = C18510076r.LIZIZ(c271440Adf5.getCurrentFragment());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("enter cleanScreen, clear mode=");
                sb2.append(iLIZ);
                sb2.append(" isClearBySlide=");
                sb2.append(zLIZIZ);
                ALogger.i("ScrollClear", StringBuilderCache.release(sb2));
                if (z5) {
                    C271440Adf c271440Adf6 = this.f1359t;
                    c271440Adf6.getClass();
                    C18510076r.LIZLLL(true, c271440Adf6.getCurrentFragment());
                    ALogger.i("ScrollClear", "enter cleanScreen, post event");
                    ToolbarClearScreenEvent toolbarClearScreenEvent = new ToolbarClearScreenEvent(true, true);
                    ToolbarClearScreenEvent.Source source = ToolbarClearScreenEvent.Source.SlideRoom;
                    Intrinsics.checkNotNullParameter(source, "<set-?>");
                    toolbarClearScreenEvent.LIZJ = source;
                    RxBus.LIZJ().LIZ(toolbarClearScreenEvent);
                }
            }
            RxBus.LIZJ().LIZ(new C06KR(true, 2));
            this.n = this.i;
            C21694319oY.LJI().LJIIIIZZ(this.f1359t.getActivity());
            C273230AgY c273230AgY = C273240AgZ.LIZ;
            long j = c273230AgY.LIZLLL;
            if (j > 0) {
                C273240AgZ.LIZ(c273230AgY.LIZIZ, this.f1359t.getActivity());
                this.f1359t.x5.postDelayed(new Runnable() { // from class: X.0Ahl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C273240AgZ.LIZ(70, this.a.f1359t.getActivity());
                    }
                }, j);
            }
            if (C273360Agl.LIZ.getValue().LIZIZ) {
                ALogger.i("LiveAnimDelay", "open animation delay when scroll");
                C273180AgT.LIZ();
            }
            C273200AgV c273200AgV = C273210AgW.LIZ;
            int i6 = c273200AgV.LIZLLL;
            if (i6 == 1) {
                this.f1359t.oW(c273200AgV.LIZJ);
                ALogger.d("LiveBlockJitUtil", "requestBlockJitCompile when scroll 1");
            } else if (i6 == 2 && c273200AgV.LIZ) {
                C273210AgW.LIZ(true);
                ALogger.d("LiveBlockJitUtil", "requestBlockJitCompile when scroll 2");
            }
        } else if (i == 0) {
            ALogger.i("ttlive_widget", "end scroll");
            C271440Adf c271440Adf7 = this.f1359t;
            c271440Adf7.getClass();
            if (C18510076r.LIZ(c271440Adf7.getCurrentFragment()) == ClearScreenConst$InteractType.SCROLL_CLEAR.getId()) {
                z2 = true;
            } else {
                z2 = false;
            }
            C271440Adf c271440Adf8 = this.f1359t;
            c271440Adf8.getClass();
            boolean zLIZIZ2 = C18510076r.LIZIZ(c271440Adf8.getCurrentFragment());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("exit cleanScreen, isClearBySlide=");
            sb3.append(zLIZIZ2);
            sb3.append(" supportMode=");
            sb3.append(z2);
            ALogger.i("ScrollClear", StringBuilderCache.release(sb3));
            if (this.f1359t.q5 && (zLIZIZ2 || z2)) {
                ALogger.i("ScrollClear", "exit cleanScreen, post event");
                ToolbarClearScreenEvent toolbarClearScreenEvent2 = new ToolbarClearScreenEvent(false, true);
                ToolbarClearScreenEvent.Source source2 = ToolbarClearScreenEvent.Source.SlideRoom;
                Intrinsics.checkNotNullParameter(source2, "<set-?>");
                toolbarClearScreenEvent2.LIZJ = source2;
                RxBus.LIZJ().LIZ(toolbarClearScreenEvent2);
            }
            RxBus.LIZJ().LIZ(new C06KR(false, 2));
            C21694319oY c21694319oYLJI = C21694319oY.LJI();
            FragmentActivity activity = this.f1359t.getActivity();
            if (this.i != this.n) {
                z3 = true;
            } else {
                z3 = false;
            }
            c21694319oYLJI.LJII(activity, z3);
            if (this.i == this.n && (interfaceC275220Ajl = this.b) != null && interfaceC275220Ajl.getFragment() != null) {
                GlobalHandler.cmcRestoreTasksAndResumeDispatch(CMCIdentifyGen.genRoomIdentify(this.p, this.b.getFragment().hashCode()));
            }
            C273360Agl c273360Agl = C273360Agl.LIZ;
            if (c273360Agl.getValue().LIZIZ) {
                ALogger.i("LiveAnimDelay", "close animation delay after scroll idle 3s");
                long j2 = c273360Agl.getValue().LIZJ;
                C04QB hostService = TTLiveSDKContext.getHostService();
                if (hostService != null && (iHostPerformanceHelperLJII = ((C1486070ofK) hostService).LJII()) != null) {
                    iHostPerformanceHelperLJII.closePeriodAnimDelay(j2);
                }
            }
            C273200AgV c273200AgV2 = C273210AgW.LIZ;
            if (c273200AgV2.LIZLLL == 2 && c273200AgV2.LIZ) {
                C273210AgW.LIZ(false);
                ALogger.d("LiveBlockJitUtil", "requestBlockJitCompile when scroll 2");
            }
        }
        this.f1359t.S4 = i;
        if (this.b != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("notify InteractionShowScheduler activeFragment=");
            sb4.append(this.b.hashCode());
            sb4.append(" state=");
            sb4.append(i);
            ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb4));
            this.b.getRealAction().onPageScrollStateChanged(i);
        }
        if (this.i != this.f1359t.V2.getCount() - 1) {
            C1132004Od c1132004Od = C1132004Od.LIZ;
            TimeCostUtil.Tag.ScrollWatchLivePlay.name();
            this.f1359t.getContext();
            c1132004Od.getClass();
        }
        C271440Adf c271440Adf9 = this.f1359t;
        c271440Adf9.x.LIZ(i, c271440Adf9.f1353t);
        int i7 = C1155604Xf.LIZ;
    }

    public C275350Ajy(C271440Adf c271440Adf, String str) {
        this.f1359t = c271440Adf;
        C276670Am6.LIZIZ().getClass();
        this.d = C275660AkT.LIZ.getValue();
        this.e = new SparseBooleanArray();
        this.f = 0;
        this.g = 0;
        this.h = 0;
        int i = c271440Adf.c5;
        this.i = i;
        this.j = i;
        this.l = false;
        this.f1358m = -1;
        this.n = -1;
        this.o = 0L;
        this.p = -1000L;
        this.q = 0;
        this.r = 0;
        this.s = -1;
        this.k = str;
    }

    public final void LIZLLL(int i, InterfaceC275220Ajl interfaceC275220Ajl) {
        String string;
        InterfaceC275220Ajl interfaceC275220Ajl2 = this.b;
        if (interfaceC275220Ajl2 != null) {
            if (interfaceC275220Ajl2.getFragment() != null) {
                Bundle arguments = this.b.getFragment().getArguments();
                if (interfaceC275220Ajl == null) {
                    string = "";
                } else {
                    string = interfaceC275220Ajl.toString();
                }
                arguments.putString("live.intent.extra.EXTRA_ENTER_ROOM_STOP_KEY_TYPE", string);
                if (this.b.getRealAction() != null && this.b.getRealAction().getCurRoom() != null) {
                    long roomId = this.b.getRealAction().getCurRoom().getRoomId();
                    if (roomId > 0) {
                        C271440Adf c271440Adf = this.f1359t;
                        if (c271440Adf.y == null) {
                            c271440Adf.y = new PlayLayoutSeiCache();
                        }
                        this.f1359t.y.LIZ(roomId);
                    }
                }
            }
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZ("ttlive_room_exit", "change page cause to hide interaction");
            this.b.getRealAction().onSlide();
            if (!LJIIL()) {
                this.b.getRealAction().detachSurfaceView();
            }
            this.b.getRealAction().onPageSelected(i, interfaceC275220Ajl);
            if (this.b.getFragment() != null) {
                this.b.getFragment().getArguments().remove("live.intent.extra.PAGE_DELAY_TYPE");
                Bundle arguments2 = this.b.getFragment().getArguments();
                LIVE_PLAYER_SMOOTH_ENTER_ROOM live_player_smooth_enter_room = LIVE_PLAYER_SMOOTH_ENTER_ROOM.INSTANCE;
                if (live_player_smooth_enter_room.getValue() != null && live_player_smooth_enter_room.getValue().LJIIIZ()) {
                    arguments2.remove("feed_live_view_stub");
                }
                arguments2.remove("feed_live_rev_view_stub");
                if (live_player_smooth_enter_room.getValue() != null && live_player_smooth_enter_room.getValue().LJI()) {
                    arguments2.remove("feed_live_seat_list_model");
                    arguments2.remove("feed_live_enter_sei_version");
                    arguments2.remove("feed_live_enter_ui_layout");
                    arguments2.remove("not_multi_video_feed");
                    arguments2.remove("sei_sub_scene");
                    arguments2.remove("feed_live_show_player");
                    arguments2.remove("audio_ktv_sei_model");
                    arguments2.remove("audio_ktv_video_state_sei_data");
                    arguments2.remove("audio_ktv_sei_parse_result_data");
                    arguments2.remove("audio_ktv_current_sing_user_id");
                    arguments2.remove("video_ktv_sei_model");
                    arguments2.remove("video_ktv_current_sing_user_id");
                }
            }
        }
        if (C271440Adf.K5) {
            C271440Adf.K5 = false;
            SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(this.f1359t.getContext());
            this.f1359t.getClass();
            if (sharedPrefHelperLIZIZ.LJ("live.pref.SHOW_SCROLL_TIPS", true) && this.f1359t.c5 == 0) {
                sharedPrefHelperLIZIZ.LJIIIZ(Boolean.FALSE, "live.pref.SHOW_SCROLL_TIPS");
                sharedPrefHelperLIZIZ.LIZ();
            } else if (sharedPrefHelperLIZIZ.LJ("live.pref.SHOW_SCROLL_TIPS", true) && this.f1359t.c5 > 0) {
                if (this.l) {
                    sharedPrefHelperLIZIZ.LJIIIZ(Boolean.FALSE, "live.pref.SHOW_SCROLL_TIPS");
                    sharedPrefHelperLIZIZ.LIZ();
                } else {
                    C271440Adf.K5 = true;
                }
            }
            C271440Adf c271440Adf2 = this.f1359t;
            C1638706Na c1638706Na = c271440Adf2.C2;
            if (c1638706Na != null) {
                c1638706Na.setClickable(false);
                c271440Adf2.OV();
            }
            C271440Adf c271440Adf3 = this.f1359t;
            if (c271440Adf3.b5) {
                C274600Ail.LJI("livesdk_draw_guide_use", c271440Adf3.HV(), this.f1359t.IV(), null);
                this.f1359t.b5 = false;
            }
        }
    }

    public final void LJI(int i, boolean z) {
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiPlayerPrePullTargetFragment START (");
        sb.append(i);
        sb.append(")");
        ALogger.e("MultiPlayerPrePullStream", StringBuilderCache.release(sb));
        C274650Aiq c274650Aiq = this.f1359t.V2;
        if (c274650Aiq == null) {
            return;
        }
        int count = c274650Aiq.getCount();
        if (i < 0 || i >= count || (interfaceC275220AjlLJJII = this.f1359t.V2.LJJII(i)) == null || this.e.get(i)) {
            return;
        }
        this.e.put(i, true);
        ILivePlayerClient iLivePlayerClientLJFF = LJFF(i);
        if (iLivePlayerClientLJFF != null && iLivePlayerClientLJFF.isPlaying()) {
            return;
        }
        if (C277910Ao6.LIZ.getValue().booleanValue()) {
            C271440Adf c271440Adf = this.f1359t;
            QmiHandler.removeCallbacks2(c271440Adf.x5, c271440Adf.C1);
            c271440Adf.l = Boolean.FALSE;
            interfaceC275220AjlLJJII.getFragment().getArguments().putInt("rts_preload_state", 3);
        }
        if (interfaceC275220AjlLJJII.getFragment() != null && interfaceC275220AjlLJJII.getFragment().getArguments() != null) {
            interfaceC275220AjlLJJII.getFragment().getArguments().putBoolean("is_slide_to_next_room", true);
            Bundle bundle = new Bundle();
            bundle.putAll(interfaceC275220AjlLJJII.getFragment().getArguments());
            C271440Adf.AV(bundle);
            boolean z2 = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_HAS_STREAM_ADDR", false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("has Pre Pull Stream Address [");
            if (z2) {
                str = "Yes";
            } else {
                str = "No";
            }
            sb2.append(str);
            sb2.append("]");
            ALogger.e("MultiPlayerPrePullStream", StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("multiPlayerPrePullTargetFragment PREPULL (");
        sb3.append(i);
        sb3.append(")");
        ALogger.e("MultiPlayerPrePullStream", StringBuilderCache.release(sb3));
        this.f1359t.wV(interfaceC275220AjlLJJII);
        interfaceC275220AjlLJJII.getRealAction().showPlayerBackground("prePull stream");
        if (ServiceManager.getService(IFeatureService.class) != null && this.f1359t.P2.LJJIIJ() != null && this.f1359t.P2.LJJIIJ().size() > i && this.f1359t.P2.LJJIIJ().get(i) != null) {
            ((IFeatureService) ServiceManager.getService(IFeatureService.class)).handleRoom(this.f1359t.P2.LJJIIJ().get(i));
        }
        if (this.f1359t.P2.LJJIIJ() != null && this.f1359t.P2.LJJIIJ().size() > i && interfaceC275220AjlLJJII.getFragment() != null) {
            C271440Adf c271440Adf2 = this.f1359t;
            c271440Adf2.uV(interfaceC275220AjlLJJII.getFragment().getArguments(), c271440Adf2.P2.LJJIIJ().get(i));
        }
        interfaceC275220AjlLJJII.getRealAction().prePullStream(z, "inroom_prepull");
    }

    public final void LJII(float f, int i) throws Resources.NotFoundException {
        int i2;
        if (i == this.a && f < 1.0E-10f && (i2 = this.g) >= 0 && i != i2) {
            if (i < i2) {
                this.f = 0;
            } else {
                this.f++;
            }
            this.g = i;
            if (this.f > 15) {
                this.g = -1;
                C271440Adf c271440Adf = this.f1359t;
                if (c271440Adf.k4 != null) {
                    SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(c271440Adf.getContext());
                    if (sharedPrefHelperLIZIZ.LJ("live.pref.PREF_SHOW_DISLIKE_TIPS", true)) {
                        sharedPrefHelperLIZIZ.LJIIIZ(Boolean.FALSE, "live.pref.PREF_SHOW_DISLIKE_TIPS");
                        sharedPrefHelperLIZIZ.LIZ();
                        View viewInflate = View.inflate(c271440Adf.getContext(), R.layout.__res_0x7f0d402a, null);
                        final LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.awy);
                        ((LinearLayout.LayoutParams) lottieAnimationView.getLayoutParams()).topMargin = (int) ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c271440Adf.getActivity().getWindow()).getHeight() / 2.0f) - (c271440Adf.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b50) / 2.0f));
                        LivePopupWindow livePopupWindow = new LivePopupWindow(viewInflate, -1, -1, true);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS43S0100000_6(livePopupWindow, 234));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(livePopupWindow, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c271440Adf.getActivity().getWindow()), 51, 0, 0);
                        livePopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0AkP
                            @Override // android.widget.PopupWindow.OnDismissListener
                            public final void onDismiss() {
                                LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                                int i3 = C271440Adf.J5;
                                lottieAnimationView2.cancelAnimation();
                            }
                        });
                        lottieAnimationView.setAnimation("dislike_live_tips.json");
                        lottieAnimationView.loop(true);
                        lottieAnimationView.playAnimation();
                    }
                }
            }
        }
        C271440Adf c271440Adf2 = this.f1359t;
        c271440Adf2.getClass();
        if (ServiceManager.getService(IRoomModuleService.class) != null && c271440Adf2.v2 != null && c271440Adf2.V2 != null && (c271440Adf2.P2 instanceof DrawRoomListProvider) && ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveSplitEnterRoomUtils().needInvokeInnerPreload(i, c271440Adf2.g5) && c271440Adf2.V2.getCount() > 0) {
            int count = c271440Adf2.V2.getCount();
            int i3 = c271440Adf2.g5;
            if (i3 >= 0 && i3 < count - 1) {
                InterfaceC275220Ajl interfaceC275220AjlLJJII = c271440Adf2.V2.LJJII(i3);
                if ((interfaceC275220AjlLJJII instanceof LivePlayFragment) && ((LivePlayFragment) interfaceC275220AjlLJJII).isVisible && ServiceManager.getService(IRoomModuleService.class) != null) {
                    ILiveSplitEnterRoomUtils liveSplitEnterRoomUtils = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveSplitEnterRoomUtils();
                    int currentItem = this.f1359t.v2.getCurrentItem();
                    int count2 = this.f1359t.V2.getCount();
                    C271440Adf c271440Adf3 = this.f1359t;
                    int i4 = c271440Adf3.g5;
                    liveSplitEnterRoomUtils.onPageScrolled(i, currentItem, count2, i4, c271440Adf3.V2.LJJII(i4 + 1));
                }
            }
        }
    }

    public final void LJIIIIZZ(float f, int i, int i2) {
        this.e.put(i, true);
        if (i2 == i) {
            int i3 = i2 + 1;
            this.j = i3;
            if (LIZ(f, i3, true)) {
                ALogger.i("InteractionShowScheduler", "clearMainThreadTasks start down");
                this.f1359t.f1352m = 1;
                LJI(i3, false);
                LIZIZ();
                return;
            }
            return;
        }
        if (i2 != i - 1) {
            return;
        }
        this.j = i2;
        if (!LIZ(f, i2, false)) {
            return;
        }
        ALogger.i("InteractionShowScheduler", "clearMainThreadTasks start up");
        this.f1359t.f1352m = 0;
        LJI(i2, false);
        LIZIZ();
    }

    public final boolean LIZ(float f, int i, boolean z) {
        C274650Aiq c274650Aiq = this.f1359t.V2;
        if (c274650Aiq == null) {
            return false;
        }
        int count = c274650Aiq.getCount();
        if (i < 0 || i >= count) {
            return false;
        }
        C271440Adf c271440Adf = this.f1359t;
        if (!c271440Adf.p5) {
            if (c271440Adf.V2.LJJII(i) == null) {
                return false;
            }
            if (this.e.get(i)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" already prePullStream position == ");
                sb.append(i);
                ALogger.e("MultiPlayerPrePullStream", StringBuilderCache.release(sb));
                return false;
            }
        } else if (this.e.get(i)) {
            return false;
        }
        if (z) {
            if (f <= this.f1359t.l5) {
                return false;
            }
            return true;
        }
        if (f >= this.f1359t.m5) {
            return false;
        }
        return true;
    }

    public final void LIZJ(final int i, final InterfaceC275220Ajl interfaceC275220Ajl, long j) {
        IHostBusiness iHostBusiness;
        TimeCostUtil.Tag tag = TimeCostUtil.Tag.ScrollWatchLivePlay;
        C1132004Od c1132004Od = C1132004Od.LIZ;
        tag.name();
        C271440Adf c271440Adf = this.f1359t;
        c271440Adf.getContext();
        c1132004Od.getClass();
        c271440Adf.getLifecycle();
        tag.name();
        C271440Adf c271440Adf2 = this.f1359t;
        c271440Adf2.getContext();
        c1132004Od.getClass();
        c271440Adf2.getLifecycle();
        ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).recordEnterStart(EntryType.SLIDE);
        if (C273100AgL.LIZ.getValue().booleanValue() && (iHostBusiness = this.f1359t.u1) != null && iHostBusiness.getReRankWebcastService() != null && this.f1359t.u1.getReRankWebcastService().getDelegate() != null) {
            this.f1359t.u1.getReRankWebcastService().getDelegate().onLiveHolderSelected(i, true);
        }
        InterfaceC272740Afl interfaceC272740Afl = this.f1359t.P2;
        if (interfaceC272740Afl instanceof InterfaceC277890Ao4) {
            ((InterfaceC277890Ao4) interfaceC272740Afl).LIZJ(i);
        }
        this.f1359t.Q4.LIZLLL(i, false);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.b != null) {
            LiveInnerIndependentManager.LJFF(i);
            if (j > 0) {
                this.b.getRealAction().addDoChangePageDelayTime(j);
            }
            this.b.getRealAction().stopRoomWithoutReleasePlayer();
            boolean enableDoChangePageSplit = LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT.INSTANCE.getValue().getEnableDoChangePageSplit();
            if (enableDoChangePageSplit) {
                GlobalHandler.LIZLLL(new Runnable() { // from class: X.0AkB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.LIZLLL(i, interfaceC275220Ajl);
                    }
                });
            } else {
                LIZLLL(i, interfaceC275220Ajl);
            }
            Runnable runnable = new Runnable() { // from class: X.0Ak8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.d.LJ(i, interfaceC275220Ajl, jCurrentTimeMillis);
                }
            };
            if (enableDoChangePageSplit) {
                GlobalHandler.LIZLLL(runnable);
            } else {
                LJ(i, interfaceC275220Ajl, jCurrentTimeMillis);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrolled(final int r9, final float r10, int r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 895
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C275350Ajy.onPageScrolled(int, float, int):void");
    }
}

package X;

import Y.ARunnableS344S0100000_6;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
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
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.connect.PlatformPlayerInnerDrawOptimizer;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.chatroom.utils.PlayLayoutSeiCache;
import com.bytedance.android.livesdk.config.LIVE_PLAYER_SMOOTH_ENTER_ROOM;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.performance.event.EventType;
import com.bytedance.android.livesdk.performance.fwatchdog.RenderFrameOptManager;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.live.EntryType;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0Ajx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275340Ajx implements LiveVerticalViewPager.IExtPageChangeListener {
    public static boolean F = true;
    public int A;
    public final ARunnableS344S0100000_6 B;
    public int C;
    public int D;
    public int E;
    public final C271890AeO a;
    public final C271670Ae2 b;
    public final C272390AfC c;
    public final C1161304Zk d;
    public final IHostBusiness e = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
    public final C275430Ak6 f = new C275430Ak6();
    public final C281200AtP g = new C281200AtP();
    public long h = 0;
    public long i = 0;
    public InterfaceC275220Ajl j = null;
    public long k = 0;
    public long l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f1356m = -1;
    public boolean n = false;
    public PlayLayoutSeiCache o = null;
    public int p = -1;
    public InterfaceC275220Ajl q = null;
    public final C276660Am5 r;
    public final SparseBooleanArray s;

    /* renamed from: t, reason: collision with root package name */
    public int f1357t;
    public int u;
    public int v;
    public int w;
    public int x;
    public long y;
    public long z;

    /* JADX WARN: Removed duplicated region for block: B:171:0x04f4  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r20) {
        /*
            Method dump skipped, instructions count: 2404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C275340Ajx.onPageSelected(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x08a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(int r35, X.InterfaceC275220Ajl r36, long r37) {
        /*
            Method dump skipped, instructions count: 2235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C275340Ajx.LJI(int, X.0Ajl, long):void");
    }

    public final boolean LJIJ() {
        return ((PlayerSurfaceRenderConfig) LivePlayer.playerService().getConfig(PlayerSurfaceRenderConfig.class)).LIZJ();
    }

    public final void LIZLLL() {
        InterfaceC275220Ajl interfaceC275220Ajl = this.j;
        if (interfaceC275220Ajl != null && interfaceC275220Ajl.getFragment() != null) {
            String strGenRoomIdentify = CMCIdentifyGen.genRoomIdentify(this.z, this.j.getFragment().hashCode());
            GlobalHandler.cmcUnloadTasksAndPauseDispatch(strGenRoomIdentify);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearMainThreadTasks end identify=");
            sb.append(strGenRoomIdentify);
            ALogger.i("InteractionShowScheduler", StringBuilderCache.release(sb));
        }
    }

    public final void LJIILLIIL() {
        ALogger.e("wujl", "releaseFarawayPlayer");
        int currentItem = this.b.LJ.getCurrentItem();
        ArrayList arrayList = new ArrayList();
        int count = this.b.LJII.getCount();
        for (int i = 0; i < this.s.size(); i++) {
            int iKeyAt = this.s.keyAt(i);
            if (iKeyAt >= 0 && iKeyAt < count && Math.abs(iKeyAt - currentItem) > 1) {
                arrayList.add(Integer.valueOf(iKeyAt));
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            this.s.delete(iIntValue);
            InterfaceC275220Ajl interfaceC275220AjlLJJII = this.b.LJII.LJJII(iIntValue);
            if (interfaceC275220AjlLJJII != null) {
                if (!interfaceC275220AjlLJJII.getRealAction().isInWormhole()) {
                    interfaceC275220AjlLJJII.getRealAction().stopPlayerForNextRoomPrePullStream();
                }
                if (!LJIJ()) {
                    interfaceC275220AjlLJJII.getRealAction().detachSurfaceView();
                }
            }
        }
        InterfaceC275220Ajl interfaceC275220AjlLJJII2 = this.b.LJII.LJJII(currentItem);
        if (interfaceC275220AjlLJJII2 != null && !LJIJ()) {
            interfaceC275220AjlLJJII2.getRealAction().attachSurfaceView();
        }
        this.D = currentItem;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseFarawayPlayer index ");
        sb.append(currentItem);
        ALogger.e("MultiPlayerPrePullStream", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(InterfaceC275220Ajl interfaceC275220Ajl) {
        if (interfaceC275220Ajl != null && interfaceC275220Ajl.getFragment() != null && interfaceC275220Ajl.getFragment().getArguments() != null) {
            interfaceC275220Ajl.getFragment().getArguments().putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", this.h);
            interfaceC275220Ajl.getFragment().getArguments().putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_slide");
        }
    }

    public final ILivePlayerClient LJII(int i) {
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        if (i < 0 || i >= this.b.LJII.getCount() || (interfaceC275220AjlLJJII = this.b.LJII.LJJII(i)) == null || (iLivePlatformPlayerRoomPlayerContext = interfaceC275220AjlLJJII.getRealAction().roomPlayerContext()) == null) {
            return null;
        }
        return iLivePlatformPlayerRoomPlayerContext.player();
    }

    public final IRoom LJIIIIZZ(int i) {
        AbstractC272200Aet abstractC272200Aet = this.b.LIZJ;
        if (abstractC272200Aet != null && abstractC272200Aet.LJJIIJ() != null && this.b.LIZJ.LJJIIJ().size() > i && i >= 0) {
            return this.b.LIZJ.LJJIIJ().get(i);
        }
        return null;
    }

    public final void LJIIJJI(int i) {
        int size;
        long jIndexOf;
        Activity activity = this.d.LJIIJJI;
        if (activity != null) {
            activity.getIntent().putExtra("has_page_slide", true);
        }
        if (!(this.d.LJIIJJI instanceof InterfaceC273810AhU)) {
            return;
        }
        AbstractC272200Aet abstractC272200Aet = this.b.LIZJ;
        if (abstractC272200Aet instanceof C278660ApJ) {
            size = abstractC272200Aet.size();
            jIndexOf = ((C278660ApJ) this.b.LIZJ).LJJJI(i);
        } else {
            if (abstractC272200Aet.LJJIIJ() != null) {
                size = this.b.LIZJ.LJJIIJ().size();
            } else {
                size = 0;
            }
            if (this.b.LIZJ.LJJIIJ() != null) {
                jIndexOf = this.b.LIZJ.LJJIIJ().indexOf(Integer.valueOf(i));
            } else {
                jIndexOf = 0;
            }
        }
        if (i >= 0 && size > i && jIndexOf != 0) {
            ComponentCallbacks2 componentCallbacks2 = this.d.LJIIJJI;
            if (componentCallbacks2 instanceof InterfaceC273810AhU) {
                ((InterfaceC273810AhU) componentCallbacks2).LIZ();
            }
        }
    }

    public final void LJIIZILJ(int i) {
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        ILivePlayerClient iLivePlayerClientLJII = LJII(i);
        if (iLivePlayerClientLJII != null) {
            iLivePlayerClientLJII.unmute("LiveSessionRoomPageChange.stopOtherPlayer");
        }
        HashSet hashSet = new HashSet();
        ILivePlayerClient iLivePlayerClientLJII2 = LJII(i + 1);
        if (C277910Ao6.LIZ.getValue().booleanValue() && iLivePlayerClientLJII2 != null) {
            iLivePlayerClientLJII2.mute("LiveSessionRoomPageChange.stopOtherPlayer");
            hashSet.add(iLivePlayerClientLJII2);
        }
        InterfaceC275220Ajl interfaceC275220AjlWj1 = ((InterfaceC272500AfN) this.d.LIZ(InterfaceC272500AfN.class)).Wj1();
        if (interfaceC275220AjlWj1 != null && (iLivePlatformPlayerRoomPlayerContext = interfaceC275220AjlWj1.getRealAction().roomPlayerContext()) != null && iLivePlatformPlayerRoomPlayerContext.player() != null && iLivePlatformPlayerRoomPlayerContext.player().isPrePrepare() && iLivePlayerClientLJII2 != null) {
            hashSet.add(iLivePlayerClientLJII2);
        }
        ILivePlayerClient iLivePlayerClientLJII3 = LJII(this.b.LJJIJL.LJFF());
        if (iLivePlayerClientLJII3 != null) {
            iLivePlayerClientLJII3.mute("LiveSessionRoomPageChange.stopOtherPlayer1");
            hashSet.add(iLivePlayerClientLJII3);
        }
        LivePlatformPlayerManager.stopOtherRoomPlayerClient(iLivePlayerClientLJII, hashSet);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveVerticalViewPager.IExtPageChangeListener
    public final void Zg(boolean z) {
        String str;
        Room nextFeedRoom;
        if (C275530AkG.LIZ.getValue().booleanValue() && (str = this.d.LJ) != null && str.startsWith("homepage_hot") && z) {
            C271670Ae2 c271670Ae2 = this.b;
            if ((c271670Ae2.LIZJ instanceof DrawRoomListProvider) && this.d.LJIILL == 0 && c271670Ae2.LJII.getCount() == 1) {
                DrawRoomListProvider drawRoomListProvider = (DrawRoomListProvider) this.b.LIZJ;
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
        sb.append(this.D);
        ALogger.e("LiveRoomPageChange", StringBuilderCache.release(sb));
        ILivePlayerClient iLivePlayerClientLJII = LJII(i);
        if ((iLivePlayerClientLJII != null && !Boolean.TRUE.equals(iLivePlayerClientLJII.getEventHub().getFirstFrame().getValue())) || (interfaceC275220AjlLJJII = this.b.LJII.LJJII(i)) == null) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0 && (interfaceC275220AjlLJJII3 = this.b.LJII.LJJII(i2)) != null) {
            interfaceC275220AjlLJJII3.getRealAction().ensureMute(true);
            interfaceC275220AjlLJJII3.getRealAction().detachSurfaceView();
        }
        int i3 = i + 1;
        if (i3 < this.b.LJII.getCount() && (interfaceC275220AjlLJJII2 = this.b.LJII.LJJII(i3)) != null) {
            interfaceC275220AjlLJJII2.getRealAction().ensureMute(true);
            interfaceC275220AjlLJJII2.getRealAction().detachSurfaceView();
        }
        interfaceC275220AjlLJJII.getRealAction().attachSurfaceView();
        this.D = i;
        return true;
    }

    public final void LJIILL(int i) {
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        boolean zIsPrePrepare;
        int i2;
        ALogger.e("wujl", "releaseAllUselessPlayer");
        C277150Ams c277150Ams = this.b.LJII;
        if (c277150Ams != null && i >= 0 && i < c277150Ams.getCount()) {
            InterfaceC275220Ajl interfaceC275220AjlLJJII2 = this.b.LJII.LJJII(i);
            if (C277910Ao6.LIZ.getValue().booleanValue() && (i2 = i + 1) < this.b.LJII.getCount()) {
                interfaceC275220AjlLJJII = this.b.LJII.LJJII(i2);
            } else {
                interfaceC275220AjlLJJII = null;
            }
            Collection<InterfaceC275220Ajl> collectionValues = this.b.LJII.g.values();
            if (collectionValues != null) {
                for (InterfaceC275220Ajl interfaceC275220Ajl : collectionValues) {
                    if (interfaceC275220Ajl != null && interfaceC275220Ajl != interfaceC275220AjlLJJII2) {
                        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext = interfaceC275220Ajl.getRealAction().roomPlayerContext();
                        if (C277910Ao6.LIZ.getValue().booleanValue() && interfaceC275220Ajl == interfaceC275220AjlLJJII) {
                            if (iLivePlatformPlayerRoomPlayerContext == null || iLivePlatformPlayerRoomPlayerContext.player() == null || iLivePlatformPlayerRoomPlayerContext.player().isPreloading() == null || !iLivePlatformPlayerRoomPlayerContext.player().isPreloading().booleanValue()) {
                                if (this.b.LJJIJIIJIL && (interfaceC275220Ajl instanceof C04MS)) {
                                    if (((C04MS) interfaceC275220Ajl).U3().isPrePullStream().booleanValue()) {
                                        ((InterfaceC272480AfL) this.d.LIZ(InterfaceC272480AfL.class)).kO0();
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
                        if (!LJIJ()) {
                            interfaceC275220Ajl.getRealAction().detachSurfaceView();
                        }
                    }
                }
            }
            if (interfaceC275220AjlLJJII2 != null && !LJIJ()) {
                interfaceC275220AjlLJJII2.getRealAction().attachSurfaceView();
            }
            LJIIIZ(i, true);
            LJIIZILJ(i);
            this.s.clear();
            this.s.put(i, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseAllUselessPlayer index ");
            sb.append(i);
            ALogger.e("LiveRoomPageChange", StringBuilderCache.release(sb));
            if (C273550Ah4.LIZ.getValue().LIZIZ()) {
                this.E = -1;
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        boolean z;
        InterfaceC275220Ajl interfaceC275220Ajl;
        int iLIZJ;
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        int i2;
        boolean z2;
        ILivePlayerClient iLivePlayerClientLJII;
        long roomId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageScrollStateChanged state ");
        sb.append(i);
        ALogger.i("MultiPlayerPrePullStream", StringBuilderCache.release(sb));
        C275860Akn c275860Akn = this.c.LIZJ;
        boolean z3 = false;
        if (c275860Akn != null && c275860Akn.LIZ() && this.b.LJJJI != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC275220Ajl interfaceC275220Ajl2 = this.j;
            if (interfaceC275220Ajl2 != null && interfaceC275220Ajl2.getRealAction().getCurRoom() != null) {
                roomId = this.j.getRealAction().getCurRoom().getRoomId();
            } else {
                roomId = 0;
            }
            this.b.LJJJI.LIZ(i, this.d.LJIILL, roomId);
        }
        C276660Am5 c276660Am5 = this.r;
        if (c276660Am5.LIZ) {
            if (c276660Am5.LJFF && i == 0 && (iLivePlayerClientLJII = LJII(this.d.LJIILL)) != null) {
                C276670Am6.LIZIZ().LJFF(this.d.LJIILL, iLivePlayerClientLJII.getEventHub().getPlaying().getValue().booleanValue());
            }
            C276670Am6.LIZIZ().LJI(i);
        }
        RenderFrameOptManager.LIZJ(i);
        C275360Ajz c275360Ajz = this.b.LJJJIL;
        if (c275360Ajz != null) {
            c275360Ajz.LIZ(i);
        }
        ((C04JT) this.d.LIZ(C04JT.class)).hp0(ContainerScrollLifecycle.ON_PAGE_SCROLL_STATE_CHANGED, Integer.valueOf(i), null);
        if (i == 2) {
            if (((C04T5) ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).getLivePlayerOptimizer()).LIZ()) {
                LJIILLIIL();
            }
            this.y = SystemClock.elapsedRealtime();
            this.h = System.currentTimeMillis();
        }
        if (i == 0) {
            if (((C04T5) ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).getLivePlayerOptimizer()).LIZ() && this.b.LJJ != 1) {
                ALogger.e("MultiPlayerPrePullStream", "onPageScrollStateChanged -> curScrollState != LiveVerticalViewPager.SCROLL_STATE_DRAGGING");
                ALogger.e("wujl", "releaseAllUselessPlayer");
                LJIILL(this.b.LJ.getCurrentItem());
            }
            C271670Ae2 c271670Ae2 = this.b;
            int i3 = c271670Ae2.LJJ;
            if (i3 == 2) {
                InterfaceC275220Ajl interfaceC275220AjlLJJII2 = c271670Ae2.LJII.LJJII(c271670Ae2.LJ.getCurrentItem());
                if (interfaceC275220AjlLJJII2 != null && this.h > 0) {
                    interfaceC275220AjlLJJII2.getRealAction().updateStartTimeForLog(this.h);
                }
            } else if (i3 == 1) {
                this.h = System.currentTimeMillis();
                int i4 = this.v;
                if (i4 >= 0 && i4 < this.b.LJII.getCount() && (interfaceC275220AjlLJJII = this.b.LJII.LJJII(this.v)) != null && this.h > 0) {
                    interfaceC275220AjlLJJII.getRealAction().updateStartTimeForLog(this.h);
                }
            }
            if (C277830Any.LJFF()) {
                this.b.LJ.setDampingFactor(1.0f, true);
            }
            this.y = 0L;
            if (!this.r.LIZ || C276670Am6.LIZIZ().LIZJ()) {
                this.h = 0L;
                ALogger.i("SlideTaskDelay", "IDLE mUserStartSettlingTime reset");
            }
            this.b.LJJIJL.LJIIJJI(this.d.LJIILL);
            if (C275690AkW.LIZ.getValue().LIZJ() && ServiceManager.getService(ILivePlatformPlayerService.class) != null && (i2 = this.w) >= 0 && i2 < this.b.LJII.getCount()) {
                PlatformPlayerInnerDrawOptimizer platformPlayerInnerDrawOptimizer = PlatformPlayerInnerDrawOptimizer.LIZ;
                if (i2 > this.d.LJIILL) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                platformPlayerInnerDrawOptimizer.optimizePlayer(i2, z2, (Room) LJIIIIZZ(i2));
            }
            this.w = -1;
        }
        C271670Ae2 c271670Ae22 = this.b;
        int i5 = c271670Ae22.LJJ;
        if (i != i5 && i == 1) {
            C275610AkO c275610AkO = this.c.LJ;
            if (c275610AkO != null && c275610AkO.LIZ() && this.c.LJ.LIZIZ() == 1 && (iLIZJ = this.c.LJ.LIZJ()) > 0) {
                boolean z4 = C18CQ.LIZ;
                C275410Ak4.LIZ(iLIZJ);
            }
            PublishSubject<Boolean> publishSubject = this.b.LJJJ;
            Boolean bool = Boolean.TRUE;
            publishSubject.onNext(bool);
            C1161304Zk c1161304Zk = this.d;
            if (c1161304Zk.LJIILL == 0) {
                ((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).jT0();
            }
            ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap = C18CU.LIZ;
            C18CU.LIZ(C18CG.LIZLLL, bool);
        } else if (i != i5 && i == 0) {
            PublishSubject<Boolean> publishSubject2 = c271670Ae22.LJJJ;
            Boolean bool2 = Boolean.FALSE;
            publishSubject2.onNext(bool2);
            ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap2 = C18CU.LIZ;
            C18CU.LIZ(C18CG.LIZLLL, bool2);
        }
        if (i == 1) {
            ALogger.i("ttlive_widget", "start scroll");
            this.x = this.d.LJIILL;
        } else if (i == 0) {
            ALogger.i("ttlive_widget", "end scroll");
            C21694319oY c21694319oYLJI = C21694319oY.LJI();
            C1161304Zk c1161304Zk2 = this.d;
            Activity activity = c1161304Zk2.LJIIJJI;
            if (c1161304Zk2.LJIILL != this.x) {
                z3 = true;
            }
            c21694319oYLJI.LJII(activity, z3);
            if (this.d.LJIILL == this.x && (interfaceC275220Ajl = this.j) != null && interfaceC275220Ajl.getFragment() != null) {
                GlobalHandler.cmcRestoreTasksAndResumeDispatch(CMCIdentifyGen.genRoomIdentify(this.z, this.j.getFragment().hashCode()));
            }
        }
        this.b.LJJ = i;
        if (this.j != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notify InteractionShowScheduler activeFragment=");
            sb2.append(this.j.hashCode());
            sb2.append(" state=");
            sb2.append(i);
            ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb2));
            this.j.getRealAction().onPageScrollStateChanged(i);
        }
        if (this.d.LJIILL != this.b.LJII.getCount() - 1) {
            C1132004Od c1132004Od = C1132004Od.LIZ;
            TimeCostUtil.Tag.ScrollWatchLivePlay.name();
            c1132004Od.getClass();
        }
        this.g.LIZ(i, this.a.LJIIZILJ);
        int i6 = C1155604Xf.LIZ;
    }

    public final void LIZ(Bundle bundle, Room room) {
        boolean z;
        if (room != null && room.paidLiveData != null) {
            if ((room.isPaidRoom() || room.isPaidSubscribeRoom()) && bundle != null) {
                bundle.putBoolean("paid_room", room.isPaidRoom());
                bundle.putBoolean("subscribe_room", room.isPaidSubscribeRoom());
                if (room.paidLiveData.viewRight != 0) {
                    z = true;
                } else {
                    z = false;
                }
                bundle.putBoolean("watch_paidlive_status", z);
                if (room.paidLiveData.getSubscribeRoomWatchStatus() != null) {
                    bundle.putString("watch_member_live_status", room.paidLiveData.getSubscribeRoomWatchStatus());
                }
                if (room.paidLiveData.needRefreshStream().longValue() != 1) {
                    return;
                }
                C07P7 c07p7PaidLiveUtils = ((InterfaceC18559078o) ServiceManager.getService(InterfaceC18559078o.class)).paidLiveUtils();
                if (c07p7PaidLiveUtils != null) {
                    bundle.putLong("extra_paid_remain_temp_watch_time", c07p7PaidLiveUtils.LJIIIIZZ(room));
                }
                bundle.putLong("paid_keep_alive_time", room.paidLiveData.getKeepAliveTime().longValue());
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJIIJ(int i, String str) {
        IRoom iRoomLJIIIIZZ;
        C04K2 c04k2;
        C04K2 c04k22;
        C04K2 c04k23;
        C078C c078cLLJLIL = ((InterfaceC272660Afd) this.d.LIZ(InterfaceC272660Afd.class)).LLJLIL();
        if (c078cLLJLIL != null && c078cLLJLIL.Yb() && (iRoomLJIIIIZZ = LJIIIIZZ(i)) != null && iRoomLJIIIIZZ.getIdStr() != null) {
            String idStr = iRoomLJIIIIZZ.getIdStr();
            switch (str.hashCode()) {
                case -607339958:
                    if (str.equals("pageSelected") && (c04k23 = this.a.LJJI) != null) {
                        c04k23.LIZIZ(i, idStr);
                        break;
                    }
                    break;
                case 417766094:
                    if (str.equals("scrollEnd") && (c04k22 = this.a.LJJI) != null) {
                        c04k22.LJ(i, idStr);
                        break;
                    }
                    break;
                case 2054366613:
                    if (str.equals("scrollStart") && (c04k2 = this.a.LJJI) != null) {
                        c04k2.LIZJ(i, idStr);
                        break;
                    }
                    break;
            }
        }
    }

    public final void LJIIL(float f, int i) {
        int i2;
        if (i == this.p && f < 1.0E-10f && (i2 = this.u) >= 0 && i != i2) {
            if (i < i2) {
                this.f1357t = 0;
            } else {
                this.f1357t++;
            }
            this.u = i;
            if (this.f1357t > 15) {
                this.u = -1;
            }
        }
        if (ServiceManager.getService(IRoomModuleService.class) != null) {
            C271670Ae2 c271670Ae2 = this.b;
            if (c271670Ae2.LJ != null && c271670Ae2.LJII != null && (c271670Ae2.LIZJ instanceof DrawRoomListProvider) && ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveSplitEnterRoomUtils().needInvokeInnerPreload(i, this.d.LJIILL) && this.b.LJII.getCount() > 0) {
                int count = this.b.LJII.getCount();
                int i3 = this.d.LJIILL;
                if (i3 >= 0 && i3 < count - 1) {
                    InterfaceC275220Ajl interfaceC275220AjlLJJII = this.b.LJII.LJJII(i3);
                    if ((interfaceC275220AjlLJJII instanceof C04MS) && ((C04MS) interfaceC275220AjlLJJII).U3().isVisible() && ServiceManager.getService(IRoomModuleService.class) != null) {
                        ILiveSplitEnterRoomUtils liveSplitEnterRoomUtils = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveSplitEnterRoomUtils();
                        int currentItem = this.b.LJ.getCurrentItem();
                        int count2 = this.b.LJII.getCount();
                        int i4 = this.d.LJIILL;
                        liveSplitEnterRoomUtils.onPageScrolled(i, currentItem, count2, i4, this.b.LJII.LJJII(i4 + 1));
                    }
                }
            }
        }
    }

    public final void LJIILIIL(int i, InterfaceC275220Ajl interfaceC275220Ajl) {
        List<Room> listLJJIIJ;
        C284470Ayg.LJI("start pre enter room request on page selected");
        if (C04LR.LIZ.getValue().LIZJ() && interfaceC275220Ajl.getFragment() != null) {
            C271670Ae2 c271670Ae2 = this.b;
            if (c271670Ae2.LJJII.LIZIZ(interfaceC275220Ajl, c271670Ae2.LJIJ)) {
                interfaceC275220Ajl.getFragment().getArguments().putString("live.intent.extra.ENTER_TYPE", this.b.LJIJ);
            } else {
                interfaceC275220Ajl.getFragment().getArguments().putString("live.intent.extra.ENTER_TYPE", "draw");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new updatePreEnterInfo v2 position=");
            sb.append(i);
            sb.append(" enterType=");
            sb.append(interfaceC275220Ajl.getFragment().getArguments().getString("live.intent.extra.ENTER_TYPE"));
            ALogger.d("BackendTask:", StringBuilderCache.release(sb));
            AbstractC272200Aet abstractC272200Aet = this.b.LIZJ;
            if (abstractC272200Aet != null) {
                listLJJIIJ = abstractC272200Aet.LJJIIJ();
            } else {
                listLJJIIJ = null;
            }
            if (!C311760C3v.LIZ(listLJJIIJ) && i >= 0 && i < listLJJIIJ.size()) {
                Room room = listLJJIIJ.get(i);
                if (!TextUtils.isEmpty(room.liveReason)) {
                    Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(interfaceC275220Ajl.getFragment().getArguments());
                    if (enterLiveExtra != null) {
                        enterLiveExtra.putString("live_reason", room.liveReason);
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putString("live_reason", room.liveReason);
                        interfaceC275220Ajl.getFragment().getArguments().putBundle("live_reason", bundle);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("new updatePreEnterInfo v2 position=");
                    sb2.append(i);
                    sb2.append(" liveReason=");
                    sb2.append(room.liveReason);
                    ALogger.d("BackendTask:", StringBuilderCache.release(sb2));
                }
            }
        }
        interfaceC275220Ajl.getRealAction().preEnterRoom();
        interfaceC275220Ajl.getRealAction().preBackendRoom();
        AbstractC272200Aet abstractC272200Aet2 = this.b.LIZJ;
        if ((abstractC272200Aet2 instanceof DrawRoomListProvider) && ((DrawRoomListProvider) abstractC272200Aet2).LJJL(i)) {
            C271650Ae0.LIZJ();
        }
    }

    public final void LJFF(int i, InterfaceC275220Ajl interfaceC275220Ajl) {
        String string;
        InterfaceC275220Ajl interfaceC275220Ajl2 = this.j;
        if (interfaceC275220Ajl2 != null) {
            if (interfaceC275220Ajl2.getFragment() != null) {
                Bundle arguments = this.j.getFragment().getArguments();
                if (interfaceC275220Ajl == null) {
                    string = "";
                } else {
                    string = interfaceC275220Ajl.toString();
                }
                arguments.putString("live.intent.extra.EXTRA_ENTER_ROOM_STOP_KEY_TYPE", string);
                if (this.j.getRealAction().getCurRoom() != null) {
                    long roomId = this.j.getRealAction().getCurRoom().getRoomId();
                    if (roomId > 0) {
                        if (this.o == null) {
                            this.o = new PlayLayoutSeiCache();
                        }
                        this.o.LIZ(roomId);
                    }
                }
            }
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZ("ttlive_room_exit", "change page cause to hide interaction");
            this.j.getRealAction().onSlide();
            if (!LJIJ()) {
                this.j.getRealAction().detachSurfaceView();
            }
            this.j.getRealAction().onPageSelected(i, interfaceC275220Ajl);
            if (this.j.getFragment() != null) {
                this.j.getFragment().getArguments().remove("live.intent.extra.PAGE_DELAY_TYPE");
                Bundle arguments2 = this.j.getFragment().getArguments();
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
        if (F) {
            F = false;
            SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(this.d.LJIILIIL);
            if (sharedPrefHelperLIZIZ.LJ("live.pref.SHOW_SCROLL_TIPS", true) && this.a.LJI == 0) {
                sharedPrefHelperLIZIZ.LJIIIZ(Boolean.FALSE, "live.pref.SHOW_SCROLL_TIPS");
                sharedPrefHelperLIZIZ.LIZ();
            } else if (sharedPrefHelperLIZIZ.LJ("live.pref.SHOW_SCROLL_TIPS", true) && this.a.LJI > 0) {
                if (this.b.LJIILJJIL) {
                    sharedPrefHelperLIZIZ.LJIIIZ(Boolean.FALSE, "live.pref.SHOW_SCROLL_TIPS");
                    sharedPrefHelperLIZIZ.LIZ();
                } else {
                    F = true;
                }
            }
            C1161304Zk c1161304Zk = this.d;
            C271890AeO c271890AeO = this.a;
            C272780Afp c272780Afp = c271890AeO.LJIILLIIL;
            FrameLayout frameLayout = c271890AeO.LJIIIZ;
            C1638706Na c1638706Na = c272780Afp.LIZJ;
            if (c1638706Na != null) {
                c1638706Na.setClickable(false);
                C271530Ado.LIZIZ(c1161304Zk, c272780Afp, frameLayout);
            }
            if (C271530Ado.LIZ) {
                C1161304Zk c1161304Zk2 = this.d;
                C274600Ail.LJI("livesdk_draw_guide_use", c1161304Zk2.LJ, c1161304Zk2.LJFF, null);
                C271530Ado.LIZ = false;
            }
        }
    }

    public final void LJIIIZ(int i, boolean z) {
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiPlayerPrePullTargetFragment START (");
        sb.append(i);
        sb.append(")");
        ALogger.e("MultiPlayerPrePullStream", StringBuilderCache.release(sb));
        C277150Ams c277150Ams = this.b.LJII;
        if (c277150Ams == null) {
            return;
        }
        int count = c277150Ams.getCount();
        if (i < 0 || i >= count || (interfaceC275220AjlLJJII = this.b.LJII.LJJII(i)) == null || this.s.get(i)) {
            return;
        }
        this.s.put(i, true);
        ILivePlayerClient iLivePlayerClientLJII = LJII(i);
        if (iLivePlayerClientLJII != null && iLivePlayerClientLJII.isPlaying()) {
            return;
        }
        if (C277910Ao6.LIZ.getValue().booleanValue()) {
            ((InterfaceC272480AfL) this.d.LIZ(InterfaceC272480AfL.class)).kO0();
            interfaceC275220AjlLJJII.getFragment().getArguments().putInt("rts_preload_state", 3);
        }
        if (interfaceC275220AjlLJJII.getFragment() != null && interfaceC275220AjlLJJII.getFragment().getArguments() != null) {
            interfaceC275220AjlLJJII.getFragment().getArguments().putBoolean("is_slide_to_next_room", true);
            Bundle bundle = new Bundle();
            bundle.putAll(interfaceC275220AjlLJJII.getFragment().getArguments());
            C271460Adh.LIZ(bundle);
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
        LIZIZ(interfaceC275220AjlLJJII);
        interfaceC275220AjlLJJII.getRealAction().showPlayerBackground("prePull stream");
        if (ServiceManager.getService(IFeatureService.class) != null && this.b.LIZJ.LJJIIJ() != null && this.b.LIZJ.LJJIIJ().size() > i && this.b.LIZJ.LJJIIJ().get(i) != null) {
            ((IFeatureService) ServiceManager.getService(IFeatureService.class)).handleRoom(this.b.LIZJ.LJJIIJ().get(i));
        }
        if (this.b.LIZJ.LJJIIJ() != null && this.b.LIZJ.LJJIIJ().size() > i && interfaceC275220AjlLJJII.getFragment() != null) {
            LIZ(interfaceC275220AjlLJJII.getFragment().getArguments(), this.b.LIZJ.LJJIIJ().get(i));
        }
        interfaceC275220AjlLJJII.getRealAction().prePullStream(z, "inroom_prepull");
    }

    public final void LJIILJJIL(float f, int i, int i2) {
        this.s.put(i, true);
        if (i2 == i) {
            int i3 = i2 + 1;
            this.v = i3;
            if (LIZJ(f, i3, true)) {
                ALogger.i("InteractionShowScheduler", "clearMainThreadTasks start down");
                this.f1356m = 1;
                LJIIIZ(i3, false);
                LIZLLL();
                return;
            }
            return;
        }
        if (i2 != i - 1) {
            return;
        }
        this.v = i2;
        if (!LIZJ(f, i2, false)) {
            return;
        }
        ALogger.i("InteractionShowScheduler", "clearMainThreadTasks start up");
        this.f1356m = 0;
        LJIIIZ(i2, false);
        LIZLLL();
    }

    public final boolean LIZJ(float f, int i, boolean z) {
        C277150Ams c277150Ams = this.b.LJII;
        if (c277150Ams == null) {
            return false;
        }
        int count = c277150Ams.getCount();
        if (i < 0 || i >= count) {
            return false;
        }
        if (!this.c.LJFF) {
            if (this.b.LJII.LJJII(i) == null) {
                return false;
            }
            if (this.s.get(i)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" already prePullStream position == ");
                sb.append(i);
                ALogger.e("MultiPlayerPrePullStream", StringBuilderCache.release(sb));
                return false;
            }
        } else if (this.s.get(i)) {
            return false;
        }
        if (z) {
            if (f <= this.c.LJI) {
                return false;
            }
            return true;
        }
        if (f >= this.c.LJII) {
            return false;
        }
        return true;
    }

    public final void LJ(final int i, final InterfaceC275220Ajl interfaceC275220Ajl, long j) {
        IHostBusiness iHostBusiness;
        TimeCostUtil.Tag tag = TimeCostUtil.Tag.ScrollWatchLivePlay;
        C1132004Od c1132004Od = C1132004Od.LIZ;
        tag.name();
        Fragment fragment = this.d.LJIIL;
        c1132004Od.getClass();
        fragment.getLifecycle();
        tag.name();
        Fragment fragment2 = this.d.LJIIL;
        c1132004Od.getClass();
        fragment2.getLifecycle();
        ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).recordEnterStart(EntryType.SLIDE);
        if (C273100AgL.LIZ.getValue().booleanValue() && (iHostBusiness = this.e) != null && iHostBusiness.getReRankWebcastService() != null && this.e.getReRankWebcastService().getDelegate() != null) {
            this.e.getReRankWebcastService().getDelegate().onLiveHolderSelected(i, true);
        }
        InterfaceC272740Afl interfaceC272740Afl = this.b.LIZJ;
        if (interfaceC272740Afl instanceof InterfaceC277890Ao4) {
            ((InterfaceC277890Ao4) interfaceC272740Afl).LIZJ(i);
        }
        this.b.LJJII.LIZLLL(i, false);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.j != null) {
            LiveInnerIndependentManager.LJFF(i);
            if (j > 0) {
                this.j.getRealAction().addDoChangePageDelayTime(j);
            }
            this.j.getRealAction().stopRoomWithoutReleasePlayer();
            boolean enableDoChangePageSplit = LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT.INSTANCE.getValue().getEnableDoChangePageSplit();
            if (enableDoChangePageSplit) {
                GlobalHandler.LIZLLL(new Runnable() { // from class: X.0AkE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.LJFF(i, interfaceC275220Ajl);
                    }
                });
            } else {
                LJFF(i, interfaceC275220Ajl);
            }
            Runnable runnable = new Runnable() { // from class: X.0AkF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.d.LJI(i, interfaceC275220Ajl, jCurrentTimeMillis);
                }
            };
            if (enableDoChangePageSplit) {
                GlobalHandler.LIZLLL(runnable);
            } else {
                LJI(i, interfaceC275220Ajl, jCurrentTimeMillis);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrolled(final int r9, final float r10, int r11) {
        /*
            Method dump skipped, instructions count: 927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C275340Ajx.onPageScrolled(int, float, int):void");
    }

    public C275340Ajx(C271890AeO c271890AeO, C271670Ae2 c271670Ae2, C272390AfC c272390AfC, C1161304Zk c1161304Zk) {
        C276670Am6.LIZIZ().getClass();
        this.r = C275660AkT.LIZ.getValue();
        this.s = new SparseBooleanArray();
        this.f1357t = 0;
        this.u = 0;
        this.w = -1;
        this.x = -1;
        this.y = 0L;
        this.z = -1000L;
        this.A = -1;
        this.B = new ARunnableS344S0100000_6(this, 28);
        this.C = 0;
        this.D = 0;
        this.E = -1;
        this.a = c271890AeO;
        this.b = c271670Ae2;
        this.c = c272390AfC;
        this.d = c1161304Zk;
        this.v = c271890AeO.LJI;
    }
}

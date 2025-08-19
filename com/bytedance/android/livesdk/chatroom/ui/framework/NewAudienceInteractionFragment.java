package com.bytedance.android.livesdk.chatroom.ui.framework;

import X.AbstractC1569505yU;
import X.C04NE;
import X.C04OR;
import X.C04R9;
import X.C04YG;
import X.C061W;
import X.C076D;
import X.C0C7H;
import X.C0CAZ;
import X.C0ZNJ;
import X.C1520505qa;
import X.C1544905uW;
import X.C1555205wB;
import X.C1555405wD;
import X.C1556505wO;
import X.C1567305y8;
import X.C1568805yN;
import X.C1570405yd;
import X.C1571505yo;
import X.C1572505yy;
import X.C1572805z1;
import X.C16005068i;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C284470Ayg;
import X.C308870Bww;
import X.C308880Bwx;
import X.C914140Zmr;
import X.C940140aSn;
import X.InterfaceC1540405tn;
import X.InterfaceC1546605un;
import X.InterfaceC1560405x1;
import X.InterfaceC1569705yW;
import X.InterfaceC1569805yX;
import X.InterfaceC1569905yY;
import X.InterfaceC1570205yb;
import X.InterfaceC1573705zA;
import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.room.core.config.LiveStartRoomOptUtils;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.CompatComponentScheduler;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.InteractionComponentManager;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.InteractionRoomControllerManager;
import com.bytedance.android.livesdk.chatroom.ui.framework.log.InteractionSlardarUtils;
import com.bytedance.android.livesdk.chatroom.ui.framework.log.InteractionStatisticUtils;
import com.bytedance.android.livesdk.lifecycle.ILifeCycleAware;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.room.api.IRoomInteractionLifecycleObserver;
import com.bytedance.android.livesdk.room.util.ConvertorKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class NewAudienceInteractionFragment extends DialogFragment implements ITrackData, InterfaceC1569805yX, InterfaceC1569905yY, SceneInterface {
    public static final C1570405yd Companion = new Object() { // from class: X.05yd
    };
    public final List<AbstractC1569505yU> frameworkManagers;
    public final InteractionComponentManager interactionComponentManager;
    public InterfaceC1540405tn interactionContainerAbility;
    public final C1544905uW interactionContext;
    public final C061W interactionLayoutManager;
    public C1555205wB interactionMonitor;
    public C1572505yy interactionOutActionService;
    public final InteractionRoomControllerManager interactionRoomControllerManager;

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    public Map<String, Object> getEnvData() {
        return null;
    }

    @Override // X.InterfaceC1569905yY
    public InterfaceC1569805yX getFragment() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/framework/NewAudienceInteractionFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "NewAudienceInteractionFragment";
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public String getSpm() {
        return "a100.a100";
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public boolean isIgnored() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_livesdk_chatroom_ui_framework_NewAudienceInteractionFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC1569805yX
    public Fragment self() {
        return this;
    }

    @Override // X.InterfaceC1569905yY
    public InterfaceC1569705yW getAction() {
        return this.interactionOutActionService;
    }

    @Override // X.InterfaceC1569905yY
    public IMultiCameraView getMultiCamera() {
        return this.interactionComponentManager;
    }

    @Override // X.InterfaceC1569905yY
    public boolean isPortraitView() {
        return this.interactionContext.LIZJ;
    }

    public final InterfaceC1540405tn getContainerAbility() {
        InterfaceC1540405tn interfaceC1540405tn = this.interactionContainerAbility;
        if (interfaceC1540405tn == null) {
            return new C1556505wO(this.interactionContext);
        }
        return interfaceC1540405tn;
    }

    @Override // X.InterfaceC1569905yY
    public void stopInteractionLoad() {
        IComponentScheduler iComponentScheduler = this.interactionComponentManager.e;
        if (iComponentScheduler != null) {
            iComponentScheduler.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC1569905yY
    public void hideFloatFragment() {
        PropertyOwner<Boolean> propertyOwner = this.interactionContext.LJJI;
        if (!propertyOwner.c.booleanValue()) {
            propertyOwner.LIZJ(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1569905yY, X.InterfaceC1129004Mz
    public boolean onBackPressed() {
        InterfaceC1560405x1 interfaceC1560405x1LIZLLL = C1572805z1.LIZLLL(this.interactionContext.LJFF);
        if (interfaceC1560405x1LIZLLL != null) {
            return interfaceC1560405x1LIZLLL.onBackPressed();
        }
        return true;
    }

    @Override // X.InterfaceC1569905yY
    public void onScreenRotation() {
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIIL();
        }
    }

    private final IComponentScheduler getComponentScheduler() {
        IComponentScheduler.LoadMode loadMode;
        IComponentScheduler.SchedulerType schedulerType;
        if (C284470Ayg.LIZIZ() && ((Boolean) this.interactionContext.LIZIZ().get("cmd_interact_is_part_show", (String) Boolean.FALSE)).booleanValue()) {
            loadMode = IComponentScheduler.LoadMode.PREVIEW;
        } else {
            loadMode = IComponentScheduler.LoadMode.DIRECT;
        }
        if (ComponentManagerABHelper.LIZLLL() && this.interactionComponentManager.c != null) {
            schedulerType = IComponentScheduler.SchedulerType.COMPONENT_X_SCHEDULER;
        } else {
            schedulerType = IComponentScheduler.SchedulerType.LOAD_TASK_SCHEDULER;
        }
        return new CompatComponentScheduler(loadMode, schedulerType, LiveStartRoomOptUtils.enableWidgetOpt());
    }

    public final String checkInteractionValid() {
        if (getView() == null) {
            return "view_null";
        }
        if (this.interactionContext.LIZLLL().isCleared()) {
            return "room_context_cleared";
        }
        if (!this.interactionContext.LJI) {
            return "view_invalid";
        }
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public Map<String, Object> getPropertyParams() {
        HashMap<String, Object> map = new C1520505qa().LIZ;
        map.put("room_id", Long.valueOf(this.interactionContext.LIZJ().getId()));
        map.put("is_Anchor", Boolean.FALSE);
        return map;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroyView#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        C1544905uW c1544905uW = this.interactionContext;
        c1544905uW.LJI = false;
        c1544905uW.LJIIJJI = null;
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIIIZ();
        }
        super.onDestroyView();
        C284470Ayg.LJI("onDestroyView end");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        if (!this.interactionContext.LIZJ) {
            C076D.LIZ = System.currentTimeMillis();
        }
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIILIIL();
        }
    }

    public NewAudienceInteractionFragment() {
        ArrayList arrayList = new ArrayList();
        this.frameworkManagers = arrayList;
        this.interactionMonitor = new C1555205wB();
        C1544905uW c1544905uW = new C1544905uW(this);
        c1544905uW.LJIILLIIL = this.interactionMonitor;
        this.interactionContext = c1544905uW;
        arrayList.add(new AbstractC1569505yU() { // from class: X.05vq
            @Override // X.AbstractC1569505yU
            public final void LJI() {
                DialogFragment dialogFragment;
                Fragment fragment = LIZLLL().LIZ;
                if ((fragment instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragment) != null) {
                    dialogFragment.setStyle(1, R.style.__res_0x7f120bd8);
                    dialogFragment.setCancelable(false);
                }
            }

            @Override // X.AbstractC1569505yU
            public final void LJIIJJI() {
                FragmentActivity activity;
                Window window;
                if (LIZLLL().LIZJ && PadConfigUtils.LIZJ() && (activity = LIZLLL().LIZ.getActivity()) != null && (window = activity.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                }
            }

            @Override // X.AbstractC1569505yU
            public final void LJII(Dialog dialog) {
                Window window;
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                if ((!LIZLLL().LIZJ) && (window = dialog.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
                }
            }

            @Override // X.AbstractC1569505yU
            public final void LJFF(Configuration newConfig) {
                FragmentActivity activity;
                Window window;
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                if (LIZLLL().LIZJ) {
                    if ((PadConfigUtils.LIZJ() || (FoldScreenUtils.LJFF() && C1552805vn.LIZ.getValue().booleanValue())) && (activity = LIZLLL().LIZ.getActivity()) != null && (window = activity.getWindow()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                    }
                }
            }

            @Override // X.AbstractC1569505yU
            public final void LJIILL(View view, Bundle bundle) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (C1503405np.LIZIZ) {
                    if (C1503405np.LIZJ) {
                        view.setFitsSystemWindows(false);
                        return;
                    } else if (C1527305rg.LIZ.getValue().booleanValue()) {
                        view.setFitsSystemWindows(false);
                        return;
                    }
                }
                view.setFitsSystemWindows(true);
            }
        });
        C061W c061w = new C061W();
        arrayList.add(c061w);
        this.interactionLayoutManager = c061w;
        InteractionComponentManager interactionComponentManager = new InteractionComponentManager();
        arrayList.add(interactionComponentManager);
        this.interactionComponentManager = interactionComponentManager;
        InteractionRoomControllerManager interactionRoomControllerManager = new InteractionRoomControllerManager() { // from class: X.05ym
            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.InteractionRoomControllerManager
            public final Map<InterfaceC15989067s, InterfaceC1939807c1> LJIJI() {
                InterfaceC1162204Zt<Map<InterfaceC15989067s, InterfaceC1939807c1>> interfaceC1162204ZtBl1;
                Map<InterfaceC15989067s, InterfaceC1939807c1> value;
                HashMap map = new HashMap();
                map.put(C15988067r.LIZ, new C15938065t(LIZLLL().LIZIZ()));
                C1641106Ny c1641106NyLJIJJLI = LJIJJLI();
                if (c1641106NyLJIJJLI != null && (interfaceC1162204ZtBl1 = c1641106NyLJIJJLI.bl1()) != null && (value = interfaceC1162204ZtBl1.getValue()) != null) {
                    if (map.keySet().removeAll(value.keySet())) {
                        C15990067t.LIZ("place holder duplicated");
                    }
                    map.putAll(value);
                }
                return map;
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.InteractionRoomControllerManager
            public final RoomState LJIILLIIL(Bundle extra, Room room, Map<String, String> eventParams, Map<String, String> enterRoomParams, Map<String, String> adLiveParams, boolean z) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                Intrinsics.checkNotNullParameter(enterRoomParams, "enterRoomParams");
                Intrinsics.checkNotNullParameter(adLiveParams, "adLiveParams");
                return ConvertorKt.LIZLLL(false, LIZLLL().LIZJ, extra, room, eventParams, enterRoomParams, adLiveParams, false);
            }
        };
        arrayList.add(interactionRoomControllerManager);
        this.interactionRoomControllerManager = interactionRoomControllerManager;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC1569505yU abstractC1569505yU = (AbstractC1569505yU) it.next();
            C1544905uW c1544905uW2 = this.interactionContext;
            abstractC1569505yU.getClass();
            Intrinsics.checkNotNullParameter(c1544905uW2, "<set-?>");
            abstractC1569505yU.a = c1544905uW2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        C1544905uW c1544905uW = this.interactionContext;
        c1544905uW.LJII = false;
        if (!c1544905uW.LIZJ) {
            C076D.LIZ(c1544905uW.LIZIZ(), this.interactionContext.LIZJ());
        }
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIIJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.InterfaceC1546605un getCompleteDescriptorList() {
        /*
            r9 = this;
            boolean r0 = X.C06UT.LIZIZ()
            r8 = 0
            r6 = 1
            if (r0 == 0) goto L1d
            X.05uW r0 = r9.interactionContext
            boolean r0 = r0.LIZJ
            if (r0 == 0) goto L1d
            r5 = 1
        Lf:
            X.05uW r1 = r9.interactionContext
            boolean r0 = r1.LIZJ
            r0 = r0 ^ 1
            if (r0 == 0) goto L1f
            X.064s r0 = new X.064s
            r0.<init>(r5)
            return r0
        L1d:
            r5 = 0
            goto Lf
        L1f:
            X.064r r4 = new X.064r
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r1.LIZJ()
            X.05uW r0 = r9.interactionContext
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r0.LIZIZ()
            boolean r3 = X.C04SA.LIZ(r1, r0)
            int r2 = X.C1577905zq.LIZ(r5)
            X.05uW r0 = r9.interactionContext
            com.bytedance.android.livesdk.chatroom.RoomContext r7 = r0.LIZLLL()
            if (r7 == 0) goto L45
            boolean r0 = r7.LLFZ()
            if (r0 != r6) goto L45
        L41:
            r4.<init>(r5, r3, r2, r8)
            return r4
        L45:
            X.05yZ r0 = X.C1570005yZ.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L82
            X.06HH r1 = X.C1641006Nx.h
            if (r7 == 0) goto L80
            X.04Zy r0 = r7.yl1()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getValue()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = (com.bytedance.ies.sdk.widgets.DataCenter) r0
        L63:
            r1.getClass()
            X.06Nx r0 = X.C06HH.LIZIZ(r0)
            if (r0 == 0) goto L82
            X.04Zt r0 = r0.Zk1()
            if (r0 == 0) goto L82
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r6) goto L82
            r8 = 1
            goto L41
        L80:
            r0 = 0
            goto L63
        L82:
            r8 = 2
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.framework.NewAudienceInteractionFragment.getCompleteDescriptorList():X.05un");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C04NE interactFloatWindowService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        this.interactionContext.getClass();
        ILifeCycleAware iLifeCycleAware = (ILifeCycleAware) ServiceManager.getService(ILifeCycleAware.class);
        if (iLifeCycleAware != null) {
            iLifeCycleAware.onInteractionFragmentDestroy(this.interactionContext.LIZJ().getIdStr());
        }
        super.onDestroy();
        C1544905uW c1544905uW = this.interactionContext;
        if (!c1544905uW.LIZJ) {
            c1544905uW.LIZIZ();
            this.interactionContext.LIZJ();
            System.currentTimeMillis();
            C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            C076D.LIZ = 0L;
            this.interactionContext.LIZLLL().Ml1().setValue(Boolean.FALSE);
        }
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIIIIZZ();
        }
        C1544905uW c1544905uW2 = this.interactionContext;
        c1544905uW2.LJIIL = null;
        ((ArrayList) c1544905uW2.LJIILIIL).clear();
        c1544905uW2.LJIILJJIL = null;
        ((ArrayList) c1544905uW2.LJIJJLI).clear();
        c1544905uW2.LJIL = null;
        boolean z = C940140aSn.LIZ;
        C914140Zmr.LIZJ = null;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) != null) {
            ((C0CAZ) interactFloatWindowService).LIZIZ(null);
        }
        C284470Ayg.LJI("onDestroy end");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        String str;
        super.onStop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        C1544905uW c1544905uW = this.interactionContext;
        if (!c1544905uW.LIZJ) {
            HashMap map = new HashMap();
            long j = 1000;
            map.put("time", String.valueOf((System.currentTimeMillis() - c1544905uW.LJJ) / j));
            map.put("duration", String.valueOf((System.currentTimeMillis() - c1544905uW.LJJ) / j));
            if (c1544905uW.LIZJ) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("room_orientation", str);
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZ = "live";
            c274780Aj3.LJFF = "other";
            c274780Aj3.LIZIZ = "live_detail";
            iLiveLoggerLIZLLL.sendLog("transverse_screen_duration", map, c274780Aj3, Room.class);
        }
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIILJJIL();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        MutableLiveData<Boolean> mutableLiveData;
        Bundle bundleLIZ;
        super.onResume();
        ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
        if (iLiveUxTracer != null) {
            iLiveUxTracer.recordTimeStamp("interaction_resume", "start");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        C1544905uW c1544905uW = this.interactionContext;
        c1544905uW.LJII = true;
        if (!c1544905uW.LIZJ) {
            c1544905uW.LJJ = System.currentTimeMillis();
        }
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIIJJI();
        }
        C1544905uW interactionContext = this.interactionContext;
        Intrinsics.checkNotNullParameter(interactionContext, "interactionContext");
        if (!C04OR.LIZ.getValue().LIZLLL && !interactionContext.LJIILL && (bundleLIZ = interactionContext.LIZ()) != null) {
            long j = bundleLIZ.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME");
            if (j > 0) {
                interactionContext.LJIILL = true;
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                String strConvertRoomType = LivePerformanceManager.convertRoomType(LiveMode.valueOf(bundleLIZ.getInt("live.intent.extra.STREAM_TYPE", 0)));
                HashMap map = new HashMap();
                map.put("duration", String.valueOf(jCurrentTimeMillis));
                map.put("room_type", strConvertRoomType);
                map.put("is_anchor", "0");
                C2359291HGy.LIZLLL().sendLog("livesdk_interaction_load_duration", map, Room.class, C274780Aj3.class);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("livesdk_interaction_load_duration:  duration: ");
                sb2.append(jCurrentTimeMillis);
                C284470Ayg.LJI(StringBuilderCache.release(sb2));
            }
        }
        Runnable runnable = this.interactionContext.LJIL;
        if (runnable != null) {
            C284470Ayg.LJI("continue room enter on resume");
            runnable.run();
            this.interactionContext.LJIL = null;
        }
        C0ZNJ c0znj = (C0ZNJ) this.interactionContext.LIZIZ().get("zygote_event_hub", (String) null);
        if (c0znj != null && (mutableLiveData = c0znj.LJJIIJZLJL) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
        ILiveUxTracer iLiveUxTracer2 = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
        if (iLiveUxTracer2 != null) {
            iLiveUxTracer2.recordTimeStamp("interaction_resume", "end");
            iLiveUxTracer2.recordTimeStamp("enter_room", "end");
            iLiveUxTracer2.markDurationForReport("enter_room_ux_response", "enter_room", "start", "interaction_resume", "end");
        }
        boolean z = C940140aSn.LIZ;
        C940140aSn.LJI(getActivity());
    }

    @Override // X.InterfaceC1569905yY
    public void notifyOrientationChange(PadOrientation orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        C1544905uW c1544905uW = this.interactionContext;
        if (c1544905uW.LIZJ) {
            c1544905uW.LIZLLL().mm1().setValue(orientation);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJFF(newConfig);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJII(dialogOnCreateDialog);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        C308870Bww c308870Bww;
        SharedPreferences sharedPreferences;
        String string;
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        C1544905uW c1544905uW = this.interactionContext;
        DataCenter dataCenterLIZIZ = c1544905uW.LIZIZ();
        Bundle arguments = c1544905uW.LIZ.getArguments();
        String str2 = "";
        if (arguments != null && (string = arguments.getString("live.intent.extra.ENTER_LIVE_SOURCE", "")) != null) {
            str2 = string;
        }
        dataCenterLIZIZ.lambda$put$1("log_enter_live_source", str2);
        FragmentActivity activity = c1544905uW.LIZ.getActivity();
        if (activity != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(activity, "feed_live_span", 0)) != null && sharedPreferences.getInt("span_count", 0) > 1) {
            str = "live_small_picture";
        } else {
            str = "live_big_picture";
        }
        c1544905uW.LIZIZ().lambda$put$1("log_live_feed_layout", str);
        c1544905uW.LIZIZ().lambda$put$1("log_streaming_type", c1544905uW.LJIIJ.logStreamingType);
        Bundle arguments2 = c1544905uW.LIZ.getArguments();
        if (arguments2 != null) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            ILiveLogFilter filter = null;
            if (iLiveLoggerLIZLLL != null) {
                filter = iLiveLoggerLIZLLL.getFilter(C308880Bwx.class);
            }
            if ((filter instanceof C308870Bww) && (c308870Bww = (C308870Bww) filter) != null) {
                c308870Bww.LJFF(arguments2);
            }
        }
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJI();
        }
        C0C7H.LJIIJ().LJIILL(0);
        RxBus.LIZJ().LIZ(new C1571505yo(this.interactionContext.LIZJ()));
        ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
        if (iLiveUxTracer != null) {
            iLiveUxTracer.recordSingleTimeStamp("interaction_create");
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [X.05yy] */
    public void setInitParams(C1568805yN initParams) {
        boolean z;
        C04NE interactFloatWindowService;
        ILiveLogFilter filter;
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        C1544905uW c1544905uW = this.interactionContext;
        c1544905uW.getClass();
        DataCenter dataCenter = initParams.LIZ;
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        c1544905uW.LIZLLL = dataCenter;
        RoomContext roomContext = initParams.LIZIZ;
        Intrinsics.checkNotNullParameter(roomContext, "<set-?>");
        c1544905uW.LJ = roomContext;
        c1544905uW.LJIJ = initParams.LJIIIZ;
        c1544905uW.LIZJ = initParams.LJI;
        Room room = initParams.LIZJ;
        Intrinsics.checkNotNullParameter(room, "<set-?>");
        c1544905uW.LJIIIIZZ = room;
        c1544905uW.LJIIIZ = initParams.LIZLLL;
        LiveMode liveMode = initParams.LJ;
        Intrinsics.checkNotNullParameter(liveMode, "<set-?>");
        c1544905uW.LJIIJ = liveMode;
        c1544905uW.LJIJI = initParams.LJFF;
        C04R9 c04r9 = initParams.LJIIJ;
        Intrinsics.checkNotNullParameter(c04r9, "<set-?>");
        c1544905uW.LJIIZILJ = c04r9;
        c1544905uW.LJIIL = initParams.LJII;
        IRoomInteractionLifecycleObserver iRoomInteractionLifecycleObserver = initParams.LJIIIIZZ;
        if (iRoomInteractionLifecycleObserver != null) {
            ((ArrayList) c1544905uW.LJIJJLI).add(iRoomInteractionLifecycleObserver);
        }
        if (C284470Ayg.LIZIZ() && ((Boolean) c1544905uW.LIZIZ().get("cmd_interact_is_part_show", (String) Boolean.FALSE)).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        c1544905uW.LJIJJ = z;
        c1544905uW.LIZLLL().Yl1().LIZLLL(c1544905uW.LJIIJ);
        c1544905uW.LIZIZ().lambda$put$1("log_streaming_type", c1544905uW.LJIIJ.logStreamingType);
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.updateLiveMode(c1544905uW.LJIIJ);
        }
        LiveMode liveMode2 = c1544905uW.LJIIJ;
        LiveMode liveMode3 = LiveMode.MEDIA;
        if (liveMode2 == liveMode3 && (filter = C2359291HGy.LIZLLL().getFilter(C16005068i.class)) != null) {
            filter.setData(new C16005068i(liveMode3, ProfileManager.VERSION));
        }
        c1544905uW.LIZIZ();
        boolean z2 = C940140aSn.LIZ;
        C914140Zmr.LIZJ = c1544905uW.LIZIZ();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) != null) {
            ((C0CAZ) interactFloatWindowService).LIZIZ(c1544905uW.LIZIZ());
        }
        final C1544905uW c1544905uW2 = this.interactionContext;
        this.interactionOutActionService = new InterfaceC1569705yW(c1544905uW2) { // from class: X.05yy
            public final C1544905uW LIZ;

            @Override // X.InterfaceC1569705yW
            public final void getOrientationSwitch() {
            }

            @Override // X.InterfaceC1569705yW
            public final void disposePlayControlTimer() {
                InterfaceC1560405x1 interfaceC1560405x1LIZLLL = C1572805z1.LIZLLL(this.LIZ.LJFF);
                if (interfaceC1560405x1LIZLLL != null) {
                    interfaceC1560405x1LIZLLL.disposePlayControlTimer();
                }
            }

            @Override // X.InterfaceC1569705yW
            public final View getToolbarCloseView() {
                InterfaceC1572905z2 interfaceC1572905z2LIZ;
                InterfaceC1572705z0 interfaceC1572705z0;
                C1567305y8 c1567305y8 = this.LIZ.LJFF;
                if (c1567305y8 == null || (interfaceC1572905z2LIZ = c1567305y8.LIZ()) == null || (interfaceC1572705z0 = (InterfaceC1572705z0) interfaceC1572905z2LIZ.getAbility(InterfaceC1572705z0.class)) == null) {
                    return null;
                }
                return interfaceC1572705z0.qS0();
            }

            @Override // X.InterfaceC1569705yW
            public final boolean isHideInteractLayout() {
                Object obj = this.LIZ.LIZIZ().get("DATA_IS_HIDE_INTERACTION", (String) Boolean.FALSE);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                return ((Boolean) obj).booleanValue();
            }

            @Override // X.InterfaceC1569705yW
            public final void setInteractionVisibility() {
                C061W c061w;
                View view;
                View view2;
                C1544905uW c1544905uW3 = this.LIZ;
                if (c1544905uW3.LIZJ) {
                    InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(c1544905uW3.LJFF);
                    if ((interfaceC1558805wlLJI instanceof C061W) && (c061w = (C061W) interfaceC1558805wlLJI) != null && (view = c061w.c) != null && view.getVisibility() == 0 && (view2 = c061w.c) != null) {
                        view2.setVisibility(8);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1544905uW2, "interactionContext");
                this.LIZ = c1544905uW2;
            }

            @Override // X.InterfaceC1569705yW
            public final void notifySeiForMonitor(String str) {
                InterfaceC1572605yz interfaceC1572605yzLJIIL = C1572805z1.LJIIL(this.LIZ.LJFF);
                if (interfaceC1572605yzLJIIL != null) {
                    interfaceC1572605yzLJIIL.notifySeiForMonitor(str);
                }
            }

            @Override // X.InterfaceC1569705yW
            public final void onBinarySei(ByteBuffer byteBuffer) {
                InterfaceC1572605yz interfaceC1572605yzLJIIL = C1572805z1.LJIIL(this.LIZ.LJFF);
                if (interfaceC1572605yzLJIIL != null) {
                    interfaceC1572605yzLJIIL.onBinarySei(byteBuffer);
                }
            }

            @Override // X.InterfaceC1569705yW
            public final void onSei(String str) {
                InterfaceC1572605yz interfaceC1572605yzLJIIL = C1572805z1.LJIIL(this.LIZ.LJFF);
                if (interfaceC1572605yzLJIIL != null) {
                    interfaceC1572605yzLJIIL.onSei(str);
                }
            }

            @Override // X.InterfaceC1569705yW
            public final void onPageScrollStateChanged(int i) {
                InterfaceC1575305zQ interfaceC1575305zQLJ;
                C1544905uW c1544905uW3 = this.LIZ;
                if ((!c1544905uW3.LIZJ) && (interfaceC1575305zQLJ = C1572805z1.LJ(c1544905uW3.LJFF)) != null) {
                    interfaceC1575305zQLJ.onPageScrollStateChanged(i);
                }
            }

            @Override // X.InterfaceC1569705yW
            public final void postOnViewModulePrepared(Runnable action) {
                Intrinsics.checkNotNullParameter(action, "action");
                C1544905uW c1544905uW3 = this.LIZ;
                if (c1544905uW3.LJFF != null) {
                    c1544905uW3.LJIIJJI = null;
                    action.run();
                } else {
                    c1544905uW3.LJIIJJI = action;
                }
            }

            @Override // X.InterfaceC1569705yW
            public final void onUpdateEnterRoomInfo(EnterRoomInfoResult roomInfo) {
                InterfaceC314510CEk interfaceC314510CEkDynamicService;
                Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
                if (this.LIZ.LIZJ) {
                    IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService2 != null && (interfaceC314510CEkDynamicService = iInteractService2.dynamicService()) != null) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.add("play_mode_info_v2", GsonUtil.LIZ.toJsonTree(roomInfo.getLinkmicPlayModeInfo()).getAsJsonObject());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onUpdateEnterRoomInfo roomInfo: end");
                        sb.append(jsonObject);
                        ALogger.d("livesdk_audience_loading_statistics", StringBuilderCache.release(sb));
                        interfaceC314510CEkDynamicService.X3("root", jsonObject, "preload_enter_info", false);
                    }
                    this.LIZ.LIZIZ().lambda$put$1("data_room_enter_info", roomInfo);
                }
            }

            @Override // X.InterfaceC1569705yW
            public final void updateLiveMode(LiveMode mode) {
                ILiveLogFilter filter2;
                Intrinsics.checkNotNullParameter(mode, "mode");
                C1544905uW c1544905uW3 = this.LIZ;
                c1544905uW3.getClass();
                c1544905uW3.LJIIJ = mode;
                c1544905uW3.LIZLLL().Yl1().LIZLLL(mode);
                c1544905uW3.LIZIZ().lambda$put$1("log_streaming_type", mode.logStreamingType);
                LiveMode liveMode4 = LiveMode.MEDIA;
                if (mode == liveMode4 && (filter2 = C2359291HGy.LIZLLL().getFilter(C16005068i.class)) != null) {
                    filter2.setData(new C16005068i(liveMode4, ProfileManager.VERSION));
                }
                ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal2 != null) {
                    iLinkServiceExternal2.updateLiveMode(mode);
                }
            }

            @Override // X.InterfaceC1569705yW
            public final boolean interceptCloseRoom(Runnable runnable, boolean z3) {
                InterfaceC1572905z2 interfaceC1572905z2LIZ;
                InterfaceC1551505va interfaceC1551505va;
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                C1567305y8 c1567305y8 = this.LIZ.LJFF;
                if (c1567305y8 != null && (interfaceC1572905z2LIZ = c1567305y8.LIZ()) != null && (interfaceC1551505va = (InterfaceC1551505va) interfaceC1572905z2LIZ.getAbility(InterfaceC1551505va.class)) != null) {
                    return interfaceC1551505va.interceptCloseRoom(runnable, z3);
                }
                return false;
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        C1555405wD c1555405wD = this.interactionMonitor.LIZ;
        if (c1555405wD != null) {
            c1555405wD.LIZ = System.currentTimeMillis();
        }
        super.onActivityCreated(bundle);
        ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
        if (iLiveUxTracer != null) {
            iLiveUxTracer.recordTimeStamp("interaction_activity_create", "start");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityCreated#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        String strCheckInteractionValid = checkInteractionValid();
        if (strCheckInteractionValid != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onActivityCreated checkInteractionValid failed, reason is ");
            sb2.append(strCheckInteractionValid);
            C284470Ayg.LJI(StringBuilderCache.release(sb2));
            InteractionSlardarUtils.LIZJ(this.interactionContext, "create", strCheckInteractionValid);
            return;
        }
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJ();
        }
        this.interactionComponentManager.LJIJJLI();
        InteractionComponentManager interactionComponentManager = this.interactionComponentManager;
        InterfaceC1546605un descriptorList = getCompleteDescriptorList();
        interactionComponentManager.getClass();
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        interactionComponentManager.d = descriptorList;
        this.interactionComponentManager.LJIJI(getComponentScheduler());
        monitorCall("load_base_component", new ALambdaS834S0100000_3(this, 214));
        monitorCall("load_room_context", new ALambdaS834S0100000_3(this, 215));
        monitorCall("load_fs_component", new ALambdaS834S0100000_3(this, 216));
        monitorCall("load_batch_component", new ALambdaS834S0100000_3(this, 217));
        monitorCall("load_revenue_context", new ALambdaS834S0100000_3(this, 218));
        monitorCall("load_room_controller", new ALambdaS834S0100000_3(this, 219));
        InteractionStatisticUtils.LIZIZ(this.interactionContext);
        C1544905uW c1544905uW = this.interactionContext;
        View view = getView();
        Runnable runnable = c1544905uW.LJIIJJI;
        if (runnable != null) {
            if (view != null) {
                TimonTransmit.android_view_View_post(view, runnable);
            }
            c1544905uW.LJIIJJI = null;
        }
        Iterator it2 = ((ArrayList) this.interactionContext.LJIJJLI).iterator();
        while (it2.hasNext()) {
            ((IRoomInteractionLifecycleObserver) it2.next()).onInteractionCreated(this.interactionContext.LIZJ());
        }
        C284470Ayg.LJI("oldOnViewCreated end");
        ILiveUxTracer iLiveUxTracer2 = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
        if (iLiveUxTracer2 != null) {
            iLiveUxTracer2.recordTimeStamp("interaction_activity_create", "end");
        }
        C1555405wD c1555405wD2 = this.interactionMonitor.LIZ;
        if (c1555405wD2 != null) {
            c1555405wD2.LIZIZ = System.currentTimeMillis() - c1555405wD2.LIZ;
        }
    }

    private final void monitorCall(String process, Function0<Unit> function0) {
        C1555405wD c1555405wD = this.interactionMonitor.LIZ;
        if (c1555405wD != null) {
            Intrinsics.checkNotNullParameter(process, "process");
            c1555405wD.LIZJ.put(process, Long.valueOf(System.currentTimeMillis()));
        }
        function0.invoke();
        C1555405wD c1555405wD2 = this.interactionMonitor.LIZ;
        if (c1555405wD2 != null) {
            c1555405wD2.LIZ(process);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        C1544905uW c1544905uW = this.interactionContext;
        c1544905uW.LJI = true;
        c1544905uW.LJ();
        c1544905uW.LIZIZ().lambda$put$1("enable_rxjava_async", Boolean.valueOf(LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT.INSTANCE.getValue().getEnableRxJavaAsync()));
        this.interactionContext.LJFF = this.interactionComponentManager.LJIILLIIL();
        C1567305y8 c1567305y8 = this.interactionContext.LJFF;
        if (c1567305y8 != null) {
            C1572805z1.LJIILJJIL(c1567305y8, InterfaceC1540405tn.class, getContainerAbility());
        }
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIILL(view, bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return this.interactionLayoutManager.LJIILLIIL(inflater, viewGroup);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_framework_NewAudienceInteractionFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        InterfaceC1573705zA interfaceC1573705zALJIIJ = C1572805z1.LJIIJ(this.interactionContext.LJFF);
        InterfaceC1570205yb interfaceC1570205ybLJIIJJI = C1572805z1.LJIIJJI(this.interactionContext.LJFF);
        if (interfaceC1573705zALJIIJ != null && interfaceC1573705zALJIIJ.Jf()) {
            interfaceC1573705zALJIIJ.onActivityResult(i, i2, intent);
        } else {
            if (interfaceC1570205ybLJIIJJI == null) {
                return;
            }
            interfaceC1570205ybLJIIJJI.onActivityResult(i, i2, intent);
        }
    }

    @Override // X.InterfaceC1569905yY
    public void continueRoomEnter(Room room, EnterRoomExtra enterRoomExtra, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(room, "room");
        C284470Ayg.LJI("update some global data on continue room enter");
        C1544905uW c1544905uW = this.interactionContext;
        c1544905uW.getClass();
        c1544905uW.LJIIIIZZ = room;
        c1544905uW.LJIIIZ = enterRoomExtra;
        c1544905uW.LJIJJ = true;
        c1544905uW.LJ();
        Runnable runnable2 = new Runnable() { // from class: X.05yV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strCheckInteractionValid = this.a.checkInteractionValid();
                if (strCheckInteractionValid != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("continueRoomEnter checkInteractionValid failed, reason is ");
                    sb.append(strCheckInteractionValid);
                    C284470Ayg.LJI(StringBuilderCache.release(sb));
                    InteractionSlardarUtils.LIZJ(this.a.interactionContext, "continue", strCheckInteractionValid);
                    return;
                }
                IComponentScheduler iComponentScheduler = this.a.interactionComponentManager.e;
                if (iComponentScheduler != null) {
                    iComponentScheduler.LJIIIZ();
                }
                Runnable runnable3 = runnable;
                if (runnable3 != null) {
                    MainThreadPostUtils.LIZIZ(runnable3);
                }
            }
        };
        if (this.interactionContext.LJII) {
            C284470Ayg.LJI("continue room enter due to fragment is resumed");
            runnable2.run();
        } else {
            C284470Ayg.LJI("wait continue room enter util fragment is resumed");
            this.interactionContext.LJIL = runnable2;
        }
    }
}

package com.bytedance.android.livesdk.chatroom.ui.framework;

import X.AbstractC1569505yU;
import X.C04OR;
import X.C061W;
import X.C06UT;
import X.C0C7H;
import X.C1479200oUF;
import X.C1486070ofK;
import X.C1520505qa;
import X.C1555205wB;
import X.C1555405wD;
import X.C1556905wS;
import X.C1557005wT;
import X.C1558505wi;
import X.C1567305y8;
import X.C1569305yS;
import X.C1570305yc;
import X.C1571505yo;
import X.C1572805z1;
import X.C16005068i;
import X.C2359291HGy;
import X.C274770Aj2;
import X.C274780Aj3;
import X.C284470Ayg;
import X.C308870Bww;
import X.C308880Bwx;
import X.C935140aKj;
import X.C940140aSn;
import X.InterfaceC1162304Zu;
import X.InterfaceC1540405tn;
import X.InterfaceC1546605un;
import X.InterfaceC1560405x1;
import X.InterfaceC1569405yT;
import X.InterfaceC1569805yX;
import X.InterfaceC1570105ya;
import X.InterfaceC1570205yb;
import X.InterfaceC1573705zA;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.ui.framework.InteractionComponentInfos;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.CompatComponentScheduler;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.InteractionComponentManager;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.InteractionRoomControllerManager;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.SceneType;
import com.bytedance.android.livesdk.chatroom.ui.framework.log.InteractionSlardarUtils;
import com.bytedance.android.livesdk.chatroom.ui.framework.log.InteractionStatisticUtils;
import com.bytedance.android.livesdk.lifecycle.ILifeCycleAware;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.room.util.ConvertorKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.widgetdescriptor.DescriptorList;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class NewAnchorInteractionFragment extends DialogFragment implements ITrackData, InterfaceC1569805yX, InterfaceC1570105ya, SceneInterface {
    public static final C1570305yc Companion = new Object() { // from class: X.05yc
    };
    public final List<AbstractC1569505yU> frameworkManagers;
    public final InteractionComponentManager interactionComponentManager;
    public InterfaceC1540405tn interactionContainerAbility;
    public final C1557005wT interactionContext;
    public final C061W interactionLayoutManager;
    public C1555205wB interactionMonitor;
    public C1558505wi interactionOutActionService;
    public final InteractionRoomControllerManager interactionRoomControllerManager;

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    public Map<String, Object> getEnvData() {
        return null;
    }

    @Override // X.InterfaceC1570105ya
    public InterfaceC1569805yX getFragment() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/framework/NewAnchorInteractionFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "NewAnchorInteractionFragment";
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
        com_bytedance_android_livesdk_chatroom_ui_framework_NewAnchorInteractionFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC1569805yX
    public Fragment self() {
        return this;
    }

    @Override // X.InterfaceC1570105ya
    public void unloadWidgetIfNecessary() {
    }

    @Override // X.InterfaceC1570105ya
    public InterfaceC1569405yT getAction() {
        return this.interactionOutActionService;
    }

    @Override // X.InterfaceC1570105ya
    public boolean isPortraitView() {
        return this.interactionContext.LIZJ;
    }

    public final InterfaceC1540405tn getContainerAbility() {
        InterfaceC1540405tn interfaceC1540405tn = this.interactionContainerAbility;
        if (interfaceC1540405tn == null) {
            return new C1556905wS(this.interactionContext);
        }
        return interfaceC1540405tn;
    }

    @Override // X.InterfaceC1570105ya
    public void stopLive() {
        InterfaceC1570205yb interfaceC1570205ybLJIIJJI = C1572805z1.LJIIJJI(this.interactionContext.LJFF);
        if (interfaceC1570205ybLJIIJJI != null) {
            interfaceC1570205ybLJIIJJI.stopLive();
        }
    }

    private final InterfaceC1546605un getCompleteDescriptorList() {
        final boolean z;
        if (C06UT.LIZIZ() && this.interactionContext.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        return new InterfaceC1546605un(z) { // from class: X.064t
            public final boolean LIZ;
            public final SceneType LIZIZ = SceneType.ANCHOR_PORTRAIT;
            public final DescriptorList LIZJ = new DescriptorList();

            @Override // X.InterfaceC1546605un
            public final void LJ() {
            }

            @Override // X.InterfaceC1546605un
            public final void LJIIJJI() {
            }

            @Override // X.InterfaceC1546605un
            public final DescriptorList LJIIL() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1546605un
            public final LayerDescriptorList LJFF() {
                ArrayList arrayList = new ArrayList();
                Map<ElementType, C15928065j> map = InteractionComponentInfos.LIZ;
                return InteractionComponentInfos.LIZ(this.LIZIZ, arrayList);
            }

            @Override // X.InterfaceC1546605un
            public final LinkedHashMap<LayerType, LayerDescriptorList> LJII() {
                return C1568505yK.LIZ(this.LIZJ, this.LIZ);
            }

            @Override // X.InterfaceC1546605un
            public final LayerDescriptorList LIZJ() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(C15909064q.LJLJL);
                Map<ElementType, C15928065j> map = InteractionComponentInfos.LIZ;
                return InteractionComponentInfos.LIZ(this.LIZIZ, arrayList);
            }

            @Override // X.InterfaceC1546605un
            public final LayerDescriptorList LJIIJ() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(C15909064q.LJL);
                arrayList.add(C15909064q.LJJLIIJ);
                Map<ElementType, C15928065j> map = InteractionComponentInfos.LIZ;
                return InteractionComponentInfos.LIZ(this.LIZIZ, arrayList);
            }

            @Override // X.InterfaceC1546605un
            public final LayerDescriptorList LIZLLL() {
                if (this.LIZ) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(C15909064q.LJJJJZI);
                    arrayList.add(C15909064q.LJJJLIIL);
                    arrayList.add(C15909064q.LJJZZI);
                    Map<ElementType, C15928065j> map = InteractionComponentInfos.LIZ;
                    LayerDescriptorList layerDescriptorListLIZ = InteractionComponentInfos.LIZ(this.LIZIZ, arrayList);
                    layerDescriptorListLIZ.addAll(C1568505yK.LIZIZ(this.LIZJ));
                    return layerDescriptorListLIZ;
                }
                return null;
            }

            @Override // X.InterfaceC1546605un
            public final LayerDescriptorList LJIIIIZZ() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(C15909064q.LJJJIL);
                arrayList.add(C15909064q.LJJJJLI);
                arrayList.add(C15909064q.LJJJJLL);
                arrayList.add(C15909064q.LJJJLL);
                arrayList.add(C15909064q.LJJJLZIJ);
                arrayList.add(C15909064q.LJJJJL);
                arrayList.add(C15909064q.LJJL);
                arrayList.add(C15909064q.LJJLI);
                Map<ElementType, C15928065j> map = InteractionComponentInfos.LIZ;
                return InteractionComponentInfos.LIZ(this.LIZIZ, arrayList);
            }

            @Override // X.InterfaceC1546605un
            public final LayerDescriptorList LIZ() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(C15909064q.LJJIJIIJIL);
                arrayList.add(C15909064q.LJJLIIIJL);
                arrayList.add(C15909064q.LJJLL);
                arrayList.add(C15909064q.LJJLIL);
                arrayList.add(C15909064q.LJJLJ);
                arrayList.add(C15909064q.LJLJJL);
                arrayList.add(C15909064q.LJLJLJ);
                arrayList.add(C15909064q.LJJLJLI);
                arrayList.add(C15909064q.LJLIIIL);
                arrayList.add(C15909064q.LJLIL);
                arrayList.add(C15909064q.LJJJJZ);
                arrayList.add(C15909064q.LJLJI);
                arrayList.add(C15909064q.LJLILLLLZI);
                arrayList.add(C15909064q.LJLIIL);
                arrayList.add(C15909064q.LJJLIIIJLJLI);
                arrayList.add(C15909064q.LJJJJI);
                Map<ElementType, C15928065j> map = InteractionComponentInfos.LIZ;
                return InteractionComponentInfos.LIZ(this.LIZIZ, arrayList);
            }

            @Override // X.InterfaceC1546605un
            public final LayerDescriptorList LIZIZ() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(C15909064q.LJJZZIII);
                arrayList.add(C15909064q.LJJLIIIIJ);
                arrayList.add(C15909064q.LJLL);
                arrayList.add(C15909064q.LJJLIIIJ);
                arrayList.add(C15909064q.LJLLI);
                arrayList.add(C15909064q.LJLLILLLL);
                arrayList.add(C15909064q.LJLLJ);
                arrayList.add(C15909064q.LJLLL);
                arrayList.add(C15909064q.LJLLLL);
                arrayList.add(C15909064q.LJLLLLLL);
                arrayList.add(C15909064q.LJJIJL);
                arrayList.add(C15909064q.LJLZ);
                arrayList.add(C15909064q.LJZ);
                arrayList.add(C15909064q.LJJJJJ);
                arrayList.add(C15909064q.LJJJJJL);
                arrayList.add(C15909064q.LJJLIIIJJI);
                arrayList.add(C15909064q.LJLI);
                arrayList.add(C15909064q.LJJLIIIJLLLLLLLZ);
                arrayList.add(C15909064q.LLD);
                arrayList.add(C15909064q.LL);
                Map<ElementType, C15928065j> map = InteractionComponentInfos.LIZ;
                return InteractionComponentInfos.LIZ(this.LIZIZ, arrayList);
            }

            @Override // X.InterfaceC1546605un
            public final LayerDescriptorList LJI() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(C15909064q.LJJJZ);
                arrayList.add(C15909064q.LJZI);
                arrayList.add(C15909064q.LLFF);
                arrayList.add(C15909064q.LLFFF);
                arrayList.add(C15909064q.LLFII);
                arrayList.add(C15909064q.LJLJJI);
                arrayList.add(C15909064q.LJJLIIIJJIZ);
                arrayList.add(C15909064q.LJLJLLL);
                if (!this.LIZ) {
                    arrayList.add(C15909064q.LJJJJZI);
                    arrayList.add(C15909064q.LJJJLIIL);
                    arrayList.add(C15909064q.LJJZZI);
                }
                Map<ElementType, C15928065j> map = InteractionComponentInfos.LIZ;
                return InteractionComponentInfos.LIZ(this.LIZIZ, arrayList);
            }

            @Override // X.InterfaceC1546605un
            public final LayerDescriptorList LJIIIZ() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(C15909064q.LJJJI);
                arrayList.add(C15909064q.LJJJJIZL);
                arrayList.add(C15909064q.LJLJJLL);
                arrayList.add(C15909064q.LLF);
                arrayList.add(C15909064q.LJJJJ);
                arrayList.add(C15909064q.LJJIZ);
                arrayList.add(C15909064q.LJJIJLIJ);
                arrayList.add(C15909064q.LJJIJIL);
                arrayList.add(C15909064q.LJJJ);
                Map<ElementType, C15928065j> map = InteractionComponentInfos.LIZ;
                LayerDescriptorList layerDescriptorListLIZ = InteractionComponentInfos.LIZ(this.LIZIZ, arrayList);
                layerDescriptorListLIZ.addAll(this.LIZJ.LIZ());
                return layerDescriptorListLIZ;
            }

            {
                this.LIZ = z;
            }
        };
    }

    private final IComponentScheduler getComponentScheduler() {
        IComponentScheduler.SchedulerType schedulerType;
        IComponentScheduler.LoadMode loadMode = IComponentScheduler.LoadMode.DIRECT;
        if (ComponentManagerABHelper.LIZLLL() && this.interactionComponentManager.c != null) {
            schedulerType = IComponentScheduler.SchedulerType.COMPONENT_X_SCHEDULER;
        } else {
            schedulerType = IComponentScheduler.SchedulerType.LOAD_TASK_SCHEDULER;
        }
        return new CompatComponentScheduler(loadMode, schedulerType, false);
    }

    @Override // X.InterfaceC1570105ya
    public void hideFloatFragment() {
        PropertyOwner<Boolean> propertyOwner = this.interactionContext.LJJIFFI;
        if (!propertyOwner.c.booleanValue()) {
            propertyOwner.LIZJ(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1570105ya, X.InterfaceC1129004Mz
    public boolean onBackPressed() {
        InterfaceC1560405x1 interfaceC1560405x1LIZLLL = C1572805z1.LIZLLL(this.interactionContext.LJFF);
        if (interfaceC1560405x1LIZLLL != null) {
            return interfaceC1560405x1LIZLLL.onBackPressed();
        }
        return true;
    }

    @Override // X.InterfaceC1570105ya
    public void onSurfaceRenderReady() {
        PropertyOwner<Boolean> propertyOwner = this.interactionContext.LJJI;
        if (!propertyOwner.c.booleanValue()) {
            propertyOwner.LIZJ(Boolean.TRUE);
        }
    }

    private final String checkInteractionValid() {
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
        map.put("is_Anchor", Boolean.TRUE);
        return map;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroyView#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        C1557005wT c1557005wT = this.interactionContext;
        c1557005wT.LJI = false;
        c1557005wT.LJIIJJI = null;
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIIIZ();
        }
        super.onDestroyView();
        C284470Ayg.LJI("onDestroyView end");
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        this.interactionContext.LJII = false;
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIIJ();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIILIIL();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIILJJIL();
        }
    }

    public NewAnchorInteractionFragment() {
        ArrayList arrayList = new ArrayList();
        this.frameworkManagers = arrayList;
        this.interactionMonitor = new C1555205wB();
        C1557005wT c1557005wT = new C1557005wT(this);
        c1557005wT.LJIILLIIL = this.interactionMonitor;
        this.interactionContext = c1557005wT;
        arrayList.add(new AbstractC1569505yU() { // from class: X.05wW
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
            public final void LJIILL(View view, Bundle bundle) {
                DialogFragment dialogFragment;
                Dialog dialog;
                Window window;
                Intrinsics.checkNotNullParameter(view, "view");
                view.setFitsSystemWindows(true);
                Fragment fragment = LIZLLL().LIZ;
                if ((fragment instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragment) != null && (dialog = dialogFragment.getDialog()) != null && (window = dialog.getWindow()) != null) {
                    window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                }
            }
        });
        C061W c061w = new C061W();
        arrayList.add(c061w);
        this.interactionLayoutManager = c061w;
        InteractionComponentManager interactionComponentManager = new InteractionComponentManager();
        arrayList.add(interactionComponentManager);
        this.interactionComponentManager = interactionComponentManager;
        InteractionRoomControllerManager interactionRoomControllerManager = new InteractionRoomControllerManager() { // from class: X.05yn
            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.InteractionRoomControllerManager
            public final RoomState LJIJJ() throws JSONException {
                RoomState roomStateLJIJJ = super.LJIJJ();
                Boolean boolLIZ = LivePluginProperties.LIVE_COMMERCE_REPLAY_SWITCH_ENABLE.LIZ();
                Bundle bundle = roomStateLJIJJ.LJIIL;
                Intrinsics.checkNotNull(boolLIZ);
                bundle.putBoolean("boolean_commerce_replay_switch_checked", boolLIZ.booleanValue());
                return roomStateLJIJJ;
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.InteractionRoomControllerManager
            public final Map<InterfaceC15989067s, InterfaceC1939807c1> LJIJI() {
                InterfaceC1162204Zt<Map<InterfaceC15989067s, InterfaceC1939807c1>> interfaceC1162204ZtBl1;
                Map<InterfaceC15989067s, InterfaceC1939807c1> value;
                HashMap map = new HashMap();
                C1641106Ny c1641106NyLJIJJLI = LJIJJLI();
                if (c1641106NyLJIJJLI != null && (interfaceC1162204ZtBl1 = c1641106NyLJIJJLI.bl1()) != null && (value = interfaceC1162204ZtBl1.getValue()) != null) {
                    for (Map.Entry<InterfaceC15989067s, InterfaceC1939807c1> entry : value.entrySet()) {
                        InterfaceC15989067s key = entry.getKey();
                        InterfaceC1939807c1 value2 = entry.getValue();
                        if (key == C15987067q.LIZ) {
                            map.put(key, value2);
                        }
                    }
                }
                map.put(C15986067p.LIZ, new C1483620obN(LIZLLL().LIZIZ()));
                map.put(C15988067r.LIZ, new C15938065t(LIZLLL().LIZIZ()));
                return map;
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.InteractionRoomControllerManager
            public final RoomState LJIILLIIL(Bundle extra, Room room, Map<String, String> eventParams, Map<String, String> enterRoomParams, Map<String, String> adLiveParams, boolean z) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                Intrinsics.checkNotNullParameter(enterRoomParams, "enterRoomParams");
                Intrinsics.checkNotNullParameter(adLiveParams, "adLiveParams");
                return ConvertorKt.LIZLLL(true, LIZLLL().LIZJ, extra, room, eventParams, enterRoomParams, adLiveParams, false);
            }
        };
        arrayList.add(interactionRoomControllerManager);
        this.interactionRoomControllerManager = interactionRoomControllerManager;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC1569505yU abstractC1569505yU = (AbstractC1569505yU) it.next();
            C1557005wT c1557005wT2 = this.interactionContext;
            abstractC1569505yU.getClass();
            Intrinsics.checkNotNullParameter(c1557005wT2, "<set-?>");
            abstractC1569505yU.a = c1557005wT2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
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
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIIIIZZ();
        }
        C1567305y8 c1567305y8 = this.interactionContext.LJFF;
        if (c1567305y8 != null) {
            C1572805z1.LJIILL(c1567305y8, InterfaceC1540405tn.class);
        }
        C1557005wT c1557005wT = this.interactionContext;
        c1557005wT.LJIIL = null;
        ((ArrayList) c1557005wT.LJIILIIL).clear();
        c1557005wT.LJIILJJIL = null;
        ((ArrayList) c1557005wT.LJIJJLI).clear();
        ((ArrayList) c1557005wT.LJIL).clear();
        c1557005wT.LJIJJ = null;
        boolean z = C940140aSn.LIZ;
        C284470Ayg.LJI("onDestroy end");
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Bundle bundleLIZ;
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        this.interactionContext.LJII = true;
        Iterator<T> it = this.frameworkManagers.iterator();
        while (it.hasNext()) {
            ((AbstractC1569505yU) it.next()).LJIIJJI();
        }
        C1557005wT interactionContext = this.interactionContext;
        Intrinsics.checkNotNullParameter(interactionContext, "interactionContext");
        if (!C04OR.LIZ.getValue().LJIIIZ && !interactionContext.LJIILL && (bundleLIZ = interactionContext.LIZ()) != null) {
            long j = bundleLIZ.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME");
            if (j > 0) {
                interactionContext.LJIILL = true;
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                HashMap map = new HashMap();
                String strConvertRoomType = LivePerformanceManager.convertRoomType(LiveMode.valueOf(bundleLIZ.getInt("live.intent.extra.STREAM_TYPE", 0)));
                map.put("duration", String.valueOf(jCurrentTimeMillis));
                map.put("room_type", strConvertRoomType);
                map.put("is_anchor", ProfileManager.VERSION);
                C2359291HGy.LIZLLL().sendLog("livesdk_interaction_load_duration", map, Room.class, C274780Aj3.class);
            }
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

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment childFragment) {
        Intrinsics.checkNotNullParameter(childFragment, "childFragment");
        super.onAttachFragment(childFragment);
        if (Intrinsics.areEqual("live_short_video_host_fragment", childFragment.getTag())) {
            this.interactionContext.LIZIZ().lambda$put$1("cmd_set_up_component_for_short_video_fragment", Boolean.TRUE);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        boolean z;
        C274770Aj2 c274770Aj2;
        C308870Bww c308870Bww;
        SharedPreferences sharedPreferences;
        String string;
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        C1557005wT c1557005wT = this.interactionContext;
        DataCenter dataCenterLIZIZ = c1557005wT.LIZIZ();
        Bundle arguments = c1557005wT.LIZ.getArguments();
        String str2 = "";
        if (arguments != null && (string = arguments.getString("live.intent.extra.ENTER_LIVE_SOURCE", "")) != null) {
            str2 = string;
        }
        dataCenterLIZIZ.lambda$put$1("log_enter_live_source", str2);
        FragmentActivity activity = c1557005wT.LIZ.getActivity();
        if (activity != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(activity, "feed_live_span", 0)) != null && sharedPreferences.getInt("span_count", 0) > 1) {
            str = "live_small_picture";
        } else {
            str = "live_big_picture";
        }
        c1557005wT.LIZIZ().lambda$put$1("log_live_feed_layout", str);
        c1557005wT.LIZIZ().lambda$put$1("log_streaming_type", c1557005wT.LJIIJ.logStreamingType);
        Bundle arguments2 = c1557005wT.LIZ.getArguments();
        ILiveLogFilter filter = null;
        if (arguments2 != null) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            if (iLiveLoggerLIZLLL != null) {
                filter = iLiveLoggerLIZLLL.getFilter(C308880Bwx.class);
            }
            if ((filter instanceof C308870Bww) && (c308870Bww = (C308870Bww) filter) != null) {
                c308870Bww.LJFF(arguments2);
            }
        }
        Bundle bundleLIZ = c1557005wT.LIZ();
        if (bundleLIZ != null) {
            z = bundleLIZ.getBoolean("data_live_has_continue_room_data", false);
        } else {
            z = false;
        }
        c1557005wT.LJJ = z;
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if ((filter2 instanceof C274770Aj2) && (c274770Aj2 = (C274770Aj2) filter2) != null) {
            c274770Aj2.LJIL = c1557005wT.LJJ;
        }
        C1479200oUF c1479200oUF = C1479200oUF.LIZ;
        C1479200oUF.LIZIZ = c1557005wT.LJJ;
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

    /* JADX WARN: Type inference failed for: r1v5, types: [X.05wi] */
    public void setInitParams(C1569305yS initParams) {
        ILiveLogFilter filter;
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        C1557005wT c1557005wT = this.interactionContext;
        c1557005wT.getClass();
        DataCenter dataCenter = initParams.LIZ;
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        c1557005wT.LIZLLL = dataCenter;
        RoomContext roomContext = initParams.LIZIZ;
        Intrinsics.checkNotNullParameter(roomContext, "<set-?>");
        c1557005wT.LJ = roomContext;
        c1557005wT.LIZJ = true;
        Room room = initParams.LIZJ;
        Intrinsics.checkNotNullParameter(room, "<set-?>");
        c1557005wT.LJIIIIZZ = room;
        c1557005wT.LJIIIZ = initParams.LIZLLL;
        LiveMode liveMode = initParams.LJ;
        Intrinsics.checkNotNullParameter(liveMode, "<set-?>");
        c1557005wT.LJIIJ = liveMode;
        c1557005wT.LJIIL = initParams.LJII;
        c1557005wT.LJIJI = initParams.LJI;
        c1557005wT.LJIJ = initParams.LJFF;
        c1557005wT.LIZLLL().Yl1().LIZLLL(c1557005wT.LJIIJ);
        c1557005wT.LIZIZ().lambda$put$1("log_streaming_type", c1557005wT.LJIIJ.logStreamingType);
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.updateLiveMode(c1557005wT.LJIIJ);
        }
        LiveMode liveMode2 = c1557005wT.LJIIJ;
        LiveMode liveMode3 = LiveMode.MEDIA;
        if (liveMode2 == liveMode3 && (filter = C2359291HGy.LIZLLL().getFilter(C16005068i.class)) != null) {
            filter.setData(new C16005068i(liveMode3, ProfileManager.VERSION));
        }
        c1557005wT.LIZIZ();
        boolean z = C940140aSn.LIZ;
        final C1557005wT c1557005wT2 = this.interactionContext;
        this.interactionOutActionService = new InterfaceC1569405yT(c1557005wT2) { // from class: X.05wi
            public final C1557005wT a;

            @Override // X.InterfaceC1569405yT
            public final FrameLayout getAnchorStickerContainerView() {
                Element<?> elementAd0;
                View view;
                C16000068d c16000068d;
                InterfaceC1554905w8 interfaceC1554905w8LIZ = C1572805z1.LIZ(this.a.LJFF);
                if (interfaceC1554905w8LIZ != null) {
                    elementAd0 = interfaceC1554905w8LIZ.Ad0(MiddlewareBaseLayerContext.MiddlewareElements.LIZ.getAnchorStickerContainer());
                } else {
                    elementAd0 = null;
                }
                if ((elementAd0 instanceof C16000068d) && (c16000068d = (C16000068d) elementAd0) != null) {
                    view = c16000068d.f1196m;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("view");
                        view = null;
                    }
                } else {
                    view = null;
                }
                if (!(view instanceof FrameLayout)) {
                    return null;
                }
                return (FrameLayout) view;
            }

            @Override // X.InterfaceC1569405yT
            public final void setAnchorFlingCallback(C061O c061o) {
                this.a.LJIJJ = c061o;
            }

            {
                Intrinsics.checkNotNullParameter(c1557005wT2, "interactionContext");
                this.a = c1557005wT2;
            }

            @Override // X.InterfaceC1569405yT
            public final void addOnKeyEventListener(DialogInterface.OnKeyListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                ((ArrayList) this.a.LJIL).add(listener);
            }

            @Override // X.InterfaceC1569405yT
            public final void addOnTouchEventListener(View.OnTouchListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                ((ArrayList) this.a.LJIJJLI).add(listener);
            }

            @Override // X.InterfaceC1569405yT
            public final void addRadioStateCallback(RadioStateCallback callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                ((ArrayList) this.a.LJIILIIL).add(callback);
            }

            @Override // X.InterfaceC1569405yT, X.InterfaceC1439640nSR
            public final void faceDetectHintView(boolean z2) {
                InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(this.a.LJFF);
                if (interfaceC1558805wlLJI != null) {
                    interfaceC1558805wlLJI.XE0(z2);
                }
            }

            @Override // X.InterfaceC1569405yT
            public final void removeOnKeyEventListener(DialogInterface.OnKeyListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                ((ArrayList) this.a.LJIL).remove(listener);
            }

            @Override // X.InterfaceC1569405yT
            public final void removeOnTouchEventListener(View.OnTouchListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                ((ArrayList) this.a.LJIJJLI).remove(listener);
            }

            @Override // X.InterfaceC1569405yT
            public final void setLiveBroadcastFragment(C061U liveBroadcastFragment) {
                Intrinsics.checkNotNullParameter(liveBroadcastFragment, "liveBroadcastFragment");
                this.a.LJIIZILJ = liveBroadcastFragment;
            }

            @Override // X.InterfaceC1569405yT
            public final void setLiveStream(InterfaceC639450Ovs liveStream) {
                Intrinsics.checkNotNullParameter(liveStream, "liveStream");
                this.a.LJIJ = liveStream;
            }

            @Override // X.InterfaceC1569405yT
            public final void postOnViewModulePrepared(Runnable action) {
                Intrinsics.checkNotNullParameter(action, "action");
                C1557005wT c1557005wT3 = this.a;
                if (c1557005wT3.LJFF != null) {
                    c1557005wT3.LJIIJJI = null;
                    action.run();
                } else {
                    c1557005wT3.LJIIJJI = action;
                }
            }

            @Override // X.InterfaceC1569405yT
            public final void setLiveVideoClientFactory(InterfaceC316240CLb factory) {
                Intrinsics.checkNotNullParameter(factory, "factory");
                C1557005wT c1557005wT3 = this.a;
                c1557005wT3.LJIJI = factory;
                InterfaceC1558405wh interfaceC1558405whLJII = C1572805z1.LJII(c1557005wT3.LJFF);
                if (interfaceC1558405whLJII != null) {
                    interfaceC1558405whLJII.HG0(factory);
                }
            }

            @Override // X.InterfaceC1569405yT
            public final void switchRecordEnable(boolean z2) {
                InterfaceC1572905z2 interfaceC1572905z2;
                InterfaceC1558605wj interfaceC1558605wj;
                C1567305y8 c1567305y8 = this.a.LJFF;
                if (c1567305y8 != null && (interfaceC1572905z2 = c1567305y8.LJIIJ) != null && (interfaceC1558605wj = (InterfaceC1558605wj) interfaceC1572905z2.getAbility(InterfaceC1558605wj.class)) != null) {
                    interfaceC1558605wj.switchRecordEnable(z2);
                    return;
                }
                RoomContext roomContextLIZLLL = this.a.LIZLLL();
                InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.E9.LIZ(roomContextLIZLLL, RoomContext.S9[52]);
                Optional optionalOf = Optional.of(Boolean.valueOf(z2));
                Intrinsics.checkNotNullExpressionValue(optionalOf, "of(...)");
                interfaceC1162304Zu.setValue(optionalOf);
            }

            @Override // X.InterfaceC1569405yT, X.InterfaceC1439650nSS
            public final void showFilterName(String str, boolean z2) {
                InterfaceC1572905z2 interfaceC1572905z2LIZ;
                InterfaceC1558705wk interfaceC1558705wk;
                C1567305y8 c1567305y8 = this.a.LJFF;
                if (c1567305y8 != null && (interfaceC1572905z2LIZ = c1567305y8.LIZ()) != null && (interfaceC1558705wk = (InterfaceC1558705wk) interfaceC1572905z2LIZ.getAbility(InterfaceC1558705wk.class)) != null) {
                    interfaceC1558705wk.showFilterName(str, z2);
                }
            }

            @Override // X.InterfaceC1569405yT
            public final void updateSmallIllegalDialog(boolean z2, CharSequence charSequence, CharSequence charSequence2) {
                Element<?> elementAd0;
                InterfaceC1526005rT interfaceC1526005rT;
                InterfaceC1554905w8 interfaceC1554905w8LIZ = C1572805z1.LIZ(this.a.LJFF);
                if (interfaceC1554905w8LIZ != null && (elementAd0 = interfaceC1554905w8LIZ.Ad0(MiddlewareBaseLayerContext.MiddlewareElements.LIZ.getPortraitRightBottomBanner())) != null && (interfaceC1526005rT = (InterfaceC1526005rT) elementAd0.LJFF(InterfaceC1526005rT.class)) != null) {
                    interfaceC1526005rT.updateSmallIllegalDialog(z2, charSequence, charSequence2);
                }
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
        monitorCall("load_base_component", new ALambdaS834S0100000_3(this, 208));
        monitorCall("load_room_context", new ALambdaS834S0100000_3(this, 209));
        monitorCall("load_fs_component", new ALambdaS834S0100000_3(this, 210));
        monitorCall("load_batch_component", new ALambdaS834S0100000_3(this, 211));
        monitorCall("load_revenue_context", new ALambdaS834S0100000_3(this, 212));
        monitorCall("load_room_controller", new ALambdaS834S0100000_3(this, 213));
        InteractionStatisticUtils.LIZ(this.interactionContext);
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        HashMap map = new HashMap();
        map.put("stage", "anchor_first_ui_load_perf");
        map.put("step", "first_frame_did_start_load");
        if (iPerformanceManager != null) {
            map.put("fps", String.valueOf(iPerformanceManager.getFps()));
            map.put("mem_pss_total", String.valueOf(iPerformanceManager.getPssTotal()));
            map.put("cpu_rate", String.valueOf(iPerformanceManager.getCpuRate()));
            map.put("gpu_usage", String.valueOf(iPerformanceManager.getGpuUsed()));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_perf_monitor", map, new Object[0]);
        C1557005wT c1557005wT = this.interactionContext;
        View view = getView();
        Runnable runnable = c1557005wT.LJIIJJI;
        if (runnable != null) {
            if (view != null) {
                TimonTransmit.android_view_View_post(view, runnable);
            }
            c1557005wT.LJIIJJI = null;
        }
        C284470Ayg.LJI("oldOnViewCreated end");
        NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_INTERACTION_CREATE);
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

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.showNow(manager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.NewAnchorInteractionFragment", "snow", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("NewAnchorInteractionFragment", e);
            if (manager.findFragmentByTag(str) == null) {
                FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
                fragmentTransactionBeginTransaction.add(this, str);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                return;
            }
            ALogger.e("NewAnchorInteractionFragment", "fragment NewAnchorInteractionFragment is already added");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated#");
        sb.append(hashCode());
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        C1557005wT c1557005wT = this.interactionContext;
        c1557005wT.LJI = true;
        DataCenter dataCenterLIZIZ = c1557005wT.LIZIZ();
        dataCenterLIZIZ.lambda$put$1("data_room", c1557005wT.LIZJ());
        dataCenterLIZIZ.lambda$put$1("data_room_id", Long.valueOf(c1557005wT.LIZJ().getId()));
        dataCenterLIZIZ.lambda$put$1("data_is_portrait", Boolean.valueOf(c1557005wT.LIZJ));
        dataCenterLIZIZ.lambda$put$1("data_live_mode", c1557005wT.LJIIJ);
        dataCenterLIZIZ.lambda$put$1("data_user_center", ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ());
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274770Aj2.class);
        if (filter == null || (map = filter.getMap()) == null || (str = map.get("source")) == null) {
            str = "";
        }
        dataCenterLIZIZ.lambda$put$1("data_enter_source", str);
        Boolean bool = Boolean.TRUE;
        dataCenterLIZIZ.lambda$put$1("data_is_anchor", bool);
        dataCenterLIZIZ.lambda$put$1("enable_rxjava_async", Boolean.valueOf(LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT.INSTANCE.getValue().getEnableRxJavaAsync()));
        c1557005wT.LIZLLL().getRoom().setValue(c1557005wT.LIZJ());
        RoomContext roomContextLIZLLL = c1557005wT.LIZLLL();
        ((InterfaceC1162304Zu) roomContextLIZLLL.c.LIZ(roomContextLIZLLL, CommonRoomContext.h[1])).setValue(bool);
        c1557005wT.LIZLLL().getInteractionDataPrepared().setValue(c1557005wT.LIZJ());
        c1557005wT.LIZLLL().isAnchor().LIZLLL(bool);
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.updateLiveMode(c1557005wT.LJIIJ);
        }
        ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal2 != null) {
            iLinkServiceExternal2.updatePortrait(c1557005wT.LIZJ);
        }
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

    public void com_bytedance_android_livesdk_chatroom_ui_framework_NewAnchorInteractionFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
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
}

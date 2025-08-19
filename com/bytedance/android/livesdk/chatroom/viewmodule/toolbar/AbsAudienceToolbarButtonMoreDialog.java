package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C078V;
import X.C078W;
import X.C07C2;
import X.C07C4;
import X.C07C6;
import X.C07CX;
import X.C07F3;
import X.C07YI;
import X.C1254790ieI;
import X.C1460470o02;
import X.C1621630sBy;
import X.C1673606aB;
import X.C1789106so;
import X.C1806106vY;
import X.C1806206vZ;
import X.C1807106vi;
import X.C18507076o;
import X.C1860007Ad;
import X.C1863807Bp;
import X.C1864307Bu;
import X.C1864607Bx;
import X.C1865307Ce;
import X.C1875007Fx;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C277790Anu;
import X.C917970Zt2;
import X.InterfaceC1484970odY;
import X.InterfaceC1485280oe3;
import X.InterfaceC1788906sm;
import X.InterfaceC1822606yD;
import X.InterfaceC1822806yF;
import X.InterfaceC1824506yW;
import X.InterfaceC18594079x;
import X.InterfaceC1864807Bz;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.api.IUserHonor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.ui.RedDotView;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.RedDotHelper;
import com.bytedance.android.livesdk.common.LiveViewStub;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.reddot.RedDotDelegate;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public abstract class AbsAudienceToolbarButtonMoreDialog extends CommonStandardBottomDialog implements View.OnClickListener, InterfaceC18594079x, Observer<KVData>, InterfaceC1824506yW<C1806206vZ>, InterfaceC1788906sm {
    public final float DISABLED_ALPHA;
    public final String TAG;
    public final TreeSet<RedDotDelegate> allRedDotDelegate;
    public C1864307Bu<C1806206vZ> buttonDiffUpdater;
    public ArrayList<C1806206vZ> buttonList;
    public final boolean enableFoldScreenAdaption;
    public boolean hasReportedShow;
    public DataCenter mDataCenter;
    public final CompositeDisposable mDialogTasks;
    public RecyclerView mDynamicLayout;
    public ArrayList<Pair<ViewGroup, Integer>> mGridLayoutList;
    public boolean mIsAnchor;
    public Room mRoom;
    public C078V mToolbarManager;
    public final Lazy panelComposer$delegate;
    public final InterfaceC1484970odY panelInfoProvider;
    public ToolbarDisableController toolbarDisableController;

    public void afterItemClick(ExtendedToolbarButton config, C078W behavior) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
    }

    @Override // X.InterfaceC1824506yW
    public abstract /* synthetic */ View createItemView(ViewGroup viewGroup, float f, InterfaceC1822606yD interfaceC1822606yD);

    public int getItemContainerViewId() {
        return R.id.dj;
    }

    public int getItemDescViewId() {
        return R.id.kz1;
    }

    public int getItemIconViewId() {
        return R.id.icon;
    }

    public int getItemRedDotViewId() {
        return R.id.red_dot;
    }

    public int getItemTitleViewId() {
        return R.id.ob2;
    }

    @Override // X.InterfaceC1788906sm
    public abstract /* synthetic */ Fragment getLifecycleFragment();

    public abstract C078V getToolbarManager();

    public void onButtonLoaded() {
    }

    public void onCreateView() {
    }

    @Override // X.InterfaceC1788906sm
    public void closeDialog() {
        dismiss();
    }

    @Override // X.InterfaceC1788906sm
    public CompositeDisposable getCompositeDisposable() {
        return this.mDialogTasks;
    }

    @Override // X.InterfaceC1788906sm
    public DataCenter getDataCenter() {
        return this.mDataCenter;
    }

    public final boolean getEnableFoldScreenAdaption() {
        return this.enableFoldScreenAdaption;
    }

    public final DataCenter getMDataCenter() {
        return this.mDataCenter;
    }

    public final RecyclerView getMDynamicLayout() {
        return this.mDynamicLayout;
    }

    public final ArrayList<Pair<ViewGroup, Integer>> getMGridLayoutList() {
        return this.mGridLayoutList;
    }

    public final boolean getMIsAnchor() {
        return this.mIsAnchor;
    }

    public final C078V getMToolbarManager() {
        return this.mToolbarManager;
    }

    public final InterfaceC1864807Bz getPanelComposer() {
        return (InterfaceC1864807Bz) this.panelComposer$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C07F3.LIZLLL().LIZIZ(this, "MORE");
        onDialogShow();
    }

    private final boolean isBroadcastPaused() {
        BroadcastPauseEvent broadcastPauseEvent;
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null && (broadcastPauseEvent = (BroadcastPauseEvent) dataCenter.get("data_broadcast_pause_state", (String) null)) != null) {
            int i = broadcastPauseEvent.LIZ;
            if (i == 1 || i == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public InterfaceC1822806yF createComposeSession() {
        DataCenter dataCenter = this.mDataCenter;
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 596);
        final C1864607Bx c1864607Bx = new C1864607Bx(dataCenter);
        aLambdaS887S0100000_3.invoke(c1864607Bx);
        return new InterfaceC1822806yF(c1864607Bx) { // from class: X.07Bo
            public final C1864607Bx LIZ;
            public final C078V LIZIZ;
            public final DataCenter LIZJ;
            public final WeakReference<InterfaceC1788906sm> LIZLLL;

            @Override // X.InterfaceC1822806yF
            public final WeakReference<InterfaceC1788906sm> LIZLLL() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC1822806yF
            public final C078V Yd() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1822806yF
            public final DataCenter getDataCenter() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1822806yF
            public final RoomContext LIZ() {
                return C04YG.LIZLLL(RoomContext.R9, this.LIZJ, 0L, 2);
            }

            @Override // X.InterfaceC1822806yF
            public final <T> T LIZJ() {
                return (T) MorePanelDynamicControllerViewModel.w.getInstance(this.LIZJ);
            }

            {
                WeakReference<InterfaceC1788906sm> weakReference;
                Intrinsics.checkNotNullParameter(c1864607Bx, "builder");
                this.LIZ = c1864607Bx;
                this.LIZIZ = c1864607Bx.LIZIZ;
                this.LIZJ = c1864607Bx.LIZ;
                InterfaceC1788906sm interfaceC1788906sm = c1864607Bx.LIZLLL;
                if (interfaceC1788906sm != null) {
                    weakReference = new WeakReference<>(interfaceC1788906sm);
                } else {
                    weakReference = null;
                }
                this.LIZLLL = weakReference;
            }

            @Override // X.InterfaceC1822806yF
            public final <V extends View> V LIZIZ(int i) {
                V v;
                Function1<? super Integer, ? extends View> function1 = this.LIZ.LIZJ;
                if (function1 != null) {
                    v = (V) function1.invoke(Integer.valueOf(i));
                } else {
                    v = null;
                }
                if (!(v instanceof View)) {
                    return null;
                }
                return v;
            }
        };
    }

    private final void trackShowLog() {
        C078W c078wLJIIL;
        Iterator<C1806206vZ> it = this.buttonList.iterator();
        while (it.hasNext()) {
            C1806206vZ next = it.next();
            C078V c078v = this.mToolbarManager;
            if (c078v != null) {
                c078wLJIIL = c078v.LJIIL(next.a);
            } else {
                c078wLJIIL = null;
            }
            if (c078wLJIIL instanceof C07CX) {
                ((C07CX) c078wLJIIL).onShow();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        InterfaceC1864807Bz panelComposer = getPanelComposer();
        if (panelComposer != null) {
            panelComposer.release();
        }
        C07F3.LIZLLL().LJI("MORE");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        LivePanelEvent livePanelEvent = new LivePanelEvent();
        livePanelEvent.LIZ(LivePanelType.TOOL_BAR_MORE);
        livePanelEvent.LIZIZ = "close";
        rxBusLIZJ.LIZ(livePanelEvent);
        C07YI c07yiLIZ = C1460470o02.LIZ(this.mDataCenter, 0L);
        if (c07yiLIZ != null) {
            c07yiLIZ.HO0(PanelName.More, this.panelInfoProvider);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.hasReportedShow = false;
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            C1860007Ad.LIZJ(dataCenter, !isLandscape());
        }
        loadAllToolbarButton();
        IFloatWindowDegradeManager iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class);
        if (iFloatWindowDegradeManager != null) {
            iFloatWindowDegradeManager.checkDegradeForNative("more_panel");
        }
    }

    @Override // X.InterfaceC1824506yW
    public void onDetached() {
        ArrayList<C1806206vZ> arrayList = this.buttonList;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1806206vZ> it = arrayList.iterator();
        while (it.hasNext()) {
            C1806206vZ next = it.next();
            if (next.j == 3) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            InterfaceC1824506yW<Object> interfaceC1824506yW = ((C1806206vZ) it2.next()).l;
            if (interfaceC1824506yW != null) {
                interfaceC1824506yW.onDetached();
            }
        }
    }

    public void onDialogShow() {
        trackShowLog();
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_live_toolbarmore_dialog_dismiss", this);
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        LivePanelEvent livePanelEvent = new LivePanelEvent();
        livePanelEvent.LIZ(LivePanelType.TOOL_BAR_MORE);
        livePanelEvent.LIZIZ = "open";
        livePanelEvent.LIZLLL = new WeakReference<>(this);
        livePanelEvent.LJ = getContentViewId();
        rxBusLIZJ.LIZ(livePanelEvent);
        C07YI c07yiLIZ = C1460470o02.LIZ(this.mDataCenter, 0L);
        if (c07yiLIZ != null) {
            c07yiLIZ.Nl(PanelName.More, this.panelInfoProvider);
        }
    }

    public final int getMaxLayoutButtonSize() {
        Ref.IntRef intRef = new Ref.IntRef();
        Iterator<Pair<ViewGroup, Integer>> it = this.mGridLayoutList.iterator();
        while (it.hasNext()) {
            Pair<ViewGroup, Integer> next = it.next();
            ArrayList<C1806206vZ> arrayList = this.buttonList;
            ArrayList arrayList2 = new ArrayList();
            Iterator<C1806206vZ> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1806206vZ next2 = it2.next();
                if (next2.j == next.getSecond().intValue()) {
                    arrayList2.add(next2);
                }
            }
            intRef.element = Math.max(arrayList2.size(), intRef.element);
        }
        return intRef.element;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        C078W c078wLJIIL;
        this.mDialogTasks.clear();
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        onDetached();
        IFloatWindowDegradeManager iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class);
        if (iFloatWindowDegradeManager != null) {
            iFloatWindowDegradeManager.checkRecoverForNative("more_panel", "dismiss");
        }
        Iterator<C1806206vZ> it = this.buttonList.iterator();
        while (it.hasNext()) {
            C1806206vZ next = it.next();
            C078V c078v = this.mToolbarManager;
            if (c078v != null && (c078wLJIIL = c078v.LJIIL(next.a)) != null) {
                c078wLJIIL.onDialogClose();
            }
        }
        super.onDetachedFromWindow();
    }

    public final void sendTrackShowLog() {
        int level;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        IUserHonor userHonor;
        if (this.hasReportedShow) {
            return;
        }
        this.hasReportedShow = true;
        HashMap map = new HashMap();
        ArrayList<C1806206vZ> arrayList = this.buttonList;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1806206vZ> it = arrayList.iterator();
        while (it.hasNext()) {
            C1806206vZ next = it.next();
            C1806206vZ c1806206vZ = next;
            if (c1806206vZ.f1225m.length() > 0 && c1806206vZ.j == 2) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((C1806206vZ) it2.next()).f1225m);
        }
        map.put("icon_type", concatString(arrayList3, "|"));
        map.put("net_quality", String.valueOf(C277790Anu.LIZIZ().LIZ()));
        C07C4 c07c4 = (C07C4) MorePanelDynamicControllerViewModel.w.getInstance(this.mDataCenter);
        if (c07c4 != null) {
            C1806206vZ c1806206vZVl0 = c07c4.Vl0();
            c07c4.rI(null);
            if (c1806206vZVl0 != null) {
                map.put("bubble_type", c1806206vZVl0.f1225m);
            }
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null && (userHonor = currentUser.getUserHonor()) != null) {
            level = userHonor.getLevel();
        } else {
            level = 0;
        }
        map.put("privilege_level", String.valueOf(level));
        C2359291HGy.LIZLLL().sendLog("livesdk_more_function_panel_icon_show", map, C274780Aj3.class, Room.class);
    }

    private final void loadAllToolbarButton() {
        Pair<ViewGroup, Integer> next;
        ViewGroup first;
        float f;
        C1863807Bp c1863807Bp;
        ArrayList<C1806206vZ> buttons = this.buttonList;
        InterfaceC1864807Bz panelComposer = getPanelComposer();
        if (panelComposer != null) {
            panelComposer.LIZLLL(buttons);
        }
        adaptiveToolbarsDisable(buttons);
        if (this.mGridLayoutList.isEmpty()) {
            return;
        }
        initRedDotSet(buttons);
        C1864307Bu<C1806206vZ> c1864307Bu = this.buttonDiffUpdater;
        if (c1864307Bu != null) {
            Intrinsics.checkNotNullParameter(buttons, "buttons");
            ArrayList arrayList = new ArrayList();
            Iterator<C1806206vZ> it = buttons.iterator();
            while (it.hasNext()) {
                C1806206vZ next2 = it.next();
                if (next2.getGroupType() == 1) {
                    arrayList.add(next2);
                }
            }
            RecyclerView recyclerView = c1864307Bu.LIZIZ;
            if (recyclerView != null) {
                if (recyclerView.getAdapter() == null) {
                    recyclerView.setAdapter(new C1863807Bp(c1864307Bu));
                }
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if ((adapter instanceof C1863807Bp) && (c1863807Bp = (C1863807Bp) adapter) != null) {
                    c1863807Bp.a = arrayList;
                    c1863807Bp.notifyDataSetChanged();
                }
            }
            HashMap map = new HashMap();
            Iterator<Pair<ViewGroup, Integer>> it2 = c1864307Bu.LIZ.iterator();
            while (it2.hasNext()) {
                Pair<ViewGroup, Integer> next3 = it2.next();
                ViewGroup first2 = next3.getFirst();
                ArrayList arrayList2 = new ArrayList();
                Iterator<C1806206vZ> it3 = buttons.iterator();
                while (it3.hasNext()) {
                    C1806206vZ next4 = it3.next();
                    if (next4.getGroupType() == next3.getSecond().intValue()) {
                        arrayList2.add(next4);
                    }
                }
                int childCount = first2.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = first2.getChildAt(i);
                    Iterator it4 = arrayList2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next5 = it4.next();
                        if (Intrinsics.areEqual(next5, childAt.getTag())) {
                            if (next5 != null) {
                                map.put(next5, childAt);
                            }
                        }
                    }
                }
            }
            Iterator<Pair<ViewGroup, Integer>> it5 = c1864307Bu.LIZ.iterator();
            while (it5.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(it5.next().getFirst());
            }
            Iterator<C1806206vZ> it6 = buttons.iterator();
            while (it6.hasNext()) {
                C1806206vZ next6 = it6.next();
                Iterator<Pair<ViewGroup, Integer>> it7 = c1864307Bu.LIZ.iterator();
                while (true) {
                    if (it7.hasNext()) {
                        next = it7.next();
                        if (next.getSecond().intValue() == next6.getGroupType()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Pair<ViewGroup, Integer> pair = next;
                if (pair != null && (first = pair.getFirst()) != null) {
                    View viewCreateItemView = (View) map.get(next6);
                    if (viewCreateItemView == null) {
                        if (C1789106so.LIZIZ()) {
                            f = 5.0f;
                        } else {
                            f = 4.0f;
                        }
                        viewCreateItemView = c1864307Bu.LIZJ.createItemView(first, f, next6);
                        c1864307Bu.LIZJ.bindData(null, next6, viewCreateItemView, 0);
                    }
                    first.addView(viewCreateItemView);
                }
            }
        }
        onButtonLoaded();
    }

    public final void setMDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
    }

    public final void setMDynamicLayout(RecyclerView recyclerView) {
        this.mDynamicLayout = recyclerView;
    }

    public final void setMIsAnchor(boolean z) {
        this.mIsAnchor = z;
    }

    public final void setMToolbarManager(C078V c078v) {
        this.mToolbarManager = c078v;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonStandardBottomDialog);
        C1254790ieI.LIZ(commonStandardBottomDialog);
    }

    public final void setMGridLayoutList(ArrayList<Pair<ViewGroup, Integer>> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mGridLayoutList = arrayList;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        Intrinsics.checkNotNull(commonStandardBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonStandardBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        }
    }

    private final void forceHideRedDotForMedia(View view) {
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.isBroadcastMedia(dataCenter)) {
            view.setVisibility(8);
        }
    }

    private final ArrayList<ExtendedToolbarButton> getExtendButtonList(List<C1806206vZ> list) {
        ArrayList<ExtendedToolbarButton> arrayList = new ArrayList<>();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1806206vZ) it.next()).a);
        }
        return arrayList;
    }

    private final void initRedDotSet(ArrayList<C1806206vZ> arrayList) {
        if (C07C6.LIZ(this.mIsAnchor)) {
            this.allRedDotDelegate.clear();
            RedDotHelper.LIZIZ(getExtendButtonList(arrayList), this.mToolbarManager, this.allRedDotDelegate);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData != null && TextUtils.equals(kVData.getKey(), "cmd_live_toolbarmore_dialog_dismiss")) {
            dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.utils.IDataCenterInject
    public void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.mDataCenter = dataCenter;
        this.mRoom = (Room) dataCenter.get("data_room", (String) null);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonStandardBottomDialog);
        if (commonStandardBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonStandardBottomDialog instanceof BottomSheetDialog) || (commonStandardBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonStandardBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonStandardBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonStandardBottomDialog);
    }

    private final void adaptiveToolbarsDisable(List<C1806206vZ> list) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPaused:");
        sb.append(isBroadcastPaused());
        ALogger.i(str, StringBuilderCache.release(sb));
        C078V c078v = this.mToolbarManager;
        if (c078v != null) {
            if (isBroadcastPaused()) {
                ArrayList<ExtendedToolbarButton> extendButtonList = getExtendButtonList(list);
                ToolbarDisableController toolbarDisableController = this.toolbarDisableController;
                if (toolbarDisableController != null) {
                    toolbarDisableController.LIZ(c078v, extendButtonList, AFLambdaS355S0000000_3.get$arr$(383));
                    return;
                }
                return;
            }
            ToolbarDisableController toolbarDisableController2 = this.toolbarDisableController;
            if (toolbarDisableController2 == null) {
                return;
            }
            toolbarDisableController2.LIZIZ(c078v);
        }
    }

    public final C1806206vZ findButton(ExtendedToolbarButton localIcon) {
        C1806206vZ next;
        Intrinsics.checkNotNullParameter(localIcon, "localIcon");
        Iterator<C1806206vZ> it = this.buttonList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.a, localIcon)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final boolean isButtonExisted(ToolbarButton toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        Iterator<C1806206vZ> it = this.buttonList.iterator();
        while (it.hasNext()) {
            ExtendedToolbarButton extendedToolbarButton = it.next().a;
            if ((extendedToolbarButton instanceof C1673606aB) && ((C1673606aB) extendedToolbarButton).i == toolbarButton) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        onCreateView();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.toolbarDisableController = new ToolbarDisableController(context);
        this.mToolbarManager = getToolbarManager();
        this.buttonDiffUpdater = new C1864307Bu<>(this.mGridLayoutList, this.mDynamicLayout, this);
        InterfaceC1864807Bz panelComposer = getPanelComposer();
        if (panelComposer != null) {
            panelComposer.LIZJ(createComposeSession());
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AbsAudienceToolbarButtonMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonStandardBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonStandardBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonStandardBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonStandardBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonStandardBottomDialog));
        }
    }

    private final void logDiffButtons(ArrayList<C1806206vZ> arrayList) throws JSONException {
        final JSONArray jSONArray = new JSONArray();
        Iterator<C1806206vZ> it = arrayList.iterator();
        while (it.hasNext()) {
            C1806206vZ next = it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", next.h);
            jSONObject.put(MiPushMessage.KEY_TITLE, next.g);
            jSONArray.put(jSONObject);
        }
        Single.create(new SingleOnSubscribe() { // from class: X.07Bm
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it2) {
                String string;
                C07C2<Object> c07c2LIZIZ;
                List<Integer> listLIZJ;
                Object[] array;
                Intrinsics.checkNotNullParameter(it2, "it");
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("origin_buttons", jSONArray.toString());
                InterfaceC1864807Bz panelComposer = this.getPanelComposer();
                if (panelComposer != null && (c07c2LIZIZ = panelComposer.LIZIZ()) != null && (listLIZJ = c07c2LIZIZ.LIZJ()) != null && (array = listLIZJ.toArray(new Integer[0])) != null) {
                    string = Arrays.toString(array);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                } else {
                    string = "null";
                }
                pairArr[1] = TuplesKt.to("pattern_widgets", string);
                iLiveLoggerLIZLLL.sendLog("livesdk_more_panel_button_diff", MapsKt__MapsKt.mutableMapOf(pairArr), C274780Aj3.class, Room.class);
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag;
        C1806206vZ c1806206vZ;
        ExtendedToolbarButton extendedToolbarButton;
        C078W c078wLJIIL;
        C078V c078v;
        ViewEventTracker.onViewClick(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        String strLJIILJJIL = null;
        String str = null;
        if (view != null) {
            tag = view.getTag();
        } else {
            tag = null;
        }
        if ((tag instanceof C1806206vZ) && (c1806206vZ = (C1806206vZ) tag) != null && (extendedToolbarButton = c1806206vZ.a) != null) {
            if (isBroadcastPaused() && (c078v = this.mToolbarManager) != null && c078v.LJIJ(extendedToolbarButton)) {
                ToastUtil.centerToast(R.string.__res_0x7f1191fe);
                return;
            }
            C078V c078v2 = this.mToolbarManager;
            if (c078v2 != null) {
                c078wLJIIL = c078v2.LJIIL(extendedToolbarButton);
            } else {
                c078wLJIIL = null;
            }
            C078V c078v3 = this.mToolbarManager;
            if (c078v3 != null && c078v3.LJIJ(extendedToolbarButton)) {
                C078V c078v4 = this.mToolbarManager;
                if (c078v4 != null) {
                    strLJIILJJIL = c078v4.LJIILJJIL(extendedToolbarButton);
                }
                if (!TextUtils.isEmpty(strLJIILJJIL)) {
                    ToastUtil.centerToast(strLJIILJJIL);
                    return;
                }
                return;
            }
            C1807106vi c1807106vi = c1806206vZ.k;
            if (c1807106vi != null && c1807106vi.LIZ()) {
                C1807106vi c1807106vi2 = c1806206vZ.k;
                if (c1807106vi2 != null) {
                    str = c1807106vi2.LIZIZ;
                }
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.centerToast(str);
                    return;
                }
                return;
            }
            if (c078wLJIIL != null) {
                if (C07C6.LIZ(this.mIsAnchor)) {
                    if (view != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, getItemRedDotViewId());
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RedDotView) {
                        ((RedDotView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).LJ();
                    }
                }
                c078wLJIIL.onClick(view);
                C1806106vY.LIZ.LIZIZ(extendedToolbarButton.LJFF());
                afterItemClick(extendedToolbarButton, c078wLJIIL);
            }
        }
    }

    private final void initRedDotView(View view, C1806206vZ c1806206vZ) {
        RedDotDelegate redDotDelegate;
        if (C07C6.LIZ(this.mIsAnchor) && (view instanceof RedDotView) && (redDotDelegate = c1806206vZ.a.e) != null) {
            ((RedDotView) view).LJIIJ(redDotDelegate, Boolean.FALSE);
        }
    }

    private final String concatString(List<String> list, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(str);
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final boolean isListEqual(List<C1806206vZ> list, List<C1806206vZ> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void renderIconRedDot(android.view.View r4, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r5) {
        /*
            r3 = this;
            if (r4 == 0) goto L41
            java.lang.String r0 = r5.LJFF()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L41
            boolean r0 = r3.mIsAnchor
            boolean r0 = X.C07C6.LIZ(r0)
            r2 = 0
            if (r0 == 0) goto L48
            boolean r0 = r4 instanceof com.bytedance.android.livesdk.chatroom.ui.RedDotView
            if (r0 == 0) goto L45
            r0 = r4
            com.bytedance.android.livesdk.chatroom.ui.RedDotView r0 = (com.bytedance.android.livesdk.chatroom.ui.RedDotView) r0
            boolean r0 = r0.LIZJ()
        L20:
            if (r0 == 0) goto L45
            r0 = 0
        L23:
            r4.setVisibility(r0)
            boolean r0 = r5 instanceof com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.NetworkIcon
            if (r0 == 0) goto L3e
            r0 = r5
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton$NetworkIcon r0 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.NetworkIcon) r0
            boolean r0 = r0.k
            if (r0 == 0) goto L42
            java.lang.String r0 = r5.LJFF()
            boolean r0 = X.C079D.LIZ(r0)
            if (r0 != 0) goto L42
        L3b:
            r4.setVisibility(r2)
        L3e:
            r3.forceHideRedDotForMedia(r4)
        L41:
            return
        L42:
            r2 = 8
            goto L3b
        L45:
            r0 = 8
            goto L23
        L48:
            X.06vT r1 = X.C1806106vY.LIZ
            X.078V r0 = r3.mToolbarManager
            boolean r0 = r1.LIZLLL(r5, r0)
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog.renderIconRedDot(android.view.View, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton):void");
    }

    @Override // X.InterfaceC18594079x
    public void updateButton(List<C1806206vZ> list, boolean z) throws JSONException {
        C07C2<Object> c07c2LIZIZ;
        List<InterfaceC1822606yD> listLIZIZ;
        List listFilterIsInstance;
        if (list != null && (!list.isEmpty())) {
            if (isListEqual(this.buttonList, list)) {
                ALogger.i("AbsAudienceToolbarButtonMoreDialog", "all button same");
                return;
            }
            this.buttonList.clear();
            this.buttonList.addAll(list);
            ArrayList<C1806206vZ> arrayList = this.buttonList;
            InterfaceC1864807Bz panelComposer = getPanelComposer();
            if (panelComposer != null && (c07c2LIZIZ = panelComposer.LIZIZ()) != null && (listLIZIZ = c07c2LIZIZ.LIZIZ(arrayList)) != null && (listFilterIsInstance = CollectionsKt___CollectionsJvmKt.filterIsInstance(listLIZIZ, C1806206vZ.class)) != null) {
                if (!listFilterIsInstance.isEmpty()) {
                    this.buttonList.clear();
                    this.buttonList.addAll(listFilterIsInstance);
                }
                String str = this.TAG;
                StringBuilder sb = new StringBuilder("面板初始按钮:");
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<C1806206vZ> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next().g);
                }
                String string = Arrays.toString(arrayList2.toArray(new String[0]));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(string);
                sb.append("\n面板UI按钮：");
                ArrayList<C1806206vZ> arrayList3 = this.buttonList;
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator<C1806206vZ> it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(it2.next().g);
                }
                String string2 = Arrays.toString(arrayList4.toArray(new String[0]));
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                sb.append(string2);
                ALogger.i(str, sb.toString());
                List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) arrayList, (Iterable) listFilterIsInstance);
                if (true ^ listMinus.isEmpty()) {
                    logDiffButtons(arrayList);
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMinus, 10));
                    Iterator it3 = listMinus.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(((C1806206vZ) it3.next()).g);
                    }
                    Object[] array = arrayList5.toArray(new String[0]);
                    if (array != null) {
                        String str2 = this.TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("diff buttons:");
                        String string3 = Arrays.toString(array);
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        sb2.append(string3);
                        ALogger.i(str2, StringBuilderCache.release(sb2));
                    }
                }
            }
            if (z && isShowing()) {
                loadAllToolbarButton();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsAudienceToolbarButtonMoreDialog(Context context, boolean z, boolean z2) {
        super(context, z, false, z2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.enableFoldScreenAdaption = z2;
        this.TAG = "AbsAudienceToolbarButtonMoreDialog";
        this.buttonList = new ArrayList<>();
        this.allRedDotDelegate = new TreeSet<>();
        this.mGridLayoutList = new ArrayList<>();
        this.mDialogTasks = new CompositeDisposable();
        this.panelComposer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS528S0200000_3(context, this, 19));
        this.panelInfoProvider = new InterfaceC1484970odY() { // from class: X.07Br
            @Override // X.InterfaceC1484970odY
            public final PanelName LIZIZ() {
                return PanelName.More;
            }

            @Override // X.InterfaceC1484970odY
            public final int getUnionId() {
                return hashCode();
            }

            @Override // X.InterfaceC1484970odY
            public final void LIZ(final Function1<? super Integer, Unit> continueAction, Function1<? super String, Unit> stopAction) {
                Intrinsics.checkNotNullParameter(continueAction, "continueAction");
                Intrinsics.checkNotNullParameter(stopAction, "stopAction");
                AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog = this.LIZ;
                final View viewFindViewById = absAudienceToolbarButtonMoreDialog.findViewById(absAudienceToolbarButtonMoreDialog.getContentViewId());
                if (viewFindViewById != null) {
                    TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.03II
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            continueAction.invoke(Integer.valueOf(viewFindViewById.getHeight()));
                        }
                    });
                } else {
                    stopAction.invoke("rootView is null");
                }
            }
        };
        this.DISABLED_ALPHA = 0.64f;
    }

    @Override // X.InterfaceC1824506yW
    public /* bridge */ /* synthetic */ void bindData(WeakReference weakReference, C1806206vZ c1806206vZ, View view, int i) {
        bindData2((WeakReference<InterfaceC1788906sm>) weakReference, c1806206vZ, view, i);
    }

    /* renamed from: bindData, reason: avoid collision after fix types in other method */
    public void bindData2(WeakReference<InterfaceC1788906sm> weakReference, C1806206vZ button, View itemView, int i) {
        C1807106vi c1807106vi;
        Object obj;
        ExtendedToolbarButton.NetworkIcon networkIcon;
        Map<ExtendedToolbarButton, View> map;
        int i2;
        List<String> list;
        String str;
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        InterfaceC1824506yW<Object> interfaceC1824506yW = button.l;
        if (interfaceC1824506yW != null) {
            interfaceC1824506yW.bindData(new WeakReference<>(this), button, itemView, i);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, getItemIconViewId());
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, getItemTitleViewId());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, getItemRedDotViewId());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, getItemContainerViewId());
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, getItemDescViewId());
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(button.c);
        }
        if (textView != null) {
            textView.setText(button.g);
            textView.setAccessibilityDelegate(C1875007Fx.LIZ);
        }
        boolean z = true;
        if (C1789106so.LIZIZ() && C1621630sBy.LJJI() < C1621630sBy.LIZJ(360.0f) && textView != null) {
            textView.setTextSize(1, 10.0f);
        }
        if (button.b && (list = button.d) != null && (!list.isEmpty())) {
            CompositeDisposable compositeDisposable = this.mDialogTasks;
            List<String> list2 = button.d;
            if (list2 == null || (str = list2.get(0)) == null) {
                str = "";
            }
            compositeDisposable.add(C18507076o.LIZ(str).toMaybe().observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 595), 371)).LJIIIZ().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 73), 371)));
        }
        if (textView2 != null) {
            if (!TextUtils.isEmpty(button.i)) {
                UtilityKotlinExtentionsKt.LJIL(textView2);
                textView2.setText(button.i);
            } else {
                UtilityKotlinExtentionsKt.LJIJI(textView2);
            }
        }
        if (button.e) {
            ImageView imageView = new ImageView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext());
            if (button.f) {
                i2 = R.drawable.__res_0x7f086bf6;
            } else {
                i2 = R.drawable.__res_0x7f086bf5;
            }
            imageView.setBackgroundResource(i2);
            LiveViewStub liveViewStub = (LiveViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k1v);
            if (liveViewStub != null) {
                liveViewStub.inflateWithView(imageView);
            }
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(1.0f);
        }
        C078V c078v = this.mToolbarManager;
        if ((c078v != null && c078v.LJIJ(button.a)) || ((c1807106vi = button.k) != null && c1807106vi.LIZ())) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(this.DISABLED_ALPHA);
            }
            if (textView != null) {
                textView.setAlpha(this.DISABLED_ALPHA);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.0f);
            }
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
            }
            if (textView != null) {
                textView.setAlpha(1.0f);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
            }
            z = false;
        }
        initRedDotView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, button);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            renderIconRedDot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, button.a);
        }
        itemView.setTag(button);
        C078V c078v2 = this.mToolbarManager;
        if (c078v2 != null && (map = c078v2.LIZJ) != null) {
            ((HashMap) map).put(button.a, itemView);
        }
        C078V c078v3 = this.mToolbarManager;
        if (c078v3 != null) {
            c078v3.LJJII(itemView, button.a);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, this);
        DataCenter dataCenter = this.mDataCenter;
        Long lValueOf = null;
        if (dataCenter != null) {
            obj = dataCenter.get("data_anchor_current_game_id", (String) (-1L));
        } else {
            obj = null;
        }
        ExtendedToolbarButton extendedToolbarButton = button.a;
        if ((extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) && (networkIcon = (ExtendedToolbarButton.NetworkIcon) extendedToolbarButton) != null) {
            lValueOf = Long.valueOf(networkIcon.q);
        }
        C1860007Ad.LIZIZ(this.mDataCenter, button, Intrinsics.areEqual(obj, lValueOf), z, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbsAudienceToolbarButtonMoreDialog(Context context, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            if (FoldScreenUtils.LJFF() && C917970Zt2.LIZIZ.getValue().getEnableExperience()) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this(context, z, z2);
    }
}

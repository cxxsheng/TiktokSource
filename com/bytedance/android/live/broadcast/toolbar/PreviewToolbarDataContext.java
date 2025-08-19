package com.bytedance.android.live.broadcast.toolbar;

import X.AbstractC1444290nZw;
import X.AbstractC1444760nah;
import X.C04PY;
import X.C0PBC;
import X.C1408460me9;
import X.C1408760med;
import X.C1423170n1s;
import X.C1437970nPk;
import X.C1440660nU5;
import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C1443760nZ5;
import X.C1443790nZ8;
import X.C1443920nZL;
import X.C1443980nZR;
import X.C1444300nZx;
import X.C1444310nZy;
import X.C1444320nZz;
import X.C1444340na1;
import X.C1444360na3;
import X.C1444370na4;
import X.C1904207Rd;
import X.C634100OnF;
import X.C635000Ooh;
import X.C944660aa5;
import X.C966100b8f;
import X.InterfaceC1162204Zt;
import X.InterfaceC1444210nZo;
import X.InterfaceC1702406ep;
import Y.AConsumerS117S0100000_30;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.api.model.component.BottomToolBarComponent;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.externalframework.placeholder.SimpleWidgetPlaceHolder;
import com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.toolbar.item.PreviewCurrentOperationToolbarItem;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.broadcast.viewmodel.PreviewGamePromoteViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS206S1100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class PreviewToolbarDataContext implements InterfaceC1444210nZo {
    public static final /* synthetic */ int w = 0;
    public final PreviewWidgetContext a;
    public final PreviewGamePromoteViewModel b;
    public final StartLiveScene c;
    public final Lazy d;
    public final Lazy e;
    public final CompositeDisposable f;
    public PreviewToolMainAreaAdapter g;
    public LiveMode h;
    public AbstractC1444290nZw i;
    public AbstractC1444760nah j;
    public boolean k;
    public RoomCreateInfo.ConfigItem l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, IPreviewWidget> f5642m;
    public final List<PreviewSimpleToolbarItem> n;
    public final Map<String, PreviewSimpleToolbarItem> o;
    public final Map<String, C1904207Rd> p;
    public final Map<String, String> q;
    public Map<String, RoomCreateInfo.TabConfig> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5643t;
    public WidgetManager u;
    public BottomToolBarComponent v;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public final StartLiveViewModel LJ() {
        return (StartLiveViewModel) this.d.getValue();
    }

    public final WidgetManager LJFF() {
        WidgetManager widgetManager = this.u;
        if (widgetManager != null) {
            return widgetManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
        return null;
    }

    public final String LIZLLL() {
        if (StartPageAbConfig.LIZLLL()) {
            return LJIJI(this.i);
        }
        return LJIJ(this.h);
    }

    public final boolean LJIIJ() {
        StartLiveScene startLiveScene = this.c;
        if (startLiveScene != null && startLiveScene.LJFF() && C1440660nU5.LIZ.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final void LJIILLIIL() {
        C1443980nZR c1443980nZR;
        boolean zLJII;
        boolean z;
        PreviewToolMainAreaAdapter previewToolMainAreaAdapter = this.g;
        if (previewToolMainAreaAdapter != null) {
            int size = ((ArrayList) previewToolMainAreaAdapter.a.n).size() - 1;
            for (int i = 0; i < size; i++) {
                RecyclerView recyclerView = previewToolMainAreaAdapter.b;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof C1443980nZR) && (c1443980nZR = (C1443980nZR) viewHolderFindViewHolderForAdapterPosition) != null && c1443980nZR.c != null) {
                    PreviewSimpleToolbarItem previewSimpleToolbarItem = c1443980nZR.c;
                    if (previewSimpleToolbarItem != null) {
                        previewSimpleToolbarItem.LJJIIJ(c1443980nZR);
                    }
                    Boolean value = new SSettingKey<Boolean>() { // from class: X.0Oof
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    if (value.booleanValue()) {
                        PreviewSimpleToolbarItem previewSimpleToolbarItem2 = c1443980nZR.c;
                        if (previewSimpleToolbarItem2 != null) {
                            z = previewSimpleToolbarItem2.w;
                        } else {
                            z = false;
                        }
                        View view = c1443980nZR.f;
                        if (view != null) {
                            UtilityKotlinExtentionsKt.LJJIFFI(view, z);
                        }
                    } else {
                        PreviewSimpleToolbarItem previewSimpleToolbarItem3 = c1443980nZR.c;
                        if (previewSimpleToolbarItem3 != null) {
                            zLJII = previewSimpleToolbarItem3.LJII();
                        } else {
                            zLJII = false;
                        }
                        View view2 = c1443980nZR.f;
                        if (view2 != null) {
                            UtilityKotlinExtentionsKt.LJJIFFI(view2, zLJII);
                        }
                    }
                }
            }
        }
    }

    public final void LJI() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Disposable disposableLIZ;
        InterfaceC1162204Zt<C966100b8f> interfaceC1162204ZtWl1;
        Disposable disposableLIZ2;
        Disposable disposableBl1;
        StartLiveViewModel startLiveViewModelLJ;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Disposable disposableLIZ3;
        InterfaceC1702406ep<PreviewAudioInteractModeViewModel> interfaceC1702406epAl1;
        PreviewAudioInteractModeViewModel value;
        PropertyOwner propertyOwner;
        Observable observableLIZJ;
        Disposable disposableSubscribe;
        C1443760nZ5 c1443760nZ5;
        Observable<AbstractC1444760nah> observableLIZ;
        Disposable disposableSubscribe2;
        C1444370na4 c1444370na4;
        Observable<AbstractC1444290nZw> observableLIZ2;
        Disposable disposableSubscribe3;
        if (!C1441540nVV.LIZIZ() || this.u == null) {
            return;
        }
        Map<String, String> map = C1443920nZL.LIZ;
        ((LinkedHashMap) map).clear();
        HashMap<String, String> mapLIZ = LivePluginProperties.LIVE_PREVIEW_TOOLBAR_DOT_SHOW_MAP.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
        map.putAll(mapLIZ);
        if (!StartPageAbConfig.LIZLLL()) {
            DataContextExtensionKt.LIZ(this.a.gl1(), new ALambdaS914S0100000_30(this, 256));
        }
        if (StartPageAbConfig.LIZLLL()) {
            if (C1408460me9.LIZ.getValue().booleanValue()) {
                RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ(this.a.gl1(), new ALambdaS914S0100000_30(this, 257)), this.f);
            }
            StartLiveScene startLiveScene = this.c;
            if (startLiveScene != null && (c1444370na4 = (C1444370na4) startLiveScene.getAbility(C1444370na4.class)) != null && (observableLIZ2 = c1444370na4.LIZ()) != null && (disposableSubscribe3 = observableLIZ2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 258), 154))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.f);
            }
            StartLiveScene startLiveScene2 = this.c;
            if (startLiveScene2 != null && (c1443760nZ5 = (C1443760nZ5) startLiveScene2.getAbility(C1443760nZ5.class)) != null && (observableLIZ = c1443760nZ5.LIZ()) != null && (disposableSubscribe2 = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 259), 154))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.f);
            }
        }
        StartLiveViewModel startLiveViewModelLJ2 = LJ();
        if (startLiveViewModelLJ2 != null && (interfaceC1702406epAl1 = startLiveViewModelLJ2.al1()) != null && (value = interfaceC1702406epAl1.getValue()) != null && (propertyOwner = value.b) != null && (observableLIZJ = C0PBC.LIZJ(propertyOwner)) != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 260), 154))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f);
        }
        if (C1408760med.LIZ.getValue().booleanValue() && (startLiveViewModelLJ = LJ()) != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) startLiveViewModelLJ.I.LIZ(startLiveViewModelLJ, StartLiveViewModel.B4[30])) != null && (disposableLIZ3 = DataContextExtensionKt.LIZ(interfaceC1162204Zt, new ALambdaS914S0100000_30(this, 262))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ3, this.f);
        }
        if (C1441520nVT.LJIIIIZZ(this.a.tl1().getValue().booleanValue(), this.a.sl1().getValue().booleanValue())) {
            RxUtilKt.LIZIZ(this.a.al1(new ALambdaS914S0100000_30(this, 263)), this.f);
        }
        if (!C634100OnF.LIZ.getValue().booleanValue() && (disposableBl1 = this.a.bl1(new ALambdaS914S0100000_30(this, 264))) != null) {
            RxUtilKt.LIZIZ(disposableBl1, this.f);
        }
        Disposable disposableLIZ4 = DataContextExtensionKt.LIZ(this.a.dl1(), new ALambdaS914S0100000_30(this, 265));
        if (disposableLIZ4 != null) {
            RxUtilKt.LIZIZ(disposableLIZ4, this.f);
        }
        PreviewGamePromoteViewModel previewGamePromoteViewModel = this.b;
        if ((previewGamePromoteViewModel != null || (previewGamePromoteViewModel = (PreviewGamePromoteViewModel) this.e.getValue()) != null) && (interfaceC1162204ZtBl1 = previewGamePromoteViewModel.bl1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtBl1, new ALambdaS914S0100000_30(this, 266))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.f);
        }
        StartLiveViewModel startLiveViewModelLJ3 = LJ();
        if (startLiveViewModelLJ3 != null && (interfaceC1162204ZtWl1 = startLiveViewModelLJ3.Wl1()) != null && (disposableLIZ2 = DataContextExtensionKt.LIZ(interfaceC1162204ZtWl1, new ALambdaS914S0100000_30(this, 267))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ2, this.f);
        }
        RxUtilKt.LIZIZ(DataContextExtensionKt.LIZIZ(this.a.il1(), new ALambdaS914S0100000_30(this, 268)), this.f);
    }

    public final void LJIJJ() {
        PreviewCurrentOperationToolbarItem previewCurrentOperationToolbarItem;
        boolean z;
        RoomCreateInfo.TabConfig tabConfig;
        List<RoomCreateInfo.ConfigItem> list;
        List<RoomCreateInfo.GroupConfig> list2;
        List<RoomCreateInfo.ConfigItem> list3;
        String str;
        List<RoomCreateInfo.ConfigItem> list4;
        String str2;
        InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epVl1;
        PreviewSourceParam value;
        String strLIZLLL = LIZLLL();
        String str3 = this.q.get(strLIZLLL);
        Object obj = ((HashMap) this.o).get("CURRENT_OPERATION");
        Object obj2 = null;
        if ((obj instanceof PreviewCurrentOperationToolbarItem) && (previewCurrentOperationToolbarItem = (PreviewCurrentOperationToolbarItem) obj) != null) {
            String str4 = str3;
            if (str4 != null && str4.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                RoomCreateInfo.TabConfig tabConfig2 = this.r.get(strLIZLLL);
                if (tabConfig2 != null && (list4 = tabConfig2.a) != null) {
                    for (RoomCreateInfo.ConfigItem configItem : list4) {
                        if (Intrinsics.areEqual(configItem.a, "CURRENT_OPERATION")) {
                            StartLiveViewModel startLiveViewModelLJ = LJ();
                            if (startLiveViewModelLJ != null && (interfaceC1702406epVl1 = startLiveViewModelLJ.Vl1()) != null && (value = interfaceC1702406epVl1.getValue()) != null && value.getOpenPlatformMg() != null) {
                                str3 = "LITTLE_GAME";
                                obj2 = ((HashMap) this.o).get("LITTLE_GAME");
                            } else {
                                List<RoomCreateInfo.GroupConfig> list5 = configItem.n;
                                if (list5 != null && list5.size() > 0) {
                                    List<RoomCreateInfo.ConfigItem> list6 = list5.get(0).b;
                                    if (list6 == null) {
                                        break;
                                    }
                                    if (list6.size() > 0) {
                                        str3 = list6.get(0).a;
                                        Map<String, PreviewSimpleToolbarItem> map = this.o;
                                        if (str3 == null) {
                                            str2 = "";
                                        } else {
                                            str2 = str3;
                                        }
                                        obj2 = ((HashMap) map).get(str2);
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Map<String, PreviewSimpleToolbarItem> map2 = this.o;
                String str5 = str3;
                if (str3 == null) {
                    str5 = "";
                }
                obj2 = ((HashMap) map2).get(str5);
            }
            if ((obj2 == null || (str = str3) == null || str.length() == 0) && (tabConfig = this.r.get(strLIZLLL)) != null && (list = tabConfig.a) != null) {
                for (RoomCreateInfo.ConfigItem configItem2 : list) {
                    if (Intrinsics.areEqual(configItem2.a, "MORE_OPERATION") && (list2 = configItem2.n) != null && list2.size() > 0 && (list3 = list2.get(0).b) != null) {
                        for (RoomCreateInfo.ConfigItem configItem3 : list3) {
                            Map<String, PreviewSimpleToolbarItem> map3 = this.o;
                            String str6 = configItem3.a;
                            if (str6 == null) {
                                str6 = "";
                            }
                            if (((HashMap) map3).get(str6) != null) {
                                String str7 = configItem3.a;
                                Map<String, PreviewSimpleToolbarItem> map4 = this.o;
                                if (str7 == null) {
                                    str7 = "";
                                }
                                obj2 = ((HashMap) map4).get(str7);
                                if (obj2 != null) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            PreviewSimpleToolbarItem previewSimpleToolbarItem = (PreviewSimpleToolbarItem) obj2;
            if (previewSimpleToolbarItem != null) {
                previewCurrentOperationToolbarItem.LJJIIZ(previewSimpleToolbarItem);
            }
        }
    }

    public static String LJIJ(LiveMode liveMode) {
        int i;
        if (liveMode != null && (i = C04PY.LIZ[liveMode.ordinal()]) != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "pc";
                    }
                    return UGCMonitor.TYPE_VIDEO;
                }
                return "mobile_game";
            }
            return "audio";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static String LJIJI(AbstractC1444290nZw abstractC1444290nZw) {
        if (!Intrinsics.areEqual(abstractC1444290nZw, C1444360na3.LIZJ)) {
            if (Intrinsics.areEqual(abstractC1444290nZw, C1444340na1.LIZJ)) {
                return "audio";
            }
            if (Intrinsics.areEqual(abstractC1444290nZw, C1444300nZx.LIZJ)) {
                return "mobile_game";
            }
            if (Intrinsics.areEqual(abstractC1444290nZw, C1444310nZy.LIZJ)) {
                return "pc";
            }
            Intrinsics.areEqual(abstractC1444290nZw, C1444320nZz.LIZJ);
            return UGCMonitor.TYPE_VIDEO;
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public final void LJIIJJI(LiveMode liveMode) {
        String strLJIJ;
        if (StartPageAbConfig.LIZLLL()) {
            strLJIJ = LIZLLL();
        } else {
            strLJIJ = LJIJ(liveMode);
        }
        if (C1441520nVT.LIZJ().booleanValue()) {
            LJIIIZ(strLJIJ, false);
        }
        LJIJJLI(strLJIJ);
    }

    public final void LJIILIIL(String str) {
        ((HashMap) this.f5642m).remove(str);
        ((HashMap) this.o).remove(str);
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GUIDE_TOOLBAR_FORCE_DELETE, null, this.h, null);
        c944660aa5LIZJ.LJIILIIL(0);
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        c944660aa5LIZJ.LIZJ(lowerCase);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public final void LJIIL(String str) {
        C1443980nZR c1443980nZR;
        if (str == null) {
            return;
        }
        Iterator<PreviewSimpleToolbarItem> it = this.n.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(str, it.next().h.a)) {
                PreviewToolMainAreaAdapter previewToolMainAreaAdapter = this.g;
                if (previewToolMainAreaAdapter != null) {
                    RecyclerView recyclerView = previewToolMainAreaAdapter.b;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                    if (recyclerView != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                    }
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof C1443980nZR) && (c1443980nZR = (C1443980nZR) viewHolderFindViewHolderForAdapterPosition) != null) {
                        previewToolMainAreaAdapter.onBindViewHolder(c1443980nZR, i);
                        return;
                    } else {
                        previewToolMainAreaAdapter.notifyDataSetChanged();
                        return;
                    }
                }
                return;
            }
            i++;
        }
    }

    public final void LJIILL(String str) {
        if (str.length() != 0) {
            LJIILJJIL(UGCMonitor.TYPE_VIDEO, str);
            LJIILJJIL("audio", str);
            LJIILJJIL("mobile_game", str);
            LJIILJJIL("pc", str);
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str) && Intrinsics.areEqual(C1423170n1s.LIZ.getValue().LJII(), Boolean.TRUE)) {
            RxBus.LIZJ().LIZ(new C1437970nPk(true));
        }
    }

    public final void LJIIZILJ(String str) {
        C1443980nZR c1443980nZR;
        PreviewSimpleToolbarItem previewSimpleToolbarItem;
        String str2;
        PreviewCurrentOperationToolbarItem previewCurrentOperationToolbarItem;
        PreviewSimpleToolbarItem previewSimpleToolbarItem2;
        RoomCreateInfo.ConfigItem configItem;
        if (str == null) {
            return;
        }
        int i = 0;
        for (PreviewSimpleToolbarItem previewSimpleToolbarItem3 : this.n) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (!Intrinsics.areEqual(str, previewSimpleToolbarItem3.h.a)) {
                if ((previewSimpleToolbarItem3 instanceof PreviewCurrentOperationToolbarItem) && (previewCurrentOperationToolbarItem = (PreviewCurrentOperationToolbarItem) previewSimpleToolbarItem3) != null && (previewSimpleToolbarItem2 = previewCurrentOperationToolbarItem.M) != null && (configItem = previewSimpleToolbarItem2.h) != null) {
                    str2 = configItem.a;
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(str2, str) || !C635000Ooh.LIZ.getValue().booleanValue()) {
                    i++;
                }
            }
            PreviewToolMainAreaAdapter previewToolMainAreaAdapter = this.g;
            if (previewToolMainAreaAdapter != null) {
                RecyclerView recyclerView = previewToolMainAreaAdapter.b;
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof C1443980nZR) && (c1443980nZR = (C1443980nZR) viewHolderFindViewHolderForAdapterPosition) != null && c1443980nZR.c != null && (previewSimpleToolbarItem = c1443980nZR.c) != null) {
                    previewSimpleToolbarItem.LJJIIJ(c1443980nZR);
                    return;
                }
                return;
            }
            return;
        }
    }

    public final boolean LIZ(RoomCreateInfo.ConfigItem configItem) {
        InterfaceC1702406ep<PreviewAudioInteractModeViewModel> interfaceC1702406epAl1;
        PreviewAudioInteractModeViewModel value;
        PropertyOwner propertyOwner;
        T t2;
        C1443760nZ5 c1443760nZ5;
        AbstractC1444760nah abstractC1444760nahLIZJ;
        if (StartPageAbConfig.LIZLLL()) {
            if (!Intrinsics.areEqual(this.i, C1444340na1.LIZJ)) {
                return true;
            }
        } else if (this.h != LiveMode.AUDIO) {
            return true;
        }
        List<Integer> list = configItem.o;
        if (list == null || list.isEmpty()) {
            return true;
        }
        if (StartPageAbConfig.LIZLLL()) {
            StartLiveScene startLiveScene = this.c;
            if (startLiveScene != null && (c1443760nZ5 = (C1443760nZ5) startLiveScene.getAbility(C1443760nZ5.class)) != null && (abstractC1444760nahLIZJ = c1443760nZ5.getValue()) != null) {
                int i = abstractC1444760nahLIZJ.LIZ;
                AudioInteractMode.Companion.getClass();
                AudioInteractMode audioInteractModeLIZ = C1443790nZ8.LIZ(i);
                if (audioInteractModeLIZ != null) {
                    List<Integer> list2 = configItem.o;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            AudioInteractMode.Companion.getClass();
                            if (C1443790nZ8.LIZ(iIntValue) == audioInteractModeLIZ) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
            }
            return true;
        }
        StartLiveViewModel startLiveViewModelLJ = LJ();
        if (startLiveViewModelLJ == null || (interfaceC1702406epAl1 = startLiveViewModelLJ.al1()) == null || (value = interfaceC1702406epAl1.getValue()) == null || (propertyOwner = value.b) == null || (t2 = propertyOwner.c) == 0) {
            return true;
        }
        List<Integer> list3 = configItem.o;
        if (list3 != null) {
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = ((Number) it2.next()).intValue();
                AudioInteractMode.Companion.getClass();
                if (C1443790nZ8.LIZ(iIntValue2) == t2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LJIJJLI(String str) {
        InterfaceC1162204Zt<Pair<LiveMode, List<RoomCreateInfo.ConfigItem>>> interfaceC1162204ZtDm1;
        InterfaceC1162204Zt<Pair<LiveMode, List<RoomCreateInfo.ConfigItem>>> interfaceC1162204ZtDm12;
        List<RoomCreateInfo.ConfigItem> list;
        PreviewSimpleToolbarItem previewSimpleToolbarItem;
        if (((HashMap) this.o).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            ((BasePreviewToolbarItem) it.next()).k = 0;
        }
        ((ArrayList) this.n).clear();
        RoomCreateInfo.TabConfig tabConfig = this.r.get(str);
        if (tabConfig != null && (list = tabConfig.a) != null) {
            for (RoomCreateInfo.ConfigItem configItem : list) {
                String str2 = configItem.a;
                if (str2 == null) {
                    str2 = "";
                }
                if ((!StringsKt__StringsKt.isBlank(str2)) && LIZ(configItem) && (previewSimpleToolbarItem = (PreviewSimpleToolbarItem) ((HashMap) this.o).get(str2)) != null) {
                    List<PreviewSimpleToolbarItem> list2 = this.n;
                    previewSimpleToolbarItem.k = 1;
                    LiveMode liveMode = this.h;
                    Intrinsics.checkNotNullParameter(liveMode, "liveMode");
                    previewSimpleToolbarItem.d = liveMode;
                    ((ArrayList) list2).add(previewSimpleToolbarItem);
                    previewSimpleToolbarItem.LJJI();
                }
            }
        }
        LJIJJ();
        PreviewToolMainAreaAdapter previewToolMainAreaAdapter = this.g;
        if (previewToolMainAreaAdapter != null) {
            previewToolMainAreaAdapter.notifyDataSetChanged();
            previewToolMainAreaAdapter.c.invoke(Integer.valueOf(((ArrayList) previewToolMainAreaAdapter.a.n).size()));
        }
        List<RoomCreateInfo.ConfigItem> list3 = null;
        if (StartPageAbConfig.LIZLLL() && Intrinsics.areEqual(this.i, C1444340na1.LIZJ)) {
            StartLiveViewModel startLiveViewModelLJ = LJ();
            if (startLiveViewModelLJ != null && (interfaceC1162204ZtDm12 = startLiveViewModelLJ.dm1()) != null) {
                LiveMode liveMode2 = LiveMode.AUDIO;
                RoomCreateInfo.TabConfig tabConfig2 = this.r.get(str);
                if (tabConfig2 != null) {
                    list3 = tabConfig2.a;
                }
                interfaceC1162204ZtDm12.setValue(new Pair<>(liveMode2, list3));
                return;
            }
            return;
        }
        StartLiveViewModel startLiveViewModelLJ2 = LJ();
        if (startLiveViewModelLJ2 == null || (interfaceC1162204ZtDm1 = startLiveViewModelLJ2.dm1()) == null) {
            return;
        }
        LiveMode liveMode3 = this.h;
        RoomCreateInfo.TabConfig tabConfig3 = this.r.get(str);
        if (tabConfig3 != null) {
            list3 = tabConfig3.a;
        }
        interfaceC1162204ZtDm1.setValue(new Pair<>(liveMode3, list3));
    }

    @Override // X.InterfaceC1444210nZo
    public final void jd0(SimpleWidgetPlaceHolder widget) throws JSONException {
        RoomCreateInfo.ConfigItem configItem;
        IPreviewWidget iPreviewWidget;
        RoomCreateInfo.TabConfig tabConfig;
        List<RoomCreateInfo.ConfigItem> list;
        PreviewSimpleToolbarItem previewSimpleToolbarItem;
        Intrinsics.checkNotNullParameter(widget, "widget");
        ((HashMap) this.f5642m).put("COMMODITY", widget);
        if (this.k && (configItem = this.l) != null && (iPreviewWidget = (IPreviewWidget) ((HashMap) this.f5642m).get("COMMODITY")) != null) {
            Map<String, PreviewSimpleToolbarItem> map = this.o;
            C1441490nVQ c1441490nVQ = new C1441490nVQ(configItem, iPreviewWidget);
            c1441490nVQ.G = new ALambdaS206S1100000_30(this, "COMMODITY", 39);
            ((HashMap) map).put("COMMODITY", c1441490nVQ);
            String strLIZLLL = LIZLLL();
            if (!((HashMap) this.o).isEmpty() && (tabConfig = this.r.get(strLIZLLL)) != null && (list = tabConfig.a) != null) {
                Iterator<T> it = list.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((RoomCreateInfo.ConfigItem) it.next()).a, "COMMODITY")) {
                        if (i < ((ArrayList) this.n).size() && (previewSimpleToolbarItem = (PreviewSimpleToolbarItem) ((HashMap) this.o).get("COMMODITY")) != null) {
                            ArrayList arrayList = (ArrayList) this.n;
                            if (i < arrayList.size()) {
                                previewSimpleToolbarItem.k = 1;
                                LiveMode liveMode = this.h;
                                Intrinsics.checkNotNullParameter(liveMode, "liveMode");
                                previewSimpleToolbarItem.d = liveMode;
                                arrayList.add(i, previewSimpleToolbarItem);
                                previewSimpleToolbarItem.LJJI();
                            }
                            PreviewToolMainAreaAdapter previewToolMainAreaAdapter = this.g;
                            if (previewToolMainAreaAdapter != null) {
                                previewToolMainAreaAdapter.notifyItemInserted(i);
                                previewToolMainAreaAdapter.c.invoke(Integer.valueOf(((ArrayList) previewToolMainAreaAdapter.a.n).size()));
                            }
                        }
                    } else {
                        i++;
                    }
                }
            }
            LJIJJ();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        ((java.util.ArrayList) r4).add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.util.List r4, com.bytedance.android.live.broadcast.api.model.RoomCreateInfo.ConfigItem r5) {
        /*
            java.util.Iterator r3 = r4.iterator()
        L4:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$ConfigItem r0 = (com.bytedance.android.live.broadcast.api.model.RoomCreateInfo.ConfigItem) r0
            java.lang.String r1 = r0.a
            java.lang.String r0 = r5.a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4
            if (r2 != 0) goto L22
        L1d:
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            r4.add(r5)
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext.LIZIZ(java.util.List, com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$ConfigItem):void");
    }

    public PreviewToolbarDataContext(PreviewWidgetContext dataContext, StartLiveScene startLiveScene) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.a = dataContext;
        this.b = null;
        this.c = startLiveScene;
        this.d = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(172));
        this.e = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(171));
        this.f = new CompositeDisposable();
        this.h = LiveMode.VIDEO;
        this.f5642m = new HashMap();
        this.n = new ArrayList();
        this.o = new HashMap();
        this.p = new HashMap();
        this.q = MapsKt__MapsKt.mutableMapOf(new Pair(UGCMonitor.TYPE_VIDEO, ""), new Pair("audio", ""), new Pair("mobile_game", ""), new Pair("pc", ""));
        this.r = new HashMap();
        this.s = true;
    }

    public final void LJIILJJIL(String str, String str2) {
        PreviewSimpleToolbarItem previewSimpleToolbarItem;
        PreviewCurrentOperationToolbarItem previewCurrentOperationToolbarItem;
        List<RoomCreateInfo.ConfigItem> list;
        List<RoomCreateInfo.ConfigItem> list2;
        if (Intrinsics.areEqual(this.q.get(str), str2) || (previewSimpleToolbarItem = (PreviewSimpleToolbarItem) ((HashMap) this.o).get(str2)) == null) {
            return;
        }
        RoomCreateInfo.TabConfig tabConfig = this.r.get(str);
        if (tabConfig != null && (list2 = tabConfig.a) != null) {
            for (RoomCreateInfo.ConfigItem configItem : list2) {
                if (Intrinsics.areEqual(configItem.a, "MORE_OPERATION")) {
                    break;
                }
            }
            configItem = null;
        } else {
            configItem = null;
        }
        RoomCreateInfo.TabConfig tabConfig2 = this.r.get(str);
        if (tabConfig2 != null && (list = tabConfig2.a) != null) {
            for (RoomCreateInfo.ConfigItem configItem2 : list) {
                if (Intrinsics.areEqual(configItem2.a, "MORE")) {
                    break;
                }
            }
            configItem2 = null;
        } else {
            configItem2 = null;
        }
        if (configItem == null) {
            if (configItem2 == null) {
                return;
            }
        } else {
            List<RoomCreateInfo.GroupConfig> list3 = configItem.n;
            if (list3 != null) {
                Iterator<T> it = list3.iterator();
                loop4: while (it.hasNext()) {
                    List<RoomCreateInfo.ConfigItem> list4 = ((RoomCreateInfo.GroupConfig) it.next()).b;
                    if (list4 != null) {
                        Iterator<T> it2 = list4.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(((RoomCreateInfo.ConfigItem) it2.next()).a, str2)) {
                                break loop4;
                            }
                        }
                    }
                }
            }
            if (configItem2 == null) {
                return;
            }
        }
        List<RoomCreateInfo.GroupConfig> list5 = configItem2.n;
        if (list5 == null) {
            return;
        }
        Iterator<T> it3 = list5.iterator();
        while (it3.hasNext()) {
            List<RoomCreateInfo.ConfigItem> list6 = ((RoomCreateInfo.GroupConfig) it3.next()).b;
            if (list6 != null) {
                Iterator<T> it4 = list6.iterator();
                while (it4.hasNext()) {
                    if (Intrinsics.areEqual(((RoomCreateInfo.ConfigItem) it4.next()).a, str2)) {
                        this.q.put(str, str2);
                        if (!Intrinsics.areEqual(str, LIZLLL())) {
                            return;
                        }
                        Object obj = ((HashMap) this.o).get("CURRENT_OPERATION");
                        if (!(obj instanceof PreviewCurrentOperationToolbarItem) || (previewCurrentOperationToolbarItem = (PreviewCurrentOperationToolbarItem) obj) == null) {
                            return;
                        }
                        previewCurrentOperationToolbarItem.LJJIIZ(previewSimpleToolbarItem);
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x010a, code lost:
    
        if (r11 == false) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.util.Map<java.lang.String, com.bytedance.android.live.broadcast.api.model.RoomCreateInfo.TabConfig> r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext.LJII(java.util.Map, boolean):void");
    }

    public final void LJIIIZ(String str, boolean z) {
        boolean z2;
        List<RoomCreateInfo.ConfigItem> list;
        List<RoomCreateInfo.GroupConfig> list2;
        RoomCreateInfo.GroupConfig groupConfig;
        List<RoomCreateInfo.ConfigItem> list3;
        List<RoomCreateInfo.ConfigItem> list4;
        List<RoomCreateInfo.GroupConfig> list5;
        RoomCreateInfo.GroupConfig groupConfig2;
        List<RoomCreateInfo.ConfigItem> list6;
        List<RoomCreateInfo.ConfigItem> list7;
        RoomCreateInfo.TabConfig tabConfig = this.r.get(str);
        Object obj = null;
        if (tabConfig != null && (list7 = tabConfig.a) != null) {
            Iterator<T> it = list7.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((RoomCreateInfo.ConfigItem) next).a, "MORE_OPERATION")) {
                    if (next != null) {
                        z2 = true;
                    }
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        if (C635000Ooh.LIZ.getValue().booleanValue()) {
            ArrayList arrayList = new ArrayList();
            RoomCreateInfo.TabConfig tabConfig2 = this.r.get(str);
            if (tabConfig2 != null && (list6 = tabConfig2.a) != null) {
                for (RoomCreateInfo.ConfigItem configItem : list6) {
                    LIZIZ(arrayList, configItem);
                    String str2 = configItem.a;
                    if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && (!Intrinsics.areEqual(configItem.a, "CURRENT_OPERATION") || !z2)) {
                        List<RoomCreateInfo.GroupConfig> list8 = configItem.n;
                        if (list8 != null) {
                            Iterator<T> it2 = list8.iterator();
                            while (it2.hasNext()) {
                                List<RoomCreateInfo.ConfigItem> list9 = ((RoomCreateInfo.GroupConfig) it2.next()).b;
                                if (list9 != null) {
                                    Iterator<T> it3 = list9.iterator();
                                    while (it3.hasNext()) {
                                        LIZIZ(arrayList, (RoomCreateInfo.ConfigItem) it3.next());
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                LJIIIIZZ((RoomCreateInfo.ConfigItem) it4.next(), z);
            }
            RoomCreateInfo.TabConfig tabConfig3 = this.r.get(str);
            if (tabConfig3 != null && (list4 = tabConfig3.a) != null) {
                Map<String, PreviewSimpleToolbarItem> mToolbarDataMap = this.o;
                Intrinsics.checkNotNullParameter(mToolbarDataMap, "mToolbarDataMap");
                new SSettingKey<Boolean>() { // from class: X.0OrD
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue();
                Iterator<T> it5 = list4.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next2 = it5.next();
                    if (Intrinsics.areEqual(((RoomCreateInfo.ConfigItem) next2).a, "MORE")) {
                        obj = next2;
                        break;
                    }
                }
                RoomCreateInfo.ConfigItem configItem2 = (RoomCreateInfo.ConfigItem) obj;
                if (configItem2 != null && (list5 = configItem2.n) != null && (groupConfig2 = (RoomCreateInfo.GroupConfig) CollectionsKt___CollectionsKt.first((List) list5)) != null && groupConfig2.b != null) {
                    Map<String, PreviewSimpleToolbarItem> mToolbarDataMap2 = this.o;
                    Intrinsics.checkNotNullParameter(mToolbarDataMap2, "mToolbarDataMap");
                    new SSettingKey<Boolean>() { // from class: X.0OrD
                        {
                            Boolean bool = Boolean.FALSE;
                        }
                    }.getValue().booleanValue();
                    return;
                }
                return;
            }
            return;
        }
        RoomCreateInfo.TabConfig tabConfig4 = this.r.get(str);
        if (tabConfig4 != null && (list3 = tabConfig4.a) != null) {
            for (RoomCreateInfo.ConfigItem configItem3 : list3) {
                LJIIIIZZ(configItem3, z);
                String str3 = configItem3.a;
                if (str3 != null && !StringsKt__StringsKt.isBlank(str3) && (!Intrinsics.areEqual(configItem3.a, "CURRENT_OPERATION") || !z2)) {
                    List<RoomCreateInfo.GroupConfig> list10 = configItem3.n;
                    if (list10 != null) {
                        Iterator<T> it6 = list10.iterator();
                        while (it6.hasNext()) {
                            List<RoomCreateInfo.ConfigItem> list11 = ((RoomCreateInfo.GroupConfig) it6.next()).b;
                            if (list11 != null) {
                                Iterator<T> it7 = list11.iterator();
                                while (it7.hasNext()) {
                                    LJIIIIZZ((RoomCreateInfo.ConfigItem) it7.next(), z);
                                }
                            }
                        }
                    }
                }
            }
        }
        RoomCreateInfo.TabConfig tabConfig5 = this.r.get(str);
        if (tabConfig5 != null && (list = tabConfig5.a) != null) {
            Map<String, PreviewSimpleToolbarItem> mToolbarDataMap3 = this.o;
            Intrinsics.checkNotNullParameter(mToolbarDataMap3, "mToolbarDataMap");
            new SSettingKey<Boolean>() { // from class: X.0OrD
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue();
            Iterator<T> it8 = list.iterator();
            while (true) {
                if (!it8.hasNext()) {
                    break;
                }
                Object next3 = it8.next();
                if (Intrinsics.areEqual(((RoomCreateInfo.ConfigItem) next3).a, "MORE")) {
                    obj = next3;
                    break;
                }
            }
            RoomCreateInfo.ConfigItem configItem4 = (RoomCreateInfo.ConfigItem) obj;
            if (configItem4 != null && (list2 = configItem4.n) != null && (groupConfig = (RoomCreateInfo.GroupConfig) CollectionsKt___CollectionsKt.first((List) list2)) != null && groupConfig.b != null) {
                Map<String, PreviewSimpleToolbarItem> mToolbarDataMap4 = this.o;
                Intrinsics.checkNotNullParameter(mToolbarDataMap4, "mToolbarDataMap");
                new SSettingKey<Boolean>() { // from class: X.0OrD
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0221  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC1905307Ro> LIZJ(java.lang.String r27, X.InterfaceC1950507dk r28) {
        /*
            Method dump skipped, instructions count: 1150
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext.LIZJ(java.lang.String, X.07dk):java.util.List");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        if (X.C0PLU.LIZ() == false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d9  */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.0nTO, com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v10, types: [com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem, com.bytedance.android.live.broadcast.toolbar.item.PreviewGamePromoteToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v12, types: [com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem, com.bytedance.android.live.broadcast.toolbar.item.PreviewWindMillToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v13, types: [X.0Bmd, com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v14, types: [com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem, com.bytedance.android.live.broadcast.toolbar.item.PreviewReverseCameraItem] */
    /* JADX WARN: Type inference failed for: r8v15, types: [X.0nTP, com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v18, types: [com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem, com.bytedance.android.live.broadcast.toolbar.item.PreviewMoreDialogToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v2, types: [X.0nTe, com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v21, types: [com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem, com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem, com.bytedance.android.live.broadcast.toolbar.item.PreviewInteractGiftToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v4, types: [X.0PsS] */
    /* JADX WARN: Type inference failed for: r8v5, types: [X.0nZh, com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem, com.bytedance.android.live.broadcast.toolbar.item.PreviewCurrentOperationToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem, com.bytedance.android.live.broadcast.toolbar.item.LinkVideoToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v8, types: [X.0nZi, com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem] */
    /* JADX WARN: Type inference failed for: r8v9, types: [com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem, com.bytedance.android.live.broadcast.toolbar.item.PreviewVideoTalkRoomToolbarItem] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(final com.bytedance.android.live.broadcast.api.model.RoomCreateInfo.ConfigItem r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 1258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext.LJIIIIZZ(com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$ConfigItem, boolean):void");
    }
}

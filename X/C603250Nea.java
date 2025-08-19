package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.shopping.store.tabkit.ITabKitComponentFactory;
import com.bytedance.android.shopping.store.tabkit.TabKitAbilityConfig;
import com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment;
import com.bytedance.android.shopping.store.tabkit.TabKitTabFragment;
import com.bytedance.android.shopping.store.tabkit.brandmall.TabkitPrefetchJobKey;
import com.bytedance.android.shopping.store.tabkit.bridge.TabKitBridge;
import com.bytedance.android.shopping.store.tabkit.events.TabKitEventContext;
import com.bytedance.android.shopping.store.tabkit.model.TabKitModelHelper;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603250Nea extends QViewModel {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f1873O = 0;
    public TabKitAbilityConfig B;
    public C603290Nee D;
    public Long E;
    public TabkitPrefetchJobKey F;
    public boolean H;
    public String L;
    public boolean M;
    public TabKitRouterParams e;

    /* renamed from: m, reason: collision with root package name */
    public C603390Neo f1875m;
    public Long n;
    public boolean v;
    public boolean x;
    public final MutableLiveData<Integer> a = new MutableLiveData<>();
    public final MutableLiveData<C603490Ney> b = new MutableLiveData<>();
    public final C603860NfZ c = new C603860NfZ();
    public final C603270Nec d = new C603270Nec(this);
    public final MutableLiveData<Float> f = new MutableLiveData<>();
    public final MutableLiveData<Pair<Float, Float>> g = new MutableLiveData<>();
    public final MutableLiveData<Integer> h = new MutableLiveData<>();
    public final TabKitEventContext i = new TabKitEventContext(this);
    public final MutableLiveData<C603390Neo> j = new MutableLiveData<>();
    public final MutableLiveData<C598070NRa> k = new MutableLiveData<>();
    public final MutableLiveData<C598070NRa> l = new MutableLiveData<>();
    public final ArrayList<ECLynxCard> o = new ArrayList<>();
    public final ArrayList<IECLiveHybridComponent> p = new ArrayList<>();
    public final C603260Neb q = new C603260Neb(this);
    public final TabKitBridge r = new TabKitBridge(this);
    public final HashMap<String, Boolean> s = new HashMap<>();

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<C603390Neo, Boolean> f1876t = new HashMap<>();
    public final HashMap<C603390Neo, C604070Nfu> u = new HashMap<>();
    public boolean w = true;
    public final MutableLiveData<Boolean> y = new MutableLiveData<>();
    public final MutableLiveData<Boolean> z = new MutableLiveData<>();
    public final MutableLiveData<Boolean> A = new MutableLiveData<>();
    public final MutableLiveData<Integer> C = new MutableLiveData<>();
    public ITabKitComponentFactory G = new ITabKitComponentFactory() { // from class: X.0NUs
        @Override // com.bytedance.android.shopping.store.tabkit.ITabKitComponentFactory
        public final C601480Nbj createBottomTabItemView(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C601480Nbj(context);
        }

        @Override // com.bytedance.android.shopping.store.tabkit.ITabKitComponentFactory
        public final C601500Nbl createTopTabItemView(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C601500Nbl(context);
        }

        @Override // com.bytedance.android.shopping.store.tabkit.ITabKitComponentFactory
        public final TabKitTabFragment createTab(C603390Neo tab, boolean z, TabKitAbilityConfig config) {
            boolean z2;
            boolean z3;
            int iIntValue;
            int iIntValue2;
            C603310Neg c603310NegLJFF;
            Integer numLIZLLL;
            String strLIZIZ;
            C598240NRr c598240NRrLIZ;
            C598240NRr c598240NRrLIZ2;
            Integer numLIZJ;
            Intrinsics.checkNotNullParameter(tab, "tab");
            Intrinsics.checkNotNullParameter(config, "config");
            C603310Neg c603310NegLJFF2 = tab.LJFF();
            boolean zBooleanValue = false;
            if (c603310NegLJFF2 != null && (numLIZJ = c603310NegLJFF2.LIZJ()) != null && numLIZJ.intValue() == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                C0NLA c0nla = new C0NLA();
                Bundle bundle = new Bundle();
                bundle.putSerializable("tab_id", tab.LJIILIIL());
                C603310Neg c603310NegLJFF3 = tab.LJFF();
                String strLIZ = null;
                if (c603310NegLJFF3 != null && (c598240NRrLIZ2 = c603310NegLJFF3.LIZ()) != null) {
                    strLIZIZ = c598240NRrLIZ2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                bundle.putSerializable("tab_api_url", strLIZIZ);
                C603310Neg c603310NegLJFF4 = tab.LJFF();
                if (c603310NegLJFF4 != null && (c598240NRrLIZ = c603310NegLJFF4.LIZ()) != null) {
                    strLIZ = c598240NRrLIZ.LIZ();
                }
                bundle.putSerializable("tab_api_params", strLIZ);
                c0nla.setArguments(bundle);
                return c0nla;
            }
            if (!ECAppInfoService.INSTANCE.isSaas() && ExtensionsKt.LJIIJ(tab) && (c603310NegLJFF = tab.LJFF()) != null && (numLIZLLL = c603310NegLJFF.LIZLLL()) != null && numLIZLLL.intValue() == 1 && !config.LIZIZ("disable_anniex_container")) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                Boolean boolValueOf = Boolean.valueOf(!z);
                C603350Nek c603350Nek = new C603350Nek();
                Bundle bundle2 = new Bundle();
                Integer numLJIILIIL = tab.LJIILIIL();
                if (numLJIILIIL != null) {
                    iIntValue2 = numLJIILIIL.intValue();
                } else {
                    iIntValue2 = 0;
                }
                bundle2.putInt("tab_id", iIntValue2);
                if (boolValueOf != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                }
                bundle2.putBoolean("need_title", zBooleanValue);
                c603350Nek.setArguments(bundle2);
                c603350Nek.j = tab.LJIJJ;
                return c603350Nek;
            }
            Boolean boolValueOf2 = Boolean.valueOf(!z);
            TabKitHybridTabFragment tabKitHybridTabFragment = new TabKitHybridTabFragment();
            Bundle bundle3 = new Bundle();
            Integer numLJIILIIL2 = tab.LJIILIIL();
            if (numLJIILIIL2 != null) {
                iIntValue = numLJIILIIL2.intValue();
            } else {
                iIntValue = 0;
            }
            bundle3.putInt("tab_id", iIntValue);
            if (boolValueOf2 != null) {
                zBooleanValue = boolValueOf2.booleanValue();
            }
            bundle3.putBoolean("need_title", zBooleanValue);
            tabKitHybridTabFragment.setArguments(bundle3);
            tabKitHybridTabFragment.l = tab.LJIJJ;
            return tabKitHybridTabFragment;
        }
    };
    public final SparseArray<TabKitTabFragment> I = new SparseArray<>();

    /* renamed from: J, reason: collision with root package name */
    public final HashMap<String, ArrayList<C596470NKw>> f1874J = new HashMap<>();
    public final ArrayList<C0BG7> K = new ArrayList<>();
    public final ConcurrentHashMap<Integer, C603900Nfd> N = new ConcurrentHashMap<>();

    public final TabKitAbilityConfig cl1() {
        TabKitAbilityConfig tabKitAbilityConfig = this.B;
        if (tabKitAbilityConfig != null) {
            return tabKitAbilityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("abilityConfig");
        return null;
    }

    public final TabKitRouterParams hl1() {
        TabKitRouterParams tabKitRouterParams = this.e;
        if (tabKitRouterParams != null) {
            return tabKitRouterParams;
        }
        Intrinsics.throwUninitializedPropertyAccessException("routerParams");
        return null;
    }

    public final C603390Neo dl1() {
        C603390Neo c603390NeoEl1 = el1();
        boolean z = false;
        if (c603390NeoEl1 != null && c603390NeoEl1.LJIILLIIL == null) {
            z = true;
        }
        C603390Neo c603390NeoEl12 = el1();
        if (!z) {
            if (c603390NeoEl12 != null) {
                return c603390NeoEl12.LJIILLIIL;
            }
            return null;
        }
        return c603390NeoEl12;
    }

    public final Integer fl1() {
        C603490Ney value = this.b.getValue();
        if (value != null) {
            return value.LIZ();
        }
        return null;
    }

    public final List<C603390Neo> gl1() {
        List<C603390Neo> listLJIIIZ;
        C603490Ney value = this.b.getValue();
        if (value == null || (listLJIIIZ = value.LJIIIZ()) == null) {
            return new ArrayList();
        }
        return listLJIIIZ;
    }

    public final boolean isFullScreen() {
        Integer value = this.a.getValue();
        if (value != null && value.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final C603390Neo el1() {
        List<C603390Neo> listLJIIL;
        C603390Neo c603390Neo;
        C603390Neo c603390NeoIl1 = il1(fl1());
        if (c603390NeoIl1 == null) {
            C603390Neo c603390Neo2 = (C603390Neo) CollectionsKt___CollectionsKt.firstOrNull((List) gl1());
            if (c603390Neo2 == null || (listLJIIL = c603390Neo2.LJIIL()) == null || (c603390Neo = (C603390Neo) CollectionsKt___CollectionsKt.getOrNull(listLJIIL, 0)) == null) {
                return (C603390Neo) CollectionsKt___CollectionsKt.firstOrNull((List) gl1());
            }
            return c603390Neo;
        }
        return c603390NeoIl1;
    }

    public final C603990Nfm jl1() {
        String string;
        C603490Ney value;
        Map<String, C603990Nfm> mapLJIIIIZZ;
        Integer numFl1 = fl1();
        if (numFl1 == null || (string = numFl1.toString()) == null || (value = this.b.getValue()) == null || (mapLJIIIIZZ = value.LJIIIIZZ()) == null) {
            return null;
        }
        return mapLJIIIIZZ.get(string);
    }

    public final void nl1() {
        if (C337620D5h.LIZJ(hl1().getAnchorUrl()) && Intrinsics.areEqual(this.A.getValue(), Boolean.FALSE)) {
            this.A.setValue(Boolean.TRUE);
        }
    }

    public final void Yk1(C0BG7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.K.add(listener);
    }

    public final String Zk1(String str) {
        if (str == null) {
            return null;
        }
        return C603890Nfc.LIZ(str, hl1(), false);
    }

    public final C603900Nfd ll1(Integer num) {
        C603900Nfd c603900NfdPutIfAbsent;
        if (num != null) {
            num.intValue();
            ConcurrentHashMap<Integer, C603900Nfd> concurrentHashMap = this.N;
            C603900Nfd c603900Nfd = concurrentHashMap.get(num);
            if (c603900Nfd == null && (c603900NfdPutIfAbsent = concurrentHashMap.putIfAbsent(num, (c603900Nfd = new C603900Nfd()))) != null) {
                c603900Nfd = c603900NfdPutIfAbsent;
            }
            return c603900Nfd;
        }
        return null;
    }

    public final boolean ml1(Integer num) {
        Boolean boolValueOf;
        C603390Neo c603390NeoIl1 = il1(num);
        if (c603390NeoIl1 == null) {
            return false;
        }
        TabKitTabFragment tabKitTabFragmentKl1 = kl1(c603390NeoIl1, false);
        if (tabKitTabFragmentKl1 != null) {
            boolValueOf = Boolean.valueOf(tabKitTabFragmentKl1.e);
        } else {
            boolValueOf = null;
        }
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    public final C603390Neo il1(Integer num) {
        List<C603390Neo> listLJIIIZ;
        C603490Ney value = this.b.getValue();
        if (value != null && (listLJIIIZ = value.LJIIIZ()) != null) {
            for (C603390Neo c603390Neo : listLJIIIZ) {
                if (Intrinsics.areEqual(c603390Neo.LJIILIIL(), num)) {
                    return c603390Neo;
                }
                List<C603390Neo> listLJIIL = c603390Neo.LJIIL();
                if (listLJIIL != null) {
                    for (C603390Neo c603390Neo2 : listLJIIL) {
                        if (Intrinsics.areEqual(c603390Neo2.LJIILIIL(), num)) {
                            return c603390Neo2;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void ol1(C603490Ney tabsResponse) {
        Intrinsics.checkNotNullParameter(tabsResponse, "tabsResponse");
        try {
            Map<String, String> mapLJ = tabsResponse.LJ();
            if (mapLJ != null) {
                this.i.getExtraParams().putAll(mapLJ);
            }
            if (!tabsResponse.LJIIL) {
                TabKitModelHelper.LJI(tabsResponse, this);
            }
            this.h.setValue(1);
            bl1(tabsResponse);
            this.b.setValue(tabsResponse);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.tab38", "setabkid", "java/lang/Exception", ProfileManager.VERSION);
            ECLogService.INSTANCE.tag("ECTabKitDebug").i("setTabKitData error " + e);
            StackTraceElement[] stackTrace = e.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            for (StackTraceElement stackTraceElement : stackTrace) {
                ECLogService.INSTANCE.tag("ECTabKitDebug").i(String.valueOf(stackTraceElement));
            }
        }
    }

    public final void bl1(C603490Ney c603490Ney) {
        List<C603390Neo> listLJIIIZ;
        int size = this.I.size();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.I.keyAt(i);
            C603390Neo c603390NeoIl1 = il1(Integer.valueOf(this.I.get(iKeyAt).wV()));
            if (c603390NeoIl1 != null && (listLJIIIZ = c603490Ney.LJIIIZ()) != null) {
                for (C603390Neo c603390Neo : listLJIIIZ) {
                    if (!al1(c603390Neo, c603390NeoIl1)) {
                        arrayList.add(Integer.valueOf(iKeyAt));
                    }
                    List<C603390Neo> listLJIIL = c603390Neo.LJIIL();
                    if (listLJIIL != null) {
                        Iterator<T> it = listLJIIL.iterator();
                        while (it.hasNext()) {
                            if (!al1((C603390Neo) it.next(), c603390NeoIl1)) {
                                arrayList.add(Integer.valueOf(iKeyAt));
                            }
                        }
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.I.remove(((Number) it2.next()).intValue());
        }
    }

    public final TabKitTabFragment kl1(C603390Neo tab, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Integer numLJIILIIL = tab.LJIILIIL();
        TabKitTabFragment tabKitTabFragmentCreateTab = null;
        if (numLJIILIIL == null) {
            return null;
        }
        TabKitTabFragment tabKitTabFragment = this.I.get(numLJIILIIL.intValue());
        if (tabKitTabFragment == null) {
            if (z) {
                int iIntValue = 0;
                if (tab.LJIILLIIL != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tabKitTabFragmentCreateTab = this.G.createTab(tab, z2, cl1());
                SparseArray<TabKitTabFragment> sparseArray = this.I;
                Integer numLJIILIIL2 = tab.LJIILIIL();
                if (numLJIILIIL2 != null) {
                    iIntValue = numLJIILIIL2.intValue();
                }
                sparseArray.put(iIntValue, tabKitTabFragmentCreateTab);
            }
            return tabKitTabFragmentCreateTab;
        }
        return tabKitTabFragment;
    }

    public static boolean al1(C603390Neo c603390Neo, C603390Neo c603390Neo2) {
        Uri uri;
        Uri uri2;
        String path;
        String path2;
        Integer numLIZJ;
        String path3;
        String path4;
        Integer numLIZJ2;
        Integer numLIZJ3;
        Integer numLIZLLL;
        String strLIZIZ;
        String strLIZIZ2;
        if (Intrinsics.areEqual(c603390Neo.LJIILIIL(), c603390Neo2.LJIILIIL())) {
            C603310Neg c603310NegLJFF = c603390Neo.LJFF();
            Integer numLIZJ4 = null;
            if (c603310NegLJFF != null && (strLIZIZ2 = c603310NegLJFF.LIZIZ()) != null) {
                uri = Uri.parse(strLIZIZ2);
            } else {
                uri = null;
            }
            C603310Neg c603310NegLJFF2 = c603390Neo2.LJFF();
            if (c603310NegLJFF2 != null && (strLIZIZ = c603310NegLJFF2.LIZIZ()) != null) {
                uri2 = Uri.parse(strLIZIZ);
            } else {
                uri2 = null;
            }
            Object shopSetting = Boolean.FALSE;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("tabkit_check_tab_valid_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("tabkit_check_tab_valid_opt", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("tabkit_check_tab_valid_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ab.tab43", "getTABKIT_CHECK_TAB_VALID_OPT", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (((Boolean) shopSetting).booleanValue()) {
                if (uri != null) {
                    path3 = uri.getPath();
                } else {
                    path3 = null;
                }
                if (uri2 != null) {
                    path4 = uri2.getPath();
                } else {
                    path4 = null;
                }
                if (Intrinsics.areEqual(path3, path4)) {
                    C603310Neg c603310NegLJFF3 = c603390Neo.LJFF();
                    if (c603310NegLJFF3 != null) {
                        numLIZJ2 = c603310NegLJFF3.LIZJ();
                    } else {
                        numLIZJ2 = null;
                    }
                    C603310Neg c603310NegLJFF4 = c603390Neo2.LJFF();
                    if (c603310NegLJFF4 != null) {
                        numLIZJ3 = c603310NegLJFF4.LIZJ();
                    } else {
                        numLIZJ3 = null;
                    }
                    if (Intrinsics.areEqual(numLIZJ2, numLIZJ3)) {
                        C603310Neg c603310NegLJFF5 = c603390Neo.LJFF();
                        if (c603310NegLJFF5 != null) {
                            numLIZLLL = c603310NegLJFF5.LIZLLL();
                        } else {
                            numLIZLLL = null;
                        }
                        C603310Neg c603310NegLJFF6 = c603390Neo2.LJFF();
                        if (c603310NegLJFF6 != null) {
                            numLIZJ4 = c603310NegLJFF6.LIZLLL();
                        }
                        if (Intrinsics.areEqual(numLIZLLL, numLIZJ4)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            if (uri != null) {
                path = uri.getPath();
            } else {
                path = null;
            }
            if (uri2 != null) {
                path2 = uri2.getPath();
            } else {
                path2 = null;
            }
            if (Intrinsics.areEqual(path, path2)) {
                C603310Neg c603310NegLJFF7 = c603390Neo.LJFF();
                if (c603310NegLJFF7 != null) {
                    numLIZJ = c603310NegLJFF7.LIZJ();
                } else {
                    numLIZJ = null;
                }
                C603310Neg c603310NegLJFF8 = c603390Neo2.LJFF();
                if (c603310NegLJFF8 != null) {
                    numLIZJ4 = c603310NegLJFF8.LIZJ();
                }
                if (Intrinsics.areEqual(numLIZJ, numLIZJ4)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}

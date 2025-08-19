package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.marketing.sdk.api.ECMarketingSDK;
import com.bytedance.android.marketing.sdk.api.IMarketingServiceV2;
import com.bytedance.android.shopping.api.AppLifecycleObserver;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.shopping.store.tabkit.TabKitTabFragment;
import com.bytedance.android.shopping.store.tabkit.anniex.component.TabHybridComponent;
import com.bytedance.android.shopping.store.tabkit.brandmall.TabkitPrefetch;
import com.bytedance.android.shopping.store.tabkit.container.TabKitDialogFragment;
import com.bytedance.android.shopping.store.tabkit.debug.TabKitDebugger;
import com.bytedance.android.shopping.store.tabkit.monitor.TabKitAppMonitor;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitSwitchTabPref;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.android.shopping.store.tabkit.ssr.SSRModel;
import com.bytedance.android.shopping.store.tabkit.ssr.interfaces.ISSRFetchCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0Nek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603350Nek extends TabKitTabFragment {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1877m = 0;
    public TabHybridComponent f;
    public C603340Nej g;
    public C603620NfB h;
    public boolean j;
    public boolean k = true;
    public boolean l;

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/tabkit/anniex/TabKitAnnieXTabFragment";
    }

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TabKitAnnieXTabFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        C603390Neo c603390Neo;
        super.onPause();
        C598070NRa value = uH().k.getValue();
        if (value != null) {
            c603390Neo = value.LIZ;
        } else {
            c603390Neo = null;
        }
        if (Intrinsics.areEqual(c603390Neo, vV()) && !Intrinsics.areEqual(uH().A.getValue(), Boolean.FALSE)) {
            CV(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        C603390Neo c603390Neo;
        super.onResume();
        C598070NRa value = uH().k.getValue();
        if (value != null) {
            c603390Neo = value.LIZ;
        } else {
            c603390Neo = null;
        }
        if (Intrinsics.areEqual(c603390Neo, vV())) {
            CV(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v70, types: [X.0Nex] */
    public final void BV() {
        C603390Neo c603390NeoVV;
        Context context;
        C603310Neg c603310NegLJFF;
        String strLIZIZ;
        boolean z;
        boolean z2;
        HashMap<String, String> paramsMap;
        Integer numLJIILIIL;
        Map<String, Object> mapLIZLLL;
        Object obj;
        Fragment parentFragment;
        Lifecycle lifecycle;
        ComponentActivity componentActivity;
        C595690NHw c595690NHwLIZ;
        ViewGroup frameLayout;
        String str;
        boolean z3;
        FrameLayout titleContainer;
        C604470NgY c604470NgYRemove;
        String str2;
        Unit unit;
        C603290Nee c603290Nee;
        C603290Nee c603290Nee2;
        Integer numLIZLLL;
        IECAnnieXHostService eCAnnieXHostService;
        IECAnnieXHostService eCAnnieXHostService2;
        Map<String, Object> mapLIZLLL2;
        int iIntValue;
        Integer intOrNull;
        String queryParameter;
        if (this.f != null) {
            return;
        }
        final TabHybridComponent tabHybridComponent = new TabHybridComponent(this);
        TabKitDebugger.LJI(tabHybridComponent.LIZ.getContext());
        if (tabHybridComponent.LIZIZ == null && (c603390NeoVV = tabHybridComponent.LIZ.vV()) != null && (context = tabHybridComponent.LIZ.getContext()) != null && (c603310NegLJFF = c603390NeoVV.LJFF()) != null && (strLIZIZ = c603310NegLJFF.LIZIZ()) != null && ExtensionsKt.LJIIJ(c603390NeoVV)) {
            C603620NfB c603620NfB = tabHybridComponent.LIZ.h;
            if (c603620NfB != null) {
                c603620NfB.LIZJ("t_tab_container_init_start", null);
            }
            C603290Nee c603290Nee3 = tabHybridComponent.LJ().D;
            if (c603290Nee3 != null) {
                c603290Nee3.LJI(tabHybridComponent.LIZ.wV(), tabHybridComponent.LIZ.j);
            }
            Integer numLJIILIIL2 = c603390NeoVV.LJIILIIL();
            if (numLJIILIIL2 != null) {
                int iIntValue2 = numLJIILIIL2.intValue();
                SparseArray<Long> sparseArray = C0NKU.LIZIZ;
                if (sparseArray.get(iIntValue2) == null) {
                    sparseArray.put(iIntValue2, Long.valueOf(System.currentTimeMillis()));
                }
            }
            if (tabHybridComponent.LJ().cl1().LIZIZ("na_prefetch_opt")) {
                Map<String, Long> map = TabkitPrefetch.LIZ;
                TabkitPrefetch.LIZLLL(tabHybridComponent.LJ().hl1().getBizTag());
            }
            boolean zLIZIZ = tabHybridComponent.LJ().cl1().LIZIZ("na_prefetch_thread_opt");
            boolean zLIZIZ2 = tabHybridComponent.LJ().cl1().LIZIZ("na_prefetch_sync_update");
            try {
                Uri uri = Uri.parse(strLIZIZ);
                Uri.Builder builderBuildUpon = uri.buildUpon();
                if (zLIZIZ2 && ((queryParameter = uri.getQueryParameter("na_prefetch_sync_update")) == null || StringsKt__StringsKt.isBlank(queryParameter))) {
                    builderBuildUpon.appendQueryParameter("na_prefetch_sync_update", ProfileManager.VERSION);
                }
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                strLIZIZ = string;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ann1.com3.tab12", "app", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            boolean zLIZ = C603400Nep.LIZ(strLIZIZ);
            tabHybridComponent.LJ = zLIZ;
            Map<String, Long> map2 = TabkitPrefetch.LIZ;
            if (!zLIZIZ2 && !zLIZ) {
                z = false;
            } else {
                z = true;
            }
            String url = TabkitPrefetch.LIZ(strLIZIZ, null, null, true, zLIZIZ, z).LIZ;
            Intrinsics.checkNotNullParameter(url, "url");
            try {
                Uri uri2 = Uri.parse(url);
                C603880Nfb c603880Nfb = new C603880Nfb();
                c603880Nfb.LIZ = Intrinsics.areEqual(uri2.getQueryParameter("na_prefetch_sync_update"), ProfileManager.VERSION);
                c603880Nfb.LIZJ = uri2.getQueryParameter("ec_request_id");
                c603880Nfb.LIZLLL = uri2.getQueryParameter("ec_prefetch_api_key");
                c603880Nfb.LIZIZ = uri2.getQueryParameter("ec_prefetch_bff_flag");
                c603880Nfb.LJ = uri2.getBooleanQueryParameter("tabkit_bridge_v2", false);
                c603880Nfb.LJFF = uri2.getQueryParameter("ec_ssr_request_id");
                String queryParameter2 = uri2.getQueryParameter("na_prefetch_strategy");
                if (queryParameter2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter2)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                c603880Nfb.LJI = iIntValue;
                tabHybridComponent.LIZJ = c603880Nfb;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.tab1.ann1.mo.sch30", "c", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            if (tabHybridComponent.LIZJ.LIZ || tabHybridComponent.LJ) {
                if (C603400Nep.LIZIZ(url) > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tabHybridComponent.LIZLLL = z2;
            }
            HashMap map3 = new HashMap();
            TabKitRouterParams tabKitRouterParamsHl1 = tabHybridComponent.LJ().hl1();
            if (tabKitRouterParamsHl1 != null) {
                paramsMap = tabKitRouterParamsHl1.getParamsMap();
            } else {
                paramsMap = null;
            }
            if (!(paramsMap instanceof Map)) {
                paramsMap = null;
            }
            JSONObject jSONObject = new JSONObject(paramsMap);
            int i = !tabHybridComponent.LJ().v ? 1 : 0;
            HashMap map4 = new HashMap();
            map4.put("frame_data", GsonProtectorUtils.toJson(new Gson(), tabHybridComponent.LJ().b.getValue()));
            map4.put("tab_data", GsonProtectorUtils.toJson(new Gson(), tabHybridComponent.LIZ.vV()));
            map4.put("router_params", jSONObject);
            map4.put("screen_state", tabHybridComponent.LJ().a.getValue());
            map4.put("monitor_enter_type", Integer.valueOf(i ^ 1));
            if (i != 0) {
                map4.put("monitor_page_begin_time", C0NKU.LIZ);
                tabHybridComponent.LJ().v = true;
            }
            C603390Neo c603390NeoVV2 = tabHybridComponent.LIZ.vV();
            if (c603390NeoVV2 != null) {
                numLJIILIIL = c603390NeoVV2.LJIILIIL();
            } else {
                numLJIILIIL = null;
            }
            map4.put("monitor_tab_begin_time", C0NKU.LIZ(numLJIILIIL));
            map3.put("meta_info", map4);
            if (tabHybridComponent.LJ) {
                C603880Nfb c603880Nfb2 = tabHybridComponent.LIZJ;
                String str3 = c603880Nfb2.LIZJ;
                String str4 = c603880Nfb2.LIZLLL;
                NativePrefetchUtil.INSTANCE.getClass();
                String strLIZLLL = NativePrefetchUtil.LIZLLL(str3, str4);
                if (strLIZLLL != null && (mapLIZLLL2 = C620302Ni.LIZLLL(strLIZLLL)) != null) {
                    tabHybridComponent.LJII();
                    map3.put("na_prefetch_inject_raw", mapLIZLLL2);
                    map3.put("na_prefetch_inject_info", tabHybridComponent.LIZJ());
                    C603900Nfd c603900NfdLJFF = tabHybridComponent.LJFF();
                    if (c603900NfdLJFF != null) {
                        c603900NfdLJFF.LJ = "init_data";
                    }
                }
            } else {
                C603880Nfb c603880Nfb3 = tabHybridComponent.LIZJ;
                if (c603880Nfb3.LIZ) {
                    String str5 = c603880Nfb3.LIZJ;
                    String str6 = c603880Nfb3.LIZLLL;
                    String str7 = c603880Nfb3.LIZIZ;
                    NativePrefetchUtil.INSTANCE.getClass();
                    String strLIZLLL2 = NativePrefetchUtil.LIZLLL(str5, str6);
                    if (strLIZLLL2 != null && (mapLIZLLL = C620302Ni.LIZLLL(strLIZLLL2)) != null && str7 != null && (obj = mapLIZLLL.get(str7)) != null && Intrinsics.areEqual(obj, ProfileManager.VERSION)) {
                        tabHybridComponent.LJII();
                        map3.putAll(mapLIZLLL);
                        C603900Nfd c603900NfdLJFF2 = tabHybridComponent.LJFF();
                        if (c603900NfdLJFF2 != null) {
                            c603900NfdLJFF2.LJ = "init_data";
                        }
                    }
                }
            }
            Fragment parentFragment2 = tabHybridComponent.LIZ.getParentFragment();
            if (parentFragment2 != null) {
                parentFragment = parentFragment2.getParentFragment();
            } else {
                parentFragment = null;
            }
            if (!(parentFragment instanceof TabKitDialogFragment) || parentFragment == null || (lifecycle = parentFragment.getLifecycle()) == null) {
                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                    lifecycle = componentActivity.getLifecycle();
                } else {
                    lifecycle = null;
                }
            }
            C603620NfB c603620NfB2 = tabHybridComponent.LIZ.h;
            if (c603620NfB2 != null) {
                c603620NfB2.LIZJ("t_tab_check_env_start_time", null);
            }
            ECSdk eCSdk = ECSdk.INSTANCE;
            IECHostService iECHostService = (IECHostService) eCSdk.getService(IECHostService.class);
            if (iECHostService != null && (eCAnnieXHostService2 = iECHostService.getECAnnieXHostService()) != null) {
                eCAnnieXHostService2.LIZIZ();
            }
            C603620NfB c603620NfB3 = tabHybridComponent.LIZ.h;
            if (c603620NfB3 != null) {
                c595690NHwLIZ = null;
                c603620NfB3.LIZJ("t_tab_check_env_end_time", null);
            } else {
                c595690NHwLIZ = null;
            }
            String strLIZ = C603600Nf9.LIZ(url);
            if (strLIZ != null && (!StringsKt__StringsKt.isBlank(strLIZ)) && C603400Nep.LIZJ(C603400Nep.LIZLLL().LIZIZ(), C603400Nep.LJFF().LIZIZ(), strLIZ) > 0) {
                frameLayout = new FrameLayout(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                C603340Nej c603340Nej = tabHybridComponent.LIZ.g;
                if (c603340Nej != null) {
                    c603340Nej.addView(frameLayout);
                }
            } else {
                frameLayout = tabHybridComponent.LIZ.g;
            }
            IECHostService iECHostService2 = (IECHostService) eCSdk.getService(IECHostService.class);
            if (iECHostService2 != null && (eCAnnieXHostService = iECHostService2.getECAnnieXHostService()) != null) {
                str = url;
                c595690NHwLIZ = eCAnnieXHostService.LIZ(context, url, map3, frameLayout, lifecycle, null, null);
            } else {
                str = url;
            }
            tabHybridComponent.LIZIZ = c595690NHwLIZ;
            if (c595690NHwLIZ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createAnnieXLynxComponent return null, type:");
                C603310Neg c603310NegLJFF2 = c603390NeoVV.LJFF();
                if (c603310NegLJFF2 != null) {
                    numLIZLLL = c603310NegLJFF2.LIZLLL();
                } else {
                    numLIZLLL = null;
                }
                sb.append(numLIZLLL);
                ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
            }
            if (tabHybridComponent.LIZIZ != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            C603500Nez.LIZ(str, "lynx", z3);
            IECAnnieXComponent iECAnnieXComponent = tabHybridComponent.LIZIZ;
            if (iECAnnieXComponent != null) {
                C603620NfB c603620NfB4 = tabHybridComponent.LIZ.h;
                if (c603620NfB4 != null && (c603290Nee2 = c603620NfB4.LIZIZ().D) != null) {
                    c603290Nee2.LIZIZ(iECAnnieXComponent);
                }
                C603620NfB c603620NfB5 = tabHybridComponent.LIZ.h;
                if (c603620NfB5 != null && (c603290Nee = c603620NfB5.LIZIZ().D) != null) {
                    c603290Nee.LIZ(iECAnnieXComponent, Integer.valueOf(c603620NfB5.LIZ.wV()), c603620NfB5.LIZ.j);
                }
                LynxView lynxViewLIZ = tabHybridComponent.LIZ();
                if (lynxViewLIZ != null) {
                    lynxViewLIZ.addLynxViewClient(tabHybridComponent.LJIIIIZZ);
                }
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C01IS.LIZ(tabHybridComponent.LJ().L, "ec_marketing_page_id", linkedHashMap);
                    if (!tabHybridComponent.LJ && !tabHybridComponent.LIZJ.LIZ) {
                        C01IS.LIZ(tabHybridComponent.LIZIZ(), "_native_prefetch_result", linkedHashMap);
                    }
                    C01IS.LIZ(C603400Nep.LJ(str), "performance_sampling_rate", linkedHashMap);
                    if (tabHybridComponent.LJ) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    C01IS.LIZ(str2, "na_prefetch_sync_update", linkedHashMap);
                    LynxView lynxViewLIZ2 = tabHybridComponent.LIZ();
                    if (lynxViewLIZ2 != null) {
                        lynxViewLIZ2.updateGlobalProps(linkedHashMap);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.a.sh.sto.tab1.ann1.com3.tab12", "uglpro7", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th3));
                }
                tabHybridComponent.LJII = false;
                tabHybridComponent.LJI = str;
                String str8 = tabHybridComponent.LIZJ.LJFF;
                if (str8 != null && !StringsKt__StringsKt.isBlank(str8) && str8 != null && (c604470NgYRemove = C604480NgZ.LIZ.remove(str8)) != 0) {
                    if (tabHybridComponent.LJFF.getAndSet(2) != 2) {
                        c604470NgYRemove.LIZLLL(new ISSRFetchCallback() { // from class: X.0Nex
                            @Override // com.bytedance.android.shopping.store.tabkit.ssr.interfaces.ISSRFetchCallback
                            public final void onSSRRender(SSRModel model) {
                                Intrinsics.checkNotNullParameter(model, "model");
                                if (tabHybridComponent.LJFF.get() == 1) {
                                    return;
                                }
                                IECAnnieXComponent iECAnnieXComponent2 = tabHybridComponent.LIZIZ;
                                if (iECAnnieXComponent2 != null) {
                                    iECAnnieXComponent2.LIZIZ(model.getSsrData(), tabHybridComponent.LJIIIZ);
                                }
                                TabHybridComponent tabHybridComponent2 = tabHybridComponent;
                                String str9 = tabHybridComponent2.LJI;
                                String type = tabHybridComponent2.LIZLLL();
                                boolean z4 = tabHybridComponent.LJII;
                                Intrinsics.checkNotNullParameter(type, "type");
                                C603500Nez.LIZJ(str9, type, "ssr_render", z4);
                            }

                            @Override // com.bytedance.android.shopping.store.tabkit.ssr.interfaces.ISSRFetchCallback
                            public final void onFailed(SSRModel model) {
                                LinkedHashMap linkedHashMap2;
                                String string2;
                                String string3;
                                Intrinsics.checkNotNullParameter(model, "model");
                                TabHybridComponent tabHybridComponent2 = tabHybridComponent;
                                if (C603570Nf6.LIZIZ(model)) {
                                    linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("ssr_downgrade", ProfileManager.VERSION);
                                    Integer errorCode = model.getErrorCode();
                                    String str9 = "";
                                    if (errorCode == null || (string2 = errorCode.toString()) == null) {
                                        string2 = "";
                                    }
                                    linkedHashMap2.put("ssr_error_code", string2);
                                    String errorMsg = model.getErrorMsg();
                                    if (errorMsg == null) {
                                        errorMsg = "unknown error";
                                    }
                                    linkedHashMap2.put("ssr_error_message", errorMsg);
                                    Integer errorNetCode = model.getErrorNetCode();
                                    if (errorNetCode != null && (string3 = errorNetCode.toString()) != null) {
                                        str9 = string3;
                                    }
                                    linkedHashMap2.put("ssr_sub_error_code", str9);
                                } else {
                                    linkedHashMap2 = null;
                                }
                                tabHybridComponent2.LJI(linkedHashMap2);
                            }

                            @Override // com.bytedance.android.shopping.store.tabkit.ssr.interfaces.ISSRFetchCallback
                            public final void onSSRHydrate(SSRModel model) {
                                IECAnnieXComponent iECAnnieXComponent2;
                                TabkitFramePref tabkitFramePrefLIZ;
                                Intrinsics.checkNotNullParameter(model, "model");
                                C603620NfB c603620NfB6 = tabHybridComponent.LIZ.h;
                                if (c603620NfB6 != null) {
                                    Map<String, Long> timingData = model.getTimingData();
                                    if (c603620NfB6.LIZ.j) {
                                        C603290Nee c603290Nee4 = c603620NfB6.LIZIZ().D;
                                        if (c603290Nee4 != null) {
                                            tabkitFramePrefLIZ = c603290Nee4.LIZIZ;
                                        } else {
                                            tabkitFramePrefLIZ = null;
                                        }
                                    } else {
                                        tabkitFramePrefLIZ = c603620NfB6.LIZ();
                                    }
                                    if (timingData != null) {
                                        for (Map.Entry<String, Long> entry : timingData.entrySet()) {
                                            if (tabkitFramePrefLIZ != null) {
                                                tabkitFramePrefLIZ.recordTime(entry.getKey(), entry.getValue());
                                            }
                                        }
                                    }
                                }
                                if (tabHybridComponent.LJFF.get() != 1 && (iECAnnieXComponent2 = tabHybridComponent.LIZIZ) != null) {
                                    iECAnnieXComponent2.LIZJ(model.getHydrateData(), model.getHydrateUrl(), model.getHydrateBytes());
                                }
                            }
                        });
                        String str9 = tabHybridComponent.LJI;
                        String type = tabHybridComponent.LIZLLL();
                        boolean z4 = tabHybridComponent.LJII;
                        Intrinsics.checkNotNullParameter(type, "type");
                        C603500Nez.LIZJ(str9, type, "load_start", z4);
                    }
                } else {
                    tabHybridComponent.LJI(null);
                }
                tabHybridComponent.LJ().p.add(iECAnnieXComponent);
                ExtensionsKt.LJIILIIL(iECAnnieXComponent, tabHybridComponent.LJ().r, c603390NeoVV, tabHybridComponent.LIZJ.LJ);
            }
            C603620NfB c603620NfB6 = tabHybridComponent.LIZ.h;
            if (c603620NfB6 != null) {
                c603620NfB6.LIZJ("t_tab_container_init_end", null);
            }
            C603340Nej c603340Nej2 = tabHybridComponent.LIZ.g;
            if (c603340Nej2 != null && (titleContainer = c603340Nej2.getTitleContainer()) != null) {
                titleContainer.bringToFront();
            }
        }
        this.f = tabHybridComponent;
    }

    public final void CV(final boolean z) {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Ner
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zIsAppInBackground;
                    Object obj;
                    Object objLJIILIIL;
                    Unit unit;
                    AppLifecycleObserver appLifecycleObserver;
                    if (z && !this.isResumed()) {
                        return;
                    }
                    boolean z2 = z;
                    C603350Nek c603350Nek = this;
                    if (z2 != c603350Nek.k) {
                        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                        if (iEShoppingService != null && (appLifecycleObserver = iEShoppingService.getAppLifecycleObserver()) != null) {
                            zIsAppInBackground = appLifecycleObserver.isAppInBackground();
                        } else {
                            zIsAppInBackground = false;
                        }
                        if (c603350Nek.l == zIsAppInBackground) {
                            obj = "page";
                        } else {
                            c603350Nek.l = zIsAppInBackground;
                            obj = "app";
                        }
                        TabHybridComponent tabHybridComponent = this.f;
                        Object objCreateFailure = null;
                        if (tabHybridComponent != null) {
                            boolean z3 = z;
                            try {
                                IECAnnieXComponent iECAnnieXComponent = tabHybridComponent.LIZIZ;
                                if (iECAnnieXComponent != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.putOpt("visible", Boolean.valueOf(z3));
                                    jSONObject.putOpt("source", obj);
                                    iECAnnieXComponent.sendJsEvent("pageVisibilityChange", jSONObject);
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ann1.com3.tab12", "senpagvis1cha", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        if (!Intrinsics.areEqual(obj, "app")) {
                            C603350Nek c603350Nek2 = this;
                            boolean z4 = z;
                            String str = c603350Nek2.uH().L;
                            if (str != null) {
                                try {
                                    IMarketingServiceV2 iMarketingServiceV2LIZIZ = ECMarketingSDK.LIZIZ();
                                    if (iMarketingServiceV2LIZIZ != null) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.putOpt("visible", Integer.valueOf(z4 ? 1 : 0));
                                        jSONObject2.putOpt("source", "page");
                                        C603390Neo c603390NeoVV = c603350Nek2.vV();
                                        if (c603390NeoVV == null || (objLJIILIIL = c603390NeoVV.LJIILIIL()) == null) {
                                            objLJIILIIL = "";
                                        }
                                        jSONObject2.putOpt("tab_id", objLJIILIIL);
                                        iMarketingServiceV2LIZIZ.LIZLLL(null, "ecom.marketing.event.pageVisibilityChange", jSONObject2, null, null, str);
                                        objCreateFailure = Unit.INSTANCE;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.tab1.ann1.tab33", "nomar1vischa", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th2);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Result.m1865boximpl(objCreateFailure);
                            }
                        }
                        this.k = z;
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Integer numLJIILIIL;
        super.onCreate(bundle);
        Long l = uH().E;
        Observable<Boolean> observable = TabKitAppMonitor.LIZ;
        C603390Neo c603390NeoVV = vV();
        if (c603390NeoVV != null) {
            numLJIILIIL = c603390NeoVV.LJIILIIL();
        } else {
            numLJIILIIL = null;
        }
        TabKitAppMonitor.LIZJ(numLJIILIIL, l);
        C603620NfB c603620NfB = new C603620NfB(this);
        this.h = c603620NfB;
        TabkitSwitchTabPref tabkitSwitchTabPrefLIZ = c603620NfB.LIZ();
        if (tabkitSwitchTabPrefLIZ != null) {
            tabkitSwitchTabPrefLIZ.recordTime("t_tab_init", null);
        }
    }

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C603340Nej c603340Nej = this.g;
        if (c603340Nej != null) {
            c603340Nej.LIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        if (this.g == null) {
            Intrinsics.checkNotNull(context);
            if (this.g == null) {
                Bundle arguments = getArguments();
                if (arguments != null) {
                    z = arguments.getBoolean("need_title");
                } else {
                    z = false;
                }
                C603340Nej c603340Nej = new C603340Nej(context);
                c603340Nej.setTabFragment(this);
                c603340Nej.setShowTitle(z);
                c603340Nej.LIZIZ();
                this.g = c603340Nej;
                if (this.j) {
                    BV();
                }
            }
        }
        C603340Nej c603340Nej2 = this.g;
        if (c603340Nej2 == null) {
            return new View(context);
        }
        return c603340Nej2;
    }
}

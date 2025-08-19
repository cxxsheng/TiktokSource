package X;

import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS363S0200000_14;
import Y.AOSubscribeS3S3100000_14;
import Y.AObjectS152S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.store.db.StoreDatabase;
import com.bytedance.android.ec.store.floatlayout.StoreFloatLayout;
import com.bytedance.android.ec.store.repository.vo.ContainerType;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import com.bytedance.android.marketing.sdk.api.ECMarketingSDK;
import com.bytedance.android.marketing.sdk.api.IMarketingService;
import com.bytedance.android.marketing.sdk.api.IMarketingServiceV2;
import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S4400000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NXS, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NXS extends ECShopBasePresenter implements LifecycleObserver {
    public String A;
    public View B;
    public boolean C;
    public C599670NXe D;
    public final Map<C599670NXe, Boolean> E;
    public final C0NXT F;
    public final C0NXR G;
    public final List<String> r;
    public StoreFloatLayout s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1851t;
    public FrameLayout u;
    public ECLynxCard v;
    public boolean w;
    public int x;
    public boolean y;
    public String z;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        i0().getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void registerJsb() {
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.store.create_float_lynx_container", this.F);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.store.close_store_redpack", this.G);
        this.C = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void sendPageInVisibleEvent() {
        ECLynxCard eCLynxCard = this.v;
        if (eCLynxCard != null) {
            ECLynxCard.LJII(eCLynxCard, false, "page", ECLynxCard.Companion.getPageSource("page", false, false), false, false, false, 0, false, 248);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void unregisterJsv() {
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.store.create_float_lynx_container", this.F);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.store.close_store_redpack", this.G);
        this.C = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void sendPageVisibleEvent() {
        ECLynxCard eCLynxCard = this.v;
        if (eCLynxCard != null) {
            ECLynxCard.LJII(eCLynxCard, true, "page", ECLynxCard.Companion.getPageSource("page", false, false), false, false, false, 0, false, 248);
        }
        this.C = true;
        C599670NXe c599670NXe = this.D;
        if (c599670NXe != null) {
            Y0(c599670NXe);
        }
        this.D = null;
    }

    public final void S0() {
        C599670NXe value;
        List<C0NXW> list;
        C0NXV c0nxv;
        C0NXV c0nxv2;
        boolean z;
        String time;
        Observable observableJust;
        String strLIZLLL;
        Integer numLIZJ;
        Integer numLIZJ2;
        Object next;
        Object next2;
        if (!this.f1851t && isFullScreen() && (value = d0().q.getValue()) != null && (list = value.LIZ) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C0NXW) obj).LIZ() == 1) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C0NXW c0nxw = (C0NXW) it.next();
                if (d0().f.isPreview()) {
                    M0(c0nxw);
                } else {
                    List<C0NXV> listLJFF = c0nxw.LJFF();
                    String strLIZLLL2 = null;
                    if (listLJFF != null) {
                        Iterator<T> it2 = listLJFF.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                Integer numLIZ = ((C0NXV) next2).LIZ();
                                if (numLIZ != null && numLIZ.intValue() == 0) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        c0nxv = (C0NXV) next2;
                    } else {
                        c0nxv = null;
                    }
                    List<C0NXV> listLJFF2 = c0nxw.LJFF();
                    if (listLJFF2 != null) {
                        Iterator<T> it3 = listLJFF2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                Integer numLIZ2 = ((C0NXV) next).LIZ();
                                if (numLIZ2 != null && numLIZ2.intValue() == 1) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        c0nxv2 = (C0NXV) next;
                    } else {
                        c0nxv2 = null;
                    }
                    if (c0nxv == null && c0nxv2 == null) {
                        M0(c0nxw);
                    } else {
                        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                        if (c0nxv != null && (numLIZJ2 = c0nxv.LIZJ()) != null && numLIZJ2.intValue() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            time = "all";
                        } else {
                            time = str;
                        }
                        if (c0nxv2 != null && (numLIZJ = c0nxv2.LIZJ()) != null && numLIZJ.intValue() == 0) {
                            str = "all";
                        }
                        if (c0nxv != null) {
                            strLIZLLL2 = c0nxv.LIZLLL();
                        }
                        String str2 = "store";
                        if (strLIZLLL2 == null) {
                            strLIZLLL2 = "store";
                        }
                        if (c0nxv2 != null && (strLIZLLL = c0nxv2.LIZLLL()) != null) {
                            str2 = strLIZLLL;
                        }
                        String componentName = c0nxw.LJ();
                        String userId = ECUserService.INSTANCE.getCurrentSecUserId();
                        Intrinsics.checkNotNull(time);
                        Intrinsics.checkNotNullParameter(componentName, "componentName");
                        Intrinsics.checkNotNullParameter(userId, "userId");
                        Intrinsics.checkNotNullParameter(time, "time");
                        StoreDatabase storeDatabaseLIZ = C614560Nwp.LIZ.LIZ();
                        if (storeDatabaseLIZ != null) {
                            observableJust = Observable.create(new AOSubscribeS3S3100000_14(storeDatabaseLIZ, componentName, userId, time, 2));
                            Intrinsics.checkNotNullExpressionValue(observableJust, "create(...)");
                        } else {
                            observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
                            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                        }
                        Disposable disposableSubscribe = SchedulerUtilKt.io2main(observableJust).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS2S4400000_14(this, strLIZLLL2, str2, c0nxv, c0nxv2, c0nxw, time, str, 1), 55));
                        ECStoreViewModel eCStoreViewModelD0 = d0();
                        Intrinsics.checkNotNull(disposableSubscribe);
                        eCStoreViewModelD0.add(disposableSubscribe);
                    }
                }
                this.f1851t = true;
            }
        }
    }

    public final void U0() throws JSONException {
        Map<String, String> map;
        String str;
        int i;
        String strLJ;
        List<C0NXW> list;
        C599670NXe value = d0().q.getValue();
        if (value != null && (list = value.LIZ) != null) {
            this.w = list.isEmpty();
        }
        C599670NXe value2 = d0().q.getValue();
        if (value2 != null && (map = value2.LIZJ) != null && (str = map.get("aweme_lite_gold_coin")) != null) {
            FrameLayout frameLayout = new FrameLayout(getQContext().context());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (GeckoGlobalManager.inst().getGlobalConfig().getEnv() == GeckoGlobalConfig.ENVType.PROD) {
                i = 1;
            } else {
                i = 0;
            }
            linkedHashMap.put("gecko_env_online", Integer.valueOf(i));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("store_type", "shop");
            jSONObject.put("author_id", d0().f.getStoreAccountParam().getUserId());
            jSONObject.put("shop_id", d0().f.getShopId());
            jSONObject.put("follow_status", d0().f.getFollowStatus());
            Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
            if (activityFindActivity != null) {
                strLJ = C0NYP.LJ(activityFindActivity);
            } else {
                strLJ = null;
            }
            jSONObject.put("entrance_info", strLJ);
            String string = Uri.parse(str).buildUpon().appendQueryParameter("event_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FrameLayout frameLayout2 = this.u;
            if (frameLayout2 != null) {
                frameLayout2.addView(frameLayout);
                this.v = new ECLynxCard();
                ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(getQContext().context(), string, frameLayout);
                builder.addConsumerBehavior(CommonUtilKt.behaviorBySchema(str));
                builder.ecGlobalProps(linkedHashMap);
                builder.rootGlobalProps(null);
                builder.lifecycle(new IECLynxCardLifeCycle() { // from class: X.0NKx
                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onRealSuccess() {
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onDestroy() {
                        IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onFirstScreen() {
                        IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onLoadStart() {
                        IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onRuntimeReady() {
                        IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onLoadSuccess() {
                        ECLynxCard eCLynxCard;
                        IECLynxCardLifeCycle.DefaultImpls.onLoadSuccess(this);
                        C598120NRf c598120NRf = this.a.d0().W;
                        if (c598120NRf != null && c598120NRf.LIZLLL == TabEnum.PRODUCT_TAB.getType() && (eCLynxCard = this.a.v) != null) {
                            eCLynxCard.sendEventByMap("set_coin_pendant_visible", MapsKt__MapsKt.mapOf(TuplesKt.to("visible", Boolean.TRUE), TuplesKt.to("popup", Boolean.valueOf(this.a.w))));
                        }
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void createViewDuration(long j) {
                        IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onCreateKitViewEnd(long j) {
                        IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onPreCreateView(boolean z) {
                        IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onReceivedError(LynxServiceError lynxServiceError) {
                        IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onTimingSetup(Map<String, ? extends Object> map2) {
                        IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map2);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                        IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                        IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void useCache(String str2) {
                        IECLynxCardLifeCycle.DefaultImpls.useCache(this, str2);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onTransDataTime(long j, long j2) {
                        IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onLoadFailed(ECLynxCardErrorType eCLynxCardErrorType, Integer num, String str2) {
                        IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, eCLynxCardErrorType, num, str2);
                    }
                });
                builder.timeoutThreshold(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                builder.ecLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                builder.sceneID(d0().D4);
                ECLynxCard eCLynxCard = this.v;
                if (eCLynxCard != null) {
                    eCLynxCard.load(builder.build());
                }
            }
        }
    }

    public final void a1(String str) {
        IMarketingServiceV2 iMarketingServiceV2LIZIZ;
        String str2 = this.z;
        if (str2 != null && (iMarketingServiceV2LIZIZ = ECMarketingSDK.LIZIZ()) != null) {
            iMarketingServiceV2LIZIZ.LIZLLL(null, str, null, null, null, str2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NXT] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0NXR] */
    public C0NXS(final Fragment fragment) {
        super(fragment);
        this.r = new ArrayList();
        this.w = true;
        this.E = new LinkedHashMap();
        this.F = new IECJsEventSubscriber() { // from class: X.0NXT
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                String strOptString;
                final String strOptString2;
                String strOptString3;
                String strOptString4;
                Intrinsics.checkNotNullParameter(params, "params");
                if (!((ArrayList) this.LIZ.r).contains(params.optString("tag"))) {
                    final JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(params.optString("module"));
                    List<String> list = this.LIZ.r;
                    String strOptString5 = params.optString("tag");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    ((ArrayList) list).add(strOptString5);
                    final Context context = this.LIZ.getQContext().context();
                    if (jSONObjectOrNull != null) {
                        strOptString = jSONObjectOrNull.optString("data");
                    } else {
                        strOptString = null;
                    }
                    final JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(strOptString);
                    if (jSONObjectOrNull != null) {
                        strOptString2 = jSONObjectOrNull.optString("name");
                    } else {
                        strOptString2 = null;
                    }
                    final int iX0 = this.LIZ.x0();
                    final Fragment fragment2 = fragment;
                    final C0NXS c0nxs = this.LIZ;
                    StoreFloatLayout storeFloatLayout = new StoreFloatLayout(fragment2, jSONObjectOrNull, c0nxs, context, jSONObjectOrNull2, strOptString2, iX0) { // from class: X.0NXY
                        public final /* synthetic */ JSONObject i;
                        public final /* synthetic */ C0NXS j;

                        @Override // X.InterfaceC599860NXx
                        public final void LIZ(JSONObject params2) {
                            Intrinsics.checkNotNullParameter(params2, "params");
                        }

                        @Override // com.bytedance.android.ec.store.floatlayout.StoreFloatLayout, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // X.InterfaceC599860NXx
                        public final void LIZIZ(JSONObject params2) {
                            String strOptString6;
                            Intrinsics.checkNotNullParameter(params2, "params");
                            JSONObject jSONObject = this.i;
                            if (jSONObject != null) {
                                strOptString6 = jSONObject.optString("name");
                            } else {
                                strOptString6 = null;
                            }
                            C599700NXh.LIZ(strOptString6);
                            ((ArrayList) this.j.r).remove(params2.optString("tag"));
                        }

                        @Override // com.bytedance.android.ec.store.floatlayout.StoreFloatLayout, android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopFloatLynxPresenter$jsShowFloatLynxLayerEventSubscriber$1$onReceiveJsEvent$1", "com_bytedance_android_shopping_store_home_presenter_ECShopFloatLynxPresenter$jsShowFloatLynxLayerEventSubscriber$1$onReceiveJsEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            DialogFragment dialogFragment;
                            this.i = jSONObjectOrNull;
                            this.j = c0nxs;
                            if (fragment2 instanceof DialogFragment) {
                                dialogFragment = (DialogFragment) fragment2;
                            } else {
                                dialogFragment = null;
                            }
                            super(context, dialogFragment, jSONObjectOrNull2, strOptString2, iX0);
                        }
                    };
                    if (jSONObjectOrNull != null) {
                        strOptString3 = jSONObjectOrNull.optString("module_url");
                    } else {
                        strOptString3 = null;
                    }
                    Pair[] pairArr = new Pair[2];
                    if (jSONObjectOrNull != null) {
                        strOptString4 = jSONObjectOrNull.optString("data");
                    } else {
                        strOptString4 = null;
                    }
                    pairArr[0] = TuplesKt.to("data", strOptString4);
                    pairArr[1] = TuplesKt.to("metaInfo", this.LIZ.d0().f.getTabMetaInfo(0, null));
                    StoreFloatLayout.LIZJ(storeFloatLayout, strOptString3, MapsKt__MapsKt.mapOf(pairArr));
                }
            }
        };
        this.G = new IECJsEventSubscriber() { // from class: X.0NXR
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (Intrinsics.areEqual(String.valueOf(params.optInt("shopId")), this.LIZ.d0().f.getShopId())) {
                    C0NXS c0nxs = this.LIZ;
                    if (c0nxs.y) {
                        c0nxs.d0().Q4 = "leave_shop_red_pack";
                        this.LIZ.d0().fl1(this.LIZ.d0().Q4);
                    }
                }
            }
        };
    }

    public final void M0(final C0NXW c0nxw) {
        final int iX0;
        final Context context = getQContext().context();
        final DialogFragment dialogFragmentB0 = b0();
        final JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(c0nxw.LIZJ());
        final String strLJ = c0nxw.LJ();
        int i = 0;
        if (c0nxw.LIZIZ()) {
            iX0 = 0;
        } else {
            iX0 = x0();
        }
        StoreFloatLayout storeFloatLayout = new StoreFloatLayout(context, dialogFragmentB0, jSONObjectOrNull, strLJ, iX0) { // from class: X.0NXZ
            @Override // com.bytedance.android.ec.store.floatlayout.StoreFloatLayout, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // X.InterfaceC599860NXx
            public final void LIZ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C599700NXh.LIZ(c0nxw.LJ());
            }

            @Override // X.InterfaceC599860NXx
            public final void LIZIZ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C599700NXh.LIZ(c0nxw.LJ());
            }

            @Override // com.bytedance.android.ec.store.floatlayout.StoreFloatLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopFloatLynxPresenter$createDefaultFloatLayout$1", "com_bytedance_android_shopping_store_home_presenter_ECShopFloatLynxPresenter$createDefaultFloatLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        StoreFloatLayout.LIZJ(storeFloatLayout, c0nxw.LIZLLL(), MapsKt__MapsKt.mapOf(TuplesKt.to("metaInfo", d0().f.getTabMetaInfo(0, null)), TuplesKt.to("data", c0nxw.LIZJ())));
        this.s = storeFloatLayout;
        if (!isFullScreen()) {
            i = 4;
        }
        storeFloatLayout.setVisibility(i);
    }

    public final void Y0(C599670NXe c599670NXe) {
        C0NXW c0nxw;
        int iLIZ;
        if (!isFullScreen()) {
            this.E.put(c599670NXe, Boolean.FALSE);
            return;
        }
        Boolean bool = (Boolean) ((LinkedHashMap) this.E).get(c599670NXe);
        if (bool != null && bool.booleanValue()) {
            return;
        }
        List<C0NXW> list = c599670NXe.LIZ;
        if (list != null) {
            c0nxw = (C0NXW) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (c0nxw != null) {
                iLIZ = c0nxw.LIZ();
            }
            String str = this.z;
            if (iLIZ != ContainerType.MARKETING_CONTAINER.getType() && str != null && str.length() > 0) {
                IMarketingServiceV2 iMarketingServiceV2LIZIZ = ECMarketingSDK.LIZIZ();
                if (iMarketingServiceV2LIZIZ != null) {
                    iMarketingServiceV2LIZIZ.LJFF(str, this.u, null, null, null, null);
                    return;
                }
                return;
            }
            b1(c0nxw, c599670NXe);
        }
        c0nxw = null;
        iLIZ = -1;
        String str2 = this.z;
        if (iLIZ != ContainerType.MARKETING_CONTAINER.getType()) {
        }
        b1(c0nxw, c599670NXe);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) throws JSONException {
        Object value;
        Object value2;
        Object value3;
        View view = getView();
        while (true) {
            if (!(view.getParent() instanceof ViewGroup)) {
                break;
            }
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            if (((View) parent).getId() == 16908290) {
                ViewParent parent2 = view.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.widget.FrameLayout");
                this.u = (FrameLayout) parent2;
                break;
            } else {
                ViewParent parent3 = view.getParent();
                Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.View");
                view = (View) parent3;
            }
        }
        String marketInfo = d0().f.getMarketInfo();
        int i = 1;
        if (marketInfo != null && marketInfo.length() > 0) {
            Fragment fragment = this.a;
            String marketInfo2 = d0().f.getMarketInfo();
            if (marketInfo2 == null) {
                marketInfo2 = "";
            }
            Map<String, Object> mapLJFF = StringExtensionsKt.LJFF(new JSONObject(marketInfo2));
            IMarketingServiceV2 iMarketingServiceV2LIZIZ = ECMarketingSDK.LIZIZ();
            String strLJ = null;
            if (iMarketingServiceV2LIZIZ != null) {
                ServiceBuilder serviceBuilder = new ServiceBuilder(null == true ? 1 : 0, fragment, i);
                Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(mapLJFF);
                Intrinsics.checkNotNullParameter(mutableMap, "<set-?>");
                serviceBuilder.LJIIL = mutableMap;
                strLJ = iMarketingServiceV2LIZIZ.LJ(serviceBuilder, null);
            }
            this.z = strLJ;
        }
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(K0(), R.id.g_q);
        d0().G.LIZIZ(i0(), new AObjectS152S0100000_14(this, 100), false);
        d0().N.LIZIZ(i0(), new AObjectS152S0100000_14(this, 102), false);
        d0().q.LIZIZ(i0(), new AObjectS152S0100000_14(this, 109), false);
        d0().k4.LIZIZ(i0(), new Observer() { // from class: X.0NXU
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws JSONException {
                int i2;
                this.a.S0();
                C0NXS c0nxs = this.a;
                Iterator it = ((LinkedHashMap) c0nxs.E).entrySet().iterator();
                while (it.hasNext()) {
                    c0nxs.Y0((C599670NXe) ((Map.Entry) it.next()).getKey());
                }
                this.a.U0();
                IMarketingService service = ECMarketingSDK.getService();
                if (service != null) {
                    service.changeComponentVisible(this.a.getQContext().context(), "shop_floating_layer", this.a.isFullScreen());
                }
                C0NXS c0nxs2 = this.a;
                StoreFloatLayout storeFloatLayout = c0nxs2.s;
                if (storeFloatLayout != null) {
                    if (c0nxs2.isFullScreen()) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    storeFloatLayout.setVisibility(i2);
                }
            }
        }, false);
        d0().p4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 126), false);
        ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_top_card", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) shopSetting;
            }
            shopSetting = ECShopABSettings.LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_top_card", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_top_card", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_top_card", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getEC_SHOP_TOP_CARD", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_top_card", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_top_card", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_top_card", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        ECShopABSettings.LIZIZ.put("ec_shop_top_card", shopSetting);
        if (((Number) shopSetting).intValue() > 0) {
            Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
            C0NRZ.LIZ().LIZ(d0().f.getLifecycleMonitorId(), TaskPriority.AFTER_FIRST_SCREEN, new ALambdaS845S0100000_14(this, 392));
        }
        d0().r.LIZIZ(i0(), new AObjectS152S0100000_14(this, 91), false);
        i0().getLifecycle().addObserver(this);
    }

    public final void Z0(String str, boolean z) {
        IMarketingServiceV2 iMarketingServiceV2LIZIZ;
        int i;
        String str2 = this.z;
        if (str2 != null && (iMarketingServiceV2LIZIZ = ECMarketingSDK.LIZIZ()) != null) {
            JsonObject jsonObject = new JsonObject();
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jsonObject.addProperty("visible", Integer.valueOf(i));
            jsonObject.addProperty("source", "top_tab");
            jsonObject.addProperty("tab_id", str);
            iMarketingServiceV2LIZIZ.LIZLLL(null, "ecom.marketing.event.pageVisibilityChange", jsonObject, null, null, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b1(C0NXW c0nxw, C599670NXe c599670NXe) {
        String strLIZJ;
        boolean z;
        int i;
        int i2;
        C600760NaZ c600760NaZ;
        String strLIZ = null;
        if (c0nxw != null) {
            strLIZJ = c0nxw.LIZJ();
        } else {
            strLIZJ = null;
        }
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(strLIZJ);
        if (jSONObjectOrNull != null) {
            int iOptInt = jSONObjectOrNull.optInt("type", -1);
            String strOptString = jSONObjectOrNull.optString(MiPushMessage.KEY_CONTENT);
            if (jSONObjectOrNull.optInt("show_leave_shop_red_pack_toast", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            this.y = z;
            if (this.u == null) {
                return;
            }
            Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(d0().f.getTabMetaInfo(0, null));
            String str = d0().E4;
            if (str == null) {
                str = "";
            }
            mutableMap.put("entrance_info", str);
            mutableMap.put("btm", "a1.b6269.c56510");
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("width", -1), TuplesKt.to("bottom", Integer.valueOf((int) (x0() / Math.max(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density)))));
            if (iOptInt == 0 && C337620D5h.LIZJ(strOptString)) {
                this.A = "shop_homepage_banner_v2";
                FrameLayout frameLayout = this.u;
                if (frameLayout != null) {
                    IMarketingServiceV2 iMarketingServiceV2LIZIZ = ECMarketingSDK.LIZIZ();
                    if (iMarketingServiceV2LIZIZ != null) {
                        ServiceBuilder serviceBuilder = new ServiceBuilder(null == true ? 1 : 0, null == true ? 1 : 0, 3);
                        serviceBuilder.setPageContainer(frameLayout);
                        serviceBuilder.setPageData(strOptString);
                        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
                        int[] iArr = new int[2];
                        View view = this.B;
                        if (view != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                        }
                        float f2 = iArr[0] / f;
                        float f3 = iArr[1] / f;
                        Pair[] pairArr = new Pair[4];
                        C0NXQ value = d0().f7288m.getValue();
                        if (value != null && value.LJIIIZ != null) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        pairArr[0] = TuplesKt.to("has_high_priority_animation", Integer.valueOf(i));
                        C0NXQ value2 = d0().f7288m.getValue();
                        if (value2 != null && (c600760NaZ = value2.LJIIIZ) != null && c600760NaZ.LJI) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        pairArr[1] = TuplesKt.to("has_high_priority_guide", Integer.valueOf(i2));
                        pairArr[2] = TuplesKt.to("coupon_style", Integer.valueOf(ECShopABSettings.LIZ()));
                        pairArr[3] = TuplesKt.to("close_animation_position", MapsKt__MapsKt.mapOf(TuplesKt.to("x", Float.valueOf(f2)), TuplesKt.to("y", Float.valueOf(f3))));
                        serviceBuilder.setPageParams(MapsKt__MapsKt.mapOf(pairArr), mutableMap);
                        strLIZ = iMarketingServiceV2LIZIZ.LIZ(serviceBuilder, System.currentTimeMillis(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("shop_homepage_banner_v2", mapMapOf)), null, null);
                    }
                    this.z = strLIZ;
                    EventBusWrapper.post(new C262210A9g("shop_floating_layer", null));
                    if (c599670NXe != null) {
                        this.E.put(c599670NXe, Boolean.TRUE);
                    }
                }
            }
        }
    }

    public final Map Q0(int i, String str, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C619780OCn c619780OCn = (C619780OCn) obj;
            if (Intrinsics.areEqual(c619780OCn.LIZLLL, str) && c619780OCn.LJ == i) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(((C619780OCn) next).LIZLLL, next);
        }
        return linkedHashMap;
    }

    public static void R0(C619780OCn c619780OCn, String str, String str2, int i, String str3) {
        Observable observableJust;
        Observable observableJust2;
        if (c619780OCn != null) {
            c619780OCn.LJI++;
            StoreDatabase storeDatabaseLIZ = C614560Nwp.LIZ.LIZ();
            if (storeDatabaseLIZ != null) {
                observableJust2 = Observable.create(new AOSubscribeS363S0200000_14(storeDatabaseLIZ, c619780OCn, 10));
                Intrinsics.checkNotNullExpressionValue(observableJust2, "create(...)");
            } else {
                observableJust2 = Observable.just(-1);
                Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
            }
            SchedulerUtilKt.io2main(observableJust2).subscribe();
            return;
        }
        C619780OCn c619780OCn2 = new C619780OCn(i, str, ECUserService.INSTANCE.getCurrentSecUserId(), 0L, str2, str3, 1);
        StoreDatabase storeDatabaseLIZ2 = C614560Nwp.LIZ.LIZ();
        if (storeDatabaseLIZ2 != null) {
            observableJust = Observable.create(new AOSubscribeS363S0200000_14(storeDatabaseLIZ2, c619780OCn2, 9));
            Intrinsics.checkNotNullExpressionValue(observableJust, "create(...)");
        } else {
            observableJust = Observable.just(-1L);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        }
        SchedulerUtilKt.io2main(observableJust).subscribe();
    }
}

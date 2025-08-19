package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.utils.ToastUtils;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.lynx.jsb.CheckLoginStatusMethod;
import com.bytedance.locallife.live.lynx.jsb.RequestMethod;
import com.bytedance.locallife.live.lynx.jsb.StartShopCartAnimMethod;
import com.bytedance.locallife.live.lynx.syncjsb.CloseLiveLifeShelfMethod;
import com.bytedance.locallife.live.lynx.syncjsb.FilterTabInfoMethod;
import com.bytedance.locallife.live.lynx.syncjsb.OpenAndCloseLiveLifePopupMethod;
import com.bytedance.locallife.live.lynx.syncjsb.OpenLiveLifeGrouponPageMethod;
import com.bytedance.locallife.live.lynx.syncjsb.OpenSchemaMethod;
import com.bytedance.locallife.live.lynx.syncjsb.PostMsgMethod;
import com.bytedance.locallife.live.lynx.syncjsb.RegisterMsgCenterMethod;
import com.bytedance.locallife.live.lynx.syncjsb.ShowLocalToastMethod;
import com.bytedance.locallife.live.lynx.syncjsb.StartAnimationMethod;
import com.bytedance.locallife.live.lynx.syncjsb.TimerMethod;
import com.bytedance.locallife.live.lynx.syncjsb.UnRegisterMsgCenterMethod;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0pJV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1510980pJV {
    public final List<AbstractC1511050pJc> LIZ;
    public final TimerMethod LIZIZ;
    public final List<AbstractC1511000pJX> LIZJ;

    public final void LIZIZ() {
        TimerMethod timerMethod = this.LIZIZ;
        Iterator<T> it = timerMethod.LJI().iterator();
        while (it.hasNext()) {
            QmiHandler.removeCallbacks2(timerMethod.LJFF, (RunnableC1510900pJN) it.next());
        }
        QmiHandler.removeCallbacksAndMessages2(timerMethod.LJFF, null);
        timerMethod.LJI().clear();
    }

    public static C2321541FnJ LIZJ(HashMap map) {
        String strLJFF = C02MG.LJFF(map, "containerID");
        if (strLJFF == null) {
            strLJFF = "";
        }
        IContextProvider provider = C1509930pHo.LIZ(strLJFF).getProvider(C2321541FnJ.class);
        if (provider != null) {
            return (C2321541FnJ) provider.provideInstance();
        }
        return null;
    }

    public C1510980pJV(final String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1511050pJc[]{new AbstractC1511050pJc(uniqueKey) { // from class: X.0pJS
            @Override // X.AbstractC1511050pJc
            public final String LIZ() {
                return "log";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511050pJc
            public final void LIZLLL(HashMap<String, Object> data, Function1<? super Map<String, ? extends Object>, Unit> callback) {
                String str;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Object obj = data.get("message");
                if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                    LiveLifeSaaSUtil.LJIIIIZZ();
                    AbstractC1511050pJc.LJ(callback);
                } else {
                    AbstractC1511050pJc.LIZJ("message is null", callback);
                }
            }
        }, new AbstractC1511050pJc(uniqueKey) { // from class: X.0pJb
            public final String LIZLLL;

            @Override // X.AbstractC1511050pJc
            public final String LIZ() {
                return "sendPoiLog";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                this.LIZLLL = HostServiceUtilsKt.LJI().getUid();
            }

            @Override // X.AbstractC1511050pJc
            public final void LIZIZ(HashMap<String, Object> map, Function1<? super Map<String, ? extends Object>, Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strLJFF = C02MG.LJFF(map, "containerID");
                if (strLJFF == null) {
                    strLJFF = "";
                }
                IContextProvider provider = C1509930pHo.LIZ(strLJFF).getProvider(C2321541FnJ.class);
                if (provider != null) {
                    provider.provideInstance();
                }
                super.LIZIZ(map, callback);
            }

            @Override // X.AbstractC1511050pJc
            public final void LIZLLL(HashMap<String, Object> data, Function1<? super Map<String, ? extends Object>, Unit> callback) {
                String str;
                String str2;
                GoodsShelvesDialogFragment goodsShelvesDialogFragment;
                Map<String, Object> mapLJFF;
                HashMap map;
                String string;
                String str3;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Object obj = data.get("event");
                Object obj2 = null;
                if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Object obj3 = data.get("params");
                    if ((obj3 instanceof HashMap) && (map = (HashMap) obj3) != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            if (entry.getValue() != null) {
                                string = entry.getValue().toString();
                            } else {
                                string = null;
                            }
                            linkedHashMap.put(key, string);
                            if (Intrinsics.areEqual(entry.getKey(), "anchor_id")) {
                                if (Intrinsics.areEqual(linkedHashMap.get(entry.getKey()), this.LIZLLL)) {
                                    str3 = ProfileManager.VERSION;
                                } else {
                                    str3 = "0";
                                }
                                linkedHashMap.put("is_anchor_shelf", str3);
                            }
                        }
                    }
                    Map<String, Object> mapLIZLLL = C02MG.LIZLLL(data, "btm_params");
                    if (mapLIZLLL != null) {
                        obj2 = mapLIZLLL.get("btm");
                    }
                    if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
                        str2 = "c0.d0";
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.LIZ);
                    if (liveLocalLifeViewModelLIZ != null && (goodsShelvesDialogFragment = liveLocalLifeViewModelLIZ.G) != null && (mapLJFF = C1015650cQa.LJFF(goodsShelvesDialogFragment, str2)) != null) {
                        for (Map.Entry<String, Object> entry2 : mapLJFF.entrySet()) {
                            if (entry2.getValue() != null) {
                                linkedHashMap.put(entry2.getKey(), String.valueOf(entry2.getValue()));
                            }
                        }
                    }
                    C1015280cPz.LIZJ(str, linkedHashMap);
                    AbstractC1511050pJc.LJ(callback);
                    return;
                }
                AbstractC1511050pJc.LIZJ("event is null", callback);
            }
        }, new AbstractC1511050pJc(uniqueKey) { // from class: X.0pJG
            @Override // X.AbstractC1511050pJc
            public final String LIZ() {
                return "saveGenericKV";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511050pJc
            public final void LIZLLL(HashMap<String, Object> data, Function1<? super Map<String, ? extends Object>, Unit> callback) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strLJFF = C02MG.LJFF(data, "lynxSaveKey");
                String str = "";
                if (strLJFF == null) {
                    strLJFF = "";
                }
                if (strLJFF.length() == 0) {
                    AbstractC1511050pJc.LIZJ("key isNullOrEmpty", callback);
                }
                String strLJFF2 = C02MG.LJFF(data, "lynxSaveValue");
                if (strLJFF2 != null) {
                    str = strLJFF2;
                }
                if (str.length() == 0) {
                    AbstractC1511050pJc.LIZJ("value isNullOrEmpty", callback);
                }
                Keva.getRepo("live_local_life").storeString(strLJFF, str);
                AbstractC1511050pJc.LJ(callback);
            }
        }, new RequestMethod(uniqueKey), new AbstractC1511050pJc(uniqueKey) { // from class: X.0pJQ
            @Override // X.AbstractC1511050pJc
            public final String LIZ() {
                return "publishEvent";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511050pJc
            public final void LIZLLL(HashMap<String, Object> data, Function1<? super Map<String, ? extends Object>, Unit> callback) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    Object obj = data.get("eventName");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj;
                    String strLJFF = C02MG.LJFF(data, "params");
                    if (strLJFF == null) {
                        strLJFF = "";
                    }
                    DefaultXReadableMapImpl defaultXReadableMapImpl = new DefaultXReadableMapImpl(new JSONObject(strLJFF));
                    Object obj2 = data.get("timestamp");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Double");
                    EventCenter.enqueueEvent(new Event(str, (long) ((Double) obj2).doubleValue(), defaultXReadableMapImpl));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.l.ly.js.pub53", "hmet", "java/lang/Exception", ProfileManager.VERSION);
                    LiveLifeSaaSUtil.LJ().e("PublishEventMethod", e.getMessage(), e);
                }
                AbstractC1511050pJc.LJ(callback);
            }
        }, new StartShopCartAnimMethod(uniqueKey), new AbstractC1511050pJc(uniqueKey) { // from class: X.0pJU
            @Override // X.AbstractC1511050pJc
            public final String LIZ() {
                return "cancelShoppingCartAddAnimation";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511050pJc
            public final void LIZLLL(HashMap<String, Object> data, Function1<? super Map<String, ? extends Object>, Unit> callback) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C2321541FnJ c2321541FnJ = this.LIZJ;
                if (c2321541FnJ != null) {
                    HostServiceUtilsKt.LJJJJ().LJIILL(c2321541FnJ);
                }
            }
        }, new AbstractC1511050pJc(uniqueKey) { // from class: X.0pJT
            @Override // X.AbstractC1511050pJc
            public final String LIZ() {
                return "preloadShoppingCartImage";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511050pJc
            public final void LIZLLL(HashMap<String, Object> data, Function1<? super Map<String, ? extends Object>, Unit> callback) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C2321541FnJ c2321541FnJ = this.LIZJ;
                if (c2321541FnJ != null) {
                    Context context = c2321541FnJ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "it.context");
                    Activity activityLIZ = ContextExtKt.LIZ(context);
                    if (activityLIZ != null) {
                        HostServiceUtilsKt.LJJJJ().LJIIIIZZ(activityLIZ, data);
                    }
                }
            }
        }, new CheckLoginStatusMethod(uniqueKey)});
        TimerMethod timerMethod = new TimerMethod(uniqueKey);
        this.LIZIZ = timerMethod;
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1511000pJX[]{new OpenAndCloseLiveLifePopupMethod(uniqueKey), new OpenSchemaMethod(uniqueKey), new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJa
            public static final /* synthetic */ int LIZLLL = 0;

            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "refreshGoodsShelves";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                C1511210pJs.LIZ(this.LIZ, data);
                return AbstractC1511000pJX.LIZLLL(this, null, 3);
            }
        }, new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJW
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "getFrame";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJ(HashMap<String, Object> map) {
                if (map == null) {
                    return AbstractC1511000pJX.LIZIZ("params is null");
                }
                return LJFF(map);
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                View view;
                Intrinsics.checkNotNullParameter(data, "data");
                String strLIZLLL = C1511100pJh.LIZLLL(data, "containerID");
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                IContextProvider provider = C1509930pHo.LIZ(strLIZLLL).getProvider(C2321541FnJ.class);
                if (provider != null) {
                    view = (View) provider.provideInstance();
                } else {
                    view = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (view == null) {
                    return AbstractC1511000pJX.LIZIZ("get view fail");
                }
                int[] iArr = {0, 0};
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                linkedHashMap.put("x", Integer.valueOf(C2321321Fmx.LJFF(iArr[0])));
                linkedHashMap.put("y", Integer.valueOf(C2321321Fmx.LJFF(iArr[1])));
                linkedHashMap.put("width", Integer.valueOf(C2321321Fmx.LJFF(view.getWidth())));
                linkedHashMap.put("height", Integer.valueOf(C2321321Fmx.LJFF(view.getHeight())));
                return AbstractC1511000pJX.LIZLLL(this, linkedHashMap, 1);
            }
        }, new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJg
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "showToast";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                String strLIZLLL = C1511100pJh.LIZLLL(data, "message");
                if (strLIZLLL != null && strLIZLLL.length() != 0) {
                    Activity currentActivity = LiveLifeSaaSUtil.LIZLLL().getCurrentActivity();
                    if (currentActivity != null) {
                        ToastUtils.LIZ(currentActivity, strLIZLLL, 0);
                    }
                    return AbstractC1511000pJX.LIZLLL(this, null, 3);
                }
                return AbstractC1511000pJX.LIZIZ("message is null");
            }
        }, timerMethod, new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJH
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "getGenericKey";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                String strLJFF = C02MG.LJFF(data, "lynxGetKey");
                if (strLJFF == null) {
                    strLJFF = "";
                }
                if (strLJFF.length() == 0) {
                    return AbstractC1511000pJX.LIZIZ("key isNullOrEmpty");
                }
                return AbstractC1511000pJX.LIZLLL(this, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("lynxGetValue", Keva.getRepo("live_local_life").getString(strLJFF, ""))), 1);
            }
        }, new ShowLocalToastMethod(uniqueKey), new FilterTabInfoMethod(uniqueKey), new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJR
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "getABTestParams";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                List listEmptyList;
                String key;
                String string;
                Intrinsics.checkNotNullParameter(data, "data");
                Object obj = data.get("keys");
                if (!(obj instanceof List) || (listEmptyList = (List) obj) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList.isEmpty()) {
                    return AbstractC1511000pJX.LIZIZ("参数检验出错，keys为空");
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = listEmptyList.iterator();
                while (it.hasNext()) {
                    Object obj2 = ((HashMap) it.next()).get("key");
                    if (obj2 instanceof String) {
                        key = (String) obj2;
                    } else {
                        key = null;
                    }
                    if (TextUtils.isEmpty(key)) {
                        return AbstractC1511000pJX.LIZIZ("参数校验出错，key为空");
                    }
                    C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
                    Intrinsics.checkNotNull(key);
                    c2340481Gcl.getClass();
                    Intrinsics.checkNotNullParameter(key, "key");
                    Object objLJII = LiveLifeSaaSUtil.LJII(Object.class, null, key);
                    if (objLJII instanceof Boolean) {
                        objLJII = Integer.valueOf(Intrinsics.areEqual(objLJII, Boolean.TRUE) ? 1 : 0);
                    } else if ((objLJII instanceof String) && (Intrinsics.areEqual(objLJII, "true") || Intrinsics.areEqual(objLJII, "false"))) {
                        objLJII = Integer.valueOf(Intrinsics.areEqual(objLJII, "true") ? 1 : 0);
                    }
                    if (objLJII == null || (string = objLJII.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put(key, string);
                }
                return AbstractC1511000pJX.LIZLLL(this, linkedHashMap, 1);
            }
        }, new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJJ
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "getLiveStrategyData";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Integer num;
                LiveData factor$default;
                Intrinsics.checkNotNullParameter(data, "data");
                String strLJFF = C02MG.LJFF(data, "strategy_key");
                if (strLJFF == null) {
                    strLJFF = "";
                }
                if (strLJFF.length() == 0) {
                    return AbstractC1511000pJX.LIZIZ("参数检验出错，keys为空");
                }
                IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                if (iStrategyService == null || (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, strLJFF, 0, false, false, 12, null)) == null || (num = (Integer) factor$default.getValue()) == null) {
                    num = 0;
                }
                return AbstractC1511000pJX.LIZLLL(this, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("strategy", String.valueOf(num.intValue()))), 1);
            }
        }, new CloseLiveLifeShelfMethod(uniqueKey), new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJP
            public final Paint LIZLLL;

            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "getTextWidth";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                this.LIZLLL = new Paint();
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                boolean z;
                boolean z2;
                Intrinsics.checkNotNullParameter(data, "data");
                String strLJFF = C02MG.LJFF(data, "text");
                Object objValueOf = 0;
                if (strLJFF != null && strLJFF.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return AbstractC1511000pJX.LIZIZ("text isNullOrEmpty");
                }
                Integer numLIZIZ = C02MG.LIZIZ("font_size", data);
                if (numLIZIZ != null) {
                    int iIntValue = numLIZIZ.intValue();
                    try {
                        if (strLJFF.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2 && iIntValue > 0) {
                            this.LIZLLL.setTextSize(TypedValue.applyDimension(2, iIntValue, LiveLifeSaaSUtil.LIZ().getResources().getDisplayMetrics()) + 0.5f);
                            objValueOf = Float.valueOf(C2321321Fmx.LJ(this.LIZLLL.measureText(strLJFF)));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.l.ly.syn6.get38", "hmet", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return AbstractC1511000pJX.LIZLLL(this, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("width", objValueOf)), 1);
                }
                return AbstractC1511000pJX.LIZIZ("font_size isNull");
            }
        }, new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJK
            public final Paint LIZLLL;

            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "splitTextByWidth";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                this.LIZLLL = new Paint();
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                String strSubstring;
                float fMeasureText;
                String strSubstring2;
                Intrinsics.checkNotNullParameter(data, "data");
                String strLJFF = C02MG.LJFF(data, "text");
                if (strLJFF != null && strLJFF.length() != 0) {
                    Float fLIZ = C02MG.LIZ("font_size", data);
                    if (fLIZ != null) {
                        float fFloatValue = fLIZ.floatValue();
                        Float fLIZ2 = C02MG.LIZ("width", data);
                        if (fLIZ2 != null) {
                            float fLIZIZ = C2321321Fmx.LIZIZ(fLIZ2.floatValue());
                            this.LIZLLL.setTextSize(C2321321Fmx.LIZIZ(fFloatValue) + 0.5f);
                            int length = strLJFF.length() - 1;
                            int i = 0;
                            while (true) {
                                if (length - i > 1) {
                                    int i2 = (i + length) / 2;
                                    strSubstring = strLJFF.substring(0, i2 + 1);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    float fMeasureText2 = this.LIZLLL.measureText(strSubstring);
                                    if (fMeasureText2 == fLIZIZ) {
                                        break;
                                    }
                                    if (fMeasureText2 < fLIZIZ) {
                                        i = i2;
                                    } else {
                                        length = i2;
                                    }
                                } else {
                                    strSubstring = strLJFF.substring(0, i + 1);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    float fMeasureText3 = this.LIZLLL.measureText(strSubstring);
                                    if (i != length) {
                                        strSubstring2 = strLJFF.substring(0, length + 1);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                        fMeasureText = this.LIZLLL.measureText(strSubstring2);
                                    } else {
                                        fMeasureText = fMeasureText3;
                                        strSubstring2 = strSubstring;
                                    }
                                    if (fMeasureText <= fLIZIZ) {
                                        strSubstring = strSubstring2;
                                    } else if (fMeasureText3 > fLIZIZ) {
                                        strSubstring = "";
                                    }
                                }
                            }
                            return AbstractC1511000pJX.LIZLLL(this, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("split_text", strSubstring)), 1);
                        }
                        return AbstractC1511000pJX.LIZIZ("width isNull");
                    }
                    return AbstractC1511000pJX.LIZIZ("font_size isNull");
                }
                return AbstractC1511000pJX.LIZIZ("text isNullOrEmpty");
            }
        }, new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJI
            public String LIZLLL;

            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                String str = this.LIZLLL;
                if (str == null) {
                    return "";
                }
                return str;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final boolean LIZ(String str) {
                this.LIZLLL = str;
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1736331243) {
                        if (iHashCode != -586771283) {
                            if (iHashCode != 1391154978 || !str.equals("readPOISession")) {
                                return false;
                            }
                            return true;
                        }
                        if (!str.equals("storePOISession")) {
                            return false;
                        }
                        return true;
                    }
                    if (!str.equals("cleanPOISession")) {
                        return false;
                    }
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                String str = this.LIZLLL;
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1736331243) {
                        if (iHashCode != -586771283) {
                            if (iHashCode == 1391154978 && str.equals("readPOISession")) {
                                String strLJFF = C02MG.LJFF(data, "trace_session_id");
                                if (strLJFF != null && strLJFF.length() != 0) {
                                    JSONObject jSONObjectLIZJ = C2340451Gci.LIZJ(strLJFF);
                                    if (jSONObjectLIZJ == null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("session is null, sessionId is ");
                                        sb.append(strLJFF);
                                        return AbstractC1511000pJX.LIZIZ(StringBuilderCache.release(sb));
                                    }
                                    return AbstractC1511000pJX.LIZLLL(this, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data", jSONObjectLIZJ)), 1);
                                }
                                return AbstractC1511000pJX.LIZIZ("sessionId isNullOrEmpty");
                            }
                        } else if (str.equals("storePOISession")) {
                            if (data.isEmpty()) {
                                return AbstractC1511000pJX.LIZIZ("data isEmpty");
                            }
                            String sessionId = C02MG.LJFF(data, "trace_session_id");
                            HashMap<String, String> map = new HashMap<>();
                            for (Map.Entry<String, Object> entry : data.entrySet()) {
                                map.put(entry.getKey(), entry.getValue().toString());
                            }
                            if (sessionId != null && sessionId.length() != 0) {
                                map.remove("trace_session_id");
                                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                                HostServiceUtilsKt.LJJJJL().LJI(sessionId, map, null);
                            } else {
                                sessionId = C2340451Gci.LIZ(map);
                            }
                            return AbstractC1511000pJX.LIZLLL(this, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("trace_session_id", sessionId)), 1);
                        }
                    } else if (str.equals("cleanPOISession")) {
                        String strLJFF2 = C02MG.LJFF(data, "trace_session_id");
                        if (strLJFF2 != null && strLJFF2.length() != 0) {
                            C2340451Gci.LIZLLL(strLJFF2);
                            return AbstractC1511000pJX.LIZLLL(this, null, 3);
                        }
                        return AbstractC1511000pJX.LIZIZ("sessionId isNullOrEmpty");
                    }
                }
                return AbstractC1511000pJX.LIZIZ("error method name");
            }
        }, new OpenLiveLifeGrouponPageMethod(uniqueKey), new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJY
            public String LIZLLL;

            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                String str = this.LIZLLL;
                if (str == null) {
                    return "";
                }
                return str;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final boolean LIZ(String str) {
                this.LIZLLL = str;
                if (Intrinsics.areEqual(str, "addNotificationObserver")) {
                    return true;
                }
                return Intrinsics.areEqual(str, "removeNotificationObserver");
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Set set;
                Set set2;
                Intrinsics.checkNotNullParameter(data, "data");
                String str = this.LIZLLL;
                if (Intrinsics.areEqual(str, "addNotificationObserver")) {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.LIZ);
                    if (liveLocalLifeViewModelLIZ != null) {
                        set2 = (Set) liveLocalLifeViewModelLIZ.x.getValue();
                    } else {
                        set2 = null;
                    }
                    C2321541FnJ c2321541FnJ = this.LIZIZ;
                    if (set2 == null) {
                        return AbstractC1511000pJX.LIZIZ("notificationSet is null");
                    }
                    if (c2321541FnJ == null) {
                        return AbstractC1511000pJX.LIZIZ("targetView is null");
                    }
                    C2321321Fmx.LJII(new ALambdaS556S0200000_31(set2, (Set<C2321541FnJ>) c2321541FnJ, (C2321541FnJ) 52));
                    return AbstractC1511000pJX.LIZLLL(this, null, 3);
                }
                if (Intrinsics.areEqual(str, "removeNotificationObserver")) {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.LIZ);
                    if (liveLocalLifeViewModelLIZ2 != null) {
                        set = (Set) liveLocalLifeViewModelLIZ2.x.getValue();
                    } else {
                        set = null;
                    }
                    C2321541FnJ c2321541FnJ2 = this.LIZIZ;
                    if (set == null) {
                        return AbstractC1511000pJX.LIZIZ("notificationSet is null");
                    }
                    if (c2321541FnJ2 == null) {
                        return AbstractC1511000pJX.LIZIZ("targetView is null");
                    }
                    C2321321Fmx.LJII(new ALambdaS556S0200000_31(set, (Set<C2321541FnJ>) c2321541FnJ2, (C2321541FnJ) 53));
                    return AbstractC1511000pJX.LIZLLL(this, null, 3);
                }
                return AbstractC1511000pJX.LIZIZ("error method name");
            }
        }, new StartAnimationMethod(uniqueKey), new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJZ
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "live_local_life_room_info";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return AbstractC1511000pJX.LIZLLL(this, C02MG.LJII(C2340481Gcl.LIZLLL(this.LIZ)), 1);
            }
        }, new RegisterMsgCenterMethod(uniqueKey), new UnRegisterMsgCenterMethod(uniqueKey), new PostMsgMethod(uniqueKey), new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJo
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "saveToStorage";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                String str;
                Intrinsics.checkNotNullParameter(data, "data");
                Object obj = data.get("key");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                Object obj2 = data.get("value");
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                InterfaceC1913790znC interfaceC1913790znCLJJJJZ = HostServiceUtilsKt.LJJJJZ();
                if (str == null) {
                    str = "";
                }
                if (obj2 == null) {
                    obj2 = "";
                }
                if (interfaceC1913790znCLJJJJZ.LIZ(obj2, str)) {
                    return AbstractC1511000pJX.LIZLLL(this, null, 3);
                }
                return AbstractC1511000pJX.LIZIZ("fail saving to storage");
            }
        }, new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJn
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "topBarCeilingOffsetUpdate";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(final HashMap<String, Object> data) {
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
                MutableLiveData<WeakReference<View>> mutableLiveData;
                WeakReference<View> value;
                final View view;
                Intrinsics.checkNotNullParameter(data, "data");
                try {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.LIZ);
                    if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.p) != null && (value = mutableLiveData.getValue()) != null && (view = value.get()) != null) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0pLn
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int iIntValue;
                                int measuredHeight;
                                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl12;
                                MutableLiveData<WeakReference<RecyclerView>> mutableLiveData2;
                                WeakReference<RecyclerView> value2;
                                RecyclerView recyclerView;
                                Integer numLIZIZ = C02MG.LIZIZ("offset", data);
                                if (numLIZIZ != null) {
                                    iIntValue = numLIZIZ.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                int iMin = Math.min(C2321321Fmx.LIZJ(Math.max(iIntValue, 0)), view.getMeasuredHeight());
                                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.LIZ);
                                if (liveLocalLifeViewModelLIZ2 != null && (liveGoodsShelvesViewModelDl12 = liveLocalLifeViewModelLIZ2.dl1(1)) != null && (mutableLiveData2 = liveGoodsShelvesViewModelDl12.o) != null && (value2 = mutableLiveData2.getValue()) != null && (recyclerView = value2.get()) != null) {
                                    int childCount = recyclerView.getChildCount();
                                    measuredHeight = 0;
                                    for (int i = 0; i < childCount; i++) {
                                        measuredHeight += recyclerView.getChildAt(i).getMeasuredHeight();
                                    }
                                } else {
                                    measuredHeight = 0;
                                }
                                if (((view.getMeasuredHeight() + measuredHeight) - C2343111Gh0.LJIILLIIL()) - C2321321Fmx.LIZJ(40) <= 0) {
                                    iMin = 0;
                                }
                                int iMax = Math.max(view.getMeasuredHeight() - iMin, 0);
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                                AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
                                View view2 = view;
                                if (iMax >= view2.getMeasuredHeight()) {
                                    view2.setMinimumHeight(-1);
                                    layoutParams2.setScrollFlags(0);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                                } else {
                                    view2.setMinimumHeight(iMax);
                                    layoutParams2.setScrollFlags(3);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                                }
                            }
                        });
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.l.ly.syn6.upd33", "hmet", "java/lang/Exception", ProfileManager.VERSION);
                }
                return AbstractC1511000pJX.LIZLLL(this, null, 3);
            }
        }, new AbstractC1511000pJX(uniqueKey) { // from class: X.0pJk
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "switchHalfScreenMode";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uniqueKey);
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(data, "data");
                Integer numLIZIZ = C02MG.LIZIZ("page_type", data);
                if (numLIZIZ != null) {
                    iIntValue = numLIZIZ.intValue();
                } else {
                    iIntValue = 1;
                }
                String strLJFF = C02MG.LJFF(data, "current_screen_mode");
                if (strLJFF == null) {
                    strLJFF = "0";
                }
                C207611165u.LIZ(new C1511140pJl(strLJFF, iIntValue));
                return AbstractC1511000pJX.LIZLLL(this, null, 3);
            }
        }});
    }

    public final Map<String, Object> LIZ(String str, HashMap<String, Object> map) {
        Object next;
        HashMap<String, Object> mapLJ;
        List<AbstractC1511000pJX> syncJsbMethodList;
        LiveLifeSaaSUtil.LJIIIIZZ();
        C2321541FnJ c2321541FnJLIZJ = LIZJ(map);
        if (c2321541FnJLIZJ != null && (syncJsbMethodList = c2321541FnJLIZJ.getSyncJsbMethodList()) != null) {
            for (AbstractC1511000pJX abstractC1511000pJX : syncJsbMethodList) {
                if (abstractC1511000pJX.LIZ(str)) {
                    return abstractC1511000pJX.LJ(map);
                }
            }
        }
        Iterator<T> it = this.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((AbstractC1511000pJX) next).LIZ(str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AbstractC1511000pJX abstractC1511000pJX2 = (AbstractC1511000pJX) next;
        if (abstractC1511000pJX2 != null && (mapLJ = abstractC1511000pJX2.LJ(map)) != null) {
            return mapLJ;
        }
        return MapsKt__MapsKt.emptyMap();
    }
}

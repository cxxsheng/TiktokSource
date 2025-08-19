package com.bytedance.android.ec.core.monitor.listener;

import X.C280700Asb;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public abstract class ActionRateListener {
    public final String LIZ;
    public final String LIZIZ;
    public final Function0<Unit> LIZJ;
    public final boolean LIZLLL;
    public JSONObject LJ;
    public JSONObject LJFF;
    public long LJI;
    public boolean LJII;
    public String LJIIIIZZ;

    static {
        new Object() { // from class: X.0CPy
        };
    }

    public final void LIZLLL() throws JSONException {
        LJ(this.LJ);
    }

    public final void LJI() {
        LJII(this.LJ);
    }

    public final void LIZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            JSONObject jSONObject = this.LJ;
            C280700Asb.LIZIZ(jSONObject, params, false);
            this.LJ = jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.mon.lis2.act14", "apcat", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public final void LIZIZ(Pair<String, String>... params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            for (Pair pair : SequencesKt___SequencesKt.filter(ArraysKt___ArraysKt.asSequence(params), (ActionRateListener$appendCategory$1) new Function1<Pair<? extends String, ? extends String>, Boolean>() { // from class: com.bytedance.android.ec.core.monitor.listener.ActionRateListener$appendCategory$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends String> pair2) {
                    Pair<? extends String, ? extends String> it = pair2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    String second = it.getSecond();
                    boolean z = false;
                    if (second != null && second.length() > 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            })) {
                this.LJ.put((String) pair.getFirst(), pair.getSecond());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.mon.lis2.act14", "apcat", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public final void LJ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        String pageName = this.LIZ;
        String actionName = this.LJIIIIZZ;
        if (actionName == null) {
            actionName = this.LIZIZ;
        }
        JSONObject jSONObject3 = this.LJFF;
        eCProcessMonitor.getClass();
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        boolean z = this.LIZLLL;
        if (jSONObject != null) {
            jSONObject2 = C280700Asb.LIZ(jSONObject);
        } else {
            jSONObject2 = new JSONObject();
        }
        jSONObject2.put("event_type", "rate");
        jSONObject2.put("page_name", pageName);
        jSONObject2.put("action_name", actionName);
        jSONObject2.put("rate_type", "start");
        ECProcessMonitor.LJII(z, 0, "ec_full_trade_process_monitor", jSONObject2, null, jSONObject3, ECProcessMonitor.LJIILLIIL(pageName, ""));
        this.LJI = System.currentTimeMillis();
    }

    public final void LJFF(Map<String, ? extends Object> map) throws JSONException {
        Unit unit;
        JSONObject jSONObjectLIZ = C280700Asb.LIZ(this.LJ);
        if (map != null) {
            try {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        jSONObjectLIZ.put(entry.getKey(), entry.getValue());
                    }
                }
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.lis2.act14", "lostwex", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            unit = null;
        }
        Result.m1866constructorimpl(unit);
        LJ(jSONObjectLIZ);
    }

    public final void LJII(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        String pageName = this.LIZ;
        String actionName = this.LJIIIIZZ;
        if (actionName == null) {
            actionName = this.LIZIZ;
        }
        JSONObject jSONObject3 = this.LJFF;
        eCProcessMonitor.getClass();
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        boolean z = this.LIZLLL;
        if (jSONObject != null) {
            jSONObject2 = C280700Asb.LIZ(jSONObject);
        } else {
            jSONObject2 = new JSONObject();
        }
        jSONObject2.put("event_type", "rate");
        jSONObject2.put("page_name", pageName);
        jSONObject2.put("action_name", actionName);
        jSONObject2.put("rate_type", "success");
        ECProcessMonitor.LJII(z, 0, "ec_full_trade_process_monitor", jSONObject2, null, jSONObject3, ECProcessMonitor.LJIILLIIL(pageName, ""));
        if (this.LJI > 0 && this.LJII) {
            String str = this.LIZ;
            String str2 = this.LJIIIIZZ;
            if (str2 == null) {
                str2 = this.LIZIZ;
            }
            ECProcessMonitor.LJIIIIZZ(str, str2, System.currentTimeMillis() - this.LJI, jSONObject, this.LJFF);
        }
        this.LIZJ.invoke();
    }

    public ActionRateListener(String pageName, String actionName, Function0<Unit> fullFill) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(fullFill, "fullFill");
        this.LIZ = pageName;
        this.LIZIZ = actionName;
        this.LIZJ = fullFill;
        ECProcessMonitor.LIZ.getClass();
        this.LIZLLL = ECProcessMonitor.LJIILL("rate");
        this.LJ = new JSONObject();
        this.LJFF = new JSONObject();
        this.LJII = true;
    }

    public static void LIZJ(ActionRateListener actionRateListener, JSONObject categoryInfo, JSONObject jSONObject, boolean z, int i) throws JSONException {
        List<BcmRawChain.Item> list;
        if ((i & 1) != 0) {
            categoryInfo = new JSONObject();
        }
        String jSONString = null;
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        actionRateListener.getClass();
        Intrinsics.checkNotNullParameter(categoryInfo, "categoryInfo");
        try {
            JSONObject jSONObject2 = actionRateListener.LJ;
            C280700Asb.LIZIZ(jSONObject2, categoryInfo, false);
            if (!z) {
                BcmRawChain bcmRawChainLIZ = BcmSDK.LIZ(null, CollectionsKt__CollectionsKt.arrayListOf("ecom_entrance"), 20);
                if (bcmRawChainLIZ != null && (list = bcmRawChainLIZ.getList()) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((BcmRawChain.Item) it.next()).getBtm());
                    }
                    jSONString = ECHybridGsonUtilKt.toJSONString(arrayList);
                }
                jSONObject2.put("btm_list", jSONString);
            }
            actionRateListener.LJ = jSONObject2;
            if (jSONObject != null) {
                JSONObject jSONObject3 = actionRateListener.LJFF;
                C280700Asb.LIZIZ(jSONObject3, jSONObject, false);
                actionRateListener.LJFF = jSONObject3;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.mon.lis2.act14", "inp", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }
}

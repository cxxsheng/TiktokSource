package X;

import android.net.Uri;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridSettings;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXExperiment;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXLifeCycle$mainHandler$2;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.util.AsyncKt;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NBY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NBY extends C894320Yvz {
    public final String a;
    public final String b;
    public final Integer c;
    public final C593900NAz d;
    public final ECLynxCardPerfSession e;
    public final IECLynxCardLifeCycle f;
    public final List<IECLynxCardLifeCycle> g;
    public final JSONObject h;
    public final Long i;
    public final Lazy j;
    public final Lazy k;

    public final void LJI() {
        Long l = this.i;
        if (l != null) {
            l.longValue();
            QmiHandler.removeCallbacks2((Handler) this.k.getValue(), (Runnable) this.j.getValue());
        }
    }

    @Override // X.C894320Yvz
    public final void onDestroy() {
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((IECLynxCardLifeCycle) it.next()).onDestroy();
        }
        if (ECHybridSettings.LIZ()) {
            LJI();
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((IECLynxCardLifeCycle) it.next()).onFirstScreen();
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on first screen schema ");
        sb.append(this.a);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((IECLynxCardLifeCycle) it.next()).onRuntimeReady();
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on run time ready schema ");
        sb.append(this.a);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // X.C894320Yvz
    public final void LIZIZ(final Response response) {
        TemplateBundle templateBundleFromTemplate;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.LJIIJJI) {
            Iterator it = ((ArrayList) this.g).iterator();
            while (it.hasNext()) {
                ((IECLynxCardLifeCycle) it.next()).useCache("gecko_cache");
            }
        }
        Lazy lazy = ECLynxAnnieXCompat.LIZ;
        Integer num = this.c;
        if (num != null) {
            num.intValue();
            if (ECLynxAnnieXExperiment.LIZJ()) {
                int iIntValue = num.intValue();
                if (ECLynxAnnieXExperiment.LJ().LIZ && ECLynxAnnieXExperiment.LJ().LJIIJ.contains(Integer.valueOf(iIntValue))) {
                    Lazy lazy2 = ECLynxAnnieXCompat.LJFF;
                    if (!((ConcurrentHashMap) lazy2.getValue()).containsKey(num) && (templateBundleFromTemplate = TemplateBundle.fromTemplate(response.provideBytes())) != null) {
                        ((ConcurrentHashMap) lazy2.getValue()).put(num, templateBundleFromTemplate);
                    }
                }
            }
        }
        AsyncKt.safeAsync(new Runnable() { // from class: X.0NGS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                C0N50 iHybridHostEventService;
                HybridAppInfoService.INSTANCE.getClass();
                if (HybridAppInfoService.LJIIL()) {
                    str = "tobsdk_livesdk_ec_lynx_card_resource_monitor";
                } else {
                    str = "ec_lynx_card_resource_monitor";
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("channel", response.LJIILLIIL.getGeckoModel().getChannel());
                    jSONObject.putOpt("bundle", response.LJIILLIIL.getGeckoModel().getBundle());
                    jSONObject.putOpt("is_preload", Boolean.valueOf(response.LJIIJJI));
                    jSONObject.putOpt("res", Boolean.valueOf(response.isSucceed()));
                    jSONObject.putOpt("from", response.getFrom());
                    jSONObject.putOpt("page_name", this.b);
                    jSONObject.putOpt("item_type", this.c);
                    jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.hy.ann1.ECLynxAnnieXLifeCycle$onTemplateReady$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                }
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
                    iHybridHostEventService.logV3(str, jSONObject);
                }
            }
        });
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        if (map != null) {
            C590410Myy c590410Myy = C590410Myy.LIZ;
            C593900NAz c593900NAz = this.d;
            String str = this.a;
            c590410Myy.getClass();
            if (c593900NAz != null) {
                AsyncKt.safeAsync(new C0NB0(c593900NAz, str, System.currentTimeMillis()));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            C593900NAz c593900NAz2 = this.d;
            if (c593900NAz2 != null) {
                linkedHashMap.put("ec_session", c593900NAz2);
            }
            ECLynxCardPerfSession eCLynxCardPerfSession = this.e;
            if (eCLynxCardPerfSession != null) {
                eCLynxCardPerfSession.LIZIZ(linkedHashMap);
            }
            Iterator it = ((ArrayList) this.g).iterator();
            while (it.hasNext()) {
                IECLynxCardLifeCycle iECLynxCardLifeCycle = (IECLynxCardLifeCycle) it.next();
                iECLynxCardLifeCycle.onTimingSetup(linkedHashMap);
                iECLynxCardLifeCycle.onTimingSetupPref(this.e);
            }
            C590410Myy c590410Myy2 = C590410Myy.LIZ;
            ECLynxCardPerfSession eCLynxCardPerfSession2 = this.e;
            c590410Myy2.getClass();
            if (eCLynxCardPerfSession2 != null) {
                AsyncKt.safeAsync(new C0NBU(eCLynxCardPerfSession2, "ec_perf_duration_lynx_card_setup"));
            }
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on first load perf ready schema ");
        sb.append(this.a);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Long l = this.i;
        if (l != null) {
            ((Handler) this.k.getValue()).postDelayed((Runnable) this.j.getValue(), l.longValue());
        }
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((IECLynxCardLifeCycle) it.next()).onLoadStart();
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        LJI();
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((IECLynxCardLifeCycle) it.next()).onLoadSuccess();
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx load success, schema: ");
        sb.append(this.a);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(String resFrom, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        try {
            this.h.put("res_from", resFrom);
            this.h.put("is_memory", z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.ann1.ecl28", "otemrea2", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        if (lynxError == null) {
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx received error: schema=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(lynxError.getErrorCode());
        sb.append(", message=");
        sb.append(lynxError.getMsg());
        ECMallLogUtil.LIZIZ(c591980N3p, StringBuilderCache.release(sb));
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            IECLynxCardLifeCycle iECLynxCardLifeCycle = (IECLynxCardLifeCycle) it.next();
            int errorCode = lynxError.getErrorCode();
            String msg = lynxError.getMsg();
            Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
            iECLynxCardLifeCycle.onReceivedError(new LynxServiceError(errorCode, msg));
        }
    }

    @Override // X.C894320Yvz
    public final void LIZ(AnnieXLynxView annieXLynxView, int i, String str) {
        LJI();
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((IECLynxCardLifeCycle) it.next()).onLoadFailed(ECLynxCardErrorType.FAILED, -1, "");
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        ECLynxCardPerfSession eCLynxCardPerfSession = this.e;
        if (eCLynxCardPerfSession != null) {
            eCLynxCardPerfSession.LIZJ(str, map, map2);
        }
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((IECLynxCardLifeCycle) it.next()).onTimingUpdatePref(this.e);
        }
        C590410Myy c590410Myy = C590410Myy.LIZ;
        ECLynxCardPerfSession eCLynxCardPerfSession2 = this.e;
        c590410Myy.getClass();
        if (eCLynxCardPerfSession2 != null) {
            AsyncKt.safeAsync(new C0NBU(eCLynxCardPerfSession2, "ec_perf_duration_lynx_card_update"));
        }
    }

    public C0NBY(String str, String str2, Integer num, C593900NAz c593900NAz, ECLynxCardPerfSession eCLynxCardPerfSession, C593910NBa c593910NBa, Long l) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = c593900NAz;
        this.e = eCLynxCardPerfSession;
        this.f = c593910NBa;
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        this.h = new JSONObject();
        if (c593910NBa != null) {
            arrayList.add(c593910NBa);
        }
        this.i = l;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 11));
        this.k = LazyKt__LazyJVMKt.lazy((ECLynxAnnieXLifeCycle$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXLifeCycle$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ECLynxAnnieXLifeCycle$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }
}

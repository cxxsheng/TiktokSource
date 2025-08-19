package Y;

import X.C1517610pUC;
import X.C1532150pre;
import X.C215293197g;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.NearbyDiamondCacheManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ACallableS14S1100000_23 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS14S1100000_23 aCallableS14S1100000_23) {
        return ((NearbyDiamondCacheManager) aCallableS14S1100000_23.l1).LIZJ(aCallableS14S1100000_23.s0);
    }

    public static final Object call$1(ACallableS14S1100000_23 aCallableS14S1100000_23) {
        return C215293197g.LIZIZ.LJJJIL().LIZ(AwemeRawAdExtensions.LIZIZ((Aweme) aCallableS14S1100000_23.l1), aCallableS14S1100000_23.s0);
    }

    public static final Object call$3(ACallableS14S1100000_23 aCallableS14S1100000_23) {
        return C215293197g.LIZIZ.LJJJIL().LIZ((AwemeRawAd) aCallableS14S1100000_23.l1, aCallableS14S1100000_23.s0);
    }

    public static final Object call$0(ACallableS14S1100000_23 aCallableS14S1100000_23) {
        Object objCreateFailure;
        WebView webView = (WebView) aCallableS14S1100000_23.l1;
        String str = aCallableS14S1100000_23.s0;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", "load_url");
            jSONObject.put("container", webView.getClass().getCanonicalName());
            C1517610pUC c1517610pUC = C1517610pUC.LIZ;
            Context context = webView.getContext();
            c1517610pUC.getClass();
            C1517610pUC.LIZIZ(context, jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            Uri uri = Uri.parse(str);
            jSONObject2.put("url", str);
            jSONObject2.put("host", uri.getHost());
            ApmAgent.monitorEvent("hybrid_security_monitor", jSONObject, null, jSONObject2);
            jSONObject.toString();
            objCreateFailure = 0;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.pro13.DouyinProvider$DouyinMonitorProcessor$onLoadUrl$2", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$4(ACallableS14S1100000_23 aCallableS14S1100000_23) {
        String strLIZ = C1532150pre.LJ.LIZ();
        GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(strLIZ);
        if (geckoClientFromRegister != null) {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CheckRequestBodyModel.TargetChannel(aCallableS14S1100000_23.s0));
            map.put(strLIZ, arrayList);
            OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
            final String str = aCallableS14S1100000_23.s0;
            final NearbyPageType nearbyPageType = (NearbyPageType) aCallableS14S1100000_23.l1;
            optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.0cLC
                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onLocalNewestVersion(LocalPackageModel localPackageModel) throws JSONException {
                    super.onLocalNewestVersion(localPackageModel);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryUpdateGecko onLocalNewestVersion: ");
                    sb.append(str);
                    CrashlyticsWrapper.log("NearbyGeckoHelper", StringBuilderCache.release(sb));
                    C1000950c2s c1000950c2s = C1000950c2s.LIZ;
                    String str2 = str;
                    NearbyPageType nearbyPageType2 = nearbyPageType;
                    c1000950c2s.getClass();
                    C1000950c2s.LJ(nearbyPageType2, str2, true);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) throws JSONException {
                    super.onUpdateFailed(updatePackage, th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryUpdateGecko onUpdateFailed: ");
                    sb.append(str);
                    sb.append(", e = [");
                    sb.append(th);
                    sb.append(']');
                    CrashlyticsWrapper.log("NearbyGeckoHelper", StringBuilderCache.release(sb));
                    C1000950c2s c1000950c2s = C1000950c2s.LIZ;
                    String str2 = str;
                    NearbyPageType nearbyPageType2 = nearbyPageType;
                    c1000950c2s.getClass();
                    C1000950c2s.LJ(nearbyPageType2, str2, false);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateSuccess(UpdatePackage updatePackage, long j) throws JSONException {
                    super.onUpdateSuccess(updatePackage, j);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryUpdateGecko onUpdateSuccess: ");
                    sb.append(str);
                    sb.append(", version = [");
                    sb.append(j);
                    sb.append(']');
                    CrashlyticsWrapper.log("NearbyGeckoHelper", StringBuilderCache.release(sb));
                    C1000950c2s c1000950c2s = C1000950c2s.LIZ;
                    String str2 = str;
                    NearbyPageType nearbyPageType2 = nearbyPageType;
                    c1000950c2s.getClass();
                    C1000950c2s.LJ(nearbyPageType2, str2, true);
                }
            });
            CrashlyticsWrapper.log("NearbyGeckoHelper", "try GeckoUpdate");
            geckoClientFromRegister.checkUpdateMulti((String) null, map, optionCheckUpdateParams);
        }
        return Unit.INSTANCE;
    }

    public ACallableS14S1100000_23(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}

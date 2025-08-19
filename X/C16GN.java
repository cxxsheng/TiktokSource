package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.trade.goods.entity.SourceType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16GN, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16GN {
    public static boolean LJFF(int i) {
        return i == 7 || i == 6;
    }

    public static String LIZIZ(Uri uri) {
        Set<String> queryParameterNames;
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str : queryParameterNames) {
                if (Intrinsics.areEqual(str, "biz_code")) {
                    return uri.getQueryParameter(str);
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    public static boolean LJ(AbsDitoBaseLynxView absDitoBaseLynxView) {
        C1910320zhb c1910320zhb;
        Intrinsics.checkNotNullParameter(absDitoBaseLynxView, "absDitoBaseLynxView");
        ?? model = absDitoBaseLynxView.getModel();
        if (model == 0 || (c1910320zhb = model.LIZIZ) == null || !Intrinsics.areEqual(C1910320zhb.LJIIJ(c1910320zhb), "body") || c1910320zhb.LJIJ() >= 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public static Pair LJI(String str) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Integer numValueOf = null;
        if (str != null) {
            try {
                objCreateFailure = new JSONObject(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.con.goo9", "paent5tabex", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            ?? r8 = "";
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("anchor_id");
                r8 = "";
                if (strOptString != null) {
                    r8 = strOptString;
                }
            }
            objectRef.element = r8;
            if (r8.length() != 0) {
                Intrinsics.checkNotNull(r8);
                try {
                    objCreateFailure2 = Long.valueOf(Long.parseLong(r8));
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.tra16.goo.con.goo9", "paent5tabex", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                    objCreateFailure2 = 0L;
                }
                numValueOf = ((Number) objCreateFailure2).longValue() == 0 ? 0 : Integer.valueOf(SourceType.LIVE_ANCHOR.getType());
            }
        }
        return new Pair(objectRef.element, numValueOf);
    }

    public static Map LIZ(Uri uri, Map map) {
        Set<String> queryParameterNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str : queryParameterNames) {
                C1022980ccP.LIZIZ(str, uri.getQueryParameter(str), linkedHashMap);
            }
        }
        if (map != null && (!map.isEmpty())) {
            C1022980ccP.LIZIZ("enterprise_tab_extra", LIZLLL("enterprise_tab_extra", linkedHashMap, map), linkedHashMap);
            C1022980ccP.LIZIZ("common_extra", LIZLLL("common_extra", linkedHashMap, map), linkedHashMap);
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) ((Map.Entry) it.next()).getKey();
                C1022980ccP.LIZIZ(str2, (String) map.get(str2), linkedHashMap);
            }
        }
        return linkedHashMap;
    }

    public static int LIZJ(Context context, boolean z, boolean z2) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int dimensionPixelSize2 = 0;
        if (context == null) {
            return 0;
        }
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070942) + StatusBarUtils.getStatusBarHeight(context);
        if (z) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070941);
        } else {
            dimensionPixelSize = 0;
        }
        int i = dimensionPixelSize3 + dimensionPixelSize;
        if (z2) {
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07085c);
        }
        return i + dimensionPixelSize2;
    }

    public static String LIZLLL(String str, Map map, Map map2) {
        boolean z;
        String str2 = (String) ((LinkedHashMap) map).get(str);
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    C1022980ccP.LIZ(next, map2.get(next), jSONObject);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.con.goo9", "gneex", "org/json/JSONException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}

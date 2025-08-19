package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.network.ITTCJPayCallback;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.preload.CJOuterPayRequester;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.11Jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19523211Jr {
    public static volatile CJOuterPayRequester LIZJ;
    public static volatile C19523111Jq LIZLLL;
    public static ITTCJPayCallback LJ;
    public static long LJFF;
    public static JSONObject LJI;
    public static volatile boolean LJIIL;
    public static final C19523211Jr LIZ = new C19523211Jr();
    public static final ConcurrentHashMap<String, C19522811Jn<JSONObject>> LIZIZ = new ConcurrentHashMap<>();
    public static String LJII = "";
    public static String LJIIIIZZ = "";
    public static volatile String LJIIIZ = "";
    public static String LJIIJ = "";
    public static String LJIIJJI = "";
    public static final AtomicBoolean LJIILIIL = new AtomicBoolean(false);
    public static final String LJIILJJIL = CJHelper.LIZIZ().getStringFromHostRepo("cjpay_ab_outer_pre_request", "0");

    public static void LIZ(ITTCJPayCallback iTTCJPayCallback) {
        boolean z;
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetch finished, callback is null? ");
        if (iTTCJPayCallback == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        aLogServiceLIZJ.i("CJOuterPayPreloadHelper", StringBuilderCache.release(sb));
        C19523111Jq c19523111Jq = LIZLLL;
        if (c19523111Jq != null) {
            if (c19523111Jq.LIZ) {
                if (iTTCJPayCallback != null) {
                    C19523211Jr c19523211Jr = LIZ;
                    JSONObject jSONObject = c19523111Jq.LIZIZ;
                    Intrinsics.checkNotNull(jSONObject);
                    c19523211Jr.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    KtSafeMethodExtensionKt.safePut(jSONObject2, "data", jSONObject);
                    KtSafeMethodExtensionKt.safePut(jSONObject2, "pre_trade_cache_type", "conn_reuse");
                    iTTCJPayCallback.onResponse(jSONObject2);
                    return;
                }
                return;
            }
            if (iTTCJPayCallback == null) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject3, "errorCode", c19523111Jq.LIZJ);
            KtSafeMethodExtensionKt.safePut(jSONObject3, "errorMessage", c19523111Jq.LIZLLL);
            iTTCJPayCallback.onFailure(jSONObject3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0081  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZJ(android.content.Intent r21) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19523211Jr.LIZJ(android.content.Intent):org.json.JSONObject");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JSONObject LIZIZ(C19523211Jr c19523211Jr, Intent intent) {
        T jSONObject;
        String queryParameter;
        String strOptString;
        JSONObject jSONObject2;
        Bundle extras;
        c19523211Jr.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        Long lValueOf = null;
        if ((Intrinsics.areEqual(LJIIIIZZ, "") || Intrinsics.areEqual(LJIIJJI, "")) && intent != null) {
            try {
                Uri data = intent.getData();
                if (data != null && (queryParameter = data.getQueryParameter("payInfo")) != null) {
                    jSONObject = new JSONObject(queryParameter);
                } else {
                    jSONObject = 0;
                }
                objectRef.element = jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.pre1.cjo", "gep", "java/lang/Throwable", ProfileManager.VERSION);
                CJHelper.LIZJ().e("CJOuterPayPreloadHelper", Log.getStackTraceString(th));
            }
        }
        if (intent != null && (extras = intent.getExtras()) != null) {
            lValueOf = Long.valueOf(extras.getLong("baselineTime"));
        }
        JSONObject jSONObject3 = new JSONObject();
        String strOptString2 = LJIIJJI;
        if (StringsKt__StringsKt.isBlank(strOptString2) && ((jSONObject2 = (JSONObject) objectRef.element) == null || (strOptString2 = jSONObject2.optString("prepayid")) == null)) {
            strOptString2 = "";
        }
        KtSafeMethodExtensionKt.safePut(jSONObject3, "prepay_id", strOptString2);
        String str2 = LJIIIIZZ;
        if (StringsKt__StringsKt.isBlank(str2)) {
            JSONObject jSONObject4 = (JSONObject) objectRef.element;
            if (jSONObject4 != null && (strOptString = jSONObject4.optString("mchid")) != null) {
                str = strOptString;
            }
            str2 = str;
        }
        KtSafeMethodExtensionKt.safePut(jSONObject3, "merchant_id", str2);
        KtSafeMethodExtensionKt.safePut(jSONObject3, "app_platform", "native");
        KtSafeMethodExtensionKt.safePut(jSONObject3, "platform", "native");
        KtSafeMethodExtensionKt.safePut(jSONObject3, "pay_source", "outer_pay");
        KtSafeMethodExtensionKt.safePut(jSONObject3, "cj_source", "outer_pay");
        KtSafeMethodExtensionKt.safePut(jSONObject3, "params_for_special", "tppp");
        KtSafeMethodExtensionKt.safePut(jSONObject3, "is_chaselight", ProfileManager.VERSION);
        KtSafeMethodExtensionKt.safePut(jSONObject3, "opt_options", LJIILJJIL);
        if (lValueOf != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject3, "client_duration", Long.valueOf(System.currentTimeMillis() - lValueOf.longValue()));
        }
        return jSONObject3;
    }
}

package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.locallife.aweme.groupon.ai.NearbyClientAiBusiness;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS166S1200000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13HX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13HX {
    public static boolean LIZ;
    public static String LIZIZ;

    public static String LIZ(Aweme aweme, String schema) {
        String aid;
        String str;
        String aid2;
        String strLIZIZ;
        boolean z;
        Object objCreateFailure;
        JSONObject jSONObject;
        String queryParameter;
        JSONObject jSONObjectPut;
        PoiStruct poiStruct;
        PoiBackendType poiBackendType;
        String code;
        PoiStruct poiStruct2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri uriLIZIZ = LiveAdUtilsKt.LIZIZ(uri, MobEventParamsKey.EnterFrom.getValue(), "homepage_hot");
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Uri uriLIZIZ2 = LiveAdUtilsKt.LIZIZ(uriLIZIZ, "group_id", aid);
        if (aweme == null || (poiStruct2 = aweme.getPoiStruct()) == null || (str = poiStruct2.poiId) == null) {
            str = "";
        }
        Uri uriLIZIZ3 = LiveAdUtilsKt.LIZIZ(uriLIZIZ2, "poi_id", str);
        if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (poiBackendType = poiStruct.poiBackendType) != null && (code = poiBackendType.getCode()) != null) {
            str2 = code;
        }
        Uri uriLIZIZ4 = LiveAdUtilsKt.LIZIZ(LiveAdUtilsKt.LIZIZ(LiveAdUtilsKt.LIZIZ(uriLIZIZ3, "poi_backend_type", str2), "from_tab_name", "homepage_hot"), "is_from_cross_tab", ProfileManager.VERSION);
        C20015813Dd c20015813DdLLILL = C2401111IsM.LIZIZ.LLILL();
        if (c20015813DdLLILL != null) {
            String strLIZ = c20015813DdLLILL.LIZIZ.LIZ();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(strLIZ, aid2) && (strLIZIZ = c20015813DdLLILL.LIZIZ.LIZIZ()) != null) {
                String queryParameter2 = uriLIZIZ4.getQueryParameter("feed_origin_gid_info");
                if (queryParameter2 != null && queryParameter2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    try {
                        objCreateFailure = new JSONObject(queryParameter2);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.bu.nea41", "apcliaiparifnee", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    jSONObject = (JSONObject) objCreateFailure;
                } else {
                    jSONObject = new JSONObject();
                }
                if (jSONObject != null && (jSONObjectPut = jSONObject.put("client_ai_param", strLIZIZ)) != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
                }
                if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                    Uri.Builder builderClearQuery = uriLIZIZ4.buildUpon().clearQuery();
                    for (String str3 : uriLIZIZ4.getQueryParameterNames()) {
                        if (Intrinsics.areEqual("feed_origin_gid_info", str3)) {
                            queryParameter = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        } else {
                            queryParameter = uriLIZIZ4.getQueryParameter(str3);
                        }
                        builderClearQuery.appendQueryParameter(str3, queryParameter);
                    }
                    uriLIZIZ4 = builderClearQuery.build();
                    Intrinsics.checkNotNullExpressionValue(uriLIZIZ4, "build(...)");
                }
            }
        }
        String string = uriLIZIZ4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.13F3] */
    public static void LIZIZ(Aweme aweme, Integer num, String str, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (num != null) {
            num.intValue();
            if (str == null || aweme == null) {
                return;
            }
            if (!Intrinsics.areEqual(str, "homepage_nearby") && !Intrinsics.areEqual(str, "homepage_groupon")) {
                return;
            }
            final ALambdaS166S1200000_40 aLambdaS166S1200000_40 = new ALambdaS166S1200000_40(num, aweme, from, 2);
            new Object() { // from class: X.13HY
            }.getClass();
            if (!ABManager.getInstance().getBooleanValue(true, "nearby_use_feed_button_client_ai_fallback", 31744, false)) {
                LIZ = false;
                aLambdaS166S1200000_40.invoke();
                return;
            }
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            if (!c2401111IsM.LJIIL().hasInit()) {
                LIZ = true;
                LIZIZ = "manager has not init";
                EventBusWrapper.post(TabLandGuideTriggerEventType.Life);
                aLambdaS166S1200000_40.invoke();
                return;
            }
            if (!c2401111IsM.LJIIL().LJFF()) {
                LIZ = true;
                LIZIZ = "sdk is not ready";
                EventBusWrapper.post(TabLandGuideTriggerEventType.Life);
                aLambdaS166S1200000_40.invoke();
                return;
            }
            c2401111IsM.LJIIL().LIZ(NearbyClientAiBusiness.FEED_BUTTON, new InterfaceC20015613Db() { // from class: X.13F3
                /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
                @Override // X.InterfaceC20015613Db
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(boolean r2, X.C0USI r3) {
                    /*
                        r1 = this;
                        if (r2 == 0) goto L17
                        if (r3 == 0) goto L15
                        java.lang.String r0 = r3.LIZ
                    L6:
                        boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
                        if (r0 == 0) goto L17
                        r0 = 0
                        X.C13HX.LIZ = r0
                    Lf:
                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1
                        r0.invoke()
                        return
                    L15:
                        r0 = 0
                        goto L6
                    L17:
                        r0 = 1
                        X.C13HX.LIZ = r0
                        java.lang.String r0 = "package is not found"
                        X.C13HX.LIZIZ = r0
                        com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType.Life
                        com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
                        goto Lf
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C13F3.LIZ(boolean, X.0USI):void");
                }
            });
        }
    }
}

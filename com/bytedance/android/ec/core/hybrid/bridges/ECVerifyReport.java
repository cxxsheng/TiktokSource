package com.bytedance.android.ec.core.hybrid.bridges;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.attribution.ActionTrackerPlugin;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.local.api.ErrorType;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECLocalServiceKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECVerifyReport extends ECBaseBridgeMethod {
    public final String a = "ecVerifyReport";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    static {
        new Object() { // from class: X.0CPW
        };
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(final JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("errorContent");
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("errorList");
                if (jSONArrayOptJSONArray != null) {
                    try {
                        if (jSONArrayOptJSONArray.length() > 0) {
                            UUID uuidRandomUUID = UUID.randomUUID();
                            IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
                            if (iECMonitorService != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("params");
                                final String strOptString2 = jSONObjectOptJSONObject.optString("context");
                                final String strOptString3 = jSONObjectOptJSONObject.optString("errorEvent");
                                final JSONObject btmChain = ActionTrackerPlugin.Companion.getINSTANCE().getBtmChain();
                                final StringBuilder sb = new StringBuilder();
                                final StringBuilder sb2 = new StringBuilder();
                                final StringBuilder sb3 = new StringBuilder();
                                final Ref.IntRef intRef = new Ref.IntRef();
                                intRef.element = 1;
                                int length = jSONArrayOptJSONArray.length();
                                for (int i = 0; i < length; i++) {
                                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                                    String strOptString4 = jSONObject.optString("name");
                                    String strOptString5 = jSONObject.optString("msg");
                                    final int iOptInt = jSONObject.optInt("level");
                                    final String strOptString6 = jSONObject.optString("owner");
                                    final String strOptString7 = jSONObject.optString("errorType");
                                    final String strOptString8 = jSONObject.optString("attribute");
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("error_event", strOptString3);
                                    jSONObject2.put("owner", strOptString6);
                                    jSONObject2.put("msg", strOptString5);
                                    jSONObject2.put("name", strOptString4);
                                    jSONObject2.put("error_id", uuidRandomUUID);
                                    jSONObject2.put("level", iOptInt);
                                    jSONObject2.put(PushMessageHelper.ERROR_TYPE, strOptString7);
                                    jSONObject2.put("attribute", strOptString8);
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("params", strOptString);
                                    jSONObject3.put("context", strOptString2);
                                    jSONObject3.put("btm_chain", btmChain);
                                    iECMonitorService.monitorEvent("ecom_vmsdk_check_param", jSONObject2, null, jSONObject3);
                                    ECLocalServiceKt.runLocal(new Function0<Unit>() { // from class: com.bytedance.android.ec.core.hybrid.bridges.ECVerifyReport$handle$1$1$1$3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            int i2;
                                            String strOptString9;
                                            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(strOptString7);
                                            if (jSONObjectOrNull != null) {
                                                Ref.IntRef intRef2 = intRef;
                                                String str = strOptString6;
                                                String str2 = strOptString8;
                                                int i3 = iOptInt;
                                                StringBuilder sb4 = sb2;
                                                StringBuilder sb5 = sb;
                                                StringBuilder sb6 = sb3;
                                                String strOptString10 = jSONObjectOrNull.optString("errorKey");
                                                StringBuilder sb7 = new StringBuilder();
                                                StringBuilder sb8 = StringBuilderCache.get();
                                                sb8.append("异常参数");
                                                int i4 = intRef2.element;
                                                intRef2.element = i4 + 1;
                                                sb8.append(i4);
                                                sb8.append(":[");
                                                sb8.append(strOptString10);
                                                sb7.append(StringBuilderCache.release(sb8));
                                                JSONArray jSONArrayOptJSONArray2 = jSONObjectOrNull.optJSONArray("children");
                                                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                                                    String strOptString11 = jSONObjectOrNull.optString("name");
                                                    StringBuilder sb9 = StringBuilderCache.get();
                                                    sb9.append(':');
                                                    sb9.append(strOptString11);
                                                    sb9.append(']');
                                                    sb7.append(StringBuilderCache.release(sb9));
                                                }
                                                while (true) {
                                                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                                                        break;
                                                    }
                                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(0);
                                                    String strOptString12 = jSONObjectOptJSONObject2.optString("errorKey");
                                                    StringBuilder sb10 = StringBuilderCache.get();
                                                    sb10.append('.');
                                                    sb10.append(strOptString12);
                                                    sb7.append(StringBuilderCache.release(sb10));
                                                    jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("children");
                                                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                                                        String strOptString13 = jSONObjectOptJSONObject2.optString("name");
                                                        StringBuilder sb11 = StringBuilderCache.get();
                                                        sb11.append(':');
                                                        sb11.append(strOptString13);
                                                        sb11.append(']');
                                                        sb7.append(StringBuilderCache.release(sb11));
                                                    }
                                                }
                                                sb7.append(" [负责人]: " + str);
                                                JSONArray jSONArrayOrNull = StringExtensionsKt.toJSONArrayOrNull(str2);
                                                if (jSONArrayOrNull != null) {
                                                    int length2 = jSONArrayOrNull.length();
                                                    for (i2 = 0; i2 < length2; i2++) {
                                                        JSONObject jSONObject4 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOrNull, i2);
                                                        Intrinsics.checkNotNullExpressionValue(jSONObject4, "getJSONObject(...)");
                                                        String strOptString14 = jSONObject4.optString("errorKey");
                                                        JSONObject jSONObjectOptJSONObject3 = jSONObject4.optJSONObject("info");
                                                        if (jSONObjectOptJSONObject3 != null) {
                                                            strOptString9 = jSONObjectOptJSONObject3.optString(MiPushCommandMessage.KEY_REASON);
                                                        } else {
                                                            strOptString9 = null;
                                                        }
                                                        sb7.append("\n归因:[" + strOptString14 + "]: " + strOptString9);
                                                    }
                                                }
                                                if (i3 != 1) {
                                                    if (i3 != 2) {
                                                        sb6.append((CharSequence) sb7);
                                                        sb6.append("\n");
                                                    } else {
                                                        sb5.append((CharSequence) sb7);
                                                        sb5.append("\n");
                                                    }
                                                } else {
                                                    sb4.append((CharSequence) sb7);
                                                    sb4.append("\n");
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    });
                                }
                                ECLocalServiceKt.runLocal(new Function0<Unit>() { // from class: com.bytedance.android.ec.core.hybrid.bridges.ECVerifyReport$handle$1$1$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        boolean z;
                                        IECLocalService eCLocalService;
                                        IECLocalService eCLocalService2;
                                        IECLocalService eCLocalService3;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("场景 ");
                                        sb4.append(strOptString3);
                                        sb4.append('\n');
                                        String strRelease = StringBuilderCache.release(sb4);
                                        if (sb.length() > 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z && (eCLocalService3 = ECLocalService.INSTANCE.getInstance()) != null) {
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append(strRelease);
                                            sb5.append((Object) sb);
                                            IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService3, "EC_VERIFY_REPORT", StringBuilderCache.release(sb5), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("verify_btm_list", String.valueOf(btmChain)), TuplesKt.to("verify_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params)), TuplesKt.to("context", strOptString2)), null, ErrorType.WARING, 8, null);
                                        }
                                        if (sb2.length() > 0 && (eCLocalService2 = ECLocalService.INSTANCE.getInstance()) != null) {
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append(strRelease);
                                            sb6.append((Object) sb2);
                                            IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService2, "EC_VERIFY_REPORT", StringBuilderCache.release(sb6), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("verify_btm_list", String.valueOf(btmChain)), TuplesKt.to("verify_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params)), TuplesKt.to("context", strOptString2)), null, ErrorType.WARING, 8, null);
                                        }
                                        if (sb3.length() > 0 && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null) {
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append(strRelease);
                                            sb7.append((Object) sb3);
                                            IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService, "EC_VERIFY_REPORT", StringBuilderCache.release(sb7), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("verify_btm_list", String.valueOf(btmChain)), TuplesKt.to("verify_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params)), TuplesKt.to("context", strOptString2)), null, ErrorType.NOTIFY, 8, null);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.bri.ecv9", "h", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                        iReturn.onFailed(0, null);
                    }
                    try {
                        iReturn.onSuccess(null);
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.bri.ecv9", "h", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                        iReturn.onFailed(0, null);
                    }
                }
                iReturn.onSuccess(null);
                return;
            }
        } catch (Exception e3) {
            e = e3;
        }
        iReturn.onFailed(0, null);
    }
}

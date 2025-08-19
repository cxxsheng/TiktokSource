package com.bytedance.android.ec.core.hybrid.prefetch;

import X.C0D8D;
import X.C0NHP;
import X.C613970Nvs;
import X.C614010Nvw;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchMethod;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class NativePrefetchMethod extends ECBaseBridgeMethod {
    public static final C0D8D b = new C0D8D();
    public final String a;

    public NativePrefetchMethod() {
        this(null, 1, null);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(final JSONObject params, final ECBaseBridgeMethod.IReturn iReturn) {
        C614010Nvw c614010Nvw;
        int iIntValue;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String requestId = params.optString("requestId");
        String apiKey = params.optString("api_key");
        boolean zOptBoolean = params.optBoolean("fix_callback", false);
        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
        if (loaderUtils.isNotNullOrEmpty(requestId) && loaderUtils.isNotNullOrEmpty(apiKey)) {
            NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
            Intrinsics.checkNotNull(requestId);
            Intrinsics.checkNotNull(apiKey);
            ECBaseBridgeMethod.IReturn iReturn2 = new ECBaseBridgeMethod.IReturn() { // from class: X.0D8J
                @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
                public final void onSuccess(Object obj) {
                    iReturn.onSuccess(obj);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
                public final void onRawSuccess(JSONObject jSONObject) {
                    NativePrefetchMethod nativePrefetchMethod = this;
                    JSONObject jSONObject2 = params;
                    nativePrefetchMethod.getClass();
                    if (jSONObject2 != null) {
                        try {
                            Integer numValueOf = Integer.valueOf(jSONObject2.optInt("jsb_invoke_back_mode", 0));
                            if (numValueOf != null && numValueOf.intValue() > 0 && jSONObject != null) {
                                jSONObject.putOpt("__jsb_invoke_back_mode", 1);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat22", "afla", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    iReturn.onRawSuccess(jSONObject);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
                public final void onFailed(int i, String str) {
                    iReturn.onFailed(i, str);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
                public final void onSuccess(Object obj, int i, String str) {
                    iReturn.onSuccess(obj, i, str);
                }
            };
            nativePrefetchUtil.getClass();
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            NativePrefetch nativePrefetch = NativePrefetchUtil.LIZ.get(requestId);
            if (nativePrefetch == null) {
                if (zOptBoolean) {
                    C0D8D c0d8d = b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prefetch task not found! request_id=");
                    sb.append(requestId);
                    sb.append(", api_key=");
                    sb.append(apiKey);
                    String strRelease = StringBuilderCache.release(sb);
                    JSONObject jSONObject = new JSONObject();
                    c0d8d.getClass();
                    C0D8D.LIZ(iReturn2, strRelease, jSONObject);
                    return;
                }
                return;
            }
            synchronized (nativePrefetch) {
                C0NHP c0nhpLJII = nativePrefetch.LJII(apiKey);
                c0nhpLJII.LJ(Long.valueOf(System.currentTimeMillis()));
                C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) nativePrefetch.LIZJ).get(apiKey);
                if (c613970Nvs != null) {
                    c613970Nvs.LIZJ = c0nhpLJII;
                }
                if (nativePrefetch.LIZJ.containsKey(apiKey)) {
                    C613970Nvs c613970Nvs2 = (C613970Nvs) ((LinkedHashMap) nativePrefetch.LIZJ).get(apiKey);
                    if (c613970Nvs2 != null && (c614010Nvw = c613970Nvs2.LIZIZ) != null) {
                        int i = c614010Nvw.LIZIZ;
                        if (i == 1) {
                            C0NHP c0nhpLJII2 = nativePrefetch.LJII(apiKey);
                            c0nhpLJII2.LIZLLL(Long.valueOf(System.currentTimeMillis()));
                            C613970Nvs c613970Nvs3 = (C613970Nvs) ((LinkedHashMap) nativePrefetch.LIZJ).get(apiKey);
                            if (c613970Nvs3 != null) {
                                c613970Nvs3.LIZJ = c0nhpLJII2;
                            }
                            nativePrefetch.LJJIFFI(apiKey, c614010Nvw, iReturn2);
                        } else {
                            Integer numValueOf = Integer.valueOf(i);
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = 2;
                            }
                            nativePrefetch.LIZLLL(apiKey, iIntValue, iReturn2, "");
                        }
                    } else {
                        C613970Nvs c613970Nvs4 = (C613970Nvs) ((LinkedHashMap) nativePrefetch.LIZJ).get(apiKey);
                        if (c613970Nvs4 != null) {
                            c613970Nvs4.LIZ = iReturn2;
                        }
                    }
                    C613970Nvs c613970Nvs5 = (C613970Nvs) ((LinkedHashMap) nativePrefetch.LIZJ).get(apiKey);
                    if (c613970Nvs5 != null) {
                        c613970Nvs5.LIZIZ = null;
                    }
                } else {
                    nativePrefetch.LIZLLL(apiKey, 3, iReturn2, "not find this request id");
                }
            }
            return;
        }
        if (!zOptBoolean) {
            return;
        }
        C0D8D c0d8d2 = b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalid params! request_id=");
        sb2.append(requestId);
        sb2.append(", api_key=");
        sb2.append(apiKey);
        String strRelease2 = StringBuilderCache.release(sb2);
        JSONObject jSONObject2 = new JSONObject();
        c0d8d2.getClass();
        C0D8D.LIZ(iReturn, strRelease2, jSONObject2);
    }

    public NativePrefetchMethod(String name, int i, DefaultConstructorMarker defaultConstructorMarker) {
        name = (i & 1) != 0 ? "nativePrefetch" : name;
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = name;
    }
}

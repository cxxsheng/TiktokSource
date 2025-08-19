package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338210D7o extends ECBaseBridgeMethod {
    public final String a;

    public C338210D7o() {
        this(0);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    public C338210D7o(int i) {
        this.a = "prefetchWithImages";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handleWithCallContext(JSONObject params, ECBaseBridgeMethod.IReturn iReturn, CallContext callContext) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            Intrinsics.checkNotNull(callContext);
            LIZ(params, iReturn, callContext);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.bri.ecp20", "hwcalcon5", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(0, "invoke hookFetch() failed");
            EnsureManager.ensureNotReachHere(e, "ec_mall_prefetch_image_jsb_invoke_failed");
        }
    }

    public static void LIZ(final JSONObject jSONObject, final ECBaseBridgeMethod.IReturn iReturn, CallContext callContext) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException {
        Field declaredField;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method");
        Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
        Class superclass = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getSuperclass();
        if (superclass != null) {
            declaredField = superclass.getDeclaredField("callback");
        } else {
            declaredField = null;
        }
        if (declaredField != null) {
            declaredField.setAccessible(true);
        }
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.web.jsbridge2.BaseStatefulMethod$Callback");
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C338210D7o.class.getClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2}, new InvocationHandler(iReturn, jSONObject) { // from class: X.0DTY
            public final ECBaseBridgeMethod.IReturn a;
            public final JSONObject b;

            {
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Intrinsics.checkNotNullParameter(jSONObject, "requestParams");
                this.a = iReturn;
                this.b = jSONObject;
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
            @Override // java.lang.reflect.InvocationHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invoke(java.lang.Object r15, java.lang.reflect.Method r16, java.lang.Object[] r17) {
                /*
                    r14 = this;
                    java.lang.String r3 = "optString(...)"
                    r2 = 0
                    r4 = r17
                    if (r4 == 0) goto L84
                    int r0 = r4.length
                    if (r0 != 0) goto L39
                    r0 = 1
                Lb:
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L84
                    r0 = r4[r2]
                    boolean r0 = r0 instanceof org.json.JSONObject
                    if (r0 == 0) goto L84
                    if (r16 == 0) goto L1d
                    java.lang.String r1 = r16.getName()
                    if (r1 != 0) goto L1f
                L1d:
                    java.lang.String r1 = ""
                L1f:
                    java.lang.String r0 = "onSucceed"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L78
                    r4 = r4[r2]
                    java.lang.String r0 = "null cannot be cast to non-null type org.json.JSONObject"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
                    org.json.JSONObject r4 = (org.json.JSONObject) r4
                    java.lang.String r0 = "raw"
                    org.json.JSONObject r2 = r4.optJSONObject(r0)
                    if (r2 == 0) goto La2
                    goto L3b
                L39:
                    r0 = 0
                    goto Lb
                L3b:
                    com.bytedance.android.ec.host.api.core.api.ImagePreloadConfig r5 = new com.bytedance.android.ec.host.api.core.api.ImagePreloadConfig     // Catch: java.lang.Throwable -> L8c
                    org.json.JSONObject r1 = r14.b     // Catch: java.lang.Throwable -> L8c
                    java.lang.String r0 = "bizTag"
                    java.lang.String r6 = r1.optString(r0)     // Catch: java.lang.Throwable -> L8c
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)     // Catch: java.lang.Throwable -> L8c
                    org.json.JSONObject r1 = r14.b     // Catch: java.lang.Throwable -> L8c
                    java.lang.String r0 = "sceneTag"
                    java.lang.String r7 = r1.optString(r0)     // Catch: java.lang.Throwable -> L8c
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r3)     // Catch: java.lang.Throwable -> L8c
                    r8 = 0
                    org.json.JSONObject r9 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L8c
                    r9.<init>()     // Catch: java.lang.Throwable -> L8c
                    org.json.JSONObject r1 = r14.b     // Catch: java.lang.Throwable -> L8c
                    java.lang.String r0 = "imageConfigTag"
                    java.lang.String r10 = r1.optString(r0)     // Catch: java.lang.Throwable -> L8c
                    org.json.JSONObject r1 = r14.b     // Catch: java.lang.Throwable -> L8c
                    java.lang.String r0 = "ecPreloadConfig"
                    java.lang.String r11 = r1.optString(r0)     // Catch: java.lang.Throwable -> L8c
                    r12 = 0
                    com.facebook.imagepipeline.common.Priority r13 = com.facebook.imagepipeline.common.Priority.MEDIUM     // Catch: java.lang.Throwable -> L8c
                    r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L8c
                    X.C0O9X.LIZJ(r12, r2, r5)     // Catch: java.lang.Throwable -> L8c
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8c
                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L8c
                    goto L9f
                L78:
                    com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod$IReturn r1 = r14.a
                    r0 = r4[r2]
                    java.lang.String r0 = r0.toString()
                    r1.onFailed(r2, r0)
                    goto La7
                L84:
                    com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod$IReturn r1 = r14.a
                    java.lang.String r0 = "delegate BaseStatefulMethod$Callback failed"
                    r1.onFailed(r2, r0)
                    goto La7
                L8c:
                    r5 = move-exception
                    java.lang.String r3 = "c.b.a.e.co.hy.bri.ecp17"
                    java.lang.String r2 = "inv1"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r5)
                    kotlin.Result.m1866constructorimpl(r0)
                L9f:
                    kotlin.Result.m1865boximpl(r0)
                La2:
                    com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod$IReturn r0 = r14.a
                    r0.onRawSuccess(r4)
                La7:
                    java.lang.Object r0 = new java.lang.Object
                    r0.<init>()
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0DTY.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
            }
        });
        Intrinsics.checkNotNullExpressionValue(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, "newProxyInstance(...)");
        if (declaredField != null) {
            declaredField.set(objNewInstance, objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
        }
        Method declaredMethod = objNewInstance.getClass().getDeclaredMethod("invoke", JSONObject.class, CallContext.class);
        declaredMethod.setAccessible(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[]{jSONObject, callContext});
    }
}

package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.network.model.XRequestMethodParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KRP, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C0KRP extends XCoreBridgeMethod {
    public final String a = "x.request";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PROTECT;

    public abstract void LIZ(XRequestMethodParamModel xRequestMethodParamModel, C0KRO c0kro, XBridgePlatformType xBridgePlatformType);

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final Class<XRequestMethodParamModel> provideParamModel() {
        return XRequestMethodParamModel.class;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final Class<C0KR6> provideResultModel() {
        return C0KR6.class;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String strOptString = XCollectionsKt.optString(params, "url", "");
        if (strOptString.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String strOptString2 = XCollectionsKt.optString(params, "method", "");
            if (strOptString2.length() != 0) {
                XDynamic xDynamic = params.get("body");
                XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(params, "params", null);
                XReadableMap xReadableMapOptMap2 = XCollectionsKt.optMap(params, "header", null);
                String strOptString3 = XCollectionsKt.optString(params, "bodyType", "");
                boolean zOptBoolean = XCollectionsKt.optBoolean(params, "addCommonParams", true);
                XRequestMethodParamModel xRequestMethodParamModel = new XRequestMethodParamModel();
                xRequestMethodParamModel.setUrl(strOptString);
                xRequestMethodParamModel.LIZIZ = strOptString2;
                xRequestMethodParamModel.LIZLLL = xDynamic;
                xRequestMethodParamModel.LJFF = xReadableMapOptMap;
                xRequestMethodParamModel.LJI = xReadableMapOptMap2;
                xRequestMethodParamModel.LJ = strOptString3;
                xRequestMethodParamModel.LIZJ = zOptBoolean;
                LIZ(xRequestMethodParamModel, new C0KRO(this, xRequestMethodParamModel, type, callback), type);
                return;
            }
        }
        LIZIZ(XCollectionsKt.optString(params, "method", ""), -3, XCollectionsKt.optString(params, "url", ""), "Invalid params", type.name(), -1);
        XCoreBridgeMethod.onFailure$default(this, callback, -3, null, null, 12, null);
    }

    public final void LIZIZ(final String str, final int i, final String str2, final String str3, final String str4, final Integer num) {
        provideContext(XBaseRuntime.class);
        XBaseRuntime.Companion.getINSTANCE();
        ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
        Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
        normalExecutor.execute(new Runnable() { // from class: X.0KPP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iIntValue;
                XBaseRuntime instance;
                IHostLogDepend iHostLogDepend;
                String str5 = str;
                String str6 = str2;
                Integer num2 = num;
                int i2 = i;
                String str7 = str3;
                String str8 = str4;
                C0KRP c0krp = this;
                try {
                    Pair[] pairArr = new Pair[6];
                    pairArr[0] = TuplesKt.to("method", str5);
                    pairArr[1] = TuplesKt.to("url", str6);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    pairArr[2] = TuplesKt.to("statusCode", Integer.valueOf(iIntValue));
                    pairArr[3] = TuplesKt.to("requestErrorCode", Integer.valueOf(i2));
                    pairArr[4] = TuplesKt.to("requestErrorMsg", str7);
                    pairArr[5] = TuplesKt.to("platform", str8);
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    c0krp.getClass();
                    XBaseRuntime xBaseRuntime = (XBaseRuntime) c0krp.provideContext(XBaseRuntime.class);
                    Unit unitReportJSBFetchError = null;
                    if ((xBaseRuntime != null && (iHostLogDepend = xBaseRuntime.LIZIZ) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostLogDepend = instance.LIZIZ) != null)) {
                        unitReportJSBFetchError = iHostLogDepend.reportJSBFetchError(c0krp.getContextProviderFactory(), mapMutableMapOf);
                    }
                    Result.m1866constructorimpl(unitReportJSBFetchError);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.xb.n.ba.AbsXRequestMethod$reportAbsJSBFetchError$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }
}

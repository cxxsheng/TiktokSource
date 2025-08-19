package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C516570K7o extends AbstractC516540K7l {
    public static final /* synthetic */ int d = 0;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Object objCreateFailure;
        InterfaceC516560K7n params = (InterfaceC516560K7n) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String url = params.getUrl();
        try {
            objCreateFailure = Uri.parse(url);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.loc76", "h", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        if (url != null && url.length() != 0 && objCreateFailure != null) {
            final AFLambdaS309S0000000_12 onSuccess = AFLambdaS309S0000000_12.get$arr$(367);
            final AFLambdaS356S0000000_4 onFailed = AFLambdaS356S0000000_4.get$arr$(518);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailed, "onFailed");
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0pjP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure2;
                    Object objCreateFailure3;
                    boolean zAreEqual;
                    String strLIZ;
                    Function1<Throwable, Unit> function1 = onFailed;
                    String str = url;
                    Function0<Unit> function0 = onSuccess;
                    try {
                        try {
                            objCreateFailure3 = Uri.parse(str);
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.br.xb.LocalLifePreloadResourceMethod$Companion$preload$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        C1528520pln c1528520pln = null;
                        if (Result.m1872isFailureimpl(objCreateFailure3)) {
                            objCreateFailure3 = null;
                        }
                        Uri uri = (Uri) objCreateFailure3;
                        if (uri == null) {
                            function1.invoke(new IllegalStateException("parseUri failed"));
                        } else {
                            String queryParameter = uri.getQueryParameter("use_rl_code_cache_source_url_style");
                            if (queryParameter != null) {
                                zAreEqual = Intrinsics.areEqual(queryParameter, ProfileManager.VERSION);
                            } else {
                                zAreEqual = false;
                            }
                            Forest forest = ForestLoader.INSTANCE.getDefault();
                            if (forest != null) {
                                boolean booleanQueryParameter = uri.getBooleanQueryParameter("enable_lynx_predecode", false);
                                int i = C516570K7o.d;
                                String cdn = ExtKt.getCDN(uri, "default_bid");
                                if (cdn == null || cdn.length() == 0 || cdn == null) {
                                    cdn = str;
                                }
                                PreloadType preloadType = PreloadType.LYNX;
                                if (booleanQueryParameter) {
                                    if (zAreEqual) {
                                        C1GFB.LIZ.getClass();
                                        strLIZ = C1GFB.LIZJ(str);
                                    } else {
                                        strLIZ = C605202Hn.LIZ(uri);
                                    }
                                    c1528520pln = new C1528520pln(strLIZ, 2);
                                }
                                forest.preload(cdn, null, preloadType, c1528520pln, null, null, null, null, 0, null);
                                function0.invoke();
                            }
                        }
                        objCreateFailure2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.p.br.xb.LocalLifePreloadResourceMethod$Companion$preload$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    Function1<Throwable, Unit> function12 = onFailed;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                    if (thM1869exceptionOrNullimpl != null) {
                        function12.invoke(thM1869exceptionOrNullimpl);
                    }
                }
            });
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC516550K7m.class);
            ((InterfaceC516550K7m) xBaseModelCreateXModel).setCode(1);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "url is null", null, 4, null);
    }
}

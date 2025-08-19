package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.locallife.dito.common.request.DowngradeReason;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0jex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293640jex implements Interceptor {
    public static final boolean b = DitoCommonSettings.LIZ().getDitoChunkInterceptorCheckState();
    public final Function1<Throwable, Unit> a;

    public C1293640jex(Function1 function1) {
        this.a = function1;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) throws JSONException {
        String str;
        Object next;
        InterfaceC1293630jew interfaceC1293630jew;
        Function1<Throwable, Unit> function1;
        boolean z;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Intrinsics.checkNotNullExpressionValue(request, "chain.request()");
        if (b) {
            MutableRequest mutableRequest = new MutableRequest(request);
            String strLIZJ = mutableRequest.LIZJ.LIZJ("Dito-Use-Chunk");
            if (strLIZJ == null) {
                strLIZJ = "-2";
            }
            String url = request.getUrl();
            if (url != null && StringsKt__StringsKt.contains((CharSequence) url, (CharSequence) "dito_retry", true)) {
                z = true;
            } else {
                z = false;
            }
            if (!C1293740jf7.LIZ(z)) {
                strLIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            boolean z2 = mutableRequest.LJI;
            try {
                boolean zAreEqual = Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION);
                if (z2 != zAreEqual) {
                    Field declaredField = Request.class.getDeclaredField("responseStreaming");
                    declaredField.setAccessible(true);
                    declaredField.set(request, Boolean.valueOf(zAreEqual));
                    mutableRequest.LJI = zAreEqual;
                }
                if (zAreEqual) {
                    mutableRequest.LIZJ.LJFF("Dito-Use-Chunk", strLIZJ);
                } else {
                    mutableRequest.LIZJ.LJ("Dito-Use-Chunk");
                }
                mutableRequest.LIZIZ(C1293650jey.class, new C1293650jey(strLIZJ, null));
                Result.m1866constructorimpl(mutableRequest);
                objCreateFailure = mutableRequest;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.req1.chu5", "hre", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                mutableRequest.LJI = z2;
                if (!Intrinsics.areEqual(ProfileManager.VERSION, strLIZJ)) {
                    mutableRequest.LIZJ.LJ("Dito-Use-Chunk");
                } else {
                    mutableRequest.LIZJ.LJFF("Dito-Use-Chunk", strLIZJ);
                }
                mutableRequest.LIZIZ(C1293650jey.class, new C1293650jey("-3", thM1869exceptionOrNullimpl));
            }
            request = mutableRequest.LIZ();
        }
        SsResponse<?> response = chain.proceed(request);
        String str2 = "";
        if (response != null) {
            Object objBody = response.body();
            if ((objBody instanceof InterfaceC1293630jew) && (interfaceC1293630jew = (InterfaceC1293630jew) objBody) != null) {
                C1293650jey c1293650jey = (C1293650jey) request.tag(C1293650jey.class);
                if (c1293650jey != null) {
                    interfaceC1293630jew.getExtra().put("Dito-Use-Chunk", c1293650jey.LIZ);
                    if (Intrinsics.areEqual(c1293650jey.LIZ, "-3") && (function1 = this.a) != null) {
                        function1.invoke(c1293650jey.LIZIZ);
                    }
                }
                interfaceC1293630jew.getExtra().put("content-type", C442600HHb.LIZ(response, "content-type", false, 6));
                Map<String, Object> extra = interfaceC1293630jew.getExtra();
                String url2 = request.getUrl();
                if (url2 == null) {
                    url2 = "";
                }
                extra.put("url", url2);
                interfaceC1293630jew.getExtra().put("x-tt-logid", C442600HHb.LIZ(response, "x-tt-logid", false, 6));
                interfaceC1293630jew.getExtra().put("tt_api_type", C442600HHb.LIZ(response, "tt_api_type", false, 6));
                if (Intrinsics.areEqual(interfaceC1293630jew.getExtra().get("tt_api_type"), "0")) {
                    interfaceC1293630jew.LIZIZ(DowngradeReason.SELF_DOWNGRADE);
                } else if (Intrinsics.areEqual(interfaceC1293630jew.getExtra().get("tt_api_type"), GeckoXAdapter.INVALID_BUCKET_ID)) {
                    interfaceC1293630jew.LIZIZ(DowngradeReason.NOT_OPEN);
                } else if (!StringsKt__StringsJVMKt.equals("STREAM_FORECAST", C442600HHb.LIZ(response, "tt_api_type", true, 2), true)) {
                    interfaceC1293630jew.LIZIZ(DowngradeReason.RESPONSE_NOT_SUPPORT);
                } else {
                    interfaceC1293630jew.enable();
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(response, "response");
        Intrinsics.checkNotNullParameter(request, "request");
        C1293650jey c1293650jey2 = (C1293650jey) request.tag(C1293650jey.class);
        if (c1293650jey2 != null) {
            str = c1293650jey2.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION) && request.isResponseStreaming() && !response.isSuccessful()) {
            C1293740jf7.LIZ++;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String url3 = request.getUrl();
            if (url3 != null) {
                str2 = url3;
            }
            linkedHashMap.put("url", str2);
            linkedHashMap.put("count", Integer.valueOf(C1293740jf7.LIZ + C1293740jf7.LIZIZ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(response.code());
            sb.append(',');
            sb.append(response.message());
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, StringBuilderCache.release(sb));
            List<Header> listHeaders = response.headers();
            Intrinsics.checkNotNullExpressionValue(listHeaders, "headers()");
            Iterator<T> it = listHeaders.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsJVMKt.equals("x-tt-logid", ((Header) next).getName(), true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Header header = (Header) next;
            if (header != null) {
                String name = header.getName();
                Intrinsics.checkNotNullExpressionValue(name, "name");
                String value = header.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "value");
                linkedHashMap.put(name, value);
            }
            C1293740jf7.LIZIZ(linkedHashMap);
        }
        return response;
    }
}

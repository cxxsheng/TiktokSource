package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.network.XRequestMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.lynx.react.bridge.JavaOnlyMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ajF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950340ajF {
    public static final void LIZ(final C950390ajK params, final Function1<? super C949870aiU, Unit> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            C950350ajG c950350ajG = new C950350ajG(new C1508310pFC("rts:name", new JavaOnlyMap(), ""), null);
            CompletionBlock<C0KPH> completionBlock = new CompletionBlock<C0KPH>() { // from class: X.0ajI
                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                public final /* bridge */ /* synthetic */ void onRawSuccess(XBaseResultModel xBaseResultModel) {
                }

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                public final void onSuccess(XBaseResultModel result, String msg) {
                    Map map;
                    String str;
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Map<String, Object> mapConvert = result.convert();
                    if (mapConvert == null) {
                        mapConvert = new LinkedHashMap<>();
                    }
                    JavaOnlyMap javaOnlyMapLIZLLL = C1516310pS6.LIZLLL(mapConvert);
                    Object obj = javaOnlyMapLIZLLL.get("response");
                    String str2 = null;
                    if (obj instanceof Map) {
                        map = (Map) obj;
                    } else {
                        map = null;
                    }
                    if (map != null) {
                        javaOnlyMapLIZLLL.put("responseString", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
                    }
                    Function1<C949870aiU, Unit> function1 = callback;
                    Object obj2 = javaOnlyMapLIZLLL.get("msg");
                    if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                        str = "";
                    }
                    boolean z = javaOnlyMapLIZLLL.get("httpCode") instanceof Integer;
                    boolean z2 = javaOnlyMapLIZLLL.get("clientCode") instanceof Integer;
                    Object obj3 = javaOnlyMapLIZLLL.get("header");
                    if (obj3 == null) {
                        obj3 = null;
                    }
                    Object obj4 = javaOnlyMapLIZLLL.get("response");
                    if (obj4 == null) {
                        obj4 = null;
                    }
                    boolean z3 = javaOnlyMapLIZLLL.get("rawResponse") instanceof String;
                    boolean z4 = javaOnlyMapLIZLLL.get("prefetchStatus") instanceof Integer;
                    boolean z5 = javaOnlyMapLIZLLL.get("responseType") instanceof Integer;
                    Object obj5 = javaOnlyMapLIZLLL.get("responseString");
                    if (obj5 instanceof String) {
                        str2 = (String) obj5;
                    }
                    function1.invoke(new C949870aiU(1, str, new C949860aiT(obj3, obj4, str2)));
                }

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                public final void onFailure(int i, String msg, XBaseResultModel xBaseResultModel) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    callback.invoke(new C949870aiU(0, msg, null));
                }
            };
            new XRequestMethod().handle(new InterfaceC522440KUd(params) { // from class: X.0ajJ
                public final boolean LIZ;
                public final Object LIZIZ;
                public final String LIZJ;
                public final Map<String, ? extends Object> LIZLLL;
                public final Boolean LJ;
                public final Number LJFF;
                public final String LJI;
                public final Map<String, Object> LJII;
                public final Number LJIIIIZZ;
                public final String LJIIIZ;
                public final String LJIIJ;
                public final Boolean LJIIJJI;
                public final Boolean LJIIL;

                @Override // X.InterfaceC522440KUd
                public final Map<String, Object> getExtraInfo() {
                    return null;
                }

                @Override // X.InterfaceC522440KUd
                public final boolean getAddCommonParams() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC522440KUd
                public final Object getBody() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC522440KUd
                public final String getBodyType() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC522440KUd
                public final Map<String, Object> getHeader() {
                    return this.LIZLLL;
                }

                @Override // X.InterfaceC522440KUd
                public final Number getMaxLength() {
                    return this.LJFF;
                }

                @Override // X.InterfaceC522440KUd
                public final String getMethod() {
                    return this.LJI;
                }

                @Override // X.InterfaceC522440KUd
                public final Map<String, Object> getParams() {
                    return this.LJII;
                }

                @Override // X.InterfaceC522440KUd
                public final Number getStreamLoadType() {
                    return this.LJIIIIZZ;
                }

                @Override // X.InterfaceC522440KUd
                public final String getStreamSessionId() {
                    return this.LJIIIZ;
                }

                @Override // X.InterfaceC522440KUd
                public final String getUrl() {
                    return this.LJIIJ;
                }

                @Override // X.InterfaceC522440KUd
                public final Boolean getUsePrefetch() {
                    return this.LJIIJJI;
                }

                @Override // X.InterfaceC522440KUd
                public final Boolean getUseUIThread() {
                    return this.LJIIL;
                }

                @Override // X.InterfaceC522440KUd
                public final Boolean isCustomizedCookie() {
                    return this.LJ;
                }

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                public final Map<String, Object> convert() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("An operation is not implemented: ");
                    sb.append("Not yet implemented");
                    throw new NotImplementedError(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                public final JSONObject toJSON() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("An operation is not implemented: ");
                    sb.append("Not yet implemented");
                    throw new NotImplementedError(StringBuilderCache.release(sb));
                }

                {
                    boolean zBooleanValue;
                    Map<String, ? extends Object> map;
                    Boolean bool = params.LIZ;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    this.LIZ = zBooleanValue;
                    this.LIZIZ = params.LIZLLL;
                    this.LIZJ = "";
                    Object obj = params.LJFF;
                    if (obj instanceof Map) {
                        map = (Map) obj;
                    } else {
                        map = null;
                    }
                    this.LIZLLL = map;
                    this.LJ = params.LJIIIIZZ;
                    this.LJFF = params.LJIIJJI;
                    this.LJI = params.LIZJ;
                    Object obj2 = params.LJ;
                    this.LJII = obj2 instanceof Map ? (Map) obj2 : null;
                    this.LJIIIIZZ = params.LJIIIZ;
                    this.LJIIIZ = params.LJIIJ;
                    this.LJIIJ = params.LIZIZ;
                    this.LJIIJJI = params.LJII;
                    this.LJIIL = params.LJI;
                }
            }, c950350ajG, completionBlock);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.br.RequestImplKt", "requestImpl", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null) {
                new C949870aiU(0, message, null);
            }
        }
    }
}

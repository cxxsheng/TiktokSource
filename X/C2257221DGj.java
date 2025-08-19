package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.message.LiveByteLinkConfig;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.utils.Supplier;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257221DGj {
    public static final C2257221DGj LIZ = new C2257221DGj();
    public static boolean LIZIZ;

    @JvmStatic
    public static final void LIZ() {
        final LiveByteLinkConfig value = C2257241DGl.LIZ.getValue();
        if (value.getEnableBytelink()) {
            LIZIZ();
            InterfaceC938860aQj interfaceC938860aQj = new InterfaceC938860aQj() { // from class: X.0aQg
                @Override // X.InterfaceC938860aQj
                public final Object LIZ(String method, byte[] payload) {
                    IProtoDecoder protoDecoder;
                    IMiddlewareNetworkService iMiddlewareNetworkService;
                    Intrinsics.checkNotNullParameter(method, "method");
                    Intrinsics.checkNotNullParameter(payload, "payload");
                    Class cls = (Class) ((ConcurrentHashMap) C938850aQi.LIZ).get(method);
                    Object objDecode = null;
                    if (cls != null && (iMiddlewareNetworkService = (IMiddlewareNetworkService) ServiceManager.getService(IMiddlewareNetworkService.class)) != null) {
                        protoDecoder = iMiddlewareNetworkService.getProtoDecoder(cls);
                    } else {
                        protoDecoder = null;
                    }
                    if (protoDecoder != null) {
                        ProtoReader protoReader = new ProtoReader();
                        try {
                            protoReader.setup(new C12XH(payload));
                            objDecode = protoDecoder.decode(protoReader);
                            return objDecode;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mes.HostLivePBDecoder", "dec", "java/lang/Throwable", ProfileManager.VERSION);
                            ALogger.i("HostLivePBDecoder", O.C("decode error, e: ", th.getMessage()));
                            return objDecode;
                        }
                    }
                    ALogger.i("HostLivePBDecoder", "value decoder is null");
                    return null;
                }
            };
            Retrofit retrofit = MessagePlatform.LIZ;
            ((CopyOnWriteArrayList) MessagePlatform.LJ).add(interfaceC938860aQj);
            MessagePlatform.injectCommonParamsSupplier(new Supplier() { // from class: X.0mub
                @Override // com.ss.ugc.live.sdk.platform.utils.Supplier
                public final Object get() {
                    Map<String, String> commonParams;
                    IMiddlewareNetworkService iMiddlewareNetworkService = (IMiddlewareNetworkService) ServiceManager.getService(IMiddlewareNetworkService.class);
                    if (iMiddlewareNetworkService == null || (commonParams = iMiddlewareNetworkService.getCommonParams()) == null) {
                        return new HashMap();
                    }
                    return commonParams;
                }
            });
            MessagePlatform.LIZ().LIZIZ(new C1DIQ() { // from class: X.1DGn
                @Override // X.C1DIQ
                public final boolean LIZ() {
                    return value.LIZ();
                }

                @Override // X.C1DIQ
                public final boolean LIZIZ() {
                    return value.LIZIZ();
                }

                @Override // X.C1DIQ
                public final boolean LIZJ() {
                    return value.LIZJ();
                }

                @Override // X.C1DIQ
                public final boolean LIZLLL() {
                    return value.LIZLLL();
                }
            });
            MessagePlatform.LIZ().start();
        }
    }

    @JvmStatic
    public static final void LIZIZ() {
        if (!LIZIZ) {
            C2257101DFx c2257101DFx = new C2257101DFx();
            Retrofit retrofit = MessagePlatform.LIZ;
            MessagePlatform.LIZIZ = c2257101DFx;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append("webcast.amemv.com");
            Retrofit retrofitCreateRetrofit = RetrofitUtils.createRetrofit(StringBuilderCache.release(sb), (List<Interceptor>) null, (Converter.Factory) null, RxJava2CallAdapterFactory.create(), (Client.Provider) null);
            Intrinsics.checkNotNullExpressionValue(retrofitCreateRetrofit, "RetrofitUtils.createRetr…           null\n        )");
            MessagePlatform.LIZ = retrofitCreateRetrofit;
            MessagePlatform.LJI = true;
            LIZIZ = true;
        }
    }
}

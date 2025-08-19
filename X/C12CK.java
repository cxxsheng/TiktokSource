package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.12CK, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12CK {
    public static volatile C12CL LIZLLL;
    public static volatile C12CK LJ;
    public final ConcurrentHashMap<Class, Object> LIZ = new ConcurrentHashMap<>();
    public Retrofit LIZIZ;
    public Retrofit LIZJ;

    public static C12CK LIZ() {
        if (LJ == null) {
            synchronized (C12CK.class) {
                if (LJ == null) {
                    LJ = new C12CK();
                }
            }
        }
        return LJ;
    }

    public final <T> T LIZIZ(Class<T> cls) {
        T t2;
        if (!this.LIZ.contains(cls)) {
            Retrofit retrofitInstance = this.LIZIZ;
            if (retrofitInstance == null) {
                if (LIZLLL == null) {
                    retrofitInstance = this.LIZJ;
                    if (retrofitInstance == null) {
                        retrofitInstance = null;
                        try {
                            GameCPLogger.LJ("GamecpClient", "not inject retrofit provider, reflect RetrofitProvider");
                            retrofitInstance = ((C12CL) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.gamecp.common.network.biz.impl.utils.RetrofitProvider").newInstance()).getRetrofitInstance();
                            this.LIZJ = retrofitInstance;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.ba.n.gam124", "gdefret2", "java/lang/Throwable", ProfileManager.VERSION);
                            String message = th.getMessage();
                            if (TextUtils.isEmpty(message)) {
                                message = "reflect RetrofitProvider exception";
                            }
                            GameCPLogger.LIZIZ("GamecpClient", message);
                        }
                        if (retrofitInstance == null) {
                            retrofitInstance = new C12CL() { // from class: X.12LQ
                                /* JADX WARN: Removed duplicated region for block: B:11:0x0096  */
                                /* JADX WARN: Type inference failed for: r1v1, types: [X.12Jh] */
                                @Override // X.C12CL
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final com.bytedance.retrofit2.Retrofit getRetrofitInstance() {
                                    /*
                                        r10 = this;
                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                        java.lang.String r0 = "https://"
                                        r1.append(r0)
                                        com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
                                        X.12CM r0 = r0.getHostNetwork()
                                        java.lang.String r0 = r0.getHostDomain()
                                        r1.append(r0)
                                        java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                        java.lang.Boolean r2 = java.lang.Boolean.FALSE
                                        com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
                                        X.12CM r0 = r0.getHostNetwork()
                                        X.12Jh r1 = new X.12Jh
                                        r1.<init>()
                                        com.bytedance.retrofit2.Retrofit$Builder r6 = new com.bytedance.retrofit2.Retrofit$Builder
                                        r6.<init>()
                                        r6.setEndpoint(r3)
                                        com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory r0 = com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory.create()
                                        r6.addConverterFactory(r0)
                                        com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory r0 = com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory.createAsync()
                                        r6.addCallAdapterFactory(r0)
                                        X.12LT r0 = new X.12LT
                                        r0.<init>()
                                        r6.client(r0)
                                        com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor r0 = new com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor
                                        r0.<init>()
                                        r6.httpExecutor(r0)
                                        r2 = 8400100(0x802ce4, float:1.1771047E-38)
                                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
                                        if (r0 != 0) goto L96
                                        r1 = 0
                                        java.lang.Object[] r7 = new java.lang.Object[r1]
                                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
                                        if (r0 != 0) goto L96
                                        com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                        r2.<init>()
                                        com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
                                        java.lang.String r0 = "()Lcom/bytedance/retrofit2/Retrofit;"
                                        r9.<init>(r1, r0)
                                        r0 = 1950090404(0x743c04a4, float:5.9585323E31)
                                        r9.setHashTokenValue(r0)
                                        r9.psm = r1
                                        r3 = 8400100(0x802ce4, float:1.1771047E-38)
                                        java.lang.String r4 = "com/bytedance/retrofit2/Retrofit$Builder"
                                        java.lang.String r5 = "build"
                                        java.lang.String r8 = "com.bytedance.retrofit2.Retrofit"
                                        com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
                                        boolean r0 = r1.isIntercept()
                                        if (r0 == 0) goto L96
                                        java.lang.Object r0 = r1.getReturnValue()
                                        com.bytedance.retrofit2.Retrofit r0 = (com.bytedance.retrofit2.Retrofit) r0
                                    L90:
                                        java.lang.String r1 = "build(...)"
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                                        return r0
                                    L96:
                                        com.bytedance.retrofit2.Retrofit r0 = r6.build()
                                        goto L90
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C12LQ.getRetrofitInstance():com.bytedance.retrofit2.Retrofit");
                                }
                            }.getRetrofitInstance();
                            GameCPLogger.LIZLLL(new RuntimeException("not inject retrofit provider"), "setRetrofitProvider is not execute use default retrofitProvider");
                        }
                    }
                } else {
                    retrofitInstance = LIZLLL.getRetrofitInstance();
                    this.LIZIZ = retrofitInstance;
                }
            }
            if (retrofitInstance != null) {
                t2 = (T) retrofitInstance.create(cls);
            } else {
                t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C12CK.class.getClassLoader(), (Class[]) Arrays.asList(cls).toArray(), new InvocationHandler() { // from class: X.0INq
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, objArr);
                    }
                });
            }
            if (this.LIZIZ != null) {
                this.LIZ.putIfAbsent(cls, t2);
            }
            return t2;
        }
        return (T) this.LIZ.get(cls);
    }
}

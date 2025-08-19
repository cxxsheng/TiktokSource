package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XIRetrofit;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KOB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KOB extends C0KMN {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final <T> T provideContext(Class<T> clz) {
        ContextProviderFactory contextProviderFactory;
        T t2;
        Intrinsics.checkNotNullParameter(clz, "clz");
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (t2 = (T) contextProviderFactory.provideInstance(clz)) != null) {
            return t2;
        }
        XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 == null) {
            return null;
        }
        return (T) contextProviderFactory3.provideInstance(clz);
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, final XBridgePlatformType type) {
        String extension;
        IExternalService orDefault$default;
        IAbilityService iAbilityServiceAbilityService;
        IAVInfoService iAVInfoServiceInfoService;
        final C0KOC params = (C0KOC) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        final Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        Activity activity = XBridgeMethodHelper.INSTANCE.getActivity(topActivity);
        if (activity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context can not convert to activity", null, 4, null);
            return;
        }
        if (params.getUrl().length() != 0 && (extension = params.getExtension()) != null && extension.length() != 0) {
            if (Build.VERSION.SDK_INT < 30 && ((orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null)) == null || (iAbilityServiceAbilityService = orDefault$default.abilityService()) == null || (iAVInfoServiceInfoService = iAbilityServiceAbilityService.infoService()) == null || !iAVInfoServiceInfoService.enableAdapterAndroidR())) {
                C0KSG.LIZ.getClass();
                if (!C0KSG.LIZ(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    C0KSG.LIZ.getClass();
                    C0KSG.LIZJ(activity, new C0JYF() { // from class: X.0KOD
                        @Override // X.C0JYF
                        public final void onAllGranted() {
                            this.LIZ.LIZJ(topActivity, params, callback, type);
                        }

                        @Override // X.C0JYF
                        public final void LIZ(String[] unGrantedPermissions) {
                            Intrinsics.checkNotNullParameter(unGrantedPermissions, "unGrantedPermissions");
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "request permission denied", null, 4, null);
                        }
                    }, "android.permission.WRITE_EXTERNAL_STORAGE");
                    return;
                }
            }
            LIZJ(topActivity, params, callback, type);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
    }

    public final void LIZJ(Context context, final C0KOC c0koc, final CompletionBlock<InterfaceC520250KLs> completionBlock, final XBridgePlatformType xBridgePlatformType) {
        String absolutePath;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Md5Utils.hexDigest(c0koc.getUrl()));
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        String extension = c0koc.getExtension();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append('.');
        sb2.append(extension);
        String strRelease2 = StringBuilderCache.release(sb2);
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context)) != null) && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(absolutePath);
            sb3.append('/');
            sb3.append(strRelease2);
            final String strRelease3 = StringBuilderCache.release(sb3);
            if (new File(strRelease3).exists()) {
                ThreadUtils.getMainThreadHandler().post(new Runnable() { // from class: X.0KO9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "file path already exist", null, 4, null);
                    }
                });
                return;
            } else {
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0KQq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0KYX c0kyx = C0KYX.LIZ;
                        String url = c0koc.getUrl();
                        Map<String, Object> params = c0koc.getParams();
                        XBridgePlatformType xBridgePlatformType2 = xBridgePlatformType;
                        c0kyx.getClass();
                        boolean zBooleanValue = true;
                        String strLIZIZ = C0KYX.LIZIZ(url, params, xBridgePlatformType2, true);
                        LinkedHashMap linkedHashMapLJII = C0KYX.LJII(c0koc.getHeader());
                        C0KYS c0kys = C0KYS.LIZ;
                        InterfaceC1519570pXM interfaceC1519570pXM = (InterfaceC1519570pXM) this.provideContext(InterfaceC1519570pXM.class);
                        c0kys.getClass();
                        Intrinsics.checkNotNullParameter(linkedHashMapLJII, "<this>");
                        if (interfaceC1519570pXM != null) {
                            List<String> list = SecurityContextUtils.LIZ;
                            C0KYS.LJI(linkedHashMapLJII, SecurityContextUtils.LIZJ(interfaceC1519570pXM));
                        }
                        final String str = strRelease3;
                        final C0KOC c0koc2 = c0koc;
                        final CompletionBlock<InterfaceC520250KLs> completionBlock2 = completionBlock;
                        C0KR0 c0kr0 = new C0KR0() { // from class: X.0KQs
                            /* JADX WARN: Removed duplicated region for block: B:60:0x0112 A[Catch: IOException -> 0x011b, TryCatch #13 {IOException -> 0x011b, blocks: (B:58:0x010d, B:60:0x0112, B:62:0x0117, B:39:0x00db), top: B:83:0x004a }] */
                            /* JADX WARN: Removed duplicated region for block: B:62:0x0117 A[Catch: IOException -> 0x011b, TryCatch #13 {IOException -> 0x011b, blocks: (B:58:0x010d, B:60:0x0112, B:62:0x0117, B:39:0x00db), top: B:83:0x004a }] */
                            /* JADX WARN: Removed duplicated region for block: B:70:0x0129 A[Catch: IOException -> 0x0132, TryCatch #6 {IOException -> 0x0132, blocks: (B:68:0x0124, B:70:0x0129, B:72:0x012e), top: B:81:0x0124 }] */
                            /* JADX WARN: Removed duplicated region for block: B:72:0x012e A[Catch: IOException -> 0x0132, TRY_LEAVE, TryCatch #6 {IOException -> 0x0132, blocks: (B:68:0x0124, B:70:0x0129, B:72:0x012e), top: B:81:0x0124 }] */
                            /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
                            @Override // X.C0KR0
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZ(X.C0KTL r22) throws java.lang.Throwable {
                                /*
                                    Method dump skipped, instructions count: 314
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C521550KQs.LIZ(X.0KTL):void");
                            }
                        };
                        IHostNetworkDepend iHostNetworkDepend = new IHostNetworkDepend() { // from class: X.0pgL
                            @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend
                            public final Map<String, Object> getAPIParams() {
                                return null;
                            }

                            @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend
                            public final XIRetrofit createRetrofit(String baseUrl, boolean z) {
                                Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                                final Retrofit retrofitLIZ = C1525110pgI.LIZ(baseUrl, z);
                                return new XIRetrofit(retrofitLIZ) { // from class: X.0pgM
                                    public final Retrofit LIZ;

                                    {
                                        Intrinsics.checkNotNullParameter(retrofitLIZ, "retrofit");
                                        this.LIZ = retrofitLIZ;
                                    }

                                    @Override // com.bytedance.ies.xbridge.base.runtime.depend.XIRetrofit
                                    public final <T> T create(Class<T> service) {
                                        Intrinsics.checkNotNullParameter(service, "service");
                                        return (T) this.LIZ.create(service);
                                    }
                                };
                            }
                        };
                        Boolean needCommonParams = c0koc2.getNeedCommonParams();
                        if (needCommonParams != null) {
                            zBooleanValue = needCommonParams.booleanValue();
                        }
                        c0kyx.getClass();
                        C0KYX.LJFF(strLIZIZ, linkedHashMapLJII, c0kr0, iHostNetworkDepend, zBooleanValue);
                    }
                });
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "cacheDir is null", null, 4, null);
    }
}

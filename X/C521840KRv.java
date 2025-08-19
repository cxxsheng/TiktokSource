package X;

import android.content.Context;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.download.WebResourceDownloader;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.thread.ThreadUtils;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;

/* renamed from: X.0KRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521840KRv extends C0K6L {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(final com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r17, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r18, final com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r19) {
        /*
            r16 = this;
            r8 = r18
            X.0K6j r8 = (X.InterfaceC516260K6j) r8
            java.lang.String r0 = "bridgeContext"
            r6 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "callback"
            r3 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            android.app.Activity r7 = r6.getOwnerActivity()
            if (r7 != 0) goto L27
            r4 = 0
            java.lang.String r5 = "Context not provided in host"
            r6 = 0
            r7 = 4
            r8 = r6
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r3, r4, r5, r6, r7, r8)
        L26:
            return
        L27:
            com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper r0 = com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper.INSTANCE
            android.app.Activity r11 = r0.getActivity(r7)
            if (r11 != 0) goto L39
            r4 = 0
            java.lang.String r5 = "context can not convert to activity"
            r6 = 0
            r7 = 4
            r8 = r6
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r3, r4, r5, r6, r7, r8)
            return
        L39:
            java.lang.String r0 = r8.getUrl()
            int r0 = r0.length()
            if (r0 == 0) goto La0
            java.lang.String r0 = r8.getExtension()
            if (r0 == 0) goto La0
            int r0 = r0.length()
            if (r0 == 0) goto La0
            com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend r2 = X.C0KVJ.LJ(r6)
            r5 = r16
            if (r2 == 0) goto L68
            java.lang.String[] r1 = X.C1518080pUx.LIZIZ()
            int r0 = r1.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            boolean r0 = r2.isPermissionAllGranted(r11, r0)
            if (r0 != 0) goto L9c
        L68:
            boolean r0 = X.C0IJU.LIZIZ()
            if (r0 != 0) goto L9c
            com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend r10 = X.C0KVJ.LJ(r6)
            if (r10 == 0) goto L91
            java.lang.String r13 = r5.a
            java.lang.String[] r1 = X.C1518080pUx.LIZIZ()
            int r0 = r1.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            X.0KRy r4 = new X.0KRy
            r9 = r3
            r4.<init>()
            r12 = r6
            r14 = r0
            r15 = r4
            r10.requestPermission(r11, r12, r13, r14, r15)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L26
        L91:
            r4 = 0
            java.lang.String r5 = "DownloadFileDepend is null"
            r6 = 0
            r7 = 4
            r3 = r3
            r8 = r6
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r3, r4, r5, r6, r7, r8)
            return
        L9c:
            r5.LIZ(r6, r7, r8, r3)
            return
        La0:
            r4 = -3
            r5 = 0
            r7 = 6
            r6 = r5
            r8 = r5
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C521840KRv.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }

    public final void LIZ(final IBDXBridgeContext iBDXBridgeContext, final Context context, final InterfaceC516260K6j interfaceC516260K6j, final CompletionBlock<C0K5Q> completionBlock) {
        final String absolutePath;
        StringBuilder sb = StringBuilderCache.get();
        String string = interfaceC516260K6j.getUrl();
        Intrinsics.checkNotNullParameter(string, "string");
        String strLIZ = null;
        try {
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            strLIZ = C0HNL.LIZ(bytes);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.med.ut.md51", "hexdig2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        sb.append(strLIZ);
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        String extension = interfaceC516260K6j.getExtension();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append('.');
        sb2.append(extension);
        final String strRelease2 = StringBuilderCache.release(sb2);
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context)) == null) || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) == null) {
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "cacheDir is null", null, 4, null);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(absolutePath);
        sb3.append('/');
        sb3.append(strRelease2);
        final String strRelease3 = StringBuilderCache.release(sb3);
        if (new File(strRelease3).exists()) {
            ThreadUtils.LIZ().post(new Runnable() { // from class: X.0KOA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "file path already exist", null, 4, null);
                }
            });
        } else if (IConditionCallKt.switchBridgeDownloadToDownloader()) {
            C0KVJ.LIZ().execute(new Runnable() { // from class: X.0KUY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zBooleanValue;
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                    C521840KRv c521840KRv = this.a;
                    final IBDXBridgeContext iBDXBridgeContext2 = iBDXBridgeContext;
                    final Context context2 = context;
                    final InterfaceC516260K6j interfaceC516260K6j2 = interfaceC516260K6j;
                    final CompletionBlock<C0K5Q> completionBlock2 = completionBlock;
                    String str = strRelease2;
                    String str2 = absolutePath;
                    final String str3 = strRelease3;
                    c521840KRv.getClass();
                    final Context applicationContext = context2.getApplicationContext();
                    AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0KC8
                        public long a;

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onProgress(DownloadInfo downloadInfo) {
                            super.onProgress(downloadInfo);
                            if (downloadInfo != null) {
                                LIZ((downloadInfo.getCurBytes() * 100) / downloadInfo.getTotalBytes());
                            }
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onCanceled(final DownloadInfo downloadInfo) {
                            super.onCanceled(downloadInfo);
                            Handler handlerLIZ = ThreadUtils.LIZ();
                            final CompletionBlock<C0K5Q> completionBlock3 = completionBlock2;
                            handlerLIZ.post(new Runnable() { // from class: X.0Jlt
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Integer numValueOf;
                                    CompletionBlock<C0K5Q> completionBlock4 = completionBlock3;
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0K5Q.class));
                                    DownloadInfo downloadInfo2 = downloadInfo;
                                    C0K5Q c0k5q = (C0K5Q) xBaseModelCreateXModel;
                                    int iValueOf = 0;
                                    if (downloadInfo2 != null) {
                                        numValueOf = Integer.valueOf(downloadInfo2.getHttpStatusCode());
                                    } else {
                                        numValueOf = 0;
                                    }
                                    c0k5q.setHttpCode(numValueOf);
                                    if (downloadInfo2 != null) {
                                        iValueOf = Integer.valueOf(downloadInfo2.getStatus());
                                    }
                                    c0k5q.setClientCode(iValueOf);
                                    c0k5q.setFilePath("");
                                    completionBlock4.onFailure(-7, "downloader cancel", (XBaseResultModel) xBaseModelCreateXModel);
                                }
                            });
                            if (downloadInfo != null) {
                                Downloader.getInstance(applicationContext).removeMainThreadListener(downloadInfo.getId(), this);
                            }
                        }

                        public final void LIZ(long j) {
                            if (Intrinsics.areEqual(interfaceC516260K6j2.getEnableProgress(), Boolean.TRUE) && j != 0) {
                                if (j != 100) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (jCurrentTimeMillis - this.a > 300) {
                                        this.a = jCurrentTimeMillis;
                                    } else {
                                        return;
                                    }
                                }
                                IBDXBridgeContext iBDXBridgeContext3 = iBDXBridgeContext2;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                InterfaceC516260K6j interfaceC516260K6j3 = interfaceC516260K6j2;
                                linkedHashMap.put("url", interfaceC516260K6j3.getUrl());
                                linkedHashMap.put("progress", Long.valueOf(j));
                                String extension2 = interfaceC516260K6j3.getExtension();
                                if (extension2 != null) {
                                    linkedHashMap.put("extension", extension2);
                                }
                                iBDXBridgeContext3.sendEvent("x.onDownloadProgress", linkedHashMap);
                            }
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(final DownloadInfo downloadInfo) {
                            final String strValueOf;
                            super.onSuccessed(downloadInfo);
                            LIZ(100L);
                            String saveToAlbum = interfaceC516260K6j2.getSaveToAlbum();
                            if (saveToAlbum != null) {
                                strValueOf = String.valueOf(C0IJU.LIZ(context2, str3, Intrinsics.areEqual(saveToAlbum, "image")));
                            } else {
                                strValueOf = str3;
                            }
                            Handler handlerLIZ = ThreadUtils.LIZ();
                            final CompletionBlock<C0K5Q> completionBlock3 = completionBlock2;
                            handlerLIZ.post(new Runnable() { // from class: X.0Jls
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Integer numValueOf;
                                    CompletionBlock<C0K5Q> completionBlock4 = completionBlock3;
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0K5Q.class));
                                    DownloadInfo downloadInfo2 = downloadInfo;
                                    String str4 = strValueOf;
                                    C0K5Q c0k5q = (C0K5Q) xBaseModelCreateXModel;
                                    int iValueOf = 0;
                                    if (downloadInfo2 != null) {
                                        numValueOf = Integer.valueOf(downloadInfo2.getHttpStatusCode());
                                    } else {
                                        numValueOf = 0;
                                    }
                                    c0k5q.setHttpCode(numValueOf);
                                    if (downloadInfo2 != null) {
                                        iValueOf = Integer.valueOf(downloadInfo2.getStatus());
                                    }
                                    c0k5q.setClientCode(iValueOf);
                                    c0k5q.setFilePath(str4);
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock4, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                }
                            });
                            if (downloadInfo != null) {
                                Downloader.getInstance(applicationContext).removeMainThreadListener(downloadInfo.getId(), this);
                            }
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(final DownloadInfo downloadInfo, final BaseException baseException) {
                            super.onFailed(downloadInfo, baseException);
                            Handler handlerLIZ = ThreadUtils.LIZ();
                            final CompletionBlock<C0K5Q> completionBlock3 = completionBlock2;
                            handlerLIZ.post(new Runnable() { // from class: X.0Jlu
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String errorMessage;
                                    int iValueOf;
                                    int iValueOf2;
                                    CompletionBlock<C0K5Q> completionBlock4 = completionBlock3;
                                    BaseException baseException2 = baseException;
                                    if (baseException2 == null || (errorMessage = baseException2.getErrorMessage()) == null) {
                                        errorMessage = "downloader fail";
                                    }
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0K5Q.class));
                                    DownloadInfo downloadInfo2 = downloadInfo;
                                    C0K5Q c0k5q = (C0K5Q) xBaseModelCreateXModel;
                                    if (downloadInfo2 != null) {
                                        iValueOf = Integer.valueOf(downloadInfo2.getHttpStatusCode());
                                    } else {
                                        iValueOf = 0;
                                    }
                                    c0k5q.setHttpCode(iValueOf);
                                    if (downloadInfo2 != null) {
                                        iValueOf2 = Integer.valueOf(downloadInfo2.getStatus());
                                    } else {
                                        iValueOf2 = 0;
                                    }
                                    c0k5q.setClientCode(iValueOf2);
                                    c0k5q.setFilePath("");
                                    completionBlock4.onFailure(0, errorMessage, (XBaseResultModel) xBaseModelCreateXModel);
                                }
                            });
                            if (downloadInfo != null) {
                                Downloader.getInstance(applicationContext).removeMainThreadListener(downloadInfo.getId(), this);
                            }
                        }
                    };
                    DownloadTask downloadTaskWith = BaseDownloader.with(applicationContext);
                    downloadTaskWith.url(interfaceC516260K6j2.getUrl());
                    downloadTaskWith.name(str);
                    downloadTaskWith.savePath(str2);
                    downloadTaskWith.addListenerToSameTask(true);
                    Boolean needCommonParams = interfaceC516260K6j2.getNeedCommonParams();
                    if (needCommonParams != null) {
                        zBooleanValue = needCommonParams.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    downloadTaskWith.addTTNetCommonParam(zBooleanValue);
                    downloadTaskWith.deleteCacheIfCheckFailed(true);
                    downloadTaskWith.retryCount(0);
                    downloadTaskWith.autoSetHashCodeForSameTask(true);
                    downloadTaskWith.expiredRedownload(true);
                    downloadTaskWith.mainThreadListener(absDownloadListener);
                    downloadTaskWith.monitorScene("XBridge");
                    List<String> list = SecurityContextUtils.LIZ;
                    Intrinsics.checkNotNullParameter(iBDXBridgeContext2, "<this>");
                    downloadTaskWith.extraHeaders(CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("x-security-argus", SecurityContextUtils.LIZLLL(iBDXBridgeContext2))));
                    try {
                        Method method = WebResourceDownloader.LIZJ;
                        if (method != null) {
                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, downloadTaskWith, new Object[]{1209600L});
                        } else {
                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                        }
                        Result.m1866constructorimpl(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.med.idl2.XDownloadFileMethod", "handleDownloadFileInProgress", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    downloadTaskWith.asyncDownload(null);
                }
            });
        } else {
            C0KVJ.LIZ().execute(new Runnable() { // from class: X.0KRt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0KYS c0kys = C0KYS.LIZ;
                    String url = interfaceC516260K6j.getUrl();
                    Map<String, Object> params = interfaceC516260K6j.getParams();
                    PlatformType platformType = iBDXBridgeContext.getPlatformType();
                    c0kys.getClass();
                    boolean zBooleanValue = true;
                    String strLIZ2 = C0KYS.LIZ(url, params, platformType, true);
                    LinkedHashMap linkedHashMapLJFF = C0KYS.LJFF(interfaceC516260K6j.getHeader());
                    C0KYS.LIZIZ(linkedHashMapLJFF, iBDXBridgeContext);
                    final String str = strRelease3;
                    final InterfaceC516260K6j interfaceC516260K6j2 = interfaceC516260K6j;
                    final Context context2 = context;
                    final CompletionBlock<C0K5Q> completionBlock2 = completionBlock;
                    C0KTW c0ktw = new C0KTW() { // from class: X.0KQu
                        /* JADX WARN: Removed duplicated region for block: B:62:0x010e A[Catch: IOException -> 0x0117, TryCatch #3 {IOException -> 0x0117, blocks: (B:60:0x0109, B:62:0x010e, B:64:0x0113, B:40:0x00d7), top: B:82:0x0050 }] */
                        /* JADX WARN: Removed duplicated region for block: B:64:0x0113 A[Catch: IOException -> 0x0117, TryCatch #3 {IOException -> 0x0117, blocks: (B:60:0x0109, B:62:0x010e, B:64:0x0113, B:40:0x00d7), top: B:82:0x0050 }] */
                        /* JADX WARN: Removed duplicated region for block: B:73:0x0127 A[Catch: IOException -> 0x0130, TryCatch #6 {IOException -> 0x0130, blocks: (B:71:0x0122, B:73:0x0127, B:75:0x012c), top: B:83:0x0122 }] */
                        /* JADX WARN: Removed duplicated region for block: B:75:0x012c A[Catch: IOException -> 0x0130, TRY_LEAVE, TryCatch #6 {IOException -> 0x0130, blocks: (B:71:0x0122, B:73:0x0127, B:75:0x012c), top: B:83:0x0122 }] */
                        /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
                        @Override // X.C0KTW
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(X.C0KTM r19) throws java.lang.Throwable {
                            /*
                                Method dump skipped, instructions count: 312
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C521570KQu.LIZ(X.0KTM):void");
                        }
                    };
                    IHostNetworkDepend iHostNetworkDependLIZJ = C0KVJ.LIZJ();
                    Boolean needCommonParams = interfaceC516260K6j.getNeedCommonParams();
                    if (needCommonParams != null) {
                        zBooleanValue = needCommonParams.booleanValue();
                    }
                    c0kys.getClass();
                    C0KYS.LJ(strLIZ2, linkedHashMapLJFF, c0ktw, iHostNetworkDependLIZJ, zBooleanValue);
                }
            });
        }
    }
}

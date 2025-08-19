package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521490KQm extends AbstractC521450KQi {
    /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r13, final com.bytedance.ies.xbridge.model.idl.CompletionBlock r14, final com.bytedance.ies.xbridge.XBridgePlatformType r15) {
        /*
            r12 = this;
            r9 = r13
            X.0KQn r9 = (X.InterfaceC521500KQn) r9
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "callback"
            r5 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "type"
            r11 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r7 = r12
            java.lang.Object r8 = r7.provideContext(r0)
            android.content.Context r8 = (android.content.Context) r8
            if (r8 != 0) goto L29
            r6 = 0
            java.lang.String r7 = "Context not provided in host"
            r8 = 0
            r9 = 4
            r10 = r8
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r5, r6, r7, r8, r9, r10)
        L28:
            return
        L29:
            com.bytedance.ies.xbridge.utils.XBridgeMethodHelper r0 = com.bytedance.ies.xbridge.utils.XBridgeMethodHelper.INSTANCE
            r0.getClass()
            android.app.Activity r3 = com.bytedance.ies.xbridge.utils.XBridgeMethodHelper.LIZ(r8)
            if (r3 != 0) goto L3e
            r6 = 0
            java.lang.String r7 = "context can not convert to activity"
            r8 = 0
            r9 = 4
            r10 = r8
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r5, r6, r7, r8, r9, r10)
            return
        L3e:
            java.lang.String r0 = r9.getUrl()
            if (r0 == 0) goto Lc1
            int r0 = r0.length()
            if (r0 == 0) goto Lc1
            java.lang.String r0 = r9.getExtension()
            if (r0 == 0) goto Lc1
            int r0 = r0.length()
            if (r0 == 0) goto Lc1
            java.lang.Class<com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime> r0 = com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime.class
            java.lang.Object r0 = r7.provideContext(r0)
            com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime r0 = (com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime) r0
            r2 = 0
            if (r0 == 0) goto L65
            com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend r1 = r0.LJIIJ
            if (r1 != 0) goto L6f
        L65:
            com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime$Companion r0 = com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime.Companion
            com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime r0 = r0.getINSTANCE()
            if (r0 == 0) goto Lbb
            com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend r1 = r0.LJIIJ
        L6f:
            java.lang.String r4 = "android.permission.READ_EXTERNAL_STORAGE"
            if (r1 == 0) goto Lb9
            java.lang.String[] r0 = new java.lang.String[]{r4}
            boolean r2 = r1.isPermissionAllGranted(r3, r0)
        L7b:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r1 >= r0) goto Lbd
            if (r2 != 0) goto Lbd
            java.lang.Class<com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime> r0 = com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime.class
            java.lang.Object r0 = r7.provideContext(r0)
            com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime r0 = (com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime) r0
            if (r0 == 0) goto L91
            com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend r1 = r0.LJIIJ
            if (r1 != 0) goto L9b
        L91:
            com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime$Companion r0 = com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime.Companion
            com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime r0 = r0.getINSTANCE()
            if (r0 == 0) goto Lae
            com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend r1 = r0.LJIIJ
        L9b:
            if (r1 == 0) goto Lae
            java.lang.String[] r0 = new java.lang.String[]{r4}
            X.0KQl r6 = new X.0KQl
            r10 = r5
            r6.<init>()
            r1.requestPermission(r3, r0, r6)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L28
        Lae:
            r1 = 0
            java.lang.String r2 = "DownloadFileDepend is null"
            r3 = 0
            r4 = 4
            r0 = r5
            r5 = r3
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r0, r1, r2, r3, r4, r5)
            return
        Lb9:
            r2 = 0
            goto L7b
        Lbb:
            r1 = r2
            goto L6f
        Lbd:
            r7.LIZJ(r8, r9, r5, r11)
            return
        Lc1:
            r6 = -3
            r7 = 0
            r9 = 6
            r8 = r7
            r10 = r7
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C521490KQm.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }

    public final void LIZJ(final Context context, final InterfaceC521500KQn interfaceC521500KQn, final CompletionBlock<InterfaceC521420KQf> completionBlock, final XBridgePlatformType xBridgePlatformType) {
        String absolutePath;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0HNM.LIZ(interfaceC521500KQn.getUrl()));
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        String extension = interfaceC521500KQn.getExtension();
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
                ThreadUtils.LIZ().post(new Runnable() { // from class: X.0KQk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "file path already exist", null, 4, null);
                    }
                });
                return;
            }
            provideContext(XBaseRuntime.class);
            XBaseRuntime.Companion.getINSTANCE();
            ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
            Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
            normalExecutor.execute(new Runnable() { // from class: X.0KQo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    XBaseRuntime instance;
                    IHostNetworkDepend c1525120pgJ;
                    C0KYX c0kyx = C0KYX.LIZ;
                    String url = interfaceC521500KQn.getUrl();
                    Map<String, Object> params = interfaceC521500KQn.getParams();
                    XBridgePlatformType xBridgePlatformType2 = xBridgePlatformType;
                    c0kyx.getClass();
                    boolean zBooleanValue = true;
                    String strLIZIZ = C0KYX.LIZIZ(url, params, xBridgePlatformType2, true);
                    LinkedHashMap linkedHashMapLJII = C0KYX.LJII(interfaceC521500KQn.getHeader());
                    final String str = strRelease3;
                    final InterfaceC521500KQn interfaceC521500KQn2 = interfaceC521500KQn;
                    final Context context2 = context;
                    final CompletionBlock<InterfaceC521420KQf> completionBlock2 = completionBlock;
                    C0KR0 c0kr0 = new C0KR0() { // from class: X.0KQt
                        /* JADX WARN: Removed duplicated region for block: B:62:0x010e A[Catch: IOException -> 0x0117, TryCatch #3 {IOException -> 0x0117, blocks: (B:60:0x0109, B:62:0x010e, B:64:0x0113, B:40:0x00d7), top: B:82:0x0050 }] */
                        /* JADX WARN: Removed duplicated region for block: B:64:0x0113 A[Catch: IOException -> 0x0117, TryCatch #3 {IOException -> 0x0117, blocks: (B:60:0x0109, B:62:0x010e, B:64:0x0113, B:40:0x00d7), top: B:82:0x0050 }] */
                        /* JADX WARN: Removed duplicated region for block: B:73:0x0127 A[Catch: IOException -> 0x0130, TryCatch #6 {IOException -> 0x0130, blocks: (B:71:0x0122, B:73:0x0127, B:75:0x012c), top: B:83:0x0122 }] */
                        /* JADX WARN: Removed duplicated region for block: B:75:0x012c A[Catch: IOException -> 0x0130, TRY_LEAVE, TryCatch #6 {IOException -> 0x0130, blocks: (B:71:0x0122, B:73:0x0127, B:75:0x012c), top: B:83:0x0122 }] */
                        /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
                        @Override // X.C0KR0
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(X.C0KTL r19) throws java.lang.Throwable {
                            /*
                                Method dump skipped, instructions count: 312
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C521560KQt.LIZ(X.0KTL):void");
                        }
                    };
                    C521490KQm c521490KQm = this;
                    c521490KQm.getClass();
                    XBaseRuntime xBaseRuntime = (XBaseRuntime) c521490KQm.provideContext(XBaseRuntime.class);
                    if ((xBaseRuntime == null || (c1525120pgJ = xBaseRuntime.LJIIIIZZ) == null) && ((instance = XBaseRuntime.Companion.getINSTANCE()) == null || (c1525120pgJ = instance.LJIIIIZZ) == null)) {
                        c1525120pgJ = new C1525120pgJ();
                    }
                    Boolean needCommonParams = interfaceC521500KQn.getNeedCommonParams();
                    if (needCommonParams != null) {
                        zBooleanValue = needCommonParams.booleanValue();
                    }
                    c0kyx.getClass();
                    C0KYX.LJFF(strLIZIZ, linkedHashMapLJII, c0kr0, c1525120pgJ, zBooleanValue);
                }
            });
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "cacheDir is null", null, 4, null);
    }
}

package com.bytedance.android.annie.bridge.method;

import X.C0HNK;
import X.C1295610ji8;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class DownloadFileMethod extends BaseStatefulMethod<C1295610ji8, Object> {
    public final IHybridComponent a;
    public final IInnerHybridFragment b;

    public static final class DownloadFileResModel implements IResultModel {

        @SerializedName("code")
        public Code LIZ;

        @SerializedName("msg")
        public String LIZIZ;

        @SerializedName("clientCode")
        public Integer LIZJ = 0;

        @SerializedName("httpCode")
        public Integer LIZLLL = 0;

        @SerializedName("header")
        public Map<String, ? extends Object> LJ;

        @SerializedName("response")
        public Map<String, ? extends Object> LJFF;

        @SerializedName("filePath")
        public String LJI;

        public enum Code implements IResultCode {
            Success(1),
            Failed(0),
            FailedPermissionRejected(-6);

            public final int value;

            @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
            public int getCode() {
                return this.value;
            }

            public final int getValue() {
                return this.value;
            }

            Code(int i) {
                this.value = i;
            }
        }

        @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
        public final String empty() {
            return IResultModel.DefaultImpls.empty(this);
        }

        public final void LIZ(Integer num) {
            this.LIZJ = num;
        }

        public final void LIZIZ(Code code) {
            this.LIZ = code;
        }

        public final void LIZJ(String str) {
            this.LJI = str;
        }

        public final void LIZLLL(Map<String, ? extends Object> map) {
            this.LJ = map;
        }

        public final void LJ(Integer num) {
            this.LIZLLL = num;
        }

        public final void LJFF(String str) {
            this.LIZIZ = str;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public DownloadFileMethod(IHybridComponent hybridComponent) {
        Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
        this.a = hybridComponent;
    }

    public DownloadFileMethod(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        IHybridComponent iHybridComponent = (IHybridComponent) contextProviderFactory.provideInstance(IHybridComponent.class);
        if (iHybridComponent != null) {
            this.a = iHybridComponent;
        }
        IInnerHybridFragment iInnerHybridFragment = (IInnerHybridFragment) contextProviderFactory.provideInstance(IInnerHybridFragment.class);
        if (iInnerHybridFragment != null) {
            this.b = iInnerHybridFragment;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1295610ji8 c1295610ji8, final CallContext context) {
        boolean z;
        String strRelease;
        String absolutePath;
        final C1295610ji8 model = c1295610ji8;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJFF = model.LJFF();
        if (strLJFF != null && !StringsKt__StringsKt.isBlank(strLJFF)) {
            final Context context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context.context");
            String strLJFF2 = model.LJFF();
            if (strLJFF2 != null && !StringsKt__StringsKt.isBlank(strLJFF2)) {
                z = false;
            } else {
                z = true;
            }
            String strLIZ = null;
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                String string = model.LJFF();
                Intrinsics.checkNotNull(string);
                Intrinsics.checkNotNullParameter(string, "string");
                try {
                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    strLIZ = C0HNK.LIZ(bytes);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.uti.md51", "hexdig2", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                sb.append(strLIZ);
                sb.append('_');
                sb.append(System.currentTimeMillis());
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("base64_");
                sb2.append(System.currentTimeMillis());
                strRelease = StringBuilderCache.release(sb2);
            }
            String strLIZ2 = model.LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append('.');
            sb3.append(strLIZ2);
            String strRelease2 = StringBuilderCache.release(sb3);
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context2);
            if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context2)) != null) && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) != null && !StringsKt__StringsKt.isBlank(absolutePath)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(absolutePath);
                sb4.append('/');
                sb4.append(strRelease2);
                final String strRelease3 = StringBuilderCache.release(sb4);
                if (new File(strRelease3).exists()) {
                    DownloadFileResModel downloadFileResModel = new DownloadFileResModel();
                    downloadFileResModel.LIZIZ(DownloadFileResModel.Code.Failed);
                    downloadFileResModel.LJFF("file path already exist");
                    finishWithResult(downloadFileResModel);
                    return;
                }
                TTExecutors.getNormalExecutor().execute(new Runnable() { // from class: X.0ji0
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x01b0 A[Catch: all -> 0x02b6, TRY_LEAVE, TryCatch #2 {all -> 0x02b6, blocks: (B:29:0x0152, B:34:0x017f, B:40:0x01b0, B:41:0x01bd, B:43:0x01c3, B:45:0x01d1, B:46:0x01d5, B:48:0x01df, B:49:0x01e3, B:51:0x01e9, B:54:0x0200, B:56:0x0209, B:35:0x0194, B:38:0x019c), top: B:77:0x0152 }] */
                    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r0v47, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r0v56, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r14v0, types: [X.0nEF] */
                    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.ref.WeakReference] */
                    /* JADX WARN: Type inference failed for: r2v7, types: [T, com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException, java.lang.Object, java.lang.Throwable] */
                    /* JADX WARN: Type inference failed for: r2v8, types: [T, com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException, java.lang.Object, java.lang.Throwable] */
                    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
                    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Throwable] */
                    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Throwable] */
                    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Throwable] */
                    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Throwable] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() throws java.io.UnsupportedEncodingException {
                        /*
                            Method dump skipped, instructions count: 749
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1295530ji0.run():void");
                    }
                });
                return;
            }
            DownloadFileResModel downloadFileResModel2 = new DownloadFileResModel();
            downloadFileResModel2.LIZIZ(DownloadFileResModel.Code.Failed);
            downloadFileResModel2.LJFF("cacheDir is null");
            finishWithResult(downloadFileResModel2);
            return;
        }
        DownloadFileResModel downloadFileResModel3 = new DownloadFileResModel();
        downloadFileResModel3.LIZIZ(DownloadFileResModel.Code.Failed);
        downloadFileResModel3.LJFF("url  is  null");
        finishWithResult(downloadFileResModel3);
    }
}

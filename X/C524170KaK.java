package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0KaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524170KaK extends AbstractC524150KaI {
    public final String d = "jpg";
    public final String e = "png";
    public final String f = "nonsupportType";
    public final String g = "image/jpeg";
    public final String h = "image/png";

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        String absolutePath;
        final String str;
        final InterfaceC524160KaJ params = (InterfaceC524160KaJ) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        if (XBridgeMethodHelper.INSTANCE.getActivity(ownerActivity) == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context can not convert to activity", null, 4, null);
            return;
        }
        if (params.getDataURL().length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The dataURL key is required.", null, 4, null);
            return;
        }
        if (params.getExtension().length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The extension key is required.", null, 4, null);
            return;
        }
        if (params.getFilename().length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The filename key is required.", null, 4, null);
            return;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(params.getDataURL(), "data:", false, 2, null)) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "dataURL invalid", null, 4, null);
            return;
        }
        String dataURL = params.getDataURL();
        if (StringsKt__StringsKt.contains$default((CharSequence) dataURL, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
            final String str2 = (String) StringsKt__StringsKt.split$default((CharSequence) dataURL, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).get(1);
            if (str2.length() == 0) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
                return;
            }
            String extension = params.getExtension();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(params.getFilename());
            sb.append('.');
            sb.append(extension);
            String strRelease = StringBuilderCache.release(sb);
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(ownerActivity);
            if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(ownerActivity)) != null) && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) != null) {
                File file = new File(absolutePath, strRelease);
                final String absolutePath2 = file.getAbsolutePath();
                if (file.exists()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "file path already exist", null, 4, null);
                    return;
                }
                if (Intrinsics.areEqual(extension, this.d)) {
                    str = this.g;
                } else if (Intrinsics.areEqual(extension, this.e)) {
                    str = this.h;
                } else {
                    str = this.f;
                }
                if (Intrinsics.areEqual(str, this.f)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
                    return;
                } else {
                    C0KVJ.LIZ().execute(new Runnable() { // from class: X.0KaG
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:29:0x00d6 A[Catch: Exception -> 0x012a, all -> 0x0155, TryCatch #6 {Exception -> 0x012a, all -> 0x0155, blocks: (B:13:0x0043, B:15:0x0051, B:17:0x005f, B:20:0x006e, B:21:0x0078, B:23:0x0097, B:25:0x009d, B:27:0x00aa, B:29:0x00d6, B:30:0x00e2, B:31:0x00fc, B:32:0x010c), top: B:61:0x0043 }] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() throws java.lang.Throwable {
                            /*
                                Method dump skipped, instructions count: 356
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC524130KaG.run():void");
                        }
                    });
                    return;
                }
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "cacheDir is null", null, 4, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.app.Activity r12, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r13, X.InterfaceC524160KaJ r14, java.lang.String r15, java.lang.String r16, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r17) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C524170KaK.LIZ(android.app.Activity, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, X.0KaJ, java.lang.String, java.lang.String, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }
}

package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICacheService;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0KO8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KO8 extends C0KO5 {
    public final String d = "jpg";
    public final String e = "png";
    public final String f = "nonsupportType";
    public final String g = "image/jpeg";
    public final String h = "image/png";

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir;
        String absolutePath;
        final String str;
        IConfigService iConfigServiceConfigService;
        ICacheService iCacheServiceCacheConfig;
        final C0KO6 params = (C0KO6) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        if (XBridgeMethodHelper.INSTANCE.getActivity(topActivity) == null) {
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
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (StringsKt__StringsKt.contains$default((CharSequence) dataURL, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
            ?? r0 = StringsKt__StringsKt.split$default((CharSequence) dataURL, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).get(1);
            objectRef.element = r0;
            if (((CharSequence) r0).length() == 0) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
                return;
            }
            String extension = params.getExtension();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(params.getFilename());
            sb.append('.');
            sb.append(extension);
            String strRelease = StringBuilderCache.release(sb);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if ((orNull != null && (iConfigServiceConfigService = orNull.configService()) != null && (iCacheServiceCacheConfig = iConfigServiceConfigService.cacheConfig()) != null && (absolutePath = iCacheServiceCacheConfig.cacheDir()) != null) || ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(topActivity)) != null && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getAbsolutePath()) != null)) {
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
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.external.forward.jsb.SaveDataURLWithMetaDataMethod$handleSaveDataURL$1
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:54:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() throws java.lang.Throwable {
                            /*
                                Method dump skipped, instructions count: 288
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.forward.jsb.SaveDataURLWithMetaDataMethod$handleSaveDataURL$1.run():void");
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
}

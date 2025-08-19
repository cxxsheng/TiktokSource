package com.bytedance.android.formatimpl.jsbridge;

import X.AbstractC1829110xac;
import X.C1784950wRO;
import X.InterfaceC1829120xad;
import X.InterfaceC1829130xae;
import android.app.Activity;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.bytedance.sdk.xbridge.cn.runtime.thread.ThreadUtils;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes30.dex */
public final class FormatRecordMethodImpl extends AbstractC1829110xac {
    public static final Lazy<TokenCert> d = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(32));
    public static C1784950wRO e;
    public static File f;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        InterfaceC1829130xae params = (InterfaceC1829130xae) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Number recordStatus = params.getRecordStatus();
        if (Intrinsics.areEqual((Object) recordStatus, (Object) 0)) {
            C1784950wRO c1784950wRO = e;
            if (c1784950wRO != null) {
                QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), c1784950wRO.LIZJ);
                c1784950wRO.LIZ();
            }
            Activity ownerActivity = bridgeContext.getOwnerActivity();
            if (ownerActivity == null) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "current activity is null", null, 4, null);
                return;
            }
            if (ContextCompat.checkSelfPermission(ownerActivity, "android.permission.RECORD_AUDIO") != 0) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no permission", null, 4, null);
                return;
            }
            try {
                e = new C1784950wRO(ownerActivity, params.getMaxDuration().intValue());
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1829120xad.class), null, 2, null);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.for11.j.FormatRecordMethodImpl", "h", "java/lang/Throwable", ProfileManager.VERSION);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "internal error", null, 4, null);
                return;
            }
        }
        if (Intrinsics.areEqual((Object) recordStatus, (Object) 1)) {
            C1784950wRO c1784950wRO2 = e;
            if (c1784950wRO2 == null) {
                return;
            }
            QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), c1784950wRO2.LIZJ);
            c1784950wRO2.LIZ();
            File file = c1784950wRO2.LIZIZ;
            e = null;
            XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1829120xad.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file:///");
            sb.append(file.getAbsolutePath());
            ((InterfaceC1829120xad) xBaseModelCreateModel).setFileURL(StringBuilderCache.release(sb));
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            return;
        }
        if (Intrinsics.areEqual((Object) recordStatus, (Object) 2)) {
            String fileURL = params.getFileURL();
            File file2 = f;
            if (fileURL != null && file2 != null && StringsKt__StringsJVMKt.startsWith$default(fileURL, "file:///", false, 2, null)) {
                String strSubstring = fileURL.substring(8);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                File file3 = new File(strSubstring);
                if (file3.isAbsolute() && FilesKt__UtilsKt.startsWith(file3, file2)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1829120xad.class), null, 2, null);
                    return;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bad fileURL: ");
            sb2.append(fileURL);
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb2), null, 4, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "bad recordStatus", null, 4, null);
    }
}

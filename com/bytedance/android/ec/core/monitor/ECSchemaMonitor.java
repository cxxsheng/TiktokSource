package com.bytedance.android.ec.core.monitor;

import X.C321600CcN;
import Y.AConsumerS95S0100000_7;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECSchemaMonitor {
    public static final ECSchemaMonitor INSTANCE = new ECSchemaMonitor();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECSchemaMonitor$version$2) new Function0<String>() { // from class: com.bytedance.android.ec.core.monitor.ECSchemaMonitor$version$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ECAppInfoService.INSTANCE.getBussinessVersionName();
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECSchemaMonitor$logData$2) new Function0<C321600CcN>() { // from class: com.bytedance.android.ec.core.monitor.ECSchemaMonitor$logData$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C321600CcN invoke() {
            ECSchemaMonitor.INSTANCE.getClass();
            return new C321600CcN("", (String) ECSchemaMonitor.LIZ.getValue(), "android");
        }
    });

    public final void logSchema(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
            Lazy lazy = LIZIZ;
            ((C321600CcN) lazy.getValue()).LIZ(url);
            SchemaApiImpl schemaApiImpl = SchemaApiImpl.LIZ;
            C321600CcN postSchema = (C321600CcN) lazy.getValue();
            schemaApiImpl.getClass();
            Intrinsics.checkNotNullParameter(postSchema, "postSchema");
            Disposable disposableSubscribe = ((SchemaApi) SchemaApiImpl.LIZIZ.getValue()).uploadSchema(postSchema).subscribeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7(new Function1<String, Unit>() { // from class: com.bytedance.android.ec.core.monitor.SchemaApiImpl$uploadSchemaToLarkCloud$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    return Unit.INSTANCE;
                }
            }, 8), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.ec.core.monitor.SchemaApiImpl$uploadSchemaToLarkCloud$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return Unit.INSTANCE;
                }
            }, 8));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.globalScope(disposableSubscribe);
        }
    }
}

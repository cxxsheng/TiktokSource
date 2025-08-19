package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_component.resource.ResourceLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class CallableC1575170qz2<V> implements Callable<Result<? extends Unit>> {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ LokiComponentData d;

    public CallableC1575170qz2(String str, String str2, long j, LokiComponentData lokiComponentData) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = lokiComponentData;
    }

    @Override // java.util.concurrent.Callable
    public final Result<? extends Unit> call() {
        Object objCreateFailure;
        try {
            new ResourceLoader(new C1565490qjQ(this.a, 2)).LIZJ(new InterfaceC1561190qcU() { // from class: X.0qz1
                @Override // X.InterfaceC1561190qcU
                public final void LIZ(String str) {
                }

                @Override // X.InterfaceC1561190qcU
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1561190qcU
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1561190qcU
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1561190qcU
                public final void LJ() {
                }

                @Override // X.InterfaceC1561190qcU
                public final void onFailGetResultFromGecko(String str) {
                }

                @Override // X.InterfaceC1561190qcU
                public final void onStartGetResultFromGecko() {
                }

                @Override // X.InterfaceC1561190qcU
                public final void onSuccessGetResultFromGecko() {
                }

                @Override // X.InterfaceC1561190qcU
                public final void LJFF(C1561200qcV result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    C1575140qyz.LJIILJJIL("预缓存loadAsync结束", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("preload_duration", Long.valueOf(System.currentTimeMillis() - this.LIZ.c))));
                    if (result.LIZ()) {
                        C1575140qyz.LJIILJJIL("预缓存成功", null);
                        C1575140qyz.LJIILL(this.LIZ.b, result);
                        return;
                    }
                    Lazy lazy = LokiLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the data to preload has failed, url = ");
                    sb.append(this.LIZ.d.getTemplateUrl());
                    LokiLogger.LJ("LokiPreloadService", StringBuilderCache.release(sb));
                }
            }, this.b);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_core.LokiPreloadService$preloadTemplateResource$1$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }
}

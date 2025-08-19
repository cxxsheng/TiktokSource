package X;

import bolts.Task;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.resourceloader.loader.GeckoLoader;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0po6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529950po6 implements OnUpdateListener {
    public final /* synthetic */ ResourceInfo LIZ;
    public final /* synthetic */ GeckoLoader LIZIZ;
    public final /* synthetic */ TaskConfig LIZJ;
    public final /* synthetic */ LoggerContext LIZLLL;
    public final /* synthetic */ Function1<ResourceInfo, Unit> LJ;
    public final /* synthetic */ Function1<Throwable, Unit> LJFF;

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener
    public final void onUpdateFailed(List<String> channelList, final Throwable th) {
        String message;
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        JSONObject metrics = this.LIZ.getPerformanceInfo().getMetrics();
        if (metrics != null) {
            metrics.put("gecko_update", this.LIZIZ.getInterval().LIZ());
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("taskConfig", this.LIZJ.toString());
        pairArr[1] = TuplesKt.to("url", this.LIZ.getSrcUri().toString());
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        pairArr[2] = TuplesKt.to("message", message);
        hybridLogger.i("XResourceLoader", "GeckoLoader check update failed", MapsKt__MapsKt.mapOf(pairArr), this.LIZLLL);
        this.LIZ.setGeckoFailMessage("gecko CheckUpdate Failed");
        if (this.LIZJ.getOnlyLocal()) {
            hybridLogger.i("XResourceLoader", "finish gecko update failed, skip callbacks when onlyLocal is true", MapsKt__MapsKt.mapOf(TuplesKt.to("taskConfig", this.LIZJ.toString()), TuplesKt.to("url", this.LIZ.getSrcUri().toString())), this.LIZLLL);
            return;
        }
        hybridLogger.i("XResourceLoader", "pull gecko resource failed,try to read it, if it failed will go through the failure process", MapsKt__MapsKt.mapOf(TuplesKt.to("taskConfig", this.LIZJ.toString()), TuplesKt.to("url", this.LIZ.getSrcUri().toString())), this.LIZLLL);
        final GeckoLoader geckoLoader = this.LIZIZ;
        final ResourceInfo resourceInfo = this.LIZ;
        final TaskConfig taskConfig = this.LIZJ;
        final Function1<ResourceInfo, Unit> function1 = this.LJ;
        final Function1<Throwable, Unit> function12 = this.LJFF;
        Task.call(new Callable() { // from class: X.0poB
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                geckoLoader.LIZIZ(false, resourceInfo, taskConfig, th, function1, function12);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener
    public final void onUpdateSuccess(List<String> channelList, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        JSONObject metrics = this.LIZ.getPerformanceInfo().getMetrics();
        if (metrics != null) {
            metrics.put("gecko_update", this.LIZIZ.getInterval().LIZ());
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XResourceLoader", "finish gecko update", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("taskConfig", this.LIZJ.toString())), this.LIZLLL);
        if (this.LIZJ.getOnlyLocal()) {
            hybridLogger.i("XResourceLoader", "finish gecko update success, skip callbacks when onlyLocal is true", MapsKt__MapsKt.mapOf(TuplesKt.to("taskConfig", this.LIZJ.toString()), TuplesKt.to("url", this.LIZ.getSrcUri().toString())), this.LIZLLL);
            return;
        }
        hybridLogger.i("XResourceLoader", "pull gecko resource Successfully,start deal result", MapsKt__MapsKt.mapOf(TuplesKt.to("taskConfig", this.LIZJ.toString()), TuplesKt.to("url", this.LIZ.getSrcUri().toString())), this.LIZLLL);
        final GeckoLoader geckoLoader = this.LIZIZ;
        final ResourceInfo resourceInfo = this.LIZ;
        final TaskConfig taskConfig = this.LIZJ;
        final Function1<ResourceInfo, Unit> function1 = this.LJ;
        final Function1<Throwable, Unit> function12 = this.LJFF;
        Task.call(new Callable() { // from class: X.0poC
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                geckoLoader.LIZIZ(false, resourceInfo, taskConfig, null, function1, function12);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1529950po6(ResourceInfo resourceInfo, GeckoLoader geckoLoader, TaskConfig taskConfig, LoggerContext loggerContext, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12) {
        this.LIZ = resourceInfo;
        this.LIZIZ = geckoLoader;
        this.LIZJ = taskConfig;
        this.LIZLLL = loggerContext;
        this.LJ = function1;
        this.LJFF = function12;
    }
}

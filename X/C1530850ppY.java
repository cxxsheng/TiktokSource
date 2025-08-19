package X;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.forest.InternalReporter;
import com.bytedance.forest.model.ForestBuffer;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.utils.io.ForestConcurrentBuffer;
import com.bytedance.forest.utils.io.ForestWebStreamingBuffer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ppY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530850ppY {
    public static final String[] LJII = {"x-tt-logid", "x-tt-trace-host", "x-tt-trace-id", "x-tt-trace-tag", "date", "x-request-ip", "x-net-info.remoteaddr", "content-encoding", "content-length", "content-type", "eagleid", "x-link-via", "Ser", "via", "x-cdn-request-id", "x-tos-request-id"};
    public final boolean LIZIZ;
    public final Context LIZJ;
    public final ConcurrentHashMap<String, Long> LIZLLL;
    public String LJ;
    public final ConcurrentHashMap<String, String> LJFF;
    public final C1530670ppG LJI = new C1530670ppG();
    public final InternalReporter LIZ = new InternalReporter(this);

    public C1530850ppY(Application application) {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        this.LIZIZ = Intrinsics.areEqual(threadCurrentThread, ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper));
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "app.applicationContext");
        this.LIZJ = applicationContext;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = "";
        this.LJFF = new ConcurrentHashMap<>();
    }

    public final AbstractC1530860ppZ LIZ(final InterfaceC1531120ppz interfaceC1531120ppz, Request request) {
        if (request.getStreamingLoad()) {
            if (request.getUseConcurrentBuffer()) {
                return new ForestConcurrentBuffer(interfaceC1531120ppz, this) { // from class: X.0ppX
                    @Override // com.bytedance.forest.utils.io.ForestConcurrentBuffer, X.AbstractC1530570pp6
                    public final InputStream provideInputStream(Response response) {
                        if (response.LJIILLIIL.getScene() == Scene.WEB_MAIN_DOCUMENT && response.LJIILLIIL.getStreamingLoad() && !isCacheReady$forest_release() && AbstractC1530860ppZ.initCache$forest_release$default(this, null, 1, null)) {
                            response.LJIILIIL = true;
                            LIZIZ();
                            return new C1530790ppS(this, response);
                        }
                        return super.provideInputStream(response);
                    }
                };
            }
            return new ForestWebStreamingBuffer(interfaceC1531120ppz, this);
        }
        if (request.getUseConcurrentBuffer()) {
            return new ForestConcurrentBuffer(interfaceC1531120ppz, this);
        }
        return new ForestBuffer(interfaceC1531120ppz, this);
    }

    public final void LIZIZ(Long l, String[] strArr) {
        long jCurrentTimeMillis;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        for (String str : strArr) {
            ConcurrentHashMap<String, Long> concurrentHashMap = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJ);
            sb.append('_');
            sb.append(str);
            concurrentHashMap.put(StringsKt__StringsKt.removePrefix(StringBuilderCache.release(sb), (CharSequence) "_"), Long.valueOf(jCurrentTimeMillis));
        }
    }
}

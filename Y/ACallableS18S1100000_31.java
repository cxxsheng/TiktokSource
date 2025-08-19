package Y;

import X.C1033090csi;
import X.C1534550pvW;
import X.C1561200qcV;
import X.C1575140qyz;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.ad.network.CommonApi;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public class ACallableS18S1100000_31 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS18S1100000_31 aCallableS18S1100000_31) {
        C1575140qyz.LJIILL(aCallableS18S1100000_31.s0, (C1561200qcV) aCallableS18S1100000_31.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS18S1100000_31 aCallableS18S1100000_31) {
        C1534550pvW c1534550pvW = ((MonitorCenter) aCallableS18S1100000_31.l1).LIZIZ.get(aCallableS18S1100000_31.s0);
        if (c1534550pvW != null) {
            MonitorCenter monitorCenter = (MonitorCenter) aCallableS18S1100000_31.l1;
            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_container"), TuplesKt.to("container_event", "container_event_navigate_success"));
            HashMap<String, String> map = c1534550pvW.LIZLLL;
            monitorCenter.getClass();
            c1534550pvW.LIZIZ.onEvent(c1534550pvW.LIZ, mapMapOf, map);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS18S1100000_31 aCallableS18S1100000_31) throws Throwable {
        try {
            ((Function1) aCallableS18S1100000_31.l1).invoke(new Throwable(aCallableS18S1100000_31.s0));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.loa.CDNLoader$downloadResourceFile$1$onFailed$runnable$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            if (!ResourceLoader.INSTANCE.isDebug()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            } else {
                throw new Throwable(th);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS18S1100000_31 r5) {
        /*
            java.lang.Object r0 = r5.l1
            android.content.Context r0 = (android.content.Context) r0
            android.app.Activity r2 = X.C1226520huh.LIZ(r0)
            if (r2 == 0) goto L3d
            java.lang.String r4 = r5.s0
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Caller "
            r1.append(r0)
            android.content.ComponentName r0 = r2.getComponentName()
            java.lang.String r0 = r0.toShortString()
            r1.append(r0)
            java.lang.String r0 = ": "
            r1.append(r0)
            int r0 = r2.hashCode()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "XView"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r3.printCoreLog(r4, r2, r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L4a
        L3d:
            com.bytedance.ies.bullet.service.base.BulletLogger r4 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.String r3 = r5.s0
            java.lang.String r2 = "Caller unknown"
            java.lang.String r1 = "XView"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r4.printCoreLog(r3, r2, r1, r0)
        L4a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS18S1100000_31.call$2(Y.ACallableS18S1100000_31):java.lang.Object");
    }

    public static final Object call$5(ACallableS18S1100000_31 aCallableS18S1100000_31) {
        String strBody;
        IBuilder iBuilderCreateBuilder;
        IRetrofit iRetrofitBuild;
        CommonApi commonApi;
        Call<String> callDoGet;
        SsResponse<String> ssResponseExecute;
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1033090csi.LIZ.LIZ().LJJIL())) != null && (iRetrofitBuild = iBuilderCreateBuilder.build()) != null && (commonApi = (CommonApi) iRetrofitBuild.create(CommonApi.class)) != null && (callDoGet = commonApi.doGet(aCallableS18S1100000_31.s0)) != null && (ssResponseExecute = callDoGet.execute()) != null) {
            strBody = ssResponseExecute.body();
        } else {
            strBody = null;
        }
        if (!TextUtils.isEmpty(strBody)) {
            AdLandPagePreloadServiceImpl adLandPagePreloadServiceImpl = (AdLandPagePreloadServiceImpl) aCallableS18S1100000_31.l1;
            adLandPagePreloadServiceImpl.LJ = strBody;
            adLandPagePreloadServiceImpl.LJIIIIZZ.storeString(adLandPagePreloadServiceImpl.LIZLLL, strBody);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS18S1100000_31 aCallableS18S1100000_31) {
        String strBody;
        IBuilder iBuilderCreateBuilder;
        IRetrofit iRetrofitBuild;
        CommonApi commonApi;
        Call<String> callDoGet;
        SsResponse<String> ssResponseExecute;
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        Integer numValueOf = null;
        if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1033090csi.LIZ.LIZ().LJJIL())) != null && (iRetrofitBuild = iBuilderCreateBuilder.build()) != null && (commonApi = (CommonApi) iRetrofitBuild.create(CommonApi.class)) != null && (callDoGet = commonApi.doGet(aCallableS18S1100000_31.s0)) != null && (ssResponseExecute = callDoGet.execute()) != null) {
            strBody = ssResponseExecute.body();
            numValueOf = Integer.valueOf(ssResponseExecute.code());
        } else {
            strBody = null;
        }
        ((AdLandPagePreloadServiceImpl) aCallableS18S1100000_31.l1).getClass();
        if (numValueOf != null && numValueOf.intValue() == 200) {
            if (strBody == null || strBody.length() == 0) {
                ((AdLandPagePreloadServiceImpl) aCallableS18S1100000_31.l1).LJIJ("javascript is empty");
            }
        } else {
            ((AdLandPagePreloadServiceImpl) aCallableS18S1100000_31.l1).LJIJ("javascript is not available");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5 A[Catch: all -> 0x00b0, TRY_ENTER, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x0011, B:9:0x0017, B:11:0x001f, B:13:0x0029, B:15:0x002f, B:16:0x0033, B:18:0x0039, B:20:0x0043, B:22:0x0050, B:23:0x0057, B:25:0x005d, B:26:0x0061, B:28:0x0067, B:30:0x0071, B:32:0x007e, B:33:0x0085, B:35:0x008b, B:36:0x008f, B:38:0x0095, B:41:0x00a5, B:43:0x00a9), top: B:50:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$4(Y.ACallableS18S1100000_31 r6) {
        /*
            java.lang.Object r5 = r6.l1
            com.bytedance.ies.bullet.service.preload.PreLoadService r5 = (com.bytedance.ies.bullet.service.preload.PreLoadService) r5
            java.lang.Object r4 = r5.mLock
            java.lang.String r1 = r6.s0
            monitor-enter(r4)
            if (r1 == 0) goto La5
            int r0 = r1.length()     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto La5
            java.lang.String r1 = r5.getChannelFromSchema(r1)     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto La5
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.bullet.service.base.PreloadConfig> r0 = r5.mPreloadConfigs     // Catch: java.lang.Throwable -> Lb0
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto La3
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.bullet.service.base.PreloadConfig> r0 = r5.mPreloadConfigs     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r6 = r0.get(r1)     // Catch: java.lang.Throwable -> Lb0
            com.bytedance.ies.bullet.service.base.PreloadConfig r6 = (com.bytedance.ies.bullet.service.base.PreloadConfig) r6     // Catch: java.lang.Throwable -> Lb0
            if (r6 == 0) goto La3
            java.util.List r0 = r6.getImage()     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto L57
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> Lb0
        L33:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> Lb0
            com.bytedance.ies.bullet.service.base.PreloadImageConfig r0 = (com.bytedance.ies.bullet.service.base.PreloadImageConfig) r0     // Catch: java.lang.Throwable -> Lb0
            X.0pqq r2 = r5.mCache     // Catch: java.lang.Throwable -> Lb0
            if (r2 == 0) goto L33
            java.lang.String r1 = r0.getUrl()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r0 = "cacheKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> Lb0
            X.0pqw r0 = r2.LIZ     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto L33
            java.lang.Object r0 = r0.remove(r1)     // Catch: java.lang.Throwable -> Lb0
            X.0pqy r0 = (X.InterfaceC1531730pqy) r0     // Catch: java.lang.Throwable -> Lb0
            goto L33
        L57:
            java.util.List r0 = r6.getFont()     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto L85
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> Lb0
        L61:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto L85
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> Lb0
            com.bytedance.ies.bullet.service.base.PreloadFontConfig r0 = (com.bytedance.ies.bullet.service.base.PreloadFontConfig) r0     // Catch: java.lang.Throwable -> Lb0
            X.0pqq r2 = r5.mCache     // Catch: java.lang.Throwable -> Lb0
            if (r2 == 0) goto L61
            java.lang.String r1 = r0.getUrl()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r0 = "cacheKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> Lb0
            X.0pqw r0 = r2.LIZ     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto L61
            java.lang.Object r0 = r0.remove(r1)     // Catch: java.lang.Throwable -> Lb0
            X.0pqy r0 = (X.InterfaceC1531730pqy) r0     // Catch: java.lang.Throwable -> Lb0
            goto L61
        L85:
            java.util.List r0 = r6.getVideo()     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto La3
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> Lb0
        L8f:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto La3
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> Lb0
            com.bytedance.ies.bullet.service.base.PreloadVideoConfig r0 = (com.bytedance.ies.bullet.service.base.PreloadVideoConfig) r0     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r0 = r0.getUri()     // Catch: java.lang.Throwable -> Lb0
            com.ss.ttvideoengine.TTVideoEngine.removeCacheFile(r0)     // Catch: java.lang.Throwable -> Lb0
            goto L8f
        La3:
            monitor-exit(r4)
            goto Lad
        La5:
            X.0pqq r0 = r5.mCache     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto Lac
            r0.LIZIZ()     // Catch: java.lang.Throwable -> Lb0
        Lac:
            monitor-exit(r4)
        Lad:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb0:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS18S1100000_31.call$4(Y.ACallableS18S1100000_31):java.lang.Object");
    }

    public ACallableS18S1100000_31(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}

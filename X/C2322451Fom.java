package X;

import android.content.Context;
import android.net.Uri;
import android.util.LruCache;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.service.base.IPrefetchV2Service;
import com.bytedance.ies.bullet.service.base.IPrefetchV2ServiceKt;
import com.bytedance.ies.bullet.service.sdk.SchemaConfig;
import com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.anniex.biz.HunterBizPlugin;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS358S0300000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.1Fom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322451Fom {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, Uri uri, RouteIntent route) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(route, "route");
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (!Intrinsics.areEqual(uri.getHost(), "lynxview")) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("bid");
        String str = "default_bid";
        if (queryParameter == null) {
            queryParameter = "default_bid";
        }
        if (!Intrinsics.areEqual(queryParameter, "hunter")) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin schema = ");
        sb.append(uri);
        C1536150py6.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(uri.getQueryParameter("channel"));
        sb2.append('-');
        sb2.append(UUID.randomUUID());
        String strRelease = StringBuilderCache.release(sb2);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "schema.buildUpon()");
        HunterUtilsKt.addQueryParameter(builderBuildUpon, "hunter_plugin_id", strRelease);
        Uri uriBuild = builderBuildUpon.build();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("transform: hunter_plugin_id = ");
        sb3.append(strRelease);
        sb3.append(", schema = ");
        sb3.append(uriBuild);
        C1536150py6.LIZ(StringBuilderCache.release(sb3));
        Intrinsics.checkNotNullExpressionValue(uriBuild, "schema.buildUpon()\n     …a = $this\")\n            }");
        C1536140py5.LIZ.getClass();
        HunterBizPlugin hunterBizPlugin = new HunterBizPlugin(context, uriBuild, route);
        C1536140py5.LIZIZ.put(C1561980qdl.LIZ(uriBuild), hunterBizPlugin);
        C1536140py5.LIZ();
        HunterContext hunterContextLIZIZ = hunterBizPlugin.LIZIZ();
        Intrinsics.checkNotNullParameter(hunterContextLIZIZ, "<this>");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("recordStart: package_status = ");
        sb4.append(hunterContextLIZIZ.LJIIIIZZ);
        C1536150py6.LIZ(StringBuilderCache.release(sb4));
        C2322871FpS c2322871FpS = hunterContextLIZIZ.LJFF;
        if (c2322871FpS != null) {
            c2322871FpS.LJ(Long.valueOf(jCurrentTimeMillis), "timestamp_start_business");
        }
        C2322871FpS c2322871FpS2 = hunterContextLIZIZ.LJFF;
        if (c2322871FpS2 != null) {
            c2322871FpS2.LJI("bullet_res_from", hunterContextLIZIZ.LJIIIIZZ);
        }
        C2322871FpS c2322871FpS3 = hunterContextLIZIZ.LJFF;
        if (c2322871FpS3 != null) {
            c2322871FpS3.LIZLLL(hunterContextLIZIZ);
        }
        BulletContextManager companion = BulletContextManager.Companion.getInstance();
        String queryParameter2 = uriBuild.getQueryParameter("bid");
        if (queryParameter2 == null) {
            queryParameter2 = "default_bid";
        }
        BulletContext orCreateContext = companion.getOrCreateContext(queryParameter2, uriBuild, null, true, new SchemaConfig());
        IPrefetchV2Service prefetchV2Service = IPrefetchV2ServiceKt.getPrefetchV2Service();
        if (prefetchV2Service != null) {
            String queryParameter3 = uriBuild.getQueryParameter("bid");
            if (queryParameter3 != null) {
                str = queryParameter3;
            }
            prefetchV2Service.prefetch(uriBuild, str, orCreateContext);
            orCreateContext.setPrefetchUri(uriBuild);
        }
        Map<String, LruCache<C2062407vn, C781210Udw>> map = HunterDecodeBundleAbility.e;
        C2322441Fol.LIZJ(uriBuild.toString(), null, 6);
        List<IHunterAbility> listLIZ = hunterBizPlugin.LIZ();
        hunterBizPlugin.LIZIZ();
        C2272111Dpm.LIZ(listLIZ, new ALambdaS934S0100000_50(hunterBizPlugin, 71));
        List<IHunterAbility> listLIZ2 = hunterBizPlugin.LIZ();
        hunterBizPlugin.LIZIZ();
        C2272111Dpm.LIZ(listLIZ2, new ALambdaS934S0100000_50(hunterBizPlugin, 72));
        List<IHunterAbility> listLIZ3 = hunterBizPlugin.LIZ();
        hunterBizPlugin.LIZIZ();
        C2272111Dpm.LIZ(listLIZ3, new ALambdaS934S0100000_50(hunterBizPlugin, 73));
        List<IHunterAbility> listLIZ4 = hunterBizPlugin.LIZ();
        hunterBizPlugin.LIZIZ();
        C2272111Dpm.LIZ(listLIZ4, new ALambdaS934S0100000_50(hunterBizPlugin, 74));
        List<IHunterAbility> listLIZ5 = hunterBizPlugin.LIZ();
        hunterBizPlugin.LIZIZ();
        C2272111Dpm.LIZ(listLIZ5, new ALambdaS934S0100000_50(hunterBizPlugin, 75));
        List<IHunterAbility> listLIZ6 = hunterBizPlugin.LIZ();
        hunterBizPlugin.LIZIZ();
        C2272111Dpm.LIZ(listLIZ6, new ALambdaS934S0100000_50(hunterBizPlugin, 76));
        List<IHunterAbility> listLIZ7 = hunterBizPlugin.LIZ();
        hunterBizPlugin.LIZIZ();
        C2272111Dpm.LIZ(listLIZ7, new ALambdaS934S0100000_50(hunterBizPlugin, 77));
        Uri uriLIZJ = hunterBizPlugin.LIZJ();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("hunter plugin transform schema = ");
        sb5.append(uriLIZJ);
        C1536150py6.LIZ(StringBuilderCache.release(sb5));
        List<C786480UmR> list = hunterBizPlugin.LIZIZ().LJIIJJI;
        final ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C786480UmR) next).LIZIZ.getCount() > 0) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty() || C1561920qdf.LJI.LIZIZ) {
            z = true;
        }
        if (z) {
            C2322461Fon.LIZ(hunterBizPlugin.LIZIZ(), "", 0L);
            AnnieX.LJIIIIZZ(AnnieX.INSTANCE, context, uriLIZJ);
        } else {
            final ALambdaS358S0300000_50 aLambdaS358S0300000_50 = new ALambdaS358S0300000_50(hunterBizPlugin, context, uriLIZJ, 1);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            final Ref.LongRef longRef = new Ref.LongRef();
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0UmQ
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
                @Override // java.lang.Runnable
                public final void run() {
                    Object objValueOf;
                    List<C786480UmR> loadSchemaLatchList = arrayList;
                    Ref.LongRef startLatch = longRef;
                    final Ref.ObjectRef latch = objectRef;
                    final Function2 block = aLambdaS358S0300000_50;
                    final long j = jCurrentTimeMillis2;
                    Intrinsics.checkNotNullParameter(loadSchemaLatchList, "$loadSchemaLatchList");
                    Intrinsics.checkNotNullParameter(startLatch, "$startLatch");
                    Intrinsics.checkNotNullParameter(latch, "$latch");
                    Intrinsics.checkNotNullParameter(block, "$block");
                    for (C786480UmR c786480UmR : loadSchemaLatchList) {
                        startLatch.element = System.currentTimeMillis();
                        try {
                            long j2 = c786480UmR.LIZJ;
                            if (j2 > 0) {
                                objValueOf = Boolean.valueOf(c786480UmR.LIZIZ.await(j2, TimeUnit.MILLISECONDS));
                            } else {
                                c786480UmR.LIZIZ.await();
                                objValueOf = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(objValueOf);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.biz.HunterBizRouteService", "openAnnieXLatch$lambda$5", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        latch.element = ((String) latch.element) + '[' + c786480UmR.LIZ + "]: " + (System.currentTimeMillis() - startLatch.element) + ';';
                    }
                    AsyncStackHandler.postAtFrontOfQueue(C1802810wuC.LIZ(), new Runnable() { // from class: X.0Udv
                        @Override // java.lang.Runnable
                        public final void run() {
                            Function2 block2 = block;
                            Ref.ObjectRef latch2 = latch;
                            long j3 = j;
                            Intrinsics.checkNotNullParameter(block2, "$block");
                            Intrinsics.checkNotNullParameter(latch2, "$latch");
                            block2.invoke(latch2.element, Long.valueOf(System.currentTimeMillis() - j3));
                        }
                    });
                }
            });
        }
        List<IHunterAbility> listLIZ8 = hunterBizPlugin.LIZ();
        hunterBizPlugin.LIZIZ();
        C2272111Dpm.LIZ(listLIZ8, new ALambdaS934S0100000_50(hunterBizPlugin, 70));
        return true;
    }
}

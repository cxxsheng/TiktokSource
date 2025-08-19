package X;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992270bos {
    public static final Map<CacheScene, ConcurrentHashMap<Integer, BulletContainerView>> LIZ = new LinkedHashMap();

    public static void LIZ(CacheScene scene, final C990380blp schema, Context context) {
        Uri uriLIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(context, "context");
        if (schema.LIZIZ() != null && schema.LIZ() != null && schema.LIZ().intValue() > 0) {
            int iIntValue = schema.LIZ().intValue();
            Map<CacheScene, ConcurrentHashMap<Integer, BulletContainerView>> map = LIZ;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) linkedHashMap.get(scene);
            if ((concurrentHashMap == null || concurrentHashMap.get(Integer.valueOf(iIntValue)) == null) && schema.LIZIZ() != null && schema.LIZ() != null && schema.LIZ().intValue() > 0) {
                C996690bw0 c996690bw0 = new C996690bw0(new MutableContextWrapper(context), null, 0);
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
                lynxInitDataWrapper.put("is_preload_template", Boolean.TRUE);
                contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapper);
                final C993250bqS c993250bqS = new C993250bqS("nearby_skylight_lynx_monitor");
                c993250bqS.LJIIIIZZ(true);
                c993250bqS.LIZIZ("lynx_url", schema.LIZIZ(), NearbyMonitorParameterType.METRIC);
                c993250bqS.LIZIZ("lynx_type", schema.LIZ().toString(), NearbyMonitorParameterType.METRIC);
                c993250bqS.LIZIZ("type", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                IBulletLifeCycle.Base base = new IBulletLifeCycle.Base() { // from class: X.0bqQ
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onFallback(Uri uri, Throwable e) throws JSONException {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onFallback(uri, e);
                        C993240bqR.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, schema.LIZIZ(), e.getMessage());
                        C993250bqS c993250bqS2 = c993250bqS;
                        c993250bqS2.LJFF = true;
                        c993250bqS2.LJIIIZ("0");
                        c993250bqS2.LJII(e.getMessage());
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onLoadFail(uri, e);
                        C993240bqR.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, schema.LIZIZ(), e.getMessage());
                        C993250bqS c993250bqS2 = c993250bqS;
                        if (c993250bqS2.LJFF) {
                            c993250bqS2.LJI("0");
                            c993250bqS2.LJFF(e.getMessage());
                            c993250bqS2.LJ(false);
                        } else {
                            c993250bqS2.LJIIIZ("0");
                            c993250bqS2.LJII(e.getMessage());
                            c993250bqS2.LJ(false);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        super.onLoadUriSuccess(uri, iKitViewService);
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        String schema2 = schema.LIZIZ();
                        Intrinsics.checkNotNullParameter(schema2, "schema");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("result", ProfileManager.VERSION);
                        jSONObject.put("type", "preload_gecko");
                        jSONObject.put("duration", jCurrentTimeMillis2);
                        jSONObject.put("schema", schema2);
                        C1002310c54.LIZLLL("diamond_preload_resource", jSONObject);
                        C993250bqS c993250bqS2 = c993250bqS;
                        if (c993250bqS2.LJFF) {
                            c993250bqS2.LJI(ProfileManager.VERSION);
                            c993250bqS2.LJ(false);
                        } else {
                            c993250bqS2.LJIIIZ(ProfileManager.VERSION);
                            c993250bqS2.LJ(false);
                        }
                    }
                };
                c996690bw0.setPreload(true);
                c996690bw0.setPreloadBulletLifeCycle(base);
                Uri uriOldToNew = BulletUriBuilder.oldToNew(schema.LIZIZ());
                if (C01AO.LIZ) {
                    Uri uriBuild = uriOldToNew.buildUpon().appendQueryParameter("enable_fluency_collection", ProfileManager.VERSION).build();
                    Intrinsics.checkNotNull(uriBuild);
                    uriLIZ = C990370blo.LIZ(uriBuild);
                } else {
                    uriLIZ = C990370blo.LIZ(uriOldToNew);
                }
                c996690bw0.loadUri(uriLIZ, null, contextProviderFactory, base);
                if (linkedHashMap.get(scene) == null) {
                    map.put(scene, new ConcurrentHashMap<>());
                }
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) linkedHashMap.get(scene);
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.put(schema.LIZ(), c996690bw0);
                }
            }
        }
    }
}

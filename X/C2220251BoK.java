package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.android.interact_game.schema.LiveSchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1BoK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220251BoK {
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1BoJ] */
    @JvmStatic
    public static LiveSchemaInfo LIZ(final String str) {
        if (str.length() == 0) {
            return null;
        }
        LruCache<String, LiveSchemaInfo> lruCache = LiveSchemaInfo.f;
        LiveSchemaInfo liveSchemaInfoLIZ = lruCache.get(str);
        if (liveSchemaInfoLIZ == null) {
            synchronized (lruCache) {
                liveSchemaInfoLIZ = lruCache.get(str);
                if (liveSchemaInfoLIZ != null || (liveSchemaInfoLIZ = new Object(str) { // from class: X.1BoJ
                    public final LinkedHashMap<String, String> LIZ;
                    public final String LIZIZ;
                    public final LiveSchemaInfo.Host LIZJ;

                    public final LiveSchemaInfo LIZ() {
                        if (TextUtils.isEmpty(this.LIZ.get(Constants.APP_ID))) {
                            return null;
                        }
                        if (TextUtils.isEmpty(this.LIZ.get("version"))) {
                            this.LIZ.put("version", "v2");
                        }
                        if (TextUtils.isEmpty(this.LIZ.get("version_type"))) {
                            this.LIZ.put("version_type", "current");
                        }
                        if (TextUtils.isEmpty(this.LIZ.get(Scene.SCENE_SERVICE))) {
                            this.LIZ.put(Scene.SCENE_SERVICE, "0");
                        }
                        this.LIZ.remove("bdpsum");
                        try {
                            Uri.Builder builderAuthority = new Uri.Builder().scheme(this.LIZIZ).authority(this.LIZJ.getValue());
                            for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
                                builderAuthority.appendQueryParameter(entry.getKey(), entry.getValue());
                            }
                            String string = builderAuthority.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            builderAuthority.appendQueryParameter("bdpsum", C0HDN.LIZ(string));
                            Uri uriBuild = builderAuthority.build();
                            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                            return new LiveSchemaInfo(uriBuild);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.int19.sc.liv643", "bu", "java/lang/Exception", ProfileManager.VERSION);
                            AppBrandLogger.e("SchemaInfo", e);
                            return null;
                        }
                    }

                    {
                        LiveSchemaInfo.Host host;
                        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                        this.LIZ = linkedHashMap;
                        this.LIZIZ = "sslocal";
                        this.LIZJ = LiveSchemaInfo.Host.MICROAPP;
                        Uri uri = Uri.parse(str);
                        Intrinsics.checkNotNull(uri);
                        for (String str2 : uri.getQueryParameterNames()) {
                            String queryParameter = uri.getQueryParameter(str2);
                            if (queryParameter != null) {
                                linkedHashMap.put(str2, queryParameter);
                            }
                        }
                        String scheme = uri.getScheme();
                        this.LIZIZ = scheme != null ? scheme : "sslocal";
                        C2220261BoL c2220261BoL = LiveSchemaInfo.Host.Companion;
                        String authority = uri.getAuthority();
                        c2220261BoL.getClass();
                        LiveSchemaInfo.Host[] hostArrValues = LiveSchemaInfo.Host.values();
                        int length = hostArrValues.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                host = hostArrValues[i];
                                if (StringsKt__StringsJVMKt.equals(host.getValue(), authority, true)) {
                                    break;
                                } else {
                                    i++;
                                }
                            } else {
                                host = LiveSchemaInfo.Host.MICROAPP;
                                break;
                            }
                        }
                        this.LIZJ = host;
                    }
                }.LIZ()) != null) {
                    lruCache.put(str, liveSchemaInfoLIZ);
                }
            }
        }
        return liveSchemaInfoLIZ;
    }
}

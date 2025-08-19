package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.ml.feature.track.SaveContent;
import com.ss.android.ugc.aweme.ml.feature.track.TrackerMonitorData;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.131g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199849131g {
    public static final Map<String, String> LJIIJ = MapsKt__MapsKt.mapOf(TuplesKt.to("profile_preload_ml", "head"), TuplesKt.to("comment_preload_ml", UGCMonitor.EVENT_COMMENT), TuplesKt.to("smart_follow_tab_preload", "follow"));
    public static final Map<String, String> LJIIJJI = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("smart_app_exit_predict", "is_restart_report"));
    public final String LIZ;
    public final OneSmartDataTrackConfig LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public final LinkedList<TrackerMonitorData> LJ;
    public final int LJFF;
    public final SmartServiceConfig LJI;
    public final SmartServiceConfig LJII;
    public final float LJIIIIZZ;
    public final Float LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(scene='");
        sb.append(this.LIZ);
        sb.append("', runCount:");
        sb.append(this.LIZLLL);
        sb.append(" config:");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ() {
        System.currentTimeMillis();
        SaveContent saveContent = new SaveContent();
        ArrayList<TrackerMonitorData> arrayList = new ArrayList<>();
        Iterator<TrackerMonitorData> it = this.LJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            TrackerMonitorData next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            arrayList.add(next);
        }
        if (arrayList.isEmpty()) {
            Keva kevaLIZ = C199862131t.LIZ();
            if (kevaLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ml_data_track_data_");
                sb.append(this.LIZ);
                kevaLIZ.erase(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        saveContent.setList(arrayList);
        String strLIZIZ = C13C9.LIZIZ(saveContent);
        Keva kevaLIZ2 = C199862131t.LIZ();
        if (kevaLIZ2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ml_data_track_data_");
            sb2.append(this.LIZ);
            kevaLIZ2.storeString(StringBuilderCache.release(sb2), strLIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0087 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(org.json.JSONObject r9) {
        /*
            r8 = this;
            java.lang.String r0 = "real"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Float r0 = r8.LJIIIZ
            r7 = 1
            if (r0 == 0) goto L89
            float r6 = r0.floatValue()
            float r3 = r8.LJIIIIZZ
            com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig r0 = r8.LIZIZ
            java.lang.String r5 = r0.getRealKey()
            if (r5 == 0) goto L7c
            java.util.Map<java.lang.String, java.lang.String> r4 = X.C199849131g.LJIIJ
            boolean r0 = r4.containsKey(r5)
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig r0 = r8.LIZIZ
            com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig r0 = r0.getReal()
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.ml.infra.FeaturePlayTypeConfig r0 = r0.getFTypePlay()
            if (r0 == 0) goto L7c
            int r1 = r0.getRange()
            com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig r0 = r8.LIZIZ
            int r0 = r0.getNextRealCnt()
            int r1 = r1 - r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            if (r2 == 0) goto L7c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Object r0 = r4.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            r0 = 95
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L58:
            if (r0 == 0) goto L7c
            int r0 = r9.optInt(r0)
            if (r0 <= 0) goto L7c
            kotlin.random.Random$Default r0 = kotlin.random.Random.Default
            float r0 = r0.nextFloat()
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 >= 0) goto L87
            return r7
        L6b:
            java.util.Map<java.lang.String, java.lang.String> r1 = X.C199849131g.LJIIJJI
            boolean r0 = r1.containsKey(r5)
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r1.get(r5)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L58
        L7c:
            kotlin.random.Random$Default r0 = kotlin.random.Random.Default
            float r0 = r0.nextFloat()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L87
            return r7
        L87:
            r7 = 0
            return r7
        L89:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199849131g.LIZ(org.json.JSONObject):boolean");
    }

    public C199849131g(String scene, OneSmartDataTrackConfig config) {
        SmartServiceConfig smartServiceConfig;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = scene;
        this.LIZIZ = config;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ml#");
        sb.append(scene);
        this.LIZJ = StringBuilderCache.release(sb);
        this.LJ = new LinkedList<>();
        this.LJFF = 32;
        InputFeaturesConfig predict = config.getPredict();
        SmartServiceConfig smartServiceConfig2 = null;
        if (predict != null) {
            SmartSceneConfig smartSceneConfig = new SmartSceneConfig();
            smartSceneConfig.setScene(scene);
            smartSceneConfig.setFeatures(predict);
            smartServiceConfig = smartSceneConfig.toSmartServiceConfig(scene);
        } else {
            smartServiceConfig = null;
        }
        this.LJI = smartServiceConfig;
        InputFeaturesConfig real = config.getReal();
        if (real != null) {
            SmartSceneConfig smartSceneConfig2 = new SmartSceneConfig();
            smartSceneConfig2.setScene(scene);
            smartSceneConfig2.setFeatures(real);
            smartServiceConfig2 = smartSceneConfig2.toSmartServiceConfig(scene);
        }
        this.LJII = smartServiceConfig2;
        this.LJIIIIZZ = config.getReportRate();
        this.LJIIIZ = config.getPositiveReportRate();
    }
}

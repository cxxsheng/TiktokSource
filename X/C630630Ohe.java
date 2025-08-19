package X;

import com.bytedance.android.live.pushstream.LiveStream4;
import com.bytedance.android.livesdkapi.service.IPushStreamDataManager;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Ohe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630630Ohe implements IPushStreamDataManager {
    public final /* synthetic */ LiveStream4 a;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021 A[RETURN] */
    @Override // com.bytedance.android.livesdkapi.service.IPushStreamDataManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getEffectParams() {
        /*
            r6 = this;
            com.bytedance.android.live.pushstream.LiveStream4 r1 = r6.a
            X.0Ohc r0 = r1.LIZ
            boolean r0 = r0.LJJLIIIIJ
            java.lang.String r5 = ""
            r4 = 0
            if (r0 == 0) goto L22
            X.0Ogq r3 = r1.LJJIJIIJIL
            if (r3 == 0) goto L31
            java.lang.String[] r2 = new java.lang.String[]{r5}
            android.os.Handler r1 = r3.LIZIZ
            X.0OhR r0 = new X.0OhR
            r0.<init>()
            com.ss.avframework.utils.ThreadUtils.invokeAtFrontUninterruptibly(r1, r0)
            r0 = r2[r4]
        L1f:
            if (r0 == 0) goto L31
            return r0
        L22:
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r1.LJIIIZ
            if (r0 == 0) goto L31
            com.ss.avframework.livestreamv2.filter.IFilterManager r0 = r0.getVideoFilterMgr()
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.getEventTrackingData(r4)
            goto L1f
        L31:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C630630Ohe.getEffectParams():java.lang.String");
    }

    @Override // com.bytedance.android.livesdkapi.service.IPushStreamDataManager
    public final Map<String, String> getPerfToolsNormalData() {
        String string;
        ILayerControl layerControl;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("data_push_client_bitrate", String.valueOf(this.a.LJIILL));
        LiveCore liveCore = this.a.LJIIIZ;
        if (liveCore != null && (layerControl = liveCore.getLayerControl()) != null) {
            string = Float.valueOf(layerControl.getRealRenderFps()).toString();
        } else {
            string = null;
        }
        linkedHashMap.put("data_push_client_fps", string);
        return linkedHashMap;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPushStreamDataManager
    public final Map<String, Double> getPushStreamInfo() {
        double dLIZJ;
        ILayerControl layerControl;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C629360Ofb c629360Ofb = this.a.LJJIIJZLJL;
        double realRenderFps = -1.0d;
        if (c629360Ofb != null) {
            dLIZJ = c629360Ofb.LIZJ();
        } else {
            dLIZJ = -1.0d;
        }
        linkedHashMap.put("videoCaptureFps", Double.valueOf(dLIZJ));
        linkedHashMap.put("streamFps", Double.valueOf(this.a.LJIILJJIL));
        LiveCore liveCore = this.a.LJIIIZ;
        if (liveCore != null && (layerControl = liveCore.getLayerControl()) != null) {
            realRenderFps = layerControl.getRealRenderFps();
        }
        linkedHashMap.put("previewFps", Double.valueOf(realRenderFps));
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0047 -> B:19:0x0048). Please report as a decompilation issue!!! */
    @Override // com.bytedance.android.livesdkapi.service.IPushStreamDataManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Double> getEffectInfo() {
        /*
            r5 = this;
            com.bytedance.android.live.pushstream.LiveStream4 r1 = r5.a     // Catch: org.json.JSONException -> L3b
            X.0Ohc r0 = r1.LIZ     // Catch: org.json.JSONException -> L3b
            boolean r0 = r0.LJJLIIIIJ     // Catch: org.json.JSONException -> L3b
            if (r0 == 0) goto L26
            X.0Ogq r3 = r1.LJJIJIIJIL     // Catch: org.json.JSONException -> L3b
            if (r3 == 0) goto L47
            java.lang.String r0 = ""
            java.lang.String[] r2 = new java.lang.String[]{r0}     // Catch: org.json.JSONException -> L3b
            android.os.Handler r1 = r3.LIZIZ     // Catch: org.json.JSONException -> L3b
            X.0OhS r0 = new X.0OhS     // Catch: org.json.JSONException -> L3b
            r0.<init>()     // Catch: org.json.JSONException -> L3b
            com.ss.avframework.utils.ThreadUtils.invokeAtFrontUninterruptibly(r1, r0)     // Catch: org.json.JSONException -> L3b
            r0 = 0
            r0 = r2[r0]     // Catch: org.json.JSONException -> L3b
            if (r0 == 0) goto L47
            org.json.JSONObject r4 = com.bytedance.android.livesdk.utils.JsonUtilsKt.toJsonObject(r0)     // Catch: org.json.JSONException -> L3b
            goto L48
        L26:
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r1.LJIIIZ     // Catch: org.json.JSONException -> L3b
            if (r0 == 0) goto L47
            com.ss.avframework.livestreamv2.filter.IFilterManager r0 = r0.getVideoFilterMgr()     // Catch: org.json.JSONException -> L3b
            if (r0 == 0) goto L47
            java.lang.String r0 = r0.getFrameCostStatistics()     // Catch: org.json.JSONException -> L3b
            if (r0 == 0) goto L47
            org.json.JSONObject r4 = com.bytedance.android.livesdk.utils.JsonUtilsKt.toJsonObject(r0)     // Catch: org.json.JSONException -> L3b
            goto L48
        L3b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.pus1.LiveStream4$registerPushStreamDataManager$1"
            java.lang.String r2 = "getEffectInfo"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L47:
            r4 = 0
        L48:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            com.bytedance.android.live.pushstream.LiveStream4 r0 = r5.a
            r0.getClass()
            java.lang.String r2 = "processTextureTime"
            double r0 = com.bytedance.android.live.pushstream.LiveStream4.LJIILLIIL(r2, r4)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r3.put(r2, r0)
            com.bytedance.android.live.pushstream.LiveStream4 r0 = r5.a
            r0.getClass()
            java.lang.String r2 = "pureRenderTime"
            double r0 = com.bytedance.android.live.pushstream.LiveStream4.LJIILLIIL(r2, r4)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r3.put(r2, r0)
            com.bytedance.android.live.pushstream.LiveStream4 r0 = r5.a
            r0.getClass()
            java.lang.String r2 = "waitAlgorithmTime"
            double r0 = com.bytedance.android.live.pushstream.LiveStream4.LJIILLIIL(r2, r4)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r3.put(r2, r0)
            com.bytedance.android.live.pushstream.LiveStream4 r0 = r5.a
            r0.getClass()
            java.lang.String r2 = "pureAlgorithmTime"
            double r0 = com.bytedance.android.live.pushstream.LiveStream4.LJIILLIIL(r2, r4)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r3.put(r2, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C630630Ohe.getEffectInfo():java.util.Map");
    }

    public C630630Ohe(LiveStream4 liveStream4) {
        this.a = liveStream4;
    }
}

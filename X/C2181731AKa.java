package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.networkpredictor.DefaultSpeedPredictor;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictor;
import com.bytedance.vcloud.networkpredictor.SpeedPredictorResult;
import com.bytedance.vcloud.networkpredictor.SpeedPredictorResultCollection;
import com.bytedance.vcloud.networkpredictor.SpeedPredictorResultItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1AKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181731AKa implements C0IMH {
    public float LIZ;
    public float LIZIZ;
    public int LIZJ;
    public final WeakReference<TTVideoEngine> LIZLLL;
    public final ISpeedPredictor LJ;
    public long LJFF;
    public final ISpeedPredictor LJI;

    public final Map<String, Integer> LIZ() {
        IVideoModel iVideoModel;
        List<VideoInfo> videoInfoList;
        TTVideoEngine tTVideoEngine = this.LIZLLL.get();
        if (tTVideoEngine == null || (iVideoModel = tTVideoEngine.getIVideoModel()) == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (iVideoModel.hasData() && (videoInfoList = iVideoModel.getVideoInfoList()) != null && videoInfoList.size() > 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                map.put(videoInfo.getValueStr(15), Integer.valueOf(videoInfo.getMediatype()));
            }
        }
        return map;
    }

    public final void LIZJ(Map<String, Integer> map) {
        TTVideoEngine tTVideoEngine = this.LIZLLL.get();
        if (tTVideoEngine != null && map != null) {
            long longOption = tTVideoEngine.getLongOption(62);
            long longOption2 = tTVideoEngine.getLongOption(61);
            int intOption = tTVideoEngine.getIntOption(0) * 1000;
            int intOption2 = tTVideoEngine.getIntOption(0) * 1000;
            map.put("playerVideoBufLen", Integer.valueOf((int) longOption));
            map.put("playerAudioBufLen", Integer.valueOf((int) longOption2));
            map.put("playerVideoMaxBufLen", Integer.valueOf(intOption));
            map.put("playerAudioMaxBufLen", Integer.valueOf(intOption2));
        }
    }

    public final void LIZLLL(final String str) {
        C2378401Hwp c2378401Hwp;
        Map map;
        int i;
        int i2;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d("TTVideoEngine", String.format(Locale.US, "speed notify, what:%d, info:%s", 2, str));
        }
        TTVideoEngine tTVideoEngine = this.LIZLLL.get();
        if (tTVideoEngine == null) {
            return;
        }
        final C2378381Hwn c2378381Hwn = (C2378381Hwn) tTVideoEngine.getLogger();
        c2378381Hwn.getClass();
        C1C7B.LIZ(new Runnable() { // from class: X.0H52
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized ("VideoEventLoggerV2") {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("data");
                        long j = 0;
                        long jMax = 0;
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.getJSONObject(i3).optJSONArray("downinfo");
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                                int i4 = 0;
                                while (i4 < jSONArrayOptJSONArray2.length()) {
                                    JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(i4);
                                    long jOptLong = jSONObject.optLong("size");
                                    long jOptLong2 = jSONObject.optLong("costTime");
                                    if (jOptLong != j || jOptLong2 != -1) {
                                        c2378381Hwn.LJLLL += jOptLong;
                                        jMax = Math.max(jMax, jOptLong2);
                                    }
                                    i4++;
                                    j = 0;
                                }
                            }
                        }
                        c2378381Hwn.LJLLLL = jMax;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.log.VideoEventLoggerV2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.e("VideoEventLoggerV2", "update networkspeed error " + e.toString());
                        }
                    }
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d("VideoEventLoggerV2", "update multi speed size:" + c2378381Hwn.LJLLL + ", time:" + c2378381Hwn.LJLLLL);
                    }
                }
            }
        }, false);
        ISpeedPredictor iSpeedPredictor = this.LJI;
        if (iSpeedPredictor != null && TTVideoEngine.getSpeedPredictorInputType() == 2) {
            Map<String, Integer> mapLIZ = LIZ();
            LIZJ(mapLIZ);
            iSpeedPredictor.update(str, mapLIZ);
            if (str != null && TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("TTVideoEngine", String.format(Locale.US, "[ABR]: speedRecordsJson:%s", str));
            }
            this.LIZJ++;
            Map<String, String> downloadSpeed = iSpeedPredictor.getDownloadSpeed(0);
            float predictSpeed = iSpeedPredictor.getPredictSpeed(0);
            Map<String, String> downloadSpeed2 = iSpeedPredictor.getDownloadSpeed(1);
            float predictSpeed2 = iSpeedPredictor.getPredictSpeed(1);
            StringBuffer stringBuffer = new StringBuffer(" ");
            StringBuffer stringBuffer2 = new StringBuffer(" ");
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            float fLIZIZ = LIZIZ(downloadSpeed, stringBuffer, map2);
            float fLIZIZ2 = LIZIZ(downloadSpeed2, stringBuffer2, map3);
            if (fLIZIZ > 0.0f && (i2 = this.LIZJ) > 0) {
                float f = this.LIZ;
                this.LIZ = f + ((fLIZIZ - f) / i2);
            }
            if (predictSpeed > 0.0f && (i = this.LIZJ) > 0) {
                float f2 = this.LIZIZ;
                this.LIZIZ = f2 + ((predictSpeed - f2) / i);
            }
            SpeedPredictorResultCollection multidimensionalDownloadSpeedsObj = iSpeedPredictor.getMultidimensionalDownloadSpeedsObj();
            SpeedPredictorResultCollection multidimensionalPredictSpeedsObj = iSpeedPredictor.getMultidimensionalPredictSpeedsObj();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.LJFF;
            long j2 = jCurrentTimeMillis - j;
            if (j == 0) {
                j2 = 0;
            }
            this.LJFF = jCurrentTimeMillis;
            if (tTVideoEngine.getIntOption(525) == 0) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d("TTVideoEngine", String.format(Locale.US, "[SPEEDPREDICT] use sing predictor data outing", new Object[0]));
                }
                ((C2378381Hwn) tTVideoEngine.getLogger()).LLFFF(stringBuffer.toString(), stringBuffer2.toString(), fLIZIZ, fLIZIZ2, predictSpeed, predictSpeed2, j2, map2, map3);
                ((C2378381Hwn) tTVideoEngine.getLogger()).LJI.LJJLJLI = 0;
            } else if (tTVideoEngine.getIntOption(525) == 1) {
                TTVideoEngineLog.d("TTVideoEngine", String.format(Locale.US, "[SPEEDPREDICT] use multi data outing", new Object[0]));
                if (multidimensionalPredictSpeedsObj != null && multidimensionalPredictSpeedsObj.getResultCollection() != null && !multidimensionalPredictSpeedsObj.getResultCollection().isEmpty()) {
                    C2378381Hwn c2378381Hwn2 = (C2378381Hwn) tTVideoEngine.getLogger();
                    c2378381Hwn2.getClass();
                    if (multidimensionalDownloadSpeedsObj != null && (c2378401Hwp = c2378381Hwn2.LJIIJ) != null && c2378401Hwp.LIZJ && c2378401Hwp.LJFF != null) {
                        c2378401Hwp.LIZLLL();
                        Map map4 = c2378401Hwp.LJFF.LJJJJL;
                        if (map4 != null && (map = (Map) ((HashMap) map4).get("fileKey")) != null && !map.isEmpty()) {
                            Boolean bool = Boolean.FALSE;
                            Boolean[] boolArr = {bool};
                            Boolean[] boolArr2 = {bool};
                            for (Map.Entry entry : map.entrySet()) {
                                Object value = entry.getValue();
                                Iterator<SpeedPredictorResult> it = multidimensionalDownloadSpeedsObj.getResultCollection().iterator();
                                while (it.hasNext()) {
                                    SpeedPredictorResult next = it.next();
                                    if (next.getFileId().equals(value)) {
                                        if (!next.getResultItems().isEmpty()) {
                                            if (next.getResultItems().get(0).getTrackType() == 0) {
                                                if (entry.getKey() == null || ((Integer) entry.getKey()).intValue() == 0) {
                                                    c2378401Hwp.LJ.LJIIJ.add(-1);
                                                } else {
                                                    c2378401Hwp.LJ.LJIIJ.add(c2378401Hwp.LIZ((Integer) entry.getKey()));
                                                }
                                            } else if (entry.getKey() == null || ((Integer) entry.getKey()).intValue() == 0) {
                                                c2378401Hwp.LJ.LJJ.add(-1);
                                            } else {
                                                c2378401Hwp.LJ.LJJ.add(c2378401Hwp.LIZ((Integer) entry.getKey()));
                                            }
                                        }
                                        Object key = entry.getKey();
                                        Iterator<SpeedPredictorResultItem> it2 = next.getResultItems().iterator();
                                        while (it2.hasNext()) {
                                            SpeedPredictorResultItem next2 = it2.next();
                                            String str2 = String.format("%s|%s|%s", next2.getLoadType(), next2.getHost(), String.valueOf(key));
                                            if (next2.getTrackType() == 0) {
                                                c2378401Hwp.LJ.LJFF.add(Float.valueOf(next2.getBandwidth()));
                                                c2378401Hwp.LJ.LJI.add(str2);
                                                if (!boolArr[0].booleanValue()) {
                                                    c2378401Hwp.LJ.LJ.add(Integer.valueOf((int) j2));
                                                    boolArr[0] = Boolean.TRUE;
                                                } else {
                                                    c2378401Hwp.LJ.LJ.add(0);
                                                }
                                            } else if (next2.getTrackType() == 1) {
                                                c2378401Hwp.LJ.LJIJ.add(Float.valueOf(next2.getBandwidth()));
                                                c2378401Hwp.LJ.LJIJI.add(str2);
                                                if (!boolArr2[0].booleanValue()) {
                                                    c2378401Hwp.LJ.LJIIZILJ.add(Integer.valueOf((int) j2));
                                                    boolArr2[0] = Boolean.TRUE;
                                                } else {
                                                    c2378401Hwp.LJ.LJIIZILJ.add(0);
                                                }
                                            }
                                        }
                                    }
                                }
                                Iterator<SpeedPredictorResult> it3 = multidimensionalPredictSpeedsObj.getResultCollection().iterator();
                                while (it3.hasNext()) {
                                    SpeedPredictorResult next3 = it3.next();
                                    if (next3.getFileId().equals(value)) {
                                        Object key2 = entry.getKey();
                                        Iterator<SpeedPredictorResultItem> it4 = next3.getResultItems().iterator();
                                        while (it4.hasNext()) {
                                            SpeedPredictorResultItem next4 = it4.next();
                                            String str3 = String.format("%s|%s|%s|%s", next4.getLoadType(), next4.getHost(), String.valueOf(key2), String.valueOf(c2378401Hwp.LJFF.LJJLIIJ));
                                            if (next4.getTrackType() == 0) {
                                                c2378401Hwp.LJ.LJII.add(Float.valueOf(next4.getBandwidth()));
                                                c2378401Hwp.LJ.LJIIIIZZ.add(str3);
                                            } else if (next4.getTrackType() == 1) {
                                                c2378401Hwp.LJ.LJIJJ.add(Float.valueOf(next4.getBandwidth()));
                                                c2378401Hwp.LJ.LJIJJLI.add(str3);
                                            }
                                        }
                                    }
                                }
                            }
                            C2378441Hwt c2378441Hwt = c2378401Hwp.LJ;
                            int i3 = c2378441Hwt.LIZLLL + 1;
                            c2378441Hwt.LIZLLL = i3;
                            int i4 = c2378441Hwt.LJIILLIIL + 1;
                            c2378441Hwt.LJIILLIIL = i4;
                            int i5 = c2378401Hwp.LIZ;
                            if (i3 >= i5 || i4 >= i5) {
                                if (c2378441Hwt.LJJIJ == 0) {
                                    c2378401Hwp.LIZJ(0);
                                } else {
                                    c2378401Hwp.LIZIZ();
                                }
                            }
                        }
                    }
                }
                ((C2378381Hwn) tTVideoEngine.getLogger()).LJI.LJJLJLI = 1;
            }
            ((C2378381Hwn) tTVideoEngine.getLogger()).LJI.LJJLL = 2;
        }
    }

    public C2181731AKa(TTVideoEngine tTVideoEngine, ISpeedPredictor iSpeedPredictor, DefaultSpeedPredictor defaultSpeedPredictor) {
        this.LIZLLL = new WeakReference<>(tTVideoEngine);
        this.LJ = iSpeedPredictor;
        this.LJI = defaultSpeedPredictor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v4, types: [float] */
    public static float LIZIZ(Map map, StringBuffer stringBuffer, Map map2) throws NumberFormatException {
        float f;
        if (map != null) {
            int i = 1;
            if (map.size() > 1 && map.get("download_speed") != null) {
                try {
                    i = Float.parseFloat((String) map.get("download_speed"));
                    f = i;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.ttt", "get94", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        Locale locale = Locale.US;
                        Object[] objArr = new Object[i];
                        objArr[0] = e.toString();
                        TTVideoEngineLog.e("TTVideoEngine", String.format(locale, "[SPEEDPREDICT] exception %s", objArr));
                    }
                    f = 0.0f;
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null && !str.equals("stream_id") && !str.equals("download_speed")) {
                        ((HashMap) map2).put(entry.getKey(), entry.getValue());
                    }
                }
                String str2 = (String) map.get("stream_id");
                if (str2 != null && !str2.equals(GeckoXAdapter.INVALID_BUCKET_ID)) {
                    stringBuffer.delete(0, stringBuffer.capacity());
                    stringBuffer.append((String) map.get("stream_id"));
                    return f;
                }
            }
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x023b  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v16, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r25, long r26, long r28, java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2181731AKa.LJ(java.lang.String, long, long, java.lang.String, java.lang.String):void");
    }
}

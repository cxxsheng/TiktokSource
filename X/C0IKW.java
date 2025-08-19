package X;

import android.text.TextUtils;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.abrmodule.ABRConfig;
import com.bytedance.vcloud.abrmodule.ABRResult;
import com.bytedance.vcloud.abrmodule.ABRResultElement;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.selector.strategy.IGearStrategyListener;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IKW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IKW {
    public static C0IKX LIZ = new C0IKX();
    public static final Lock LIZIZ = new ReentrantLock();
    public static final LruCache<String, Map<Long, Map<String, Object>>> LIZJ = new LruCache<>(100);

    public static C0IKX LIZJ() {
        return LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJIIIIZZ(com.ss.ttvideoengine.model.IVideoModel r28, X.C0IKX r29) {
        /*
            Method dump skipped, instructions count: 3083
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IKW.LJIIIIZZ(com.ss.ttvideoengine.model.IVideoModel, X.0IKX):java.util.Map");
    }

    public static Map<String, Object> LJII(ABRResult aBRResult) {
        long j;
        long j2;
        long j3;
        HashMap map = new HashMap();
        long j4 = 0;
        if (aBRResult != null) {
            long j5 = 0;
            j2 = 0;
            j3 = 0;
            for (int i = 0; i < aBRResult.size(); i++) {
                ABRResultElement aBRResultElement = aBRResult.get(i);
                long bitrate = aBRResultElement.getBitrate();
                int onceSelectType = aBRResultElement.getOnceSelectType();
                int mediaType = aBRResultElement.getMediaType();
                if (VideoRef.TYPE_VIDEO == mediaType) {
                    if (onceSelectType == 0) {
                        j5 = bitrate;
                    } else if (1 == onceSelectType) {
                        j2 = bitrate;
                    } else if (2 == onceSelectType) {
                        j3 = bitrate;
                    }
                } else if (VideoRef.TYPE_AUDIO == mediaType) {
                    j4 = bitrate;
                }
            }
            j = j4;
            j4 = j5;
        } else {
            j = 0;
            j2 = 0;
            j3 = 0;
        }
        map.put("video_bitrate", Long.valueOf(j4));
        map.put("audio_bitrate", Long.valueOf(j));
        if (j2 > j4) {
            map.put("video_bitrarte_origin", Long.valueOf(j2));
            map.put("downgrade_type", 1);
            return map;
        }
        if (j3 > j4) {
            map.put("video_bitrarte_origin", Long.valueOf(j3));
            map.put("downgrade_type", 2);
            return map;
        }
        map.put("video_bitrarte_origin", Long.valueOf(j4));
        map.put("downgrade_type", 0);
        return map;
    }

    public static void LJIIJ(C0IKX c0ikx) {
        if (c0ikx == null) {
            return;
        }
        LIZ = c0ikx;
        c0ikx.LJIIJ();
        boolean z = true;
        int iLJ = LIZ.LJ(1, -1, true);
        int iLJ2 = LIZ.LJ(2, -1, true);
        if (2 == iLJ && 1 == iLJ2) {
            ABRConfig.setSwitchModel(c0ikx.LIZLLL(44));
            ABRConfig.setFixedLevel(c0ikx.LIZLLL(45));
            ABRConfig.setStartupModel(c0ikx.LIZLLL(46));
            ABRConfig.setStartupBandwidthParameter(c0ikx.LIZIZ(true));
            ABRConfig.setStartupModelFirstParam(c0ikx.LIZ(48, true));
            ABRConfig.setStartupModelSecondParam(c0ikx.LIZ(49, true));
            ABRConfig.setStartupModelThirdParam(c0ikx.LIZ(50, true));
            ABRConfig.setStartupModelFourthParam(c0ikx.LIZ(51, true));
            ABRConfig.setStartupUseCache(c0ikx.LIZLLL(52));
            ABRConfig.setAbrFlowJson(c0ikx.LJII(53));
            ABRConfig.setAbrPreloadJson(c0ikx.LJII(54));
            ABRConfig.setAbrStartupJson(c0ikx.LJII(55));
            if (c0ikx.LIZLLL(56) != 1) {
                z = false;
            }
            C0IKV.LJFF = z;
        }
    }

    public static Map LJ(long j, String str) {
        Map<String, Object> map = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Lock lock = LIZIZ;
        ((ReentrantLock) lock).lock();
        Map<Long, Map<String, Object>> map2 = LIZJ.get(str);
        if (map2 != null) {
            map = map2.get(Long.valueOf(j));
        }
        ((ReentrantLock) lock).unlock();
        return map;
    }

    public static JSONArray LIZLLL(IVideoModel iVideoModel, int i) throws JSONException {
        List<VideoInfo> videoInfoList;
        int index;
        long cacheFileSize;
        JSONArray jSONArray = new JSONArray();
        if (iVideoModel != null && (videoInfoList = iVideoModel.getVideoInfoList()) != null && videoInfoList.size() != 0) {
            try {
                for (VideoInfo videoInfo : videoInfoList) {
                    if (videoInfo != null) {
                        JSONObject jSONObject = new JSONObject();
                        if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                            jSONObject.put("mtype", videoInfo.getMediatype());
                            jSONObject.put("bitrate", videoInfo.getValueInt(3));
                            Resolution resolution = videoInfo.getResolution();
                            if (resolution != null) {
                                index = resolution.getIndex();
                            } else {
                                index = -1;
                            }
                            jSONObject.put("res", index);
                            jSONObject.put("quality", videoInfo.getValueStr(32));
                            jSONObject.put("width", videoInfo.getValueInt(1));
                            jSONObject.put("height", videoInfo.getValueInt(2));
                            if (i != -1) {
                                String valueStr = videoInfo.getValueStr(15);
                                if (1 == i) {
                                    cacheFileSize = TTVideoEngine.quickGetCacheFileSize(valueStr);
                                } else {
                                    cacheFileSize = TTVideoEngine.getCacheFileSize(valueStr);
                                }
                                jSONObject.put("cache", cacheFileSize);
                            }
                        } else {
                            jSONObject.put("mtype", videoInfo.getMediatype());
                            jSONObject.put("bitrate", videoInfo.getValueInt(3));
                        }
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.sel.str.gea", "gmedij", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONArray;
    }

    public static String LJIILJJIL(String str, String str2, Map map) {
        String str3 = (String) ((HashMap) map).get(str);
        if (str3 != null) {
            return str3;
        }
        return str2;
    }

    public static float LJIIJJI(String str, Map map, float f) throws NumberFormatException {
        String str2 = (String) ((HashMap) map).get(str);
        if (str2 != null) {
            try {
                f = Float.parseFloat(str2);
                return f;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.sel.str.gea", "strmagfl", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        return f;
    }

    public static int LJIIL(int i, String str, Map map) {
        String str2 = (String) ((HashMap) map).get(str);
        if (str2 != null) {
            try {
                i = Integer.parseInt(str2);
                return i;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.sel.str.gea", "strmagint3", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        return i;
    }

    public static long LJIILIIL(long j, String str, Map map) throws NumberFormatException {
        String str2 = (String) ((HashMap) map).get(str);
        if (str2 != null) {
            try {
                j = Long.parseLong(str2);
                return j;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.sel.str.gea", "strmaglon", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        return j;
    }

    public static void LJFF(IVideoModel iVideoModel, C0IK0 c0ik0, C0IKX c0ikx) {
        LinkedList linkedList = new LinkedList();
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() > 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null && videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                    int valueInt = videoInfo.getValueInt(3);
                    if (c0ik0.LJIIL(videoInfo, videoInfoList).booleanValue()) {
                        linkedList.add(Integer.valueOf(valueInt));
                    }
                }
            }
        }
        c0ikx.LJIILJJIL(43, linkedList);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x000a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.ttvideoengine.model.VideoInfo LJI(com.ss.ttvideoengine.model.IVideoModel r7, int r8, int r9) {
        /*
            java.util.List r0 = r7.getVideoInfoList()
            if (r0 == 0) goto L47
            java.util.Iterator r7 = r0.iterator()
        La:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r6 = r7.next()
            com.ss.ttvideoengine.model.VideoInfo r6 = (com.ss.ttvideoengine.model.VideoInfo) r6
            if (r6 == 0) goto La
            int r1 = r6.getMediatype()
            int r0 = com.ss.ttvideoengine.model.VideoRef.TYPE_AUDIO
            if (r1 == r0) goto La
            com.ss.ttvideoengine.Resolution r0 = r6.getResolution()
            if (r0 == 0) goto La
            r0 = 1
            r5 = 3
            if (r0 != r9) goto L42
            r0 = 44
            int r0 = r6.getValueInt(r0)
            long r3 = (long) r0
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L3c
            int r0 = r6.getValueInt(r5)
        L3b:
            long r3 = (long) r0
        L3c:
            long r1 = (long) r8
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto La
            return r6
        L42:
            int r0 = r6.getValueInt(r5)
            goto L3b
        L47:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IKW.LJI(com.ss.ttvideoengine.model.IVideoModel, int, int):com.ss.ttvideoengine.model.VideoInfo");
    }

    public static void LJIIIZ(C0IOH c0ioh, Map map, int i) {
        String mediaInfoJsonString;
        String strSelectBitrateStringMap;
        JSONObject mediaInfo;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.i("TTVideoEngine.GearStrategy", String.format("[GearStrategy]GearStrategy.selectBitrate selectType=%d", Integer.valueOf(i)));
        }
        C0IL2 c0il2 = new C0IL2();
        c0il2.LIZJ = c0ioh;
        c0il2.LIZ = new IGearStrategyListener() { // from class: X.0INA
            @Override // com.ss.ttvideoengine.selector.strategy.IGearStrategyListener
            public final void LIZIZ(IVideoModel iVideoModel, Map<String, String> map2, int i2, Object obj) {
            }

            @Override // com.ss.ttvideoengine.selector.strategy.IGearStrategyListener
            public final /* synthetic */ Map selectBitrate(IVideoModel iVideoModel, Map map2, int i2) {
                return IGearStrategyListener.CC.$default$selectBitrate(this, iVideoModel, map2, i2);
            }

            @Override // com.ss.ttvideoengine.selector.strategy.IGearStrategyListener
            public final void LIZ(IVideoModel iVideoModel, Map<String, String> map2, int i2, Object obj) {
                ((Map) obj).putAll(map2);
            }
        };
        c0il2.LIZIZ = map;
        C0IOS c0ios = C0IOV.LIZ;
        c0ios.getClass();
        TTVideoEngineLog.i("VCStrategy", "[GearStrategy]GearStrategy called");
        if (EngineGlobalConfig.getInstance().LJIILIIL == 1) {
            if (EngineGlobalConfig.getInstance().LJIILJJIL == 1) {
                mediaInfo = c0ioh.LIZIZ();
            } else {
                mediaInfo = c0ioh.getMediaInfo();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select input json = ");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(mediaInfo));
            TTVideoEngineLog.i("VCStrategy", StringBuilderCache.release(sb));
            strSelectBitrateStringMap = c0ios.LJIIIZ().selectBitrateStringMapWithObject(mediaInfo, i, C0IOS.LIZJ(map), c0il2);
        } else {
            if (EngineGlobalConfig.getInstance().LJIILJJIL == 1) {
                mediaInfoJsonString = c0ioh.LIZJ();
            } else {
                mediaInfoJsonString = c0ioh.toMediaInfoJsonString();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("select input json = ");
            sb2.append(mediaInfoJsonString);
            TTVideoEngineLog.i("VCStrategy", StringBuilderCache.release(sb2));
            strSelectBitrateStringMap = c0ios.LJIIIZ().selectBitrateStringMap(mediaInfoJsonString, i, C0IOS.LIZJ(map), c0il2);
        }
        if (TextUtils.isEmpty(strSelectBitrateStringMap)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[GearStrategy]StrategyHelper.selectResolution result invalid retString=");
                sb3.append(strSelectBitrateStringMap);
                TTVideoEngineLog.d("VCStrategy", StringBuilderCache.release(sb3));
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        C0IOS.LIZLLL(strSelectBitrateStringMap, map2);
        ((HashMap) map).putAll(map2);
    }

    public static void LIZ(C0IKX c0ikx, int i, Map<String, String> map, int i2) {
        ((HashMap) map).put(Integer.toString(i), Integer.toString(c0ikx.LJ(i, i2, true)));
    }

    public static int LIZIZ(IVideoModel iVideoModel, int i, String str, int i2) {
        Resolution resolutionValueOf = Resolution.valueOf(i);
        if (resolutionValueOf != Resolution.Undefine || !TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put(32, str);
            VideoInfo videoInfo = iVideoModel.getVideoInfo(resolutionValueOf, (Map<Integer, String>) map, false);
            if (videoInfo != null) {
                if (1 == i2) {
                    return videoInfo.getValueInt(44);
                }
                return videoInfo.getValueInt(3);
            }
            return -1;
        }
        return -1;
    }
}

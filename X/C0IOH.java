package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.BareVideoInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IOH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IOH implements IVideoModel {
    public String LIZ;
    public String LIZIZ;
    public double LIZJ;
    public float LIZLLL;
    public long LJ;
    public List<VideoInfo> LJFF;
    public int LJI;
    public int LJIIIIZZ;
    public Map<String, Object> LJIIJJI;
    public String LJII = "";
    public int LJIIIZ = -1;
    public double LJIIJ = -1.0d;

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final JSONObject getDnsInfo() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final String getDynamicType() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final List<C469740INl> getSubInfoList() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final int[] getSupportSubtitleLangs() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final String getVType() {
        return "mp4";
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final VideoInfo getVideoInfoByInfoId(int i) {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final boolean getVideoRefBool(int i) {
        return false;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final float getVideoRefFloat(int i) {
        return 0.0f;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final long getVideoRefLong(int i) {
        return 0L;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final C0IP6 getVideoStyle() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final boolean isSupportHLSSeamlessSwitch() {
        return false;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final void setUpResolution(HashMap<String, Resolution> map) {
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final List<VideoInfo> getVideoInfoList() {
        return this.LJFF;
    }

    public final String LIZJ() {
        JSONObject jSONObjectLIZIZ = LIZIZ();
        if (jSONObjectLIZIZ != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final boolean hasData() {
        List<VideoInfo> list = this.LJFF;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final String toMediaInfoJsonString() {
        JSONObject mediaInfo = getMediaInfo();
        if (mediaInfo != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(mediaInfo);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final String getSpadea() {
        Iterator<VideoInfo> it = this.LJFF.iterator();
        while (it.hasNext()) {
            String valueStr = it.next().getValueStr(5);
            if (!TextUtils.isEmpty(valueStr)) {
                return valueStr;
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final String[] getCodecs() {
        HashSet hashSet = new HashSet();
        Iterator<VideoInfo> it = this.LJFF.iterator();
        while (it.hasNext()) {
            String valueStr = it.next().getValueStr(8);
            if (!TextUtils.isEmpty(valueStr)) {
                hashSet.add(valueStr);
            }
        }
        return (String[]) hashSet.toArray(new String[0]);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final String[] getSupportQualityInfos() {
        HashSet hashSet = new HashSet();
        Iterator<VideoInfo> it = this.LJFF.iterator();
        while (it.hasNext()) {
            String valueStr = it.next().getValueStr(32);
            if (!TextUtils.isEmpty(valueStr)) {
                hashSet.add(valueStr);
            }
        }
        return (String[]) hashSet.toArray(new String[0]);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final Resolution[] getSupportResolutions() {
        HashSet hashSet = new HashSet();
        Iterator<VideoInfo> it = this.LJFF.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getResolution());
        }
        return (Resolution[]) hashSet.toArray(new Resolution[0]);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final boolean isSupportBash() {
        if (TextUtils.isEmpty(getVideoRefStr(8))) {
            return false;
        }
        if (hasFormat(IVideoModel.Format.DASH)) {
            if (!TextUtils.isEmpty(null)) {
                throw null;
            }
        } else {
            hasFormat(IVideoModel.Format.MP4);
        }
        return false;
    }

    public final JSONObject LIZIZ() {
        String str;
        if (hasFormat(IVideoModel.Format.MP3)) {
            str = "mp3";
        } else if (hasFormat(IVideoModel.Format.DASH)) {
            str = "dash";
        } else if (hasFormat(IVideoModel.Format.HLS)) {
            str = "hls";
        } else if (hasFormat(IVideoModel.Format.MP4)) {
            str = "mp4";
        } else {
            str = "";
        }
        String videoRefStr = getVideoRefStr(2);
        double d = this.LIZJ;
        List<VideoInfo> list = this.LJFF;
        try {
            HashMap map = new HashMap();
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<VideoInfo> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toSelectMediaInfo());
                }
                map.put("infos", arrayList);
            }
            map.put("format", str);
            map.put("vid", videoRefStr);
            map.put("duration", Double.valueOf(d));
            map.put("sr_potential", Float.valueOf(this.LIZLLL));
            map.put("category", Integer.valueOf(getVideoRefInt(232)));
            long j = this.LJ;
            if (j > 0) {
                map.put("timestamp", Long.valueOf(j));
            }
            int i = this.LJIIIIZZ;
            if (i > 0) {
                map.put("mark_flags", Integer.valueOf(i));
            }
            Map<String, Object> map2 = this.LJIIJJI;
            if (map2 != null && !((HashMap) map2).isEmpty()) {
                for (Map.Entry entry : ((HashMap) this.LJIIJJI).entrySet()) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            map.put("v_quality", Integer.valueOf(this.LJIIIZ));
            map.put("qprf", Double.valueOf(this.LJIIJ));
            return new JSONObject(map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.mo.bar3", "gselmedi", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
            return null;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final JSONObject getMediaInfo() {
        String str;
        if (hasFormat(IVideoModel.Format.MP3)) {
            str = "mp3";
        } else if (hasFormat(IVideoModel.Format.DASH)) {
            str = "dash";
        } else if (hasFormat(IVideoModel.Format.HLS)) {
            str = "hls";
        } else if (hasFormat(IVideoModel.Format.MP4)) {
            str = "mp4";
        } else {
            str = "";
        }
        String videoRefStr = getVideoRefStr(2);
        double d = this.LIZJ;
        List<VideoInfo> list = this.LJFF;
        try {
            HashMap map = new HashMap();
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<VideoInfo> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toMediaInfo());
                }
                map.put("infos", arrayList);
            }
            map.put("format", str);
            map.put("vid", videoRefStr);
            map.put("des", this.LIZIZ);
            map.put("bid", this.LJII);
            float f = this.LIZLLL;
            if (f > 0.0f) {
                map.put("sr_potential", Float.valueOf(f));
            }
            Map<String, Object> map2 = this.LJIIJJI;
            if (map2 != null && !((HashMap) map2).isEmpty()) {
                for (Map.Entry entry : ((HashMap) this.LJIIJJI).entrySet()) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            map.put("v_quality", Integer.valueOf(this.LJIIIZ));
            map.put("qprf", Double.valueOf(this.LJIIJ));
            map.put("category", Integer.valueOf(getVideoRefInt(232)));
            map.put("placeholder", Integer.valueOf(getVideoRefInt(254)));
            map.put("duration", Double.valueOf(d));
            return new JSONObject(map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.mo.bar3", "gmedi", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
            return null;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final String resolutionToString(Resolution resolution) {
        return resolution.toString(VideoRef.TYPE_VIDEO);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final String getVideoRefStr(int i) {
        if (i != 2) {
            if (i != 246) {
                return null;
            }
            return this.LJII;
        }
        return this.LIZ;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final int getVideoRefInt(int i) {
        if (i != 3) {
            if (i != 7) {
                if (i != 232) {
                    return 0;
                }
                return this.LJI;
            }
            return VideoRef.TYPE_VIDEO;
        }
        return (int) this.LIZJ;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final boolean hasFormat(IVideoModel.Format format) {
        String valueStr;
        HashSet hashSet = new HashSet();
        List<VideoInfo> list = this.LJFF;
        if (list != null) {
            for (VideoInfo videoInfo : list) {
                if (videoInfo != null && (valueStr = videoInfo.getValueStr(6)) != null) {
                    if (valueStr.equals("mp3")) {
                        hashSet.add(IVideoModel.Format.MP3);
                    } else if (valueStr.equals("dash")) {
                        hashSet.add(IVideoModel.Format.DASH);
                    } else if (valueStr.equals("hls")) {
                        hashSet.add(IVideoModel.Format.HLS);
                    } else {
                        valueStr.equals("mp4");
                    }
                }
            }
        }
        hashSet.add(IVideoModel.Format.MP4);
        return hashSet.contains(format);
    }

    public final int LIZ(JSONObject jSONObject) {
        try {
            this.LIZ = jSONObject.optString("vid");
            String strOptString = jSONObject.optString("bid");
            this.LJII = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                this.LJII = this.LIZ;
            }
            this.LJI = jSONObject.optInt("category");
            this.LIZJ = jSONObject.optLong("duration");
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "infos");
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    BareVideoInfo bareVideoInfoLIZ = new C20050613Qn().LIZ();
                    bareVideoInfoLIZ.fromMediaInfoJsonObject(JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
                    if (this.LJFF == null) {
                        this.LJFF = new ArrayList();
                    }
                    this.LJFF.add(bareVideoInfoLIZ);
                }
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.bar3", "fmedijob", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("TTVideoEngine.BareVideoModel", "[GearStrategy]fromMediaInfoJsonObject exception=" + e);
                return -1;
            }
            return -1;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final JSONObject getMediaInfoWithTargetVideoInfos(List<VideoInfo> list) {
        String str;
        if (hasFormat(IVideoModel.Format.MP3)) {
            str = "mp3";
        } else if (hasFormat(IVideoModel.Format.DASH)) {
            str = "dash";
        } else if (hasFormat(IVideoModel.Format.HLS)) {
            str = "hls";
        } else if (hasFormat(IVideoModel.Format.MP4)) {
            str = "mp4";
        } else {
            str = "";
        }
        String videoRefStr = getVideoRefStr(2);
        double d = this.LIZJ;
        try {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList.add(((VideoInfo) it.next()).toMediaInfo());
            }
            map.put("infos", arrayList);
            map.put("format", str);
            map.put("vid", videoRefStr);
            map.put("des", this.LIZIZ);
            map.put("bid", this.LJII);
            map.put("category", Integer.valueOf(getVideoRefInt(232)));
            map.put("placeholder", Integer.valueOf(getVideoRefInt(254)));
            map.put("duration", Double.valueOf(d));
            return new JSONObject(map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.mo.bar3", "gmediwtarviinf1", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
            return null;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map) {
        return getVideoInfo(resolution, getVideoRefInt(7), map);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final String[] allVideoURLs(Resolution resolution, Map<Integer, String> map) {
        VideoInfo videoInfo = getVideoInfo(resolution, map);
        if (videoInfo == null) {
            return new String[0];
        }
        return videoInfo.getValueStrArr(16);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map, boolean z) {
        return getVideoInfo(resolution, getVideoRefInt(7), map, z);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final VideoInfo getVideoInfo(Resolution resolution, int i, Map<Integer, String> map) {
        Iterator<VideoInfo> it = this.LJFF.iterator();
        while (it.hasNext()) {
            VideoInfo next = it.next();
            if (next != null && resolution == next.getResolution() && i == next.getMediatype()) {
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry<Integer, String> entry : map.entrySet()) {
                        int iIntValue = entry.getKey().intValue();
                        String value = entry.getValue();
                        if (TextUtils.isEmpty(value) || value.equals(next.getValueStr(iIntValue))) {
                        }
                    }
                    return next;
                }
                return next;
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public final VideoInfo getVideoInfo(Resolution resolution, int i, Map<Integer, String> map, boolean z) {
        VideoInfo videoInfo = getVideoInfo(resolution, i, map);
        if (!z) {
            return videoInfo;
        }
        String[] allQualityInfos = TTVideoEngine.getAllQualityInfos();
        int i2 = 0;
        if (allQualityInfos.length > 0 && map != null && map.containsKey(32)) {
            int length = allQualityInfos.length - 1;
            if (videoInfo == null) {
                while (true) {
                    String str = map.get(32);
                    if (str != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= allQualityInfos.length) {
                                break;
                            }
                            if (allQualityInfos[i3].equals(str)) {
                                length = i3;
                                break;
                            }
                            i3++;
                        }
                        int length2 = length;
                        do {
                            map.put(32, allQualityInfos[length2]);
                            VideoInfo videoInfo2 = getVideoInfo(resolution, i, map);
                            if (videoInfo2 != null) {
                                return videoInfo2;
                            }
                            length2 = ((length2 + allQualityInfos.length) - 1) % allQualityInfos.length;
                        } while (length2 != length);
                        length = length2;
                    }
                }
            }
        }
        Resolution[] allResolutions = Resolution.getAllResolutions();
        if (allResolutions.length <= 0) {
            return videoInfo;
        }
        int length3 = allResolutions.length - 1;
        if (resolution != null) {
            while (true) {
                if (i2 >= allResolutions.length) {
                    break;
                }
                if (allResolutions[i2].getIndex() == resolution.getIndex()) {
                    length3 = i2;
                    break;
                }
                i2++;
            }
        }
        int length4 = length3;
        if (videoInfo == null) {
            do {
                videoInfo = getVideoInfo(allResolutions[length4], i, (Map<Integer, String>) null);
                if (videoInfo != null) {
                    break;
                }
                length4 = ((length4 + allResolutions.length) - 1) % allResolutions.length;
            } while (length4 != length3);
        }
        return videoInfo;
    }
}

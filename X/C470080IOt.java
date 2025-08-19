package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.download.DownloadTask;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470080IOt extends DownloadTask {
    public Resolution LJIJJLI;
    public String LJIL = "h264";
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public VideoInfoFetcher LJJII;
    public VideoModel LJJIII;
    public int LJJIIJ;
    public Map<Integer, String> LJJIIJZLJL;
    public HashMap<String, Resolution> LJJIIZ;
    public Resolution LJJIIZI;
    public String LJJIJ;
    public String LJJIJIIJI;
    public String LJJIJIIJIL;
    public int LJJIJIL;

    public static C470080IOt LJIILJJIL() {
        C470080IOt c470080IOt = new C470080IOt();
        super.LJIIIZ();
        c470080IOt.LJJIJIL = 0;
        c470080IOt.LIZJ = "vid_task";
        c470080IOt.LJJIIJ = 0;
        c470080IOt.LJIJJLI = Resolution.Standard;
        return c470080IOt;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public final void LJII() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[downloader] did call resume, videoId = ");
            sb.append(this.LJIIL);
            TTVideoEngineLog.d("TTVideoEngine.DownloadVidTask", StringBuilderCache.release(sb));
        }
        if (this.LJIIJJI) {
            TTVideoEngineLog.d("TTVideoEngine.DownloadVidTask", "[downloader] task did canceled");
            return;
        }
        if (this.LJFF == 2) {
            TTVideoEngineLog.d("TTVideoEngine.DownloadVidTask", "[downloader] state is running");
            return;
        }
        super.LJII();
        C470050IOq c470050IOq = this.LJIILL;
        if (c470050IOq != null && !c470050IOq.LIZLLL(this)) {
            return;
        }
        this.LJJIJIL = 0;
        LJIIIIZZ(2);
        C470050IOq c470050IOq2 = this.LJIILL;
        if (c470050IOq2 != null) {
            c470050IOq2.LIZJ(this);
        }
        VideoModel videoModel = this.LJJIII;
        if (videoModel != null) {
            LJIIJJI(videoModel);
        } else {
            LJIIL();
        }
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public final JSONObject LIZJ() {
        HashMap map = new HashMap();
        DownloadTask.LJFF("base_json", map, LIZLLL());
        DownloadTask.LJ("codec_type", this.LJIL, map);
        map.put("base_dash", Boolean.valueOf(this.LJJ));
        map.put("https", Boolean.valueOf(this.LJJI));
        map.put("boe", Boolean.valueOf(this.LJJIFFI));
        DownloadTask.LJ("resolution", Resolution.toString(this.LJIJJLI), map);
        DownloadTask.LJFF("param", map, this.LJJIIJZLJL);
        HashMap<String, Resolution> map2 = this.LJJIIZ;
        if (map2 != null && map2.size() > 0) {
            HashMap map3 = new HashMap();
            for (String str : this.LJJIIZ.keySet()) {
                map3.put(str, Resolution.toString(this.LJJIIZ.get(str)));
            }
            DownloadTask.LJFF("resolution_map", map, map3);
        }
        map.put("api_version", Integer.valueOf(this.LJJIIJ));
        DownloadTask.LJ("curr_resolution", Resolution.toString(this.LJJIIZI), map);
        JSONObject jSONObject = new JSONObject(map);
        try {
            try {
                VideoModel videoModel = this.LJJIII;
                if (videoModel != null) {
                    jSONObject.putOpt("video_model", videoModel.getJsonInfo());
                }
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.do.dow17", "job", "org/json/JSONException", ProfileManager.VERSION);
                TTVideoEngineLog.e("TTVideoEngine.DownloadVidTask", "[downloader] jsonObject fail.");
                return jSONObject;
            }
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    public final void LJIIL() {
        int iLIZ;
        this.LJJIJ = null;
        this.LJJII = null;
        VideoInfoFetcher videoInfoFetcher = new VideoInfoFetcher(null, null);
        this.LJJII = videoInfoFetcher;
        videoInfoFetcher.setListener(new VideoInfoFetcher.FetcherListener(this) { // from class: X.0IOu
            public final WeakReference<C470080IOt> LIZ;

            @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
            public final void onLog(String str) {
            }

            @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
            public final void onRetry(Error error) {
            }

            {
                this.LIZ = new WeakReference<>(this);
            }

            @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
            public final void onCompletion(VideoModel videoModel, Error error) {
                C470080IOt c470080IOt = this.LIZ.get();
                if (c470080IOt == null) {
                    return;
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("did fetch video modeo, videoId is ");
                    sb.append(c470080IOt.LJIIL);
                    TTVideoEngineLog.d("TTVideoEngine.DownloadVidTask", StringBuilderCache.release(sb));
                }
                int i = c470080IOt.LJFF;
                if (i != 4 && i != 5) {
                    if (videoModel != null) {
                        c470080IOt.LJIILIIL(videoModel);
                        if (c470080IOt.LJFF == 3) {
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("but state is suspended. videoId = ");
                                sb2.append(c470080IOt.LJIIL);
                                TTVideoEngineLog.d("TTVideoEngine.DownloadVidTask", StringBuilderCache.release(sb2));
                                return;
                            }
                            return;
                        }
                        c470080IOt.LJIIJJI(videoModel);
                        return;
                    }
                    if (error != null) {
                        c470080IOt.LJI(error);
                        return;
                    }
                    return;
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("but state is canceled. videoId = ");
                    sb3.append(c470080IOt.LJIIL);
                    TTVideoEngineLog.d("TTVideoEngine.DownloadVidTask", StringBuilderCache.release(sb3));
                }
            }

            @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
            public final void onStatusException(int i, String str) {
                C470080IOt c470080IOt = this.LIZ.get();
                if (c470080IOt == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error info: apiString = ");
                sb.append(this.LIZIZ.LJJIJ);
                sb.append(" authString = ");
                this.LIZIZ.getClass();
                sb.append((String) null);
                sb.append(" apiVersion = ");
                sb.append(this.LIZIZ.LJJIIJ);
                sb.append(" state = ");
                sb.append(i);
                c470080IOt.LJI(new Error("kTTVideoErrorDomainFetchingInfo", -9996, i, StringBuilderCache.release(sb)));
            }
        });
        this.LJJII.setResolutionMap(this.LJJIIZ);
        this.LJJII.setVideoID(this.LJIIL);
        this.LJJII.setUseVideoModelCache(true);
        if (!TextUtils.isEmpty(this.LJJIJIIJI)) {
            try {
                iLIZ = C0INJ.LIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.do.dow17", "fet8", "java/lang/Exception", ProfileManager.VERSION);
                iLIZ = 0;
            }
            String str = String.format("%s&method=%d", this.LJJIJIIJI, Integer.valueOf(iLIZ));
            this.LJJIJ = str;
            if (this.LJJIFFI) {
                this.LJJIJ = TTHelper.LIZJ(str);
            }
            this.LJJIJ = C0HKT.LIZ(this.LJJIJ);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("TTVideoEngine.DownloadVidTask", String.format("[downloader] api string from fallback api:%s ,keySeed = %s", this.LJJIJ, this.LJJIJIIJIL));
            }
            this.LJJII.setUseFallbakApi(Boolean.TRUE);
            this.LJJII.fetchInfo(this.LJJIJ, null, 0, this.LJJIJIIJIL);
            return;
        }
        HashMap map = new HashMap();
        if (this.LJIL.equals("bytevc2")) {
            map.put("codec_type", "4");
        } else if (this.LJIL.equals("bytevc1")) {
            map.put("codec_type", "3");
        }
        if (this.LJJ) {
            map.put("format_type", "dash");
        }
        if (this.LJJI) {
            map.put("ssl", ProfileManager.VERSION);
        }
        String strLIZ = C0HKT.LIZ(this.LJJIJ);
        this.LJJIJ = strLIZ;
        this.LJJII.fetchInfo(strLIZ, null, this.LJJIIJ);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[downloader] fetch videoModel, apiString = ");
            sb.append(this.LJJIJ);
            TTVideoEngineLog.i("TTVideoEngine.DownloadVidTask", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public final boolean LIZ(Error error) {
        if (!super.LIZ(error) || this.LJJIJIL >= 10) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public final void LJI(Error error) {
        if (LIZ(error)) {
            this.LJJIJIL++;
            LJIIL();
        } else {
            super.LJI(error);
        }
    }

    public final void LJIIJJI(VideoModel videoModel) {
        this.LJIIIIZZ.clear();
        this.LJIIIZ = new HashMap<>();
        String dynamicType = videoModel.getDynamicType();
        if (!TextUtils.isEmpty(dynamicType) && dynamicType.equals("segment_base")) {
            VideoInfo videoInfo = videoModel.getVideoInfo(this.LJIJJLI, VideoRef.TYPE_AUDIO, this.LJJIIJZLJL, true);
            if (videoInfo != null) {
                if (!LJIIJ(videoInfo)) {
                    return;
                } else {
                    this.LJJIIZI = videoInfo.getResolution();
                }
            }
            VideoInfo videoInfo2 = videoModel.getVideoInfo(this.LJIJJLI, VideoRef.TYPE_VIDEO, this.LJJIIJZLJL, true);
            if (videoInfo2 == null || !LJIIJ(videoInfo2)) {
                return;
            }
            this.LJJIIZI = videoInfo2.getResolution();
            return;
        }
        VideoInfo videoInfo3 = videoModel.getVideoInfo(this.LJIJJLI, this.LJJIIJZLJL, true);
        if (videoInfo3 == null || !LJIIJ(videoInfo3)) {
            return;
        }
        this.LJJIIZI = videoInfo3.getResolution();
    }

    public final void LJIILIIL(VideoModel videoModel) {
        this.LJJIII = videoModel;
        String videoRefStr = videoModel.getVideoRefStr(217);
        String videoRefStr2 = videoModel.getVideoRefStr(218);
        if (!TextUtils.isEmpty(videoRefStr)) {
            this.LJJIJIIJI = videoRefStr;
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[downloader] set fallbackapi ");
                sb.append(videoRefStr);
                TTVideoEngineLog.i("TTVideoEngine.DownloadVidTask", StringBuilderCache.release(sb));
            }
        }
        if (!TextUtils.isEmpty(videoRefStr2)) {
            this.LJJIJIIJIL = videoRefStr2;
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[downloader] set keyseed ");
                sb2.append(this.LJJIJIIJIL);
                TTVideoEngineLog.i("TTVideoEngine.DownloadVidTask", StringBuilderCache.release(sb2));
            }
        }
    }

    public final boolean equals(Object obj) {
        ArrayList<String> arrayList;
        if (obj == null) {
            return false;
        }
        if (super.equals(obj)) {
            return true;
        }
        if (!obj.getClass().equals(C470080IOt.class)) {
            return false;
        }
        C470080IOt c470080IOt = (C470080IOt) obj;
        ArrayList<String> arrayList2 = this.LJIIIIZZ;
        if (arrayList2 != null && arrayList2.size() > 0 && (arrayList = c470080IOt.LJIIIIZZ) != null) {
            return this.LJIIIIZZ.equals(arrayList);
        }
        String str = this.LJIIL;
        if (str != null) {
            String str2 = c470080IOt.LJIIL;
            if (str2 == null || !str.equals(str2)) {
                return false;
            }
        } else if (c470080IOt.LJIIL != null) {
            return false;
        }
        if (this.LJJ != c470080IOt.LJJ || !this.LJIL.equals(c470080IOt.LJIL) || this.LJIJJLI != c470080IOt.LJIJJLI) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public final void LIZIZ(JSONObject jSONObject) {
        super.LIZIZ(jSONObject.optJSONObject("base_json"));
        this.LJIL = jSONObject.optString("codec_type");
        this.LJJ = jSONObject.optBoolean("base_dash");
        this.LJJI = jSONObject.optBoolean("https");
        this.LJJIFFI = jSONObject.optBoolean("boe");
        Resolution resolutionForString = Resolution.forString(jSONObject.optString("resolution"));
        this.LJIJJLI = resolutionForString;
        if (resolutionForString == Resolution.Undefine) {
            this.LJIJJLI = Resolution.Standard;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("param");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
            this.LJJIIJZLJL = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                ((HashMap) this.LJJIIJZLJL).put(Integer.valueOf(next), jSONObjectOptJSONObject.optString(next));
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("resolution_map");
        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
            this.LJJIIZ = new HashMap<>();
            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                this.LJJIIZ.put(next2, Resolution.forString(jSONObjectOptJSONObject2.optString(next2)));
            }
        }
        this.LJJIIJ = jSONObject.optInt("api_version");
        this.LJJIIZI = Resolution.forString(jSONObject.optString("curr_resolution"));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("video_model");
        if (jSONObjectOptJSONObject3 != null && jSONObjectOptJSONObject3.length() > 0) {
            VideoModel videoModel = new VideoModel();
            try {
                videoModel.extractFields(jSONObjectOptJSONObject3);
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.tt.do.dow17", "ass6wj", "java/lang/Throwable", ProfileManager.VERSION);
                    TTVideoEngineLog.e("TTVideoEngine.DownloadVidTask", "[downloader] ssignWithJson fail.");
                    LJIILIIL(null);
                } finally {
                    LJIILIIL(videoModel);
                }
            }
        }
    }

    public final boolean LJIIJ(VideoInfo videoInfo) {
        String[] valueStrArr = videoInfo.getValueStrArr(16);
        String valueStr = videoInfo.getValueStr(15);
        if (valueStrArr != null && valueStrArr.length >= 1 && !TextUtils.isEmpty(valueStr)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[downloader] download urlinfo videoId = ");
            sb.append(this.LJIIL);
            sb.append(" ");
            sb.append(videoInfo.getResolution().toString());
            sb.append(" filehash = ");
            sb.append(valueStr);
            TTVideoEngineLog.d("TTVideoEngine.DownloadVidTask", StringBuilderCache.release(sb));
            this.LJIIIIZZ.add(valueStr);
            this.LJIIIZ.put(valueStr, Arrays.asList(valueStrArr));
            int i = this.LJIILIIL;
            int i2 = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
            String strLJJIL = dataLoaderHelper.LJJIL(valueStr, this.LJIIL, this.LJIJJ, this.LJIJI.getVersion(), i, valueStrArr);
            if (dataLoaderHelper.LJJLJLI(strLJJIL, C434510Gu6.LIZ(valueStrArr[0]))) {
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resume download fail. url = ");
            sb2.append(strLJJIL);
            sb2.append(" dataloader state is ");
            sb2.append(dataLoaderHelper.LJJJJZ());
            LJI(new Error("kTTVideoErrorDomainDownload", -9996, 0, StringBuilderCache.release(sb2)));
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("error info  urls or filehash is null: apiString = ");
        sb3.append(this.LJJIJ);
        sb3.append(" authString = ");
        sb3.append((String) null);
        sb3.append(" filehash = ");
        sb3.append(valueStr);
        LJI(new Error("kTTVideoErrorDomainFetchingInfo", -9996, 0, StringBuilderCache.release(sb3)));
        return false;
    }
}

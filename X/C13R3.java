package X;

import Y.AComparatorS90S0000000_40;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13R3, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13R3 implements C13OM {
    public final VideoModel LIZ;
    public List<VideoInfo> LIZIZ = new ArrayList();
    public List<C13ON> LIZJ;

    @Override // X.C13OM
    public final VideoModel getTag() {
        return this.LIZ;
    }

    @Override // X.C13OM
    public final int getDuration() {
        VideoModel videoModel = this.LIZ;
        if (videoModel != null) {
            return videoModel.getVideoRefInt(3);
        }
        return 0;
    }

    @Override // X.C13OM
    public final String getVideoId() {
        VideoModel videoModel = this.LIZ;
        if (videoModel != null && videoModel.getVideoRef() != null) {
            return this.LIZ.getVideoRef().mVideoId;
        }
        return null;
    }

    @Override // X.C13OM
    public final String LIZ(SimBitRate simBitRate) {
        VideoInfo videoInfoLJFF = LJFF(simBitRate, false);
        if (videoInfoLJFF != null) {
            return videoInfoLJFF.getValueStr(28);
        }
        return "";
    }

    @Override // X.C13OM
    public final Pair<IResolution, String> LIZIZ(SimBitRate simBitRate) {
        String videoFileId;
        VideoRef videoRef;
        List<VideoInfo> videoInfoList;
        Pair<IResolution, String> pair = new Pair<>(IResolution.Undefine, "");
        if (simBitRate == null) {
            return pair;
        }
        SimVideoExtra simVideoExtra = simBitRate.getSimVideoExtra();
        if (simVideoExtra != null) {
            videoFileId = simVideoExtra.getVideoFileId();
        } else {
            videoFileId = null;
        }
        VideoModel videoModel = this.LIZ;
        if (videoModel != null && (videoRef = videoModel.getVideoRef()) != null && (videoInfoList = videoRef.getVideoInfoList()) != null && videoInfoList.size() > 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                String valueStr = videoInfo.getValueStr(28);
                if (!TextUtils.isEmpty(videoFileId) && TextUtils.equals(valueStr, videoFileId)) {
                    return new Pair<>(C20263514Ak.LIZIZ(videoInfo.getResolution()), videoInfo.getValueStr(18));
                }
            }
        }
        return pair;
    }

    public final VideoInfo LJI(SimBitRate simBitRate) {
        List<VideoInfo> list = this.LIZIZ;
        if (list != null && !list.isEmpty()) {
            if (simBitRate == null) {
                return this.LIZIZ.get(0);
            }
            if (this.LIZIZ.size() == 1) {
                return this.LIZIZ.get(0);
            }
            SimVideoExtra simVideoExtra = simBitRate.getSimVideoExtra();
            if (simVideoExtra != null && !TextUtils.isEmpty(simVideoExtra.getAudioFileId())) {
                for (VideoInfo videoInfo : this.LIZIZ) {
                    if (videoInfo != null && TextUtils.equals(videoInfo.getValueStr(28), simVideoExtra.getAudioFileId())) {
                        return videoInfo;
                    }
                }
            }
            return this.LIZIZ.get(0);
        }
        return null;
    }

    public C13R3(VideoModel videoModel) {
        VideoRef videoRef;
        this.LIZ = videoModel;
        if (videoModel != null && (videoRef = videoModel.getVideoRef()) != null && !TextUtils.isEmpty(videoRef.mVideoId)) {
            List<VideoInfo> videoInfoList = videoRef.getVideoInfoList();
            if (videoInfoList != null && videoInfoList.size() > 0) {
                for (VideoInfo videoInfo : videoInfoList) {
                    C13QI.LIZJ(videoInfo.mFileHash, videoRef.mVideoId, videoInfo.mBitrate, videoInfo.mSize, new C13R9(videoInfo.getResolution().toString(VideoRef.TYPE_VIDEO)));
                }
            }
            List<VideoInfo> valueList = videoRef.getValueList(234);
            if (valueList != null && valueList.size() > 0) {
                for (VideoInfo videoInfo2 : valueList) {
                    C13QI.LIZJ(videoInfo2.mFileHash, videoRef.mVideoId, videoInfo2.mBitrate, videoInfo2.mSize, new C13R8(videoInfo2.getResolution().toString(VideoRef.TYPE_AUDIO)));
                }
            }
        }
    }

    @Override // X.C13OM
    public final C13OG LIZJ(IResolution iResolution) {
        VideoInfo videoInfoFindMaxCacheInfo;
        List<C13ON> list;
        C13OG c13og = new C13OG();
        if (PlayerSettingCenter.getFixDashMultiQuality()) {
            VideoInfo videoInfoFindMaxCacheInfo2 = TTVideoEngine.findMaxCacheInfo(this.LIZ, VideoRef.TYPE_VIDEO);
            if (videoInfoFindMaxCacheInfo2 != null && videoInfoFindMaxCacheInfo2.getResolution() != null) {
                c13og.LJ = C20263514Ak.LIZIZ(videoInfoFindMaxCacheInfo2.getResolution());
                c13og.LJFF = videoInfoFindMaxCacheInfo2.getValueStr(18);
                c13og.LJI = videoInfoFindMaxCacheInfo2.getValueStr(28);
                c13og.LIZJ = videoInfoFindMaxCacheInfo2.getValueInt(3);
                c13og.LJIJI = C13RJ.LIZ(videoInfoFindMaxCacheInfo2.getValueStr(8));
            }
            if (PlayerSettingCenter.getDashAudioInfoIdFix() && (list = this.LIZJ) != null && !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C13ON c13on = (C13ON) it.next();
                    if (TextUtils.equals(c13on.LJFF, c13og.LJI)) {
                        c13og.LIZLLL = c13on.LJ;
                        c13og.LJII = c13on.LJI;
                        c13og.LJIIIIZZ = Integer.valueOf(c13on.LJII);
                        break;
                    }
                }
            }
            if (c13og.LIZLLL <= 0 && (videoInfoFindMaxCacheInfo = TTVideoEngine.findMaxCacheInfo(this.LIZ, VideoRef.TYPE_AUDIO)) != null) {
                c13og.LIZLLL = videoInfoFindMaxCacheInfo.getValueInt(3);
                c13og.LJII = videoInfoFindMaxCacheInfo.getValueStr(28);
                c13og.LJIIIIZZ = Integer.valueOf(videoInfoFindMaxCacheInfo.getValueInt(42));
            }
        }
        IResolution iResolution2 = c13og.LJ;
        if (iResolution2 == null || iResolution2 == IResolution.Undefine) {
            Resolution resolutionFindBestResolution = TTVideoEngine.findBestResolution(this.LIZ, C20263514Ak.LIZ(iResolution), 1);
            c13og.LJ = C20263514Ak.LIZIZ(resolutionFindBestResolution);
            VideoInfo videoInfo = this.LIZ.getVideoInfo(resolutionFindBestResolution, VideoRef.TYPE_AUDIO, true);
            VideoInfo videoInfo2 = this.LIZ.getVideoInfo(resolutionFindBestResolution, VideoRef.TYPE_VIDEO, true);
            if (videoInfo2 != null) {
                c13og.LJI = videoInfo2.getValueStr(28);
                c13og.LIZJ = videoInfo2.getValueInt(3);
                c13og.LJIJI = C13RJ.LIZ(videoInfo2.getValueStr(8));
            }
            if (videoInfo != null) {
                c13og.LJII = videoInfo.getValueStr(28);
                c13og.LIZLLL = videoInfo.getValueInt(3);
                c13og.LJIIIIZZ = Integer.valueOf(videoInfo.getValueInt(42));
            }
        }
        return c13og;
    }

    @Override // X.C13OM
    public final List<C13ON> LIZLLL(SimVideoUrlModel simVideoUrlModel) {
        String sourceId;
        boolean z;
        VideoRef videoRef;
        List<VideoInfo> videoInfoList;
        SimBitRate simBitRate;
        int valueInt;
        boolean z2;
        List<C13ON> list = this.LIZJ;
        if (list != null && !((ArrayList) list).isEmpty()) {
            return this.LIZJ;
        }
        ArrayList arrayList = new ArrayList();
        int duration = getDuration();
        if (simVideoUrlModel != null) {
            sourceId = simVideoUrlModel.getSourceId();
        } else {
            sourceId = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sourceId);
        sb.append(" ");
        sb.append(getVideoId());
        StringBuilderCache.release(sb);
        if (simVideoUrlModel != null && simVideoUrlModel.getDashBitRate() != null && !simVideoUrlModel.getDashBitRate().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        VideoModel videoModel = this.LIZ;
        if (videoModel != null && (videoRef = videoModel.getVideoRef()) != null && (videoInfoList = videoRef.getVideoInfoList()) != null && videoInfoList.size() > 0) {
            int dashBitrateMode = PlayerSettingCenter.getDashBitrateMode(duration * 1000, z);
            HashMap map = new HashMap();
            if (!z && dashBitrateMode != 0 && simVideoUrlModel.getDashBitRate() != null && !simVideoUrlModel.getDashBitRate().isEmpty()) {
                for (SimBitRate simBitRate2 : simVideoUrlModel.getDashBitRate()) {
                    SimVideoExtra simVideoExtra = simBitRate2.getSimVideoExtra();
                    if (!TextUtils.isEmpty(simVideoExtra.getVideoFileId())) {
                        map.put(simVideoExtra.getVideoFileId(), simBitRate2);
                    }
                }
            }
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO || !PlayerSettingCenter.INSTANCE.getEnableDashBitrateSelectExceptAudio()) {
                    String valueStr = videoInfo.getValueStr(28);
                    if (!TextUtils.isEmpty(valueStr)) {
                        simBitRate = (SimBitRate) map.get(valueStr);
                    } else {
                        simBitRate = null;
                    }
                    VideoInfo videoInfoLJFF = LJFF(simBitRate, z);
                    if (dashBitrateMode != 2 || videoInfoLJFF == null || (valueInt = videoInfoLJFF.getValueInt(3) + videoInfo.getValueInt(3)) == -1) {
                        valueInt = videoInfo.getValueInt(3);
                    }
                    C13ON c13on = new C13ON();
                    c13on.LJIIIIZZ = valueInt;
                    c13on.LIZ = C20263514Ak.LIZIZ(videoInfo.getResolution());
                    if (dashBitrateMode == 2) {
                        c13on.LIZIZ = videoInfo.getValueInt(3);
                        if (videoInfoLJFF != null) {
                            c13on.LIZJ = videoInfoLJFF.getValueInt(3);
                        }
                    }
                    if (c13on.LIZIZ <= 0) {
                        c13on.LIZIZ = (int) ((videoInfo.getValueLong(12) * 8.0d) / duration);
                    }
                    if (c13on.LIZJ <= 0 && videoInfoLJFF != null) {
                        c13on.LIZJ = (int) ((videoInfoLJFF.getValueLong(12) * 8.0d) / duration);
                    }
                    c13on.LIZLLL = videoInfo.getValueInt(3);
                    c13on.LJFF = videoInfo.getValueStr(28);
                    c13on.LJIIIZ = videoInfo.getValueStr(18);
                    c13on.LJIIJ = videoInfo.getValueStr(7);
                    c13on.LJIIL = videoInfo.getValueInt(1);
                    c13on.LJIILIIL = videoInfo.getValueInt(2);
                    c13on.LJIILJJIL = C13RJ.LIZ(videoInfo.getValueStr(8));
                    c13on.LJIILL = videoInfo.getValueInt(41);
                    if (videoInfoLJFF != null) {
                        c13on.LJ = videoInfoLJFF.getValueInt(3);
                        c13on.LJI = videoInfoLJFF.getValueStr(28);
                        c13on.LJII = videoInfoLJFF.getValueInt(42);
                    }
                    if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c13on.LJIIJJI = z2;
                    arrayList.add(c13on);
                }
            }
        }
        this.LIZJ = arrayList;
        return arrayList;
    }

    @Override // X.C13OM
    public final C13ON LJ(String str, String str2) {
        VideoModel videoModel;
        VideoRef videoRef;
        C13ON c13on = null;
        if (TextUtils.isEmpty(str) || (videoModel = this.LIZ) == null || (videoRef = videoModel.getVideoRef()) == null) {
            return null;
        }
        List<VideoInfo> videoInfoList = videoRef.getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() != 0) {
            c13on = new C13ON();
            Iterator<VideoInfo> it = videoInfoList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                VideoInfo next = it.next();
                if (next != null && str.equals(next.getValueStr(28))) {
                    c13on.LIZLLL = next.getValueInt(3);
                    c13on.LJFF = next.getValueStr(28);
                    break;
                }
            }
            List<VideoInfo> valueList = videoRef.getValueList(234);
            if (!TextUtils.isEmpty(str2) && valueList != null && valueList.size() != 0) {
                Iterator<VideoInfo> it2 = valueList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    VideoInfo next2 = it2.next();
                    if (next2 != null && str2.equals(next2.getValueStr(28))) {
                        c13on.LJ = next2.getValueInt(3);
                        c13on.LJI = next2.getValueStr(28);
                        c13on.LJII = next2.getValueInt(42);
                        break;
                    }
                }
            }
        }
        return c13on;
    }

    public final VideoInfo LJFF(SimBitRate simBitRate, boolean z) {
        VideoRef videoRef;
        List<VideoInfo> list;
        List<VideoInfo> list2;
        int i;
        float f;
        VideoModel videoModel = this.LIZ;
        VideoInfo videoInfo = null;
        if (videoModel == null) {
            videoRef = null;
        } else {
            videoRef = videoModel.getVideoRef();
        }
        List<VideoInfo> list3 = this.LIZIZ;
        if (list3 == null || list3.isEmpty()) {
            if (videoRef != null) {
                this.LIZIZ = videoRef.getValueList(234);
            }
            if (PlayerSettingCenter.getDashAudioBitrateSelectOpt() && (list = this.LIZIZ) != null && list.size() == 1) {
                return this.LIZIZ.get(0);
            }
            if (this.LIZIZ != null) {
                ArrayList arrayList = new ArrayList(this.LIZIZ);
                this.LIZIZ = arrayList;
                Collections.sort(arrayList, new AComparatorS90S0000000_40(4));
            }
        }
        if (videoRef == null || (list2 = this.LIZIZ) == null || list2.isEmpty()) {
            return null;
        }
        int audioBitrateSelectMode = PlayerSettingCenter.getAudioBitrateSelectMode(getDuration() * 1000, z);
        if (audioBitrateSelectMode == 0) {
            return this.LIZIZ.get(0);
        }
        if (audioBitrateSelectMode == 1) {
            return LJI(simBitRate);
        }
        if (audioBitrateSelectMode == 2) {
            long j = 0;
            float f2 = 0.0f;
            for (int size = this.LIZIZ.size() - 1; size >= 0; size--) {
                VideoInfo videoInfo2 = this.LIZIZ.get(size);
                if (videoInfo2 != null) {
                    int i2 = DataLoaderHelper.LJJLIL;
                    long jLJJJI = C0IQ1.LIZ.LJJJI(videoInfo2.getValueStr(15));
                    long j2 = videoInfo2.mSize;
                    if (j2 > 0) {
                        f = jLJJJI / j2;
                    } else {
                        f = 0.0f;
                    }
                    if (PlayerSettingCenter.getDashAudioBitrateSelectCacheMode() == 1) {
                        if (jLJJJI > j) {
                            videoInfo = videoInfo2;
                            j = jLJJJI;
                        }
                    } else if (PlayerSettingCenter.getDashAudioBitrateSelectCacheMode() == 2) {
                        if (f > f2) {
                            f2 = f;
                            videoInfo = videoInfo2;
                        }
                    } else if (PlayerSettingCenter.getDashAudioBitrateSelectCacheMode() == 3 && jLJJJI > 0) {
                        return videoInfo2;
                    }
                }
            }
            if (videoInfo != null) {
                return videoInfo;
            }
            return LJI(simBitRate);
        }
        if (audioBitrateSelectMode != 3) {
            return null;
        }
        VideoInfo videoInfoLJI = LJI(simBitRate);
        if (videoInfoLJI != null) {
            int iIndexOf = this.LIZIZ.indexOf(videoInfoLJI);
            int i3 = DataLoaderHelper.LJJLIL;
            long jLJJJI2 = C0IQ1.LIZ.LJJJI(videoInfoLJI.getValueStr(15));
            int size2 = this.LIZIZ.size();
            if (iIndexOf >= 0 && iIndexOf != (i = size2 - 1)) {
                for (i = size2 - 1; i > iIndexOf; i--) {
                    VideoInfo videoInfo3 = this.LIZIZ.get(i);
                    if (videoInfo3 != null && C0IQ1.LIZ.LJJJI(videoInfo3.getValueStr(15)) > 0) {
                        if (jLJJJI2 > 0) {
                            if (PlayerSettingCenter.getDashAudioCacheUseHighQuality()) {
                                return videoInfo3;
                            }
                            return videoInfoLJI;
                        }
                        if (PlayerSettingCenter.getDashAudioCacheUseHighQualityAssignNoCache()) {
                            return videoInfo3;
                        }
                        return videoInfoLJI;
                    }
                }
                return videoInfoLJI;
            }
            return videoInfoLJI;
        }
        return videoInfoLJI;
    }
}

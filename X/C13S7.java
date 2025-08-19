package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.framwork.core.utils.ListUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideo;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartVolumeService;
import com.ss.android.ugc.aweme.setting.DataSaverSetting;
import com.ss.android.ugc.aweme.video.PreloadScene;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.aweme.video.experiment.AdPreloadRadicalExp;
import com.ss.android.ugc.aweme.video.experiment.AwemeStoryPreloadPromptExp;
import com.ss.android.ugc.aweme.video.experiment.ForwardAwemeSupportPreload;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTask;
import com.ss.android.ugc.aweme.video.simplayer.tt.DashPlayHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.13S7, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13S7 {
    public static void LJIIJJI(Aweme aweme) {
        LJIIJ(0L, aweme);
    }

    public static int LIZLLL(VideoUrlModel videoUrlModel) {
        return C13U1.LIZ().LJJJJZI(C20055213Sh.LJIIJJI(videoUrlModel));
    }

    public static void LJ(Aweme aweme) {
        SimVideoUrlModel simVideoUrlModelLIZJ = LIZJ(null, aweme);
        if (simVideoUrlModelLIZJ != null) {
            C13U1.LIZ().LJJIFFI(simVideoUrlModelLIZJ);
        }
    }

    public static long LJII(VideoUrlModel videoUrlModel) {
        return C13U1.LIZ().LJJJJL(C20055213Sh.LJIIJJI(videoUrlModel));
    }

    public static boolean LJIIIIZZ(VideoUrlModel videoUrlModel) {
        return C13U1.LIZ().isCache(C20055213Sh.LJIIJJI(videoUrlModel));
    }

    public static VideoUrlModel LJI(Video video) {
        return C20055213Sh.LJIILJJIL(SimPlayerConfigCenter.instance().playerConfig().getVideoPlayAddr(C20055213Sh.LJIIIZ(video), Config.getInstance().getPlayerType()));
    }

    public static void LJIILL(int i) {
        IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
        if (iVideoPreloadManagerLIZ != null) {
            iVideoPreloadManagerLIZ.LJJIJIIJIL(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[set] preload concurrent num : [");
            sb.append(i);
            sb.append("]");
            VideoPlayOptKt.LIZ(StringBuilderCache.release(sb));
        }
    }

    public static SimVideoUrlModel LIZIZ(Aweme aweme) {
        VideoModel videoModelLIZIZ;
        String str;
        String desc;
        Episode episode;
        SimVideoUrlModel simVideoUrlModel = new SimVideoUrlModel();
        Video videoLIZ = ForwardAwemeSupportPreload.LIZ(aweme);
        int i = 0;
        if (aweme.isVS()) {
            simVideoUrlModel.setUri(aweme.getAid());
            simVideoUrlModel.setUrlKey(aweme.getAid());
            VSEpisodeStruct episodeStruct = aweme.getEpisodeStruct();
            if (episodeStruct != null && (episode = episodeStruct.episode) != null) {
                if (!ListUtils.isEmpty(episode.highlights)) {
                    simVideoUrlModel.setPreloadMillSec(aweme.getEpisodeStruct().episode.highlights.get(0).location * 1000);
                }
                EpisodeVideo episodeVideo = episodeStruct.episode.video;
                if (episodeVideo != null && episodeVideo.playInfo != null) {
                    simVideoUrlModel.setDashVideoModelStr(aweme.getEpisodeStruct().episode.video.playInfo.json);
                }
                LiveImageModel liveImageModel = episodeStruct.episode.background;
                if (liveImageModel != null) {
                    simVideoUrlModel.setUrlList(liveImageModel.urlList);
                }
            }
        } else if (videoLIZ != null) {
            if (ABManager.getInstance().getBooleanValue(true, "h265_play_addr_policy_unify", 31744, true)) {
                simVideoUrlModel = C20062613Vd.LIZ(C20055213Sh.LJIIIZ(videoLIZ), Config.getInstance().getPlayerType());
            } else {
                simVideoUrlModel = C20055213Sh.LJIIJJI(videoLIZ.getProperPlayAddr());
            }
            if (simVideoUrlModel == null) {
                return null;
            }
            simVideoUrlModel.setRatio(videoLIZ.getRatio());
            if (videoLIZ.hasValidDash()) {
                simVideoUrlModel.setDashVideoInfo(C20055313Si.LIZ(videoLIZ.getDashVideoInfo()));
            }
            aweme.getAid();
            if (C21629519e6.LJJLIIIJLJLI(aweme) && PlayerSettingCenter.INSTANCE.getSC_PRELOAD_H_VIDEO_ENABLE()) {
                String aid = aweme.getAid();
                if (!TextUtils.isEmpty(aid) && aid.startsWith("story_")) {
                    aid = aid.substring(6);
                }
                if (simVideoUrlModel.hasValidDash() && (videoModelLIZIZ = DashPlayHelper.LIZIZ(simVideoUrlModel.getDashVideoInfo())) != null && videoModelLIZIZ.getVideoRef() != null) {
                    String str2 = videoModelLIZIZ.getVideoRef().mVideoId;
                    if (!TextUtils.isEmpty(str2)) {
                        aid = str2;
                    }
                }
                simVideoUrlModel.setFirstSubMediaId(aid);
                simVideoUrlModel.setHVideoIndex(aweme.getStoryGroup().getOffset());
            }
        }
        simVideoUrlModel.setSourceId(aweme.getAid());
        if (aweme.getAwemeType() == 68) {
            str = "mp3";
        } else {
            str = "";
        }
        simVideoUrlModel.setFormat(str);
        simVideoUrlModel.setScCategory(aweme.isAd() ? 1 : 0);
        if (TextUtils.isEmpty(aweme.getDesc())) {
            desc = "null_des";
        } else {
            desc = aweme.getDesc();
        }
        simVideoUrlModel.setDes(desc);
        if (aweme.getAwemeType() == 101) {
            i = 1;
        }
        simVideoUrlModel.setContentType(i);
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null) {
            simVideoUrlModel.setLiveStreamData(liveRoom.getCompoundStreamData());
        }
        return simVideoUrlModel;
    }

    public static void LJIIJ(long j, Aweme aweme) {
        LJIIL(aweme, j, PreloadType.Normal.INSTANCE, null);
    }

    public static boolean LJIIIZ(Video video, Aweme aweme) {
        return C13U1.LIZ().LJJIIZI(LIZJ(video, aweme));
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel LIZJ(com.ss.android.ugc.aweme.feed.model.Video r7, com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13S7.LIZJ(com.ss.android.ugc.aweme.feed.model.Video, com.ss.android.ugc.aweme.feed.model.Aweme):com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Aweme[] LJFF(int i, int i2, List list) {
        boolean z;
        int iAbs = Math.abs(i - i2);
        if (iAbs == 0) {
            return new Aweme[0];
        }
        int iMax = Math.max(0, Math.min(list.size(), Math.min(i, i2)));
        int iMax2 = Math.max(0, Math.min(list.size(), Math.max(i, i2)));
        if (iMax == iMax2) {
            return new Aweme[0];
        }
        if (i > i2) {
            z = true;
            iMax2++;
            iMax = Math.max(0, iMax2 - iAbs);
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList(list.subList(iMax, iMax2));
        if (z) {
            Collections.reverse(arrayList);
        }
        Aweme[] awemeArr = new Aweme[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            awemeArr[i3] = arrayList.get(i3);
        }
        return awemeArr;
    }

    public static void LJIIL(Aweme aweme, long j, PreloadType preloadType, IPreloader.TaskConfig taskConfig) {
        LJIILIIL(aweme, j, preloadType, taskConfig, null);
    }

    public static void LJIILJJIL(PreloadScene preloadScene, int i, List<Aweme> list, List<PreloadTask> list2) {
        int i2;
        Aweme[] awemeArrLJFF;
        for (PreloadTask preloadTask : list2) {
            if (preloadScene == PreloadScene.Click || (preloadTask.count > 0 && preloadTask.offset >= 0)) {
                if (DataSaverSetting.INSTANCE.dataSaverMode() == 2) {
                    i2 = 1;
                } else {
                    i2 = preloadTask.count;
                }
                preloadTask.count = i2;
                int i3 = preloadTask.offset;
                int i4 = C2137308Iu.LIZ[preloadScene.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            awemeArrLJFF = new Aweme[0];
                        } else if (i2 > 0) {
                            int i5 = i + 1 + i3;
                            awemeArrLJFF = LJFF(i5, i2 + i5, list);
                        } else {
                            int i6 = (i - 1) - i3;
                            awemeArrLJFF = LJFF(i6, i2 + i6, list);
                        }
                    } else {
                        int i7 = (i - 1) - i3;
                        awemeArrLJFF = LJFF(i7, i7 - i2, list);
                    }
                } else {
                    int i8 = i + 1 + i3;
                    awemeArrLJFF = LJFF(i8, i2 + i8, list);
                }
                if (C20059413Tx.LIZIZ().isDebug()) {
                    ArrayList arrayList = new ArrayList();
                    for (Aweme aweme : awemeArrLJFF) {
                        if (aweme != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(aweme.getDesc());
                            sb.append("\n");
                            arrayList.add(StringBuilderCache.release(sb));
                        }
                    }
                }
                long videoPreloadSize = preloadTask.getVideoPreloadSize();
                if (awemeArrLJFF.length > 0) {
                    for (Aweme aweme2 : awemeArrLJFF) {
                        LJIIJ(videoPreloadSize, aweme2);
                    }
                    if (((Boolean) AdPreloadRadicalExp.LIZ.getValue()).booleanValue()) {
                        for (Aweme aweme3 : awemeArrLJFF) {
                            if (aweme3 != null && AwemeRawAdExtensions.LIZIZ(aweme3) != null && aweme3.isAd()) {
                                LJIIJ(Long.MAX_VALUE, aweme3);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.13S8] */
    public static void LIZ(String str, final String str2, final List list, boolean z, boolean z2) {
        ISmartVolumeService iSmartVolumeService;
        if (ListUtils.isEmpty(list)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMedias ,sceneId =");
        sb.append(str);
        sb.append(",reset = ");
        sb.append(z);
        sb.append(",subTag = ");
        sb.append(str2);
        sb.append(",awemeList size = ");
        sb.append(list.size());
        C20101313eC.LIZ("PMOperate_VPMUtil", StringBuilderCache.release(sb));
        ?? r2 = new InterfaceC1777920wG3() { // from class: X.13S8
            @Override // X.InterfaceC1777920wG3
            public final Object get() {
                SimVideoUrlModel simVideoUrlModelLIZJ;
                List<Aweme> list2 = list;
                String str3 = str2;
                ArrayList arrayList = new ArrayList();
                for (Aweme aweme : list2) {
                    if (PlayerSettingCenter.getSyncMediaConfig().LJII()) {
                        simVideoUrlModelLIZJ = C13S7.LIZIZ(aweme);
                    } else {
                        simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
                    }
                    if (simVideoUrlModelLIZJ != null) {
                        simVideoUrlModelLIZJ.setSubTag(str3);
                        arrayList.add(simVideoUrlModelLIZJ);
                    }
                }
                return arrayList;
            }
        };
        if (PlayerSettingCenter.getCovertPrelaodMediaOpt().booleanValue()) {
            C13U1.LIZ().LJJLIIIJLLLLLLLZ(new C13SD(r2), z, z2, str);
        } else {
            C13U1.LIZ().LJJIJL(str, z, z2, (List) r2.get());
        }
        if (PlayerSettingCenter.getEnableAudioSceneCache() && (iSmartVolumeService = ISmartVolumeService.CC.get()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SimVideoUrlModel simVideoUrlModelLIZIZ = LIZIZ((Aweme) it.next());
                if (simVideoUrlModelLIZIZ != null) {
                    arrayList.add(simVideoUrlModelLIZIZ);
                }
            }
            iSmartVolumeService.addMediaList(str, arrayList, z);
        }
    }

    public static void LJIILIIL(Aweme aweme, long j, PreloadType preloadType, IPreloader.TaskConfig taskConfig, C20065013Wb c20065013Wb) {
        String str;
        long j2 = j;
        Video videoLIZ = ForwardAwemeSupportPreload.LIZ(aweme);
        if (aweme != null && !aweme.isLive()) {
            if ((aweme.isVS() || (videoLIZ != null && videoLIZ.getProperPlayAddr() != null)) && C13U1.LIZ() != null) {
                C1241740iJF.LIZ.getClass();
                if (C20048813Pv.LIZ() != null) {
                    if (((Boolean) AwemeStoryPreloadPromptExp.LIZ.getValue()).booleanValue() && C21629519e6.LJJLIIIJLJLI(aweme)) {
                        for (StoryStruct storyStruct : aweme.getStoryGroup().getStoryList()) {
                            if (storyStruct != null && storyStruct.getStory() != null) {
                                LJIIJ(j2, storyStruct.getStory());
                            }
                        }
                        return;
                    }
                    SimVideoUrlModel simVideoUrlModelLIZJ = LIZJ(null, aweme);
                    if (simVideoUrlModelLIZJ == null) {
                        return;
                    }
                    if (!((Boolean) AdPreloadRadicalExp.LIZ.getValue()).booleanValue() && AwemeRawAdExtensions.LIZIZ(aweme) != null && aweme.isAd()) {
                        j2 = (int) (j2 * 1.5f);
                    }
                    simVideoUrlModelLIZJ.setLogLabel(aweme.getAid());
                    if (c20065013Wb != null) {
                        long j3 = c20065013Wb.LIZ;
                        if (j3 > 0) {
                            simVideoUrlModelLIZJ.setStartTimestamp(j3);
                        }
                    }
                    boolean zLJI = C13U1.LIZ().LJI(simVideoUrlModelLIZJ, j2, preloadType, taskConfig);
                    Lazy lazy = VideoPlayOptKt.LIZ;
                    if (!PlayerSettingCenter.isEnableOddOptpt2().booleanValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('[');
                        sb.append(simVideoUrlModelLIZJ.getSourceId());
                        sb.append("] add preload task into engine [");
                        if (zLJI) {
                            str = "success";
                        } else {
                            str = "failed";
                        }
                        sb.append(str);
                        sb.append("], size : ");
                        sb.append(j2);
                        VideoPlayOptKt.LIZ(StringBuilderCache.release(sb));
                    }
                }
            }
        }
    }
}

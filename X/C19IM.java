package X;

import android.media.MediaPlayer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoMuteStruct;
import com.ss.android.ugc.aweme.feed.model.playable.AudioInfo;
import com.ss.android.ugc.aweme.feed.model.playable.InteractiveVideo;
import com.ss.android.ugc.aweme.feed.model.playable.InteractiveVideoInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.19IM, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19IM {
    public static Aweme LIZ;
    public static final Map<String, Map<String, InteractiveVideo>> LIZIZ = new LinkedHashMap();
    public static final Map<String, MediaPlayer> LIZJ = new LinkedHashMap();
    public static final Map<String, C19I5> LIZLLL = new LinkedHashMap();

    public static C19I5 LIZIZ(Aweme aweme) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            Map<String, C19I5> map = LIZLLL;
            if (map.containsKey(aid)) {
                return (C19I5) ((LinkedHashMap) map).get(aid);
            }
            C19I5 c19i5 = new C19I5();
            c19i5.LJFF(AwemeRawAdExtensions.LIZIZ(aweme));
            map.put(aid, c19i5);
            return c19i5;
        }
        return null;
    }

    public static C19I5 LIZJ(AwemeRawAd awemeRawAd) {
        InteractiveVideoInfo interactiveVideoInfo;
        String aid;
        if (awemeRawAd != null && (interactiveVideoInfo = awemeRawAd.getInteractiveVideoInfo()) != null && (aid = interactiveVideoInfo.getAid()) != null) {
            Map<String, C19I5> map = LIZLLL;
            if (map.containsKey(aid)) {
                return (C19I5) ((LinkedHashMap) map).get(aid);
            }
            C19I5 c19i5 = new C19I5();
            c19i5.LJFF(awemeRawAd);
            map.put(aid, c19i5);
            return c19i5;
        }
        return null;
    }

    public static void LJFF(String str) {
        MediaPlayer mediaPlayer;
        if (str == null || str.length() == 0 || (mediaPlayer = (MediaPlayer) ((LinkedHashMap) LIZJ).get(str)) == null) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.int5.ut.int41", "pauau", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static String LJII(InteractiveVideo interactiveVideo) {
        AudioInfo audioInfo;
        String audioUrl;
        if (interactiveVideo == null || (audioInfo = interactiveVideo.getAudioInfo()) == null || !Intrinsics.areEqual(audioInfo.getShouldMuteVideo(), Boolean.TRUE) || (audioUrl = audioInfo.getAudioUrl()) == null || audioUrl.length() == 0) {
            return null;
        }
        return audioInfo.getAudioUrl();
    }

    public static String LJ(Aweme aweme) {
        String aid;
        Map map;
        Object next;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            Map<String, Map<String, InteractiveVideo>> map2 = LIZIZ;
            if (map2.containsKey(aid) && (map = (Map) ((LinkedHashMap) map2).get(aid)) != null) {
                ArrayList arrayList = new ArrayList(map.size());
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(((Map.Entry) it.next()).getValue());
                }
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        InteractiveVideo interactiveVideo = (InteractiveVideo) next;
                        if (interactiveVideo != null && interactiveVideo.isOriginalVideo()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InteractiveVideo interactiveVideo2 = (InteractiveVideo) next;
                if (interactiveVideo2 != null) {
                    return interactiveVideo2.getVideoId();
                }
            }
        }
        return null;
    }

    public static InteractiveVideo LIZLLL(Aweme aweme, String str) {
        String aid;
        Map map;
        if (aweme == null || (aid = aweme.getAid()) == null || str == null || (map = (Map) ((LinkedHashMap) LIZIZ).get(aid)) == null) {
            return null;
        }
        return (InteractiveVideo) map.get(str);
    }

    public static Aweme LJI(Aweme aweme, String str) {
        String aid;
        Map map;
        InteractiveVideo interactiveVideo;
        Video video;
        if (aweme == null || (aid = aweme.getAid()) == null || str == null || str.length() == 0) {
            return null;
        }
        Map<String, Map<String, InteractiveVideo>> map2 = LIZIZ;
        if (map2.containsKey(aid) && (map = (Map) ((LinkedHashMap) map2).get(aid)) != null && (interactiveVideo = (InteractiveVideo) map.get(str)) != null && (video = interactiveVideo.getVideo()) != null) {
            aweme.setVideo(video);
            return aweme;
        }
        return null;
    }

    public static void LJIIIIZZ(final Aweme aweme, final String str) {
        if (str.length() == 0) {
            return;
        }
        MediaPlayer mediaPlayer = (MediaPlayer) ((LinkedHashMap) LIZJ).get(str);
        try {
            if (mediaPlayer == null) {
                MediaPlayer mediaPlayer2 = new MediaPlayer();
                mediaPlayer2.setDataSource(str);
                mediaPlayer2.prepareAsync();
                mediaPlayer2.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.19IN
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer3) throws IllegalStateException, JSONException {
                        C19I5 c19i5LIZIZ = C19IM.LIZIZ(aweme);
                        if (c19i5LIZIZ != null) {
                            c19i5LIZIZ.LJIIIZ("prepared");
                        }
                        C19IM.LIZJ.put(str, mediaPlayer3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer3);
                    }
                });
                mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.19IO
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer3, int i, int i2) throws JSONException {
                        if (mediaPlayer3 != null) {
                            mediaPlayer3.release();
                        }
                        C19I5 c19i5LIZIZ = C19IM.LIZIZ(aweme);
                        if (c19i5LIZIZ != null) {
                            c19i5LIZIZ.LJIIIZ("failed");
                            return false;
                        }
                        return false;
                    }
                });
                return;
            }
            mediaPlayer.seekTo(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.int5.ut.int41", "stplau", "java/lang/Exception", ProfileManager.VERSION);
            C19I5 c19i5LIZIZ = LIZIZ(aweme);
            if (c19i5LIZIZ != null) {
                c19i5LIZIZ.LJIIIZ("failed");
            }
        }
    }

    public static void LIZ(Aweme aweme, String str, boolean z) {
        if (aweme != null) {
            boolean z2 = true;
            boolean z3 = false;
            if (str != null && str.length() != 0) {
                if (LJII(LIZLLL(aweme, str)) == null) {
                    z2 = false;
                }
                if (!z) {
                    z3 = z2;
                }
                if (aweme.getVideoMuteStatus() == null) {
                    VideoMuteStruct videoMuteStruct = new VideoMuteStruct();
                    videoMuteStruct.setMute(z3);
                    aweme.setVideoMuteStatus(videoMuteStruct);
                } else {
                    VideoMuteStruct videoMuteStatus = aweme.getVideoMuteStatus();
                    if (videoMuteStatus == null) {
                        return;
                    }
                    videoMuteStatus.setMute(z3);
                }
            }
        }
    }
}

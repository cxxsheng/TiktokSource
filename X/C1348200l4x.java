package X;

import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AudioStruct;
import com.ss.ugc.aweme.OriginalSoundStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0l4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348200l4x {
    public static final C1348200l4x LIZ = new C1348200l4x();

    public static MusicModel LIZIZ(Aweme aweme) {
        Music music;
        Video video;
        AudioStruct audioStruct;
        List<OriginalSoundStruct> list;
        if (aweme == null || (music = aweme.getMusic()) == null || aweme.getVideo() == null || (video = aweme.getVideo()) == null || (audioStruct = video.audio) == null || (list = audioStruct.originalSoundInfos) == null || list.isEmpty()) {
            return null;
        }
        MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
        User author = aweme.getAuthor();
        if (author != null) {
            musicModelConvertToMusicModel.setSinger(author.getNickname());
            musicModelConvertToMusicModel.setName(AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f111b07, music.getMusicName(), author.getNickname()));
        }
        Video video2 = aweme.getVideo();
        Intrinsics.checkNotNull(video2);
        int duration = video2.getDuration();
        musicModelConvertToMusicModel.setDuration(duration);
        musicModelConvertToMusicModel.setShootDuration(Integer.valueOf(duration));
        musicModelConvertToMusicModel.setAuditionDuration(Integer.valueOf(duration));
        musicModelConvertToMusicModel.setVideoDuration(duration);
        musicModelConvertToMusicModel.setMatchedPGCSoundInfo(null);
        Video video3 = aweme.getVideo();
        Intrinsics.checkNotNull(video3);
        AudioStruct audioStruct2 = video3.audio;
        Intrinsics.checkNotNull(audioStruct2);
        List<OriginalSoundStruct> list2 = audioStruct2.originalSoundInfos;
        Intrinsics.checkNotNull(list2);
        musicModelConvertToMusicModel.setUrl(list2.get(0).playAddr);
        musicModelConvertToMusicModel.setMusic(musicModelConvertToMusicModel.convertToMusic());
        return musicModelConvertToMusicModel;
    }

    public static Music LIZJ(Aweme aweme) {
        Music music;
        String extra;
        Music music2;
        String mid;
        if (aweme != null && (music = aweme.getMusic()) != null && (extra = music.getExtra()) != null && (!StringsKt__StringsKt.isBlank(extra))) {
            try {
                String strOptString = new JSONObject(extra).optString("candidate_clip");
                if (strOptString != null && (music2 = (Music) GsonUtil.fromJson(strOptString, Music.class)) != null && (mid = music2.getMid()) != null && !StringsKt__StringsKt.isBlank(mid)) {
                    String musicName = music2.getMusicName();
                    if (musicName != null) {
                        byte[] bArrDecode = Base64.decode(musicName, 0);
                        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                        music2.setMusicName(new String(bArrDecode, Charsets.UTF_8));
                    }
                    String authorName = music2.getAuthorName();
                    if (authorName != null) {
                        byte[] bArrDecode2 = Base64.decode(authorName, 0);
                        Intrinsics.checkNotNullExpressionValue(bArrDecode2, "decode(...)");
                        music2.setAuthorName(new String(bArrDecode2, Charsets.UTF_8));
                    }
                    String ownerNickName = music2.getOwnerNickName();
                    if (ownerNickName != null) {
                        byte[] bArrDecode3 = Base64.decode(ownerNickName, 0);
                        Intrinsics.checkNotNullExpressionValue(bArrDecode3, "decode(...)");
                        music2.setOwnerNickName(new String(bArrDecode3, Charsets.UTF_8));
                    }
                    return music2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.MusicUtil", "parseCandidateMusicData", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r12, com.ss.android.ugc.aweme.music.model.Music r13, com.ss.android.ugc.aweme.profile.model.User r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, X.InterfaceC1348030l4g r16) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1348200l4x.LIZ(android.content.Context, com.ss.android.ugc.aweme.music.model.Music, com.ss.android.ugc.aweme.profile.model.User, com.ss.android.ugc.aweme.feed.model.Aweme, X.0l4g):java.lang.String");
    }
}

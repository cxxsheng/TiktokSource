package X;

import com.ss.android.ugc.aweme.services.composer.edit.MusicCompat;
import com.ss.ugc.aweme.music.Music;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L8G, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L8G {
    public static final MusicCompat LIZ(Music music) {
        Intrinsics.checkNotNullParameter(music, "<this>");
        MusicCompat musicCompat = new MusicCompat();
        musicCompat.setStrategy(music.getStrategy());
        musicCompat.setMusicId(music.getMusicId());
        musicCompat.setStart(music.getStart());
        musicCompat.setPostDownload(music.getPostDownload());
        musicCompat.setMute(music.isMute());
        musicCompat.setNeedLoad(music.getNeedLoad());
        musicCompat.setMusicType(music.getMusicType());
        musicCompat.setEnable(music.isEnable());
        musicCompat.setImageBeat(music.isImageBeat());
        musicCompat.setLoop(music.getLoop());
        musicCompat.setShowMusicCapsule(music.getShowMusicCapsule());
        musicCompat.setNeedAiClip(music.getNeedAiClip());
        musicCompat.setApplyType(music.getApplyType());
        return musicCompat;
    }
}

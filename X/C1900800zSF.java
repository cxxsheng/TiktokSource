package X;

import com.bytedance.creativex.stickpoint.core.CXStickPointMusic;
import com.bytedance.creativex.stickpoint.core.CXStickPointMusicAlg;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.StickPointMusicAlg;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zSF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900800zSF {
    public static final CXStickPointMusic LIZ(AVMusic aVMusic) {
        CXStickPointMusic cXStickPointMusic = new CXStickPointMusic();
        cXStickPointMusic.setMusicId(aVMusic.getMusicId());
        cXStickPointMusic.musicUrl = aVMusic.playUrl;
        cXStickPointMusic.setExtra(aVMusic.extra);
        cXStickPointMusic.setPath(aVMusic.path);
        StickPointMusicAlg stickPointMusicAlg = aVMusic.getStickPointMusicAlg();
        Intrinsics.checkNotNullExpressionValue(stickPointMusicAlg, "getStickPointMusicAlg(...)");
        CXStickPointMusicAlg cXStickPointMusicAlg = new CXStickPointMusicAlg();
        cXStickPointMusicAlg.setMusicId(stickPointMusicAlg.getMusicId());
        cXStickPointMusicAlg.setVeBeatsUrl(stickPointMusicAlg.getVeBeatsUrl());
        cXStickPointMusicAlg.setVeBeatsPath(stickPointMusicAlg.getVeBeatsPath());
        cXStickPointMusicAlg.setDownBeatsUrl(stickPointMusicAlg.getDownBeatsUrl());
        cXStickPointMusicAlg.setDownBeatsPath(stickPointMusicAlg.getDownBeatsPath());
        cXStickPointMusicAlg.setNoStrengthBeatsUrl(stickPointMusicAlg.getNoStrengthBeatsUrl());
        cXStickPointMusicAlg.setNoStrengthBeatsPath(stickPointMusicAlg.getNoStrengthBeatsPath());
        cXStickPointMusicAlg.setDefaultLocalUrl(stickPointMusicAlg.getDefaultLocalUrl());
        cXStickPointMusicAlg.setDefaultLocalPath(stickPointMusicAlg.getDefaultLocalPath());
        cXStickPointMusicAlg.setManModeBeatsUrl(stickPointMusicAlg.getManModeBeatsUrl());
        cXStickPointMusicAlg.setManModeBeatsPath(stickPointMusicAlg.getManModeBeatsPath());
        cXStickPointMusicAlg.setAlgType(stickPointMusicAlg.getAlgType());
        cXStickPointMusicAlg.setMinSeg(stickPointMusicAlg.getMinSeg());
        cXStickPointMusicAlg.setMaxSeg(stickPointMusicAlg.getMaxSeg());
        cXStickPointMusic.setStickPointMusicAlg(cXStickPointMusicAlg);
        return cXStickPointMusic;
    }
}

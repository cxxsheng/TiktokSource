package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.Map;

/* renamed from: X.0Y6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C872910Y6c {
    public static final C872910Y6c LIZ = new C872910Y6c();

    public final void LJ(AwemeRawAd awemeRawAd) {
        C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, "pause", null).LJIIIZ();
    }

    public final void LJIIIZ(AwemeRawAd awemeRawAd) {
        C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, UGCMonitor.TYPE_REPOST, null).LJIIIZ();
    }

    public final void LIZIZ(AwemeRawAd awemeRawAd) {
        String creativeIdStr;
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, "otherclick", null);
        if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LIZJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ2;
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "show", null);
        if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LJIIIIZZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        long videoLength;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ2;
        Video video;
        if (aweme != null && aweme.isAd()) {
            IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "play", null);
            if (aweme != null && (video = aweme.getVideo()) != null) {
                videoLength = video.getVideoLength();
            } else {
                videoLength = 0;
            }
            c19818112ZcLJ.LIZLLL(Long.valueOf(videoLength), "video_length");
            c19818112ZcLJ.LIZJ(1, "play_order");
            if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                creativeIdStr = "";
            }
            c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
            c19818112ZcLJ.LJIIIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C872910Y6c.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LIZ(AwemeRawAd awemeRawAd, String str) {
        String creativeIdStr;
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, "otherclick", null);
        c19818112ZcLJ.LIZLLL(str, "refer");
        if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LIZLLL(AwemeRawAd awemeRawAd, String str) {
        String creativeIdStr = null;
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, "otherclick", null);
        c19818112ZcLJ.LIZLLL(str, "refer");
        C0YG3 c0yg3LLLLLZL = C1IUN.LIZJ.LLLLLZL();
        if (c0yg3LLLLLZL != null) {
            if (awemeRawAd != null) {
                creativeIdStr = awemeRawAd.getCreativeIdStr();
            }
            Map<String, Object> adExtraData = c0yg3LLLLLZL.getAdExtraData(creativeIdStr);
            if (adExtraData != null) {
                c19818112ZcLJ.LIZ(adExtraData);
            }
        }
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LJI(long j, AwemeRawAd awemeRawAd, long j2, int i) {
        if (awemeRawAd != null) {
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, "break", null);
            c19818112ZcLJ.LIZLLL(Long.valueOf(j), "duration");
            c19818112ZcLJ.LIZLLL(Long.valueOf(j2), "video_length");
            c19818112ZcLJ.LIZJ(Integer.valueOf(i), "play_order");
            String creativeIdStr = awemeRawAd.getCreativeIdStr();
            if (creativeIdStr == null) {
                creativeIdStr = "";
            }
            c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
            c19818112ZcLJ.LJIIIZ();
        }
    }

    public final void LJII(long j, AwemeRawAd awemeRawAd, long j2, int i) {
        if (awemeRawAd != null) {
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, "break", null);
            c19818112ZcLJ.LIZLLL(Long.valueOf(j), "duration");
            c19818112ZcLJ.LIZLLL(Long.valueOf(j2), "video_length");
            c19818112ZcLJ.LIZJ(Integer.valueOf(i), "play_order");
            String creativeIdStr = awemeRawAd.getCreativeIdStr();
            if (creativeIdStr == null) {
                creativeIdStr = "";
            }
            c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
            c19818112ZcLJ.LJIIIZ();
        }
    }
}

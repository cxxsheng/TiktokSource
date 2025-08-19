package X;

import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.response.ECPDPBaseVideo;
import com.bytedance.android.ec.model.response.VideoExtraInfo;
import com.bytedance.android.ec.model.video.UrlModel;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerViewScene;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329630CpK {
    public static final boolean LJ;
    public final PlayInfo LIZ;
    public final ECPDPBaseVideo LIZIZ;
    public final PlayerViewScene LIZJ;
    public String LIZLLL;

    public final Integer LJI() {
        PlayInfo playInfo;
        if (LJIIJJI() || (playInfo = this.LIZ) == null) {
            return null;
        }
        return playInfo.getSourceType();
    }

    static {
        new Object() { // from class: X.0CQb
        };
        boolean z = true;
        if (BusinessSample.LJIILJJIL() != 1 && BusinessSample.LJIILJJIL() < 4) {
            z = false;
        }
        LJ = z;
    }

    public final long LIZ() {
        if (LJIIJJI()) {
            ECPDPBaseVideo eCPDPBaseVideo = this.LIZIZ;
            if (eCPDPBaseVideo == null) {
                return 0L;
            }
            return eCPDPBaseVideo.getDuration();
        }
        PlayInfo playInfo = this.LIZ;
        if (playInfo == null) {
            return 0L;
        }
        return playInfo.getDuration();
    }

    public final Integer LIZJ() {
        int height;
        if (LJIIJJI()) {
            ECPDPBaseVideo eCPDPBaseVideo = this.LIZIZ;
            if (eCPDPBaseVideo == null) {
                return null;
            }
            height = eCPDPBaseVideo.getHeight();
        } else {
            PlayInfo playInfo = this.LIZ;
            if (playInfo == null) {
                return null;
            }
            height = (int) playInfo.getHeight();
        }
        return Integer.valueOf(height);
    }

    public final String LJII() {
        if (LJIIJJI()) {
            ECPDPBaseVideo eCPDPBaseVideo = this.LIZIZ;
            if (eCPDPBaseVideo == null) {
                return null;
            }
            return eCPDPBaseVideo.getVideoId();
        }
        PlayInfo playInfo = this.LIZ;
        if (playInfo == null) {
            return null;
        }
        return playInfo.getVideoId();
    }

    public final Integer LJIIIZ() {
        int width;
        if (LJIIJJI()) {
            ECPDPBaseVideo eCPDPBaseVideo = this.LIZIZ;
            if (eCPDPBaseVideo == null) {
                return null;
            }
            width = eCPDPBaseVideo.getWidth();
        } else {
            PlayInfo playInfo = this.LIZ;
            if (playInfo == null) {
                return null;
            }
            width = (int) playInfo.getWidth();
        }
        return Integer.valueOf(width);
    }

    public final boolean LJIIJ() {
        if (LJIIJJI()) {
            ECPDPBaseVideo eCPDPBaseVideo = this.LIZIZ;
            if (eCPDPBaseVideo == null) {
                return false;
            }
            return eCPDPBaseVideo.getAutoPlay();
        }
        PlayInfo playInfo = this.LIZ;
        if (playInfo == null) {
            return false;
        }
        return playInfo.getAutoPlay();
    }

    public final VideoExtraInfo LIZIZ() {
        Object extraInfo;
        ECPDPBaseVideo eCPDPBaseVideo;
        if (LJIIJJI() && (eCPDPBaseVideo = this.LIZIZ) != null && eCPDPBaseVideo.getExtraInfo() != null) {
            return this.LIZIZ.getExtraInfo();
        }
        PlayInfo playInfo = this.LIZ;
        if (playInfo != null) {
            extraInfo = playInfo.getExtraInfo();
        } else {
            extraInfo = null;
        }
        if (!(extraInfo instanceof VideoExtraInfo)) {
            return null;
        }
        return (VideoExtraInfo) extraInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c A[PHI: r0
      0x002c: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v8 java.lang.String) binds: [B:16:0x0029, B:11:0x001e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJ() {
        /*
            r2 = this;
            boolean r0 = r2.LJIIJJI()
            java.lang.String r1 = ""
            if (r0 == 0) goto L21
            com.bytedance.android.ec.model.response.ECPDPBaseVideo r0 = r2.LIZIZ
            if (r0 == 0) goto L20
            com.bytedance.android.ec.model.video.UrlModel r0 = r0.getPlayAddr()
            if (r0 == 0) goto L20
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L20
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L2c
        L20:
            return r1
        L21:
            com.bytedance.android.ec.host.api.player.PlayInfo r0 = r2.LIZ
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getPlayAddress()
            if (r0 != 0) goto L2c
            return r1
        L2c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C329630CpK.LJ():java.lang.String");
    }

    public final String LJFF() {
        UrlModel cover;
        List<String> urlList;
        if (LJIIJJI()) {
            ECPDPBaseVideo eCPDPBaseVideo = this.LIZIZ;
            if (eCPDPBaseVideo == null || (cover = eCPDPBaseVideo.getCover()) == null || (urlList = cover.getUrlList()) == null) {
                return null;
            }
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        PlayInfo playInfo = this.LIZ;
        if (playInfo == null) {
            return null;
        }
        return playInfo.getPosterUrl();
    }

    public final boolean LJIIJJI() {
        int i = C326960Cl1.LIZ[this.LIZJ.ordinal()];
        if (i != 1) {
            if ((i == 2 || i == 3 || i == 4) && this.LIZIZ != null) {
                return true;
            }
        } else if (LJ && this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL(boolean r2) {
        /*
            r1 = this;
            boolean r0 = r1.LJIIJJI()
            if (r0 == 0) goto L1f
            com.bytedance.android.ec.model.response.ECPDPBaseVideo r0 = r1.LIZIZ
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getItemId()
        Le:
            if (r0 != 0) goto L1e
        L10:
            if (r2 == 0) goto L1c
            com.bytedance.android.ec.host.api.player.PlayInfo r0 = r1.LIZ
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.getItemId()
            if (r0 != 0) goto L1e
        L1c:
            java.lang.String r0 = ""
        L1e:
            return r0
        L1f:
            com.bytedance.android.ec.host.api.player.PlayInfo r0 = r1.LIZ
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getItemId()
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C329630CpK.LIZLLL(boolean):java.lang.String");
    }

    public final String LJIIIIZZ(String str) {
        int iIntValue;
        int iIntValue2;
        Integer numLJIIIZ = LJIIIZ();
        if (numLJIIIZ != null) {
            iIntValue = numLJIIIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numLIZJ = LIZJ();
        if (numLIZJ != null) {
            iIntValue2 = numLIZJ.intValue();
        } else {
            iIntValue2 = 1;
        }
        String str2 = "others";
        if (iIntValue2 != 0) {
            float f = iIntValue / iIntValue2;
            if (f == 1.0f) {
                str2 = "1_1";
            } else if (f == 0.75f) {
                str2 = "3_4";
            } else if (f == 1.7777778f) {
                str2 = "16_9";
            } else if (f == 0.5625f) {
                str2 = "9_16";
            }
        }
        if (str != null) {
            PlayInfo.Companion.getVideoSizeTypeRecorder().put(str, str2);
        }
        return str2;
    }

    public C329630CpK(PlayInfo playInfo, ECPDPBaseVideo eCPDPBaseVideo, PlayerViewScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = playInfo;
        this.LIZIZ = eCPDPBaseVideo;
        this.LIZJ = scene;
    }
}

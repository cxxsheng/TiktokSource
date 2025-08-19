package X;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.IVideoBusiness;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.model.PlayConfig;
import com.ss.android.ugc.aweme.video.resolution.ResolutionWrapper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.aweme.BitrateAudioStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13Zl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final /* synthetic */ class C20073813Zl {
    public static String LJ(IPlayerManager iPlayerManager, Video video, int i) {
        return iPlayerManager.LJZI(video, i, false, "ad_photo_music", "", PlayerSettingCenter.INSTANCE.getOpenSrForAllScene());
    }

    public static String LIZIZ(IPlayerManager iPlayerManager, Video video, boolean z, String str) {
        return iPlayerManager.LLIFFJFJJ(video, z, str, PlayerSettingCenter.INSTANCE.getOpenSrForAllScene());
    }

    public static String LJIIIIZZ(IPlayerManager iPlayerManager, Video video, OnUIPlayListener onUIPlayListener, int i, String str) {
        return iPlayerManager.LJLLI(video, onUIPlayListener, i, str, "");
    }

    public static String LIZLLL(IPlayerManager iPlayerManager, Video video, int i, String str, String str2, boolean z) {
        return iPlayerManager.LJZI(video, i, true, str, str2, z);
    }

    public static String LJFF(IPlayerManager iPlayerManager, Video video, OnUIPlayListener onUIPlayListener, int i, String str, String str2) {
        return iPlayerManager.LJLZ(video, onUIPlayListener, i, str, str2, PlayerSettingCenter.INSTANCE.getOpenSrForAllScene());
    }

    public static String LIZJ(IPlayerManager iPlayerManager, Video video, int i, boolean z, String str, String str2, boolean z2) {
        return iPlayerManager.LJLLLLLL(video, true, i, z, str, false, str2, z2, -1, -1);
    }

    public static String LJI(IPlayerManager iPlayerManager, Video video, OnUIPlayListener onUIPlayListener, int i, String str, String str2, boolean z) {
        return iPlayerManager.LJLLJ(video, onUIPlayListener, i, str, false, str2, z, true, -1, -1);
    }

    public static String LIZ(final IPlayerManager iPlayerManager, Video video, boolean z, String str, boolean z2, String str2, boolean z3, int i, int i2) {
        final IPlayerManager.PlayHost playHostLJZ = iPlayerManager.LJZ();
        if (playHostLJZ != null && playHostLJZ.LLLLIIIILLL()) {
            boolean z4 = false;
            if (PlayerSettingCenter.getUsePlayBusinessDataStruct() && PlayerSettingCenter.getPlaybusinessSwitchforResumeOrOthers()) {
                C13ZV c13zv = new C13ZV();
                c13zv.LJIIL = z;
                c13zv.LJIJ = true;
                c13zv.LJIJI = playHostLJZ.LLLLIIL().longValue();
                c13zv.LJIJJ = playHostLJZ.LIZJ();
                c13zv.LJIJJLI = new InterfaceC20045313Om() { // from class: X.13cE
                    @Override // X.InterfaceC20045313Om
                    public final Object apply(Object obj) {
                        return playHostLJZ.LLLLIIL();
                    }
                };
                c13zv.LJJ = playHostLJZ.LLLLIL();
                c13zv.LJIL = playHostLJZ.LLLLIILL();
                c13zv.LJIILIIL = true;
                c13zv.LJIILLIIL = str2;
                c13zv.LJIIJJI = true;
                c13zv.LJIILL = z3;
                c13zv.LJIIIIZZ = false;
                c13zv.LJIIIZ = false;
                c13zv.LJIIJ = null;
                if (!TextUtils.isEmpty(str)) {
                    c13zv.LJIIZILJ = str;
                }
                final Aweme aweme = new Aweme();
                aweme.setVideo(video);
                C13ZS c13zs = new C13ZS(new IVideoBusiness() { // from class: X.13Sp
                    @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoBusiness
                    public final String getSourceId() {
                        return aweme.getSourceId();
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoBusiness
                    public final InterfaceC20078013aR getPlayVideo() {
                        final Video video2 = aweme.getVideo();
                        if (video2 == null) {
                            return null;
                        }
                        return new InterfaceC20078013aR() { // from class: X.13Sn
                            @Override // X.InterfaceC20078013aR
                            public final List<JsonElement> LIZ() {
                                return video2.getVideoThumbs();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final String LIZIZ() {
                                return video2.getVideoModelStrDirectly();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final String LIZJ() {
                                return video2.getVideoIdPToken();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final boolean LIZLLL() {
                                return video2.hasDashBitrate();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final String LJ() {
                                return video2.getVideoIdApiHost();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final boolean LJFF() {
                                return video2.enableIntertrustDrm();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final String LJI() {
                                return video2.getVideoIdAuth();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final int LJII() {
                                return video2.getVideoPlayVersion();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final boolean LJIIIIZZ() {
                                return video2.hasValidDash();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final int getDuration() {
                                return video2.getDuration();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final String getFormat() {
                                return video2.getFormat();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final int getHeight() {
                                return video2.getHeight();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final String getMeta() {
                                return video2.getMeta();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final String getRatio() {
                                return video2.getRatio();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final String getVideoId() {
                                return video2.getVideoId();
                            }

                            @Override // X.InterfaceC20078013aR
                            public final int getWidth() {
                                return video2.getWidth();
                            }
                        };
                    }
                }, c13zv);
                SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(video.getPlayAddr());
                SimVideoUrlModel simVideoUrlModelLJIIJJI2 = C20055213Sh.LJIIJJI(video.getH264PlayAddr());
                SimVideoUrlModel simVideoUrlModelLJIIJJI3 = C20055213Sh.LJIIJJI(video.getPlayAddrH265());
                if (simVideoUrlModelLJIIJJI != null) {
                    simVideoUrlModelLJIIJJI.setMeta(video.getMeta());
                    if (simVideoUrlModelLJIIJJI.getSourceId() != null) {
                        c13zs.LJI(simVideoUrlModelLJIIJJI.getSourceId());
                    }
                    if (video.longVideoRealDuration > 0) {
                        z4 = true;
                    }
                    simVideoUrlModelLJIIJJI.setCopyRightLongVideo(z4);
                }
                if (simVideoUrlModelLJIIJJI3 != null) {
                    simVideoUrlModelLJIIJJI3.setMeta(video.getMeta());
                    if (simVideoUrlModelLJIIJJI3.getSourceId() != null) {
                        c13zs.LJI(simVideoUrlModelLJIIJJI3.getSourceId());
                    }
                }
                if (simVideoUrlModelLJIIJJI2 != null) {
                    simVideoUrlModelLJIIJJI2.setMeta(video.getMeta());
                    if (simVideoUrlModelLJIIJJI2.getSourceId() != null) {
                        c13zs.LJI(simVideoUrlModelLJIIJJI2.getSourceId());
                    }
                }
                c13zs.LJI = simVideoUrlModelLJIIJJI;
                c13zs.LJII = simVideoUrlModelLJIIJJI2;
                c13zs.LJIIIIZZ = simVideoUrlModelLJIIJJI3;
                ArrayList arrayList = new ArrayList();
                if (video.getRawBitRate() != null) {
                    Iterator it = new ArrayList(video.getRawBitRate()).iterator();
                    while (it.hasNext()) {
                        arrayList.add(C20055213Sh.LJFF((BitRate) it.next()));
                    }
                }
                c13zs.LIZLLL = arrayList;
                ArrayList arrayList2 = new ArrayList();
                List<BitrateAudioStruct> list = video.bitRateAudio;
                if (list != null) {
                    Iterator it2 = new ArrayList(list).iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(C20055213Sh.LJ((BitrateAudioStruct) it2.next()));
                    }
                }
                c13zs.LJ = arrayList2;
                c13zs.LIZJ = C20055213Sh.LJI(video.getDashVideoInfo(), arrayList, arrayList2);
                c13zs.LJFF = null;
                return iPlayerManager.LJZL(c13zs, aweme);
            }
            PlayConfig playConfigLIZ = C1674090tYa.LIZ();
            playConfigLIZ.LIZIZ = z;
            playConfigLIZ.LJII = true;
            playConfigLIZ.LJIIIIZZ = playHostLJZ.LLLLIIL().longValue();
            playConfigLIZ.LJIIIZ = playHostLJZ.LIZJ();
            playConfigLIZ.LJIIJ = new InterfaceC20045313Om() { // from class: X.13cF
                @Override // X.InterfaceC20045313Om
                public final Object apply(Object obj) {
                    return playHostLJZ.LLLLIIL();
                }
            };
            playConfigLIZ.LJIILJJIL = playHostLJZ.LLLLIL();
            playConfigLIZ.LJIIJJI = playHostLJZ.LLLLIILL();
            playConfigLIZ.LIZJ = true;
            playConfigLIZ.setTag(str2);
            playConfigLIZ.LIZ = true;
            playConfigLIZ.LJ = z3;
            playConfigLIZ.LJIJ = null;
            C20077613aN c20077613aN = new C20077613aN(video, ResolutionWrapper.SuperHigh, 0, playConfigLIZ, false);
            c20077613aN.LJIIJJI = false;
            c20077613aN.LJIIL = false;
            c20077613aN.LJIILIIL = null;
            if (!TextUtils.isEmpty(str)) {
                c20077613aN.LIZLLL.LJI = str;
            }
            return iPlayerManager.LJLJJLL(c20077613aN);
        }
        return iPlayerManager.LJLLLLLL(video, z, 0, true, str, z2, str2, z3, i, i2);
    }

    public static String LJII(IPlayerManager iPlayerManager, Video video, OnUIPlayListener onUIPlayListener, int i, String str, boolean z, String str2, boolean z2, boolean z3, int i2, int i3) {
        return iPlayerManager.LLF(video, onUIPlayListener, i, str, z, str2, z2, z3, i2, i3);
    }
}

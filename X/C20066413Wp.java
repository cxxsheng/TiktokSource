package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.13Wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20066413Wp extends AbstractC20066713Ws implements VideoInfoListener {
    public C13XJ b;
    public String c;
    public boolean d;
    public C0IP6 e;
    public boolean f;

    public final String toString() {
        return "VidDataSource";
    }

    public C20066413Wp(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
    }

    @Override // X.InterfaceC20055013Sf
    public final void LIZJ(Map<String, String> map) {
        C0IP6 c0ip6;
        HashMap map2 = (HashMap) map;
        map2.put("is_video_id", ProfileManager.VERSION);
        if (this.d && (c0ip6 = this.e) != null) {
            map2.put("vr_projection_model_type", String.valueOf(c0ip6.LIZ(2)));
        }
    }

    @Override // X.AbstractC20066713Ws, X.InterfaceC20055013Sf
    public final void LIZ(C13XJ c13xj) {
        InterfaceC20049613Qd interfaceC20049613Qd = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VidDataSource.onRelease: isVR: ");
        sb.append(this.d);
        SimRadar.keyScan(interfaceC20049613Qd, "EngineDataSourceHelper", this.c, StringBuilderCache.release(sb));
        c13xj.c.LJI(this);
        if (this.d) {
            C20066813Wt.LIZ(c13xj);
            VideoSurface textureSurface = c13xj.getTextureSurface();
            if (textureSurface != null) {
                textureSurface.setOnHeadposeChangedListener(null);
            }
            this.d = false;
            this.e = null;
        }
    }

    @Override // com.ss.ttvideoengine.VideoInfoListener
    public final boolean onFetchedVideoInfo(VideoModel videoModel) {
        IResolution iResolution;
        boolean z;
        if (this.b == null) {
            return false;
        }
        C13OG c13og = (C13OG) C13ZK.LJIIJJI(null, new C13R3(videoModel), false, false, this.f, ManualResolution.Manual_Auto).get();
        if (c13og == null) {
            iResolution = IResolution.Undefine;
        } else {
            iResolution = c13og.LJ;
        }
        Resolution resolutionLIZ = C20263514Ak.LIZ(iResolution);
        if (resolutionLIZ == Resolution.Undefine) {
            resolutionLIZ = TTVideoEngine.findBestResolution(videoModel, 1);
        }
        this.b.configResolution(resolutionLIZ);
        if (videoModel != null && videoModel.getVideoStyle() != null && videoModel.getVideoStyle().LIZ(0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (z) {
            C0IP6 videoStyle = videoModel.getVideoStyle();
            this.e = videoStyle;
            InterfaceC20049613Qd interfaceC20049613Qd = this.a;
            C13XJ c13xj = this.b;
            Bundle bundle = new Bundle();
            if (videoStyle != null) {
                bundle = C20066813Wt.LIZIZ(videoStyle.LIZ(2), videoStyle.LIZ(3), videoStyle.LIZ(0), videoStyle.LIZ(1));
            }
            C20066813Wt.LIZLLL(interfaceC20049613Qd, c13xj, bundle);
        }
        return false;
    }

    @Override // X.InterfaceC20055013Sf
    public final void LIZIZ(C13XJ c13xj, String str, final DashPlayInfo dashPlayInfo, Map<String, Object> map) {
        Resolution resolutionLIZ;
        this.b = c13xj;
        this.c = C20049913Qg.LIZIZ("group_id", map);
        c13xj.c.LJFF(this);
        c13xj.setIntOption(203, 1);
        c13xj.setIntOption(BalanceExecutionNormalLow.ID, 1);
        if (dashPlayInfo.LJIILJJIL) {
            c13xj.setIntOption(29, 1);
            AbstractC20066713Ws.LIZLLL(c13xj, dashPlayInfo);
        } else {
            IResolution iResolution = dashPlayInfo.LJIIIZ;
            if (iResolution != null) {
                resolutionLIZ = C20263514Ak.LIZ(iResolution);
            } else {
                resolutionLIZ = Resolution.SuperHigh;
            }
            c13xj.configResolution(resolutionLIZ);
        }
        c13xj.setVideoID(dashPlayInfo.LJ);
        if (dashPlayInfo.LJIIL != 0) {
            c13xj.setIntOption(34, 1);
        } else {
            c13xj.setIntOption(34, 0);
        }
        if (dashPlayInfo.LJIILIIL == 0) {
            c13xj.setIntOption(37, 0);
        } else {
            c13xj.setIntOption(37, 1);
        }
        if (dashPlayInfo.LJJIFFI == 2) {
            c13xj.setPlayAPIVersion(2, null);
            c13xj.setDataSource(new DataSource() { // from class: X.13Wr
                @Override // com.ss.ttvideoengine.DataSource
                public final String apiForFetcher(Map<String, String> map2, int i) {
                    DashPlayInfo dashPlayInfo2 = dashPlayInfo;
                    return String.format("https://%s/?%s", dashPlayInfo2.LIZLLL, dashPlayInfo2.LJI);
                }
            });
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.format("https://%s/video/drm/v1/bdtoken?aid=", dashPlayInfo.LJIILL));
            sb.append(dashPlayInfo.LJII);
            sb.append("&vid=%s&kid=%s");
            c13xj.setTokenUrlTemplate(StringBuilderCache.release(sb));
            c13xj.setPlayAPIVersion(1, dashPlayInfo.LJFF);
            c13xj.setDataSource(new DataSource() { // from class: X.13Wq
                @Override // com.ss.ttvideoengine.DataSource
                public final String apiForFetcher(Map<String, String> map2, int i) {
                    StringBuilder sb2 = new StringBuilder();
                    if (map2 != null && map2.size() > 0) {
                        for (String str2 : map2.keySet()) {
                            sb2.append("&");
                            sb2.append(str2);
                            sb2.append("=");
                            sb2.append(map2.get(str2));
                        }
                    }
                    DashPlayInfo dashPlayInfo2 = dashPlayInfo;
                    return String.format("%s/video/openapi/v1/?action=GetPlayInfo&video_id=%s&ptoken=%s&aid=%s%s", dashPlayInfo2.LIZLLL, dashPlayInfo2.LJ, dashPlayInfo2.LJI, dashPlayInfo2.LJII, sb2.toString());
                }
            });
        }
        if (dashPlayInfo.LJIIIIZZ) {
            c13xj.setIntOption(33, 1);
            c13xj.setIntOption(17, 1);
        } else {
            c13xj.setIntOption(33, 0);
            c13xj.setIntOption(17, 0);
        }
        if (map.get("use_texture_render") != null) {
            this.f = ((Boolean) map.get("use_texture_render")).booleanValue();
        }
    }
}

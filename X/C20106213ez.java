package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayDataType;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.PrepareConfig;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20106213ez implements InterfaceC1685040tqF, InterfaceC20106313f0 {
    public final String LIZJ;
    public final DPlayDataType LIZLLL;
    public final InterfaceC20106313f0 LJ;
    public boolean LJFF;
    public boolean LJI;
    public final boolean LJII;
    public boolean LJIIIIZZ;
    public Video LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public VideoUrlModel LJIIL;
    public Integer LJIILIIL;
    public String LJIILJJIL;

    @Override // X.InterfaceC20106313f0
    public final String LIZIZ() {
        return this.LJ.LIZIZ();
    }

    @Override // X.InterfaceC20106313f0
    public final void LIZJ(boolean z) {
        this.LJ.LIZJ(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void LIZLLL(boolean z) {
        this.LJ.LIZLLL(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJ(SimVideo simVideo) {
        this.LJ.LJ(simVideo);
    }

    @Override // X.InterfaceC20106313f0
    public final int LJFF() {
        return this.LJ.LJFF();
    }

    @Override // X.InterfaceC20106313f0
    public final void LJI(InterfaceC20045313Om<Long, Long> interfaceC20045313Om) {
        this.LJ.LJI(interfaceC20045313Om);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJII(boolean z) {
        this.LJ.LJII(z);
    }

    @Override // X.InterfaceC20106313f0
    public final HashMap<String, Object> LJIIIIZZ() {
        return this.LJ.LJIIIIZZ();
    }

    @Override // X.InterfaceC20106313f0
    public final int LJIIIZ() {
        return this.LJ.LJIIIZ();
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIIJ(C1ISL c1isl) {
        this.LJ.LJIIJ(c1isl);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIIJJI(boolean z) {
        this.LJ.LJIIJJI(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIIL(SimVideoUrlModel simVideoUrlModel) {
        this.LJ.LJIIL(simVideoUrlModel);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIILIIL(boolean z) {
        this.LJ.LJIILIIL(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIILL(boolean z) {
        this.LJ.LJIILL(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIILLIIL(boolean z) {
        this.LJ.LJIILLIIL(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIIZILJ(ManualResolution manualResolution) {
        this.LJ.LJIIZILJ(manualResolution);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIJ() {
        this.LJ.LJIJ();
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIJI(int i) {
        this.LJ.LJIJI(i);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIJJ(boolean z) {
        this.LJ.LJIJJ(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIJJLI(boolean z) {
        this.LJ.LJIJJLI(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIL(IResolution iResolution) {
        this.LJ.LJIL(iResolution);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJ(int i) {
        this.LJ.LJJ(i);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJI(int i) {
        this.LJ.LJJI(i);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIFFI(HashMap<String, Object> map) {
        this.LJ.LJJIFFI(map);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJII(int i) {
        this.LJ.LJJII(i);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIIJ() {
        this.LJ.LJJIIJ();
    }

    @Override // X.InterfaceC20106313f0
    public final OnPreRenderListener LJJIIJZLJL() {
        return this.LJ.LJJIIJZLJL();
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIIZI(Bundle bundle) {
        this.LJ.LJJIIZI(bundle);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIJ(OnPreRenderListener onPreRenderListener) {
        this.LJ.LJJIJ(onPreRenderListener);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIJIIJI(C13L9 c13l9) {
        this.LJ.LJJIJIIJI(c13l9);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIJIIJIL() {
        this.LJ.LJJIJIIJIL();
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIJIL(boolean z) {
        this.LJ.LJJIJIL(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIJL(boolean z) {
        this.LJ.LJJIJL(z);
    }

    @Override // X.InterfaceC20106313f0
    public final SimPlayOption LJJIJLIJ() {
        return this.LJ.LJJIJLIJ();
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIL(boolean z) {
        this.LJ.LJJIL(z);
    }

    @Override // X.InterfaceC20106313f0
    public final SimVideoUrlModel LJJIZ() {
        return this.LJ.LJJIZ();
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJ(Bundle bundle) {
        this.LJ.LJJJ(bundle);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJI() {
        this.LJ.LJJJI();
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJIL(boolean z) {
        this.LJ.LJJJIL(z);
    }

    @Override // X.InterfaceC1685040tqF
    public final void LJJJJ() {
        this.LJIIIIZZ = true;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJIZL(boolean z) {
        this.LJ.LJJJJIZL(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJJ(String str) {
        this.LJ.LJJJJJ(str);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJJL(PrepareConfig value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJ.LJJJJJL(value);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJL(int i) {
        this.LJ.LJJJJL(i);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJLI(boolean z) {
        this.LJ.LJJJJLI(z);
    }

    @Override // X.InterfaceC20106313f0
    public final int LJJJJLL() {
        return this.LJ.LJJJJLL();
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJZ(int i) {
        this.LJ.LJJJJZ(i);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJZI(boolean z) {
        this.LJ.LJJJJZI(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJLIIL(SimPlayOption value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJ.LJJJLIIL(value);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJLL(boolean z) {
        this.LJ.LJJJLL(z);
    }

    @Override // X.InterfaceC20106313f0
    public final int LJJJLZIJ() {
        return this.LJ.LJJJLZIJ();
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJZ() {
        this.LJ.LJJJZ();
    }

    @Override // X.InterfaceC20106313f0
    public final int LJJL() {
        return this.LJ.LJJL();
    }

    @Override // X.InterfaceC20106313f0
    public final boolean getLoop() {
        return this.LJ.getLoop();
    }

    @Override // X.InterfaceC20106313f0
    public final IResolution getResolution() {
        return this.LJ.getResolution();
    }

    @Override // X.InterfaceC20106313f0
    public final float getSpeed() {
        return this.LJ.getSpeed();
    }

    @Override // X.InterfaceC20106313f0
    public final String getSubTag() {
        return this.LJ.getSubTag();
    }

    @Override // X.InterfaceC20106313f0
    public final Surface getSurface() {
        return this.LJ.getSurface();
    }

    @Override // X.InterfaceC20106313f0
    public final String getTag() {
        return this.LJ.getTag();
    }

    @Override // X.InterfaceC20106313f0
    public final SimVideo getVideo() {
        return this.LJ.getVideo();
    }

    @Override // X.InterfaceC20106313f0
    public final boolean isMute() {
        return this.LJ.isMute();
    }

    @Override // X.InterfaceC20106313f0
    public final void setActionType(String str) {
        this.LJ.setActionType(str);
    }

    @Override // X.InterfaceC20106313f0
    public final void setDecryptionKey(String str) {
        this.LJ.setDecryptionKey(str);
    }

    @Override // X.InterfaceC20106313f0
    public final void setLoop(boolean z) {
        this.LJ.setLoop(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void setMute(boolean z) {
        this.LJ.setMute(z);
    }

    @Override // X.InterfaceC20106313f0
    public final void setProcessAudioAddr(long j) {
        this.LJ.setProcessAudioAddr(j);
    }

    @Override // X.InterfaceC20106313f0
    public final void setSpeed(float f) {
        this.LJ.setSpeed(f);
    }

    @Override // X.InterfaceC20106313f0
    public final void setSubTag(String str) {
        this.LJ.setSubTag(str);
    }

    @Override // X.InterfaceC20106313f0
    public final void setSurface(Surface surface) {
        this.LJ.setSurface(surface);
    }

    @Override // X.InterfaceC20106313f0
    public final void setTag(String str) {
        this.LJ.setTag(str);
    }

    @Override // X.InterfaceC1685040tqF
    public final boolean LIZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1685040tqF
    public final boolean LJJIII() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1685040tqF
    public final boolean LJJJJI() {
        return this.LJI;
    }

    @Override // X.InterfaceC1685040tqF
    public final String getId() {
        return this.LIZJ;
    }

    public final void LJJLI() {
        Object objCreateFailure;
        try {
            HashMap<String, Object> map = new HashMap<>();
            if (StringExtKt.isNotNullOrEmpty(getTag())) {
                String tag = getTag();
                if (tag == null) {
                    tag = "";
                }
                map.put("tag", tag);
            }
            if (StringExtKt.isNotNullOrEmpty(getSubTag())) {
                String subTag = getSubTag();
                if (subTag == null) {
                    subTag = "";
                }
                map.put("subtag", subTag);
            }
            Integer num = this.LJIILIIL;
            if (num != null) {
                map.put("aweme_type", Integer.valueOf(C0G0D.LJI(num)));
            }
            String str = this.LJIILJJIL;
            if (str != null) {
                map.put("request_id", str);
            }
            HashMap<String, Object> mapLJIIIIZZ = LJIIIIZZ();
            if (mapLJIIIIZZ != null) {
                map.putAll(mapLJIIIIZZ);
            }
            LJJIFFI(map);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.opl.cli.pl.in.dpl1", "obud", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "wrapCommonParams error");
        }
    }

    @Override // X.InterfaceC1685040tqF
    public final void LJIILJJIL(boolean z) {
        this.LJFF = z;
    }

    @Override // X.InterfaceC1685040tqF
    public final void LJJIIZ(boolean z) {
        this.LJI = z;
    }

    public final InterfaceC20106313f0 LJJLIIIIJ(boolean z) {
        SimVideo simVideoLJIIIZ;
        if (getVideo() == null && LJJIZ() == null) {
            int i = C1689360txD.LIZ[this.LIZLLL.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(this.LJIIL);
                            simVideoUrlModelLJIIJJI.setSubTag(getSubTag());
                            LJIIL(simVideoUrlModelLJIIJJI);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        String str = this.LJIIJJI;
                        String str2 = this.LIZJ;
                        SimVideo simVideo = new SimVideo();
                        simVideo.setSourceId(str2);
                        SimVideoUrlModel simVideoUrlModelLJIIL = C20055213Sh.LJIIL(str, str2);
                        simVideo.setPlayAddr(simVideoUrlModelLJIIL);
                        simVideo.setPlayAddrH264(simVideoUrlModelLJIIL);
                        simVideoUrlModelLJIIL.setSourceId(str2);
                        LJ(simVideo);
                    }
                } else {
                    SimDashVideoInfo simDashVideoInfoFrom = SimDashVideoInfo.from(this.LJIIJ, C20055313Si.LIZ(null));
                    String str3 = this.LJIIJ;
                    String str4 = this.LIZJ;
                    SimVideo simVideo2 = new SimVideo();
                    simVideo2.setSourceId(str4);
                    if (!TextUtils.isEmpty(null)) {
                        simVideo2.setMeta(null);
                    }
                    SimVideoUrlModel simVideoUrlModelLJIIL2 = C20055213Sh.LJIIL(str3, str4);
                    simVideo2.setDashVideoInfo(simDashVideoInfoFrom);
                    simVideo2.setPlayAddr(simVideoUrlModelLJIIL2);
                    simVideoUrlModelLJIIL2.setSourceId(str4);
                    LJ(simVideo2);
                }
            } else {
                if (z) {
                    simVideoLJIIIZ = C20055213Sh.LJIIJ(this.LIZJ, this.LJIIIZ);
                } else {
                    simVideoLJIIIZ = C20055213Sh.LJIIIZ(this.LJIIIZ);
                }
                LJ(simVideoLJIIIZ);
            }
        }
        return this.LJ;
    }

    public C20106213ez(String id, DPlayDataType type) {
        MetaInfo metaInfo;
        InterfaceC20106313f0.LIZ.getClass();
        C13ZO c13zo = new C13ZO();
        if (c13zo.LJIIZILJ == null) {
            SimVideo simVideo = c13zo.LIZLLL;
            if (simVideo != null) {
                metaInfo = simVideo.getMetaInfo();
            } else {
                metaInfo = null;
            }
            c13zo.LJIIZILJ = metaInfo;
        }
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZJ = id;
        this.LIZLLL = type;
        this.LJ = c13zo;
        this.LJII = true;
    }
}

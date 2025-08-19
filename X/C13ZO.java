package X;

import android.os.Bundle;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PrepareConfig;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.13ZO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ZO implements InterfaceC20106313f0 {
    public final PrepareData LIZJ;
    public SimVideo LIZLLL;
    public SimVideoUrlModel LJ;
    public IResolution LJFF;
    public ManualResolution LJI;
    public boolean LJII;
    public final boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public PrepareConfig LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public HashMap<String, Object> LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public MetaInfo LJIIZILJ;

    @Override // X.InterfaceC20106313f0
    public final void LJJIIJ() {
        this.LJIIL = true;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJI() {
        this.LJIIIZ = false;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJIZL(boolean z) {
    }

    @Override // X.InterfaceC20106313f0
    public final HashMap<String, Object> LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC20106313f0
    public final SimVideoUrlModel LJJIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC20106313f0
    public final IResolution getResolution() {
        return this.LJFF;
    }

    @Override // X.InterfaceC20106313f0
    public final SimVideo getVideo() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC20106313f0
    public final boolean isMute() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC20106313f0
    public final String LIZIZ() {
        return this.LIZJ.LL;
    }

    @Override // X.InterfaceC20106313f0
    public final int LJFF() {
        return this.LIZJ.LJLLL;
    }

    @Override // X.InterfaceC20106313f0
    public final int LJIIIZ() {
        return this.LIZJ.LJJIIZI;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIJ() {
        this.LIZJ.LJJZZI = null;
    }

    @Override // X.InterfaceC20106313f0
    public final OnPreRenderListener LJJIIJZLJL() {
        return this.LIZJ.LIZIZ;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIJIIJIL() {
        this.LIZJ.LLD = true;
    }

    @Override // X.InterfaceC20106313f0
    public final int LJJJJLL() {
        return this.LIZJ.LJLLLL;
    }

    @Override // X.InterfaceC20106313f0
    public final int LJJJLZIJ() {
        return this.LIZJ.LJJIJIIJI;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJZ() {
        this.LIZJ.LJLLLLLL = true;
    }

    @Override // X.InterfaceC20106313f0
    public final int LJJL() {
        return this.LIZJ.LJJIJ;
    }

    @Override // X.InterfaceC20106313f0
    public final boolean getLoop() {
        return this.LIZJ.LJJL;
    }

    @Override // X.InterfaceC20106313f0
    public final float getSpeed() {
        return this.LIZJ.LJJLIIIJ;
    }

    @Override // X.InterfaceC20106313f0
    public final String getSubTag() {
        return this.LIZJ.LJJJLL;
    }

    @Override // X.InterfaceC20106313f0
    public final Surface getSurface() {
        return this.LIZJ.LJIJI;
    }

    @Override // X.InterfaceC20106313f0
    public final String getTag() {
        return this.LIZJ.LJJJLIIL;
    }

    @Override // X.InterfaceC20106313f0
    public final SimPlayOption LJJIJLIJ() {
        SimPlayOption simPlayOption = this.LIZJ.LJZL;
        Intrinsics.checkNotNullExpressionValue(simPlayOption, "simPlayOption");
        return simPlayOption;
    }

    public C13ZO() {
        PrepareData prepareData = new PrepareData();
        this.LIZJ = prepareData;
        prepareData.LJII = true;
        prepareData.LJIILIIL = true;
        prepareData.LLF = 4;
        this.LJI = ManualResolution.Manual_Auto;
        this.LJII = PlayerSettingCenter.INSTANCE.getOpenSrForAllScene();
        this.LJIIIIZZ = true;
        this.LJIIIZ = true;
        PrepareConfig normalConfig = PrepareConfig.getNormalConfig();
        Intrinsics.checkNotNullExpressionValue(normalConfig, "getNormalConfig(...)");
        this.LJIIJ = normalConfig;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJ(SimVideo simVideo) {
        this.LIZLLL = simVideo;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIIJJI(boolean z) {
        this.LJIILLIIL = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIIL(SimVideoUrlModel simVideoUrlModel) {
        this.LJ = simVideoUrlModel;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIIZILJ(ManualResolution manualResolution) {
        this.LJI = manualResolution;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIL(IResolution iResolution) {
        this.LJFF = iResolution;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIFFI(HashMap<String, Object> map) {
        this.LJIILJJIL = map;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIJL(boolean z) {
        this.LJII = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJZI(boolean z) {
        this.LJIIJJI = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void setMute(boolean z) {
        this.LJIILL = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LIZJ(boolean z) {
        this.LIZJ.LJJLJ = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LIZLLL(boolean z) {
        this.LIZJ.LJII = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJI(InterfaceC20045313Om<Long, Long> interfaceC20045313Om) {
        this.LIZJ.LLIIII = interfaceC20045313Om;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJII(boolean z) {
        this.LIZJ.LJLLI = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIIJ(C1ISL c1isl) {
        this.LIZJ.LJJLL = c1isl;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIILIIL(boolean z) {
        this.LIZJ.LJJJIL = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIILL(boolean z) {
        this.LIZJ.LJL = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIILLIIL(boolean z) {
        this.LIZJ.LJIIJJI = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIJI(int i) {
        this.LIZJ.LJLLL = i;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIJJ(boolean z) {
        this.LIZJ.LJJJ = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJIJJLI(boolean z) {
        this.LIZJ.LJIILIIL = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJ(int i) {
        this.LIZJ.LJJIJIIJI = i;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJI(int i) {
        this.LIZJ.LJLLLL = i;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJII(int i) {
        this.LIZJ.LJJIJ = i;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIIZI(Bundle bundle) {
        this.LIZJ.LJJJJI = bundle;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIJ(OnPreRenderListener onPreRenderListener) {
        this.LIZJ.LIZIZ = onPreRenderListener;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIJIIJI(C13L9 c13l9) {
        this.LIZJ.LJJZ = c13l9;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIJIL(boolean z) {
        this.LIZJ.LJJIJIIJIL = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJIL(boolean z) {
        this.LIZJ.LJJIJLIJ = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJ(Bundle bundle) {
        this.LIZJ.LJJJJ = bundle;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJIL(boolean z) {
        this.LIZJ.LJJLIL = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJJL(PrepareConfig prepareConfig) {
        Intrinsics.checkNotNullParameter(prepareConfig, "<set-?>");
        this.LJIIJ = prepareConfig;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJL(int i) {
        this.LIZJ.LJJIIZI = i;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJLI(boolean z) {
        this.LIZJ.LJLLILLLL = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJZ(int i) {
        this.LIZJ.LJLJJL = i;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJLL(boolean z) {
        this.LIZJ.LJJIL = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void setActionType(String str) {
        this.LIZJ.LJLZ = str;
    }

    @Override // X.InterfaceC20106313f0
    public final void setDecryptionKey(String str) {
        this.LIZJ.LJJLIIIIJ = str;
    }

    @Override // X.InterfaceC20106313f0
    public final void setLoop(boolean z) {
        this.LIZJ.LJJL = z;
    }

    @Override // X.InterfaceC20106313f0
    public final void setSpeed(float f) {
        this.LIZJ.LJJLIIIJ = f;
        this.LJIILIIL = true;
    }

    @Override // X.InterfaceC20106313f0
    public final void setSubTag(String str) {
        this.LIZJ.LJJJLL = str;
    }

    @Override // X.InterfaceC20106313f0
    public final void setSurface(Surface surface) {
        this.LIZJ.LJIJI = surface;
    }

    @Override // X.InterfaceC20106313f0
    public final void setTag(String str) {
        this.LIZJ.LJJJLIIL = str;
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJLIIL(SimPlayOption value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZJ.LJZL = value;
    }

    @Override // X.InterfaceC20106313f0
    public final void setProcessAudioAddr(long j) {
        this.LIZJ.LJJLJLI = Long.valueOf(j);
    }

    @Override // X.InterfaceC20106313f0
    public final void LJJJJJ(String str) {
        if (str != null && str.length() != 0) {
            String strSubstring = str.substring(0, RangesKt___RangesKt.coerceAtMost(6, str.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            this.LIZJ.LL = strSubstring;
        }
    }
}

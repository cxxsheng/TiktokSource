package com.bytedance.android.live.soloktv.record;

import X.C0C07;
import X.C268450AXg;
import X.C289910BHu;
import X.C442650HHg;
import X.C628220Odl;
import X.C628230Odm;
import X.C628240Odn;
import X.C652510Pbq;
import X.C652520Pbr;
import X.C653410PdI;
import X.C653490PdQ;
import X.C653560PdX;
import X.C653580PdZ;
import X.C653630Pde;
import X.C668970Q5s;
import Y.AConsumerS102S0100000_15;
import android.app.Application;
import android.os.Build;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytedance.ies.audiorecord.api.BGMProgressListener;
import com.ss.bytedance.ies.audiorecord.api.IAudioRecordEventHandler;
import com.ss.bytedance.ies.audiorecord.api.IAudioRecorder;
import com.ss.bytedance.ies.audiorecord.api.IAudioRecorderService;
import com.ss.bytedance.ies.audiorecord.api.RecordInputCallback;
import com.ss.bytedance.ies.audiorecord.api.RecordSinkCallback;
import com.ss.bytedance.ies.audiorecord.api.model.AudioStreamFormat;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS20S0000100_15;
import kotlin.jvm.internal.ALambdaS76S0100100_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes8.dex */
public final class SoloKtvRecordManager implements IAudioRecordEventHandler, BGMProgressListener, RecordSinkCallback, RecordInputCallback {
    public static final AudioStreamFormat LJJIJIIJIL = new AudioStreamFormat(48000, 2, 10004, 256000);
    public static final float LJJIJIL = 16.666666f;
    public static final long LJJIJL = 2000;
    public final String LIZ;
    public final C653410PdI LIZIZ;
    public volatile boolean LIZJ;
    public final MutableLiveData<Boolean> LIZLLL;
    public boolean LJ;
    public Boolean LJFF;
    public C628230Odm LJI;
    public final CompositeDisposable LJII;
    public Long LJIIIIZZ;
    public boolean LJIIIZ;
    public Disposable LJIIJ;
    public final List<Integer> LJIIJJI;
    public Long LJIIL;
    public Long LJIILIIL;
    public final Lazy LJIILJJIL;
    public long LJIILL;
    public boolean LJIILLIIL;
    public Function1<? super Boolean, Unit> LJIIZILJ;
    public final MutableLiveData<Boolean> LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public long LJIL;
    public double LJJ;
    public String LJJI;
    public String LJJIFFI;
    public CopyOnWriteArrayList<C653630Pde> LJJII;
    public final IAudioRecorder LJJIII;
    public final C653490PdQ LJJIIJ;
    public final List<BGMProgressListener> LJJIIJZLJL;
    public boolean LJJIIZ;
    public long LJJIIZI;
    public volatile boolean LJJIJ;
    public volatile long LJJIJIIJI;

    @Override // com.ss.bytedance.ies.audiorecord.api.RecordInputCallback
    public final void onProcess(int i) {
    }

    @Override // com.ss.bytedance.ies.audiorecord.api.RecordSinkCallback
    public final void onPushAudioBuffer(int i) {
    }

    public final MusicPanel LIZLLL() {
        return (MusicPanel) this.LJIILJJIL.getValue();
    }

    @Override // com.ss.bytedance.ies.audiorecord.api.BGMProgressListener
    public void onStart() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(this, 249));
    }

    @Override // com.ss.bytedance.ies.audiorecord.api.BGMProgressListener
    public void onStop() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(this, 250));
    }

    public final void LJIILJJIL() {
        if (Intrinsics.areEqual(this.LIZLLL.getValue(), Boolean.TRUE)) {
            LJIIIZ(false);
        }
    }

    public final void LJIILL() {
        LJI();
        IAudioRecorder iAudioRecorder = this.LJJIII;
        if (iAudioRecorder != null) {
            iAudioRecorder.stopRecord();
        }
        this.LJIIIZ = false;
        LJIILLIIL();
    }

    public final boolean LJFF() {
        C628220Odl c628220OdlLIZ;
        Integer numLIZJ;
        IAudioRecorder iAudioRecorder;
        C628230Odm c628230Odm = this.LJI;
        if (c628230Odm != null && (c628220OdlLIZ = c628230Odm.LIZ()) != null && (numLIZJ = c628220OdlLIZ.LIZJ()) != null && numLIZJ.intValue() > 0 && (iAudioRecorder = this.LJJIII) != null && iAudioRecorder.isHardWareEarMonitorEnable()) {
            return true;
        }
        return false;
    }

    public final void LJI() {
        IAudioRecorder iAudioRecorder;
        if (LJFF()) {
            IAudioRecorder iAudioRecorder2 = this.LJJIII;
            if (iAudioRecorder2 != null) {
                iAudioRecorder2.setHardWareEarMonitorOpen(false);
                return;
            }
            return;
        }
        IAudioRecorder iAudioRecorder3 = this.LJJIII;
        if (iAudioRecorder3 == null || !iAudioRecorder3.isSoftWareEarMonitorEnable() || (iAudioRecorder = this.LJJIII) == null) {
            return;
        }
        iAudioRecorder.setSoftWareEarMonitorOpen(false);
    }

    public final void LIZ() {
        this.LJJI = null;
        this.LJJIFFI = null;
        this.LJIL = 0L;
        Iterator<BGMProgressListener> it = this.LJJIIJZLJL.iterator();
        while (it.hasNext()) {
            it.next().onProgress(0L);
        }
        CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayList = this.LJJII;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        this.LJJIIJ.LIZ.LIZIZ().LJFF().LIZ();
        this.LJJIIJ.LIZ.LIZIZ().LIZ().LIZ();
    }

    public final void LJ() {
        KtvMusic music;
        C268450AXg c268450AXgLJIIIZ;
        KtvMusic music2;
        Lazy lazy = KtvCommonConfigParams.LIZ;
        if (C668970Q5s.LJIILLIIL().getEnableAutoTune()) {
            if (this.LJIILLIIL) {
                MusicPanel musicPanelLIZLLL = LIZLLL();
                if (musicPanelLIZLLL != null && (music2 = musicPanelLIZLLL.getMusic()) != null) {
                    c268450AXgLJIIIZ = music2.LJIIL();
                } else {
                    return;
                }
            } else {
                MusicPanel musicPanelLIZLLL2 = LIZLLL();
                if (musicPanelLIZLLL2 == null || (music = musicPanelLIZLLL2.getMusic()) == null) {
                    return;
                } else {
                    c268450AXgLJIIIZ = music.LJIIIZ();
                }
            }
            if (c268450AXgLJIIIZ != null) {
                IAudioRecorder iAudioRecorder = this.LJJIII;
                if (iAudioRecorder != null) {
                    iAudioRecorder.setVoiceTargetLufs(C668970Q5s.LJIILLIIL().getVoiceTarget());
                }
                IAudioRecorder iAudioRecorder2 = this.LJJIII;
                if (iAudioRecorder2 != null) {
                    iAudioRecorder2.setVoiceAccompanyTargetLufs(C668970Q5s.LJIILLIIL().getMusicTarget());
                }
                IAudioRecorder iAudioRecorder3 = this.LJJIII;
                if (iAudioRecorder3 != null) {
                    iAudioRecorder3.setVoiceAccompanySourceLufs((float) c268450AXgLJIIIZ.LIZLLL);
                }
                IAudioRecorder iAudioRecorder4 = this.LJJIII;
                if (iAudioRecorder4 != null) {
                    iAudioRecorder4.setVoiceAccompanySourcePeak((float) c268450AXgLJIIIZ.LJ);
                }
            }
        }
    }

    public final void LJIILIIL() {
        Long lValueOf;
        KtvMusic music;
        KtvMusic music2;
        this.LJJIJ = true;
        this.LJIL = 0L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopBGM ;; music_id == ");
        MusicPanel musicPanelLIZLLL = LIZLLL();
        String strLJIJJ = null;
        if (musicPanelLIZLLL != null && (music2 = musicPanelLIZLLL.getMusic()) != null) {
            lValueOf = Long.valueOf(music2.LJIILIIL());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" ;; music_name == ");
        MusicPanel musicPanelLIZLLL2 = LIZLLL();
        if (musicPanelLIZLLL2 != null && (music = musicPanelLIZLLL2.getMusic()) != null) {
            strLJIJJ = music.LJIJJ();
        }
        sb.append(strLJIJJ);
        ALogger.i("solo_ktv_download_opt_tag", StringBuilderCache.release(sb));
        IAudioRecorder iAudioRecorder = this.LJJIII;
        if (iAudioRecorder != null) {
            iAudioRecorder.stopBGM();
        }
    }

    public final void LIZIZ() {
        C628220Odl c628220OdlLIZ;
        Map<String, C628240Odn> mapLIZIZ;
        C628240Odn c628240Odn;
        IAudioRecorder iAudioRecorder;
        C628220Odl c628220OdlLIZ2;
        Map<String, C628240Odn> mapLIZIZ2;
        C628240Odn c628240Odn2;
        IAudioRecorder iAudioRecorder2;
        IAudioRecorder iAudioRecorder3 = this.LJJIII;
        if (iAudioRecorder3 != null) {
            iAudioRecorder3.setTuningEffect(null, "默认", false);
        }
        if (LJFF()) {
            C628230Odm c628230Odm = this.LJI;
            if (c628230Odm != null && (c628220OdlLIZ2 = c628230Odm.LIZ()) != null && (mapLIZIZ2 = c628220OdlLIZ2.LIZIZ()) != null && (c628240Odn2 = mapLIZIZ2.get("默认")) != null && c628240Odn2.LIZIZ() != null && c628240Odn2.LIZ() != null && (iAudioRecorder2 = this.LJJIII) != null) {
                Integer numLIZIZ = c628240Odn2.LIZIZ();
                Intrinsics.checkNotNull(numLIZIZ);
                int iIntValue = numLIZIZ.intValue();
                Integer numLIZ = c628240Odn2.LIZ();
                Intrinsics.checkNotNull(numLIZ);
                iAudioRecorder2.setTuningEffect(iIntValue, numLIZ.intValue());
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            C628230Odm c628230Odm2 = this.LJI;
            if (c628230Odm2 != null && (c628220OdlLIZ = c628230Odm2.LIZ()) != null && (mapLIZIZ = c628220OdlLIZ.LIZIZ()) != null && (c628240Odn = mapLIZIZ.get("默认")) != null && c628240Odn.LIZIZ() != null && c628240Odn.LIZ() != null && (iAudioRecorder = this.LJJIII) != null) {
                Integer numLIZIZ2 = c628240Odn.LIZIZ();
                Intrinsics.checkNotNull(numLIZIZ2);
                int iIntValue2 = numLIZIZ2.intValue();
                Integer numLIZ2 = c628240Odn.LIZ();
                Intrinsics.checkNotNull(numLIZ2);
                iAudioRecorder.setTuningEffect(iIntValue2, numLIZ2.intValue());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00eb A[PHI: r1
      0x00eb: PHI (r1v4 java.util.concurrent.CopyOnWriteArrayList<X.0Pde>) = 
      (r1v3 java.util.concurrent.CopyOnWriteArrayList<X.0Pde>)
      (r1v2 java.util.concurrent.CopyOnWriteArrayList<X.0Pde>)
      (r1v2 java.util.concurrent.CopyOnWriteArrayList<X.0Pde>)
      (r1v2 java.util.concurrent.CopyOnWriteArrayList<X.0Pde>)
      (r1v5 java.util.concurrent.CopyOnWriteArrayList<X.0Pde>)
      (r1v2 java.util.concurrent.CopyOnWriteArrayList<X.0Pde>)
     binds: [B:71:0x016d, B:29:0x00a2, B:31:0x00a8, B:47:0x00e2, B:64:0x0149, B:50:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.record.SoloKtvRecordManager.LJIILLIIL():void");
    }

    @Override // com.ss.bytedance.ies.audiorecord.api.BGMProgressListener
    public void onProgress(long j) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS76S0100100_15(this, j, 0));
    }

    public final void LJIIJ(boolean z) {
        this.LJIILLIIL = z;
        Function1<? super Boolean, Unit> function1 = this.LJIIZILJ;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        this.LJJIIJ.LIZ.LIZIZ().LJIJ(z);
        IAudioRecorder iAudioRecorder = this.LJJIII;
        if (iAudioRecorder != null) {
            iAudioRecorder.setOriginEnable(z);
        }
    }

    public final void LJIIZILJ(int i) {
        PluginProperty<Integer> pluginProperty = C0C07.LJL;
        Integer numValueOf = Integer.valueOf(i);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        this.LJIJJ = i;
        float f = i;
        this.LJJIIJ.LIZ.LIZIZ().LJIILLIIL(f / 100.0f);
        float fFloatValue = ((Number) C668970Q5s.LJJI.getValue(null, C668970Q5s.LIZ[23])).floatValue();
        IAudioRecorder iAudioRecorder = this.LJJIII;
        if (iAudioRecorder != null) {
            iAudioRecorder.updateBGMVolume((int) (f * fFloatValue));
        }
    }

    public final void LJIJI(int i) {
        int maxVoiceVolume;
        PluginProperty<Integer> pluginProperty = C0C07.LJJLJ;
        Integer numValueOf = Integer.valueOf(i);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        this.LJIJI = i;
        if (C668970Q5s.LJJJLL().getEnable() > 0) {
            maxVoiceVolume = C668970Q5s.LJJJLL().getRecordVolume();
        } else {
            maxVoiceVolume = C668970Q5s.LJJIJL().getMaxVoiceVolume();
        }
        IAudioRecorder iAudioRecorder = this.LJJIII;
        if (iAudioRecorder != null) {
            iAudioRecorder.updateVoiceVolume(maxVoiceVolume);
        }
    }

    public final void LJIIIIZZ(long j) {
        C653630Pde c653630Pde;
        CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayList;
        if (Build.VERSION.SDK_INT >= 24) {
            CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayList2 = this.LJJII;
            if (copyOnWriteArrayList2 != null) {
                final ALambdaS20S0000100_15 aLambdaS20S0000100_15 = new ALambdaS20S0000100_15(j, 3);
                copyOnWriteArrayList2.removeIf(new Predicate(aLambdaS20S0000100_15) { // from class: X.0PdS
                    public final /* synthetic */ Function1 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS20S0000100_15, "function");
                        this.LIZ = aLambdaS20S0000100_15;
                    }

                    @Override // java.util.function.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.LIZ.invoke(obj)).booleanValue();
                    }
                });
                return;
            }
            return;
        }
        CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayList3 = this.LJJII;
        if (copyOnWriteArrayList3 == null) {
            return;
        }
        for (int size = copyOnWriteArrayList3.size() - 1; size >= 0; size--) {
            CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayList4 = this.LJJII;
            if (copyOnWriteArrayList4 != null && size < copyOnWriteArrayList4.size()) {
                CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayList5 = this.LJJII;
                if (copyOnWriteArrayList5 == null || (c653630Pde = copyOnWriteArrayList5.get(size)) == null) {
                    return;
                }
                if (c653630Pde.LIZIZ() >= j && (copyOnWriteArrayList = this.LJJII) != null) {
                    copyOnWriteArrayList.remove(c653630Pde);
                }
            }
        }
    }

    public final void LJIIIZ(boolean z) {
        if (z && LJFF()) {
            C652520Pbr.LIZ.getClass();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEarMonitorEnableInner ;; enable == ");
        sb.append(z);
        ALogger.i("SoloKtvRecordManager", StringBuilderCache.release(sb));
        IAudioRecorder iAudioRecorder = this.LJJIII;
        if (iAudioRecorder != null && iAudioRecorder.isHardWareEarMonitorEnable()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setEarMonitorEnableInner ;; isHardWareEarMonitorEnable ;; enable == ");
            sb2.append(z);
            ALogger.i("SoloKtvRecordManager", StringBuilderCache.release(sb2));
            IAudioRecorder iAudioRecorder2 = this.LJJIII;
            if (iAudioRecorder2 != null) {
                iAudioRecorder2.setHardWareEarMonitorOpen(z);
            }
        } else {
            IAudioRecorder iAudioRecorder3 = this.LJJIII;
            if (iAudioRecorder3 != null && iAudioRecorder3.isSoftWareEarMonitorEnable()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("setEarMonitorEnableInner ;; isSoftWareEarMonitorEnable ;; enable == ");
                sb3.append(z);
                ALogger.i("SoloKtvRecordManager", StringBuilderCache.release(sb3));
                IAudioRecorder iAudioRecorder4 = this.LJJIII;
                if (iAudioRecorder4 != null) {
                    iAudioRecorder4.setSoftWareEarMonitorOpen(z);
                }
            }
        }
        this.LIZLLL.setValue(Boolean.valueOf(z));
    }

    public final void LJIIJJI(long j) {
        Long lValueOf;
        KtvMusic music;
        KtvMusic music2;
        this.LJJ = 0.0d;
        LJIIJ(this.LJIILLIIL);
        LJIIZILJ(this.LJIJJ);
        LJ();
        this.LJJIJ = false;
        this.LJJIJIIJI = -1L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startBGM ;; progress == ");
        sb.append(this.LJIL);
        sb.append(" ;; music_id == ");
        MusicPanel musicPanelLIZLLL = LIZLLL();
        String strLJIJJ = null;
        if (musicPanelLIZLLL != null && (music2 = musicPanelLIZLLL.getMusic()) != null) {
            lValueOf = Long.valueOf(music2.LJIILIIL());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" ;; music_name == ");
        MusicPanel musicPanelLIZLLL2 = LIZLLL();
        if (musicPanelLIZLLL2 != null && (music = musicPanelLIZLLL2.getMusic()) != null) {
            strLJIJJ = music.LJIJJ();
        }
        sb.append(strLJIJJ);
        ALogger.i("solo_ktv_download_opt_tag", StringBuilderCache.release(sb));
        this.LJIILL = j;
        IAudioRecorder iAudioRecorder = this.LJJIII;
        if (iAudioRecorder != null) {
            iAudioRecorder.startBGM(j);
        }
        IAudioRecorder iAudioRecorder2 = this.LJJIII;
        if (iAudioRecorder2 != null) {
            iAudioRecorder2.seekMidiTo(j);
        }
    }

    public final void LJIJ(int i) {
        IAudioRecorder iAudioRecorder;
        PluginProperty<Integer> pluginProperty = C0C07.LJJLIIIJJI;
        Integer numValueOf = Integer.valueOf(i);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        this.LJIJJLI = i;
        if (this.LIZJ) {
            IAudioRecorder iAudioRecorder2 = this.LJJIII;
            if (iAudioRecorder2 != null && iAudioRecorder2.isHardWareEarMonitorEnable()) {
                IAudioRecorder iAudioRecorder3 = this.LJJIII;
                if (iAudioRecorder3 != null) {
                    iAudioRecorder3.updateHardWareEarMonitorVolume(i);
                }
            } else {
                IAudioRecorder iAudioRecorder4 = this.LJJIII;
                if (iAudioRecorder4 != null && iAudioRecorder4.isSoftWareEarMonitorEnable() && (iAudioRecorder = this.LJJIII) != null) {
                    iAudioRecorder.updateSoftWareEarMonitorVolume(i);
                }
            }
        }
        this.LJJIIJ.LIZ.LIZIZ().LJJ(i / 100.0f);
    }

    public final void LIZJ(long j) {
        Long lValueOf;
        KtvMusic music;
        KtvMusic music2;
        this.LJIILL = j;
        this.LJJ = 0.0d;
        LJIIJ(this.LJIILLIIL);
        LJIIZILJ(this.LJIJJ);
        LJ();
        this.LJJIJ = false;
        this.LJJIJIIJI = -1L;
        C653560PdX c653560PdX = C653560PdX.LIZ;
        MusicPanel musicPanelLIZLLL = LIZLLL();
        c653560PdX.getClass();
        boolean zLIZIZ = C653560PdX.LIZIZ(musicPanelLIZLLL, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forwardStartBGM ;; enableOrigin == ");
        sb.append(zLIZIZ);
        sb.append(" ;; progress == ");
        sb.append(this.LJIL);
        sb.append(" ;; music_id == ");
        MusicPanel musicPanelLIZLLL2 = LIZLLL();
        String strLJIJJ = null;
        if (musicPanelLIZLLL2 != null && (music2 = musicPanelLIZLLL2.getMusic()) != null) {
            lValueOf = Long.valueOf(music2.LJIILIIL());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" ;; music_name == ");
        MusicPanel musicPanelLIZLLL3 = LIZLLL();
        if (musicPanelLIZLLL3 != null && (music = musicPanelLIZLLL3.getMusic()) != null) {
            strLJIJJ = music.LJIJJ();
        }
        sb.append(strLJIJJ);
        ALogger.i("solo_ktv_download_opt_tag", StringBuilderCache.release(sb));
        if (zLIZIZ) {
            IAudioRecorder iAudioRecorder = this.LJJIII;
            if (iAudioRecorder != null) {
                iAudioRecorder.startFullTrack(j);
            }
        } else {
            IAudioRecorder iAudioRecorder2 = this.LJJIII;
            if (iAudioRecorder2 != null) {
                iAudioRecorder2.startAccompanyTrack(j);
            }
        }
        IAudioRecorder iAudioRecorder3 = this.LJJIII;
        if (iAudioRecorder3 != null) {
            iAudioRecorder3.seekMidiTo(j);
        }
    }

    public final void LJIIL(long j) throws IOException {
        int iIntValue;
        String absolutePath;
        Disposable disposable;
        IAudioRecorder iAudioRecorder;
        C628220Odl c628220OdlLIZ;
        Integer numLIZJ;
        this.LIZLLL.setValue(C0C07.LJIIL.LIZ());
        LJIJI(this.LJIJI);
        LJIIZILJ(this.LJIJJ);
        LJIJ(this.LJIJJLI);
        C628230Odm c628230Odm = this.LJI;
        if (c628230Odm != null && (c628220OdlLIZ = c628230Odm.LIZ()) != null && (numLIZJ = c628220OdlLIZ.LIZJ()) != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > 0 && (iAudioRecorder = this.LJJIII) != null) {
            iAudioRecorder.initHardwareEarMonitor();
        }
        this.LJIIIIZZ = Long.valueOf(j);
        String draftId = this.LJJIIJ.LIZ.LIZ();
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(applicationLIZ);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) == null) {
            absolutePath = "";
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null);
        StringBuilder sb = new StringBuilder(absolutePath);
        String str = File.separator;
        sb.append(str);
        sb.append("soloktv");
        sb.append(str);
        sb.append("draft");
        sb.append(str);
        sb.append(draftId);
        sb.append(str);
        sb.append("record_list");
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        File file = new File(string2);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string2);
        sb2.append(str);
        sb2.append(strReplace$default);
        String strRelease = StringBuilderCache.release(sb2);
        File file2 = new File(strRelease);
        if (file2.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
        file2.createNewFile();
        Pair pair = new Pair(strReplace$default, strRelease);
        this.LJJIFFI = (String) pair.getFirst();
        this.LJJI = (String) pair.getSecond();
        IAudioRecorder iAudioRecorder2 = this.LJJIII;
        if (iAudioRecorder2 != null) {
            iAudioRecorder2.setRecordSaveFile((String) pair.getSecond());
        }
        if (!this.LJIIIZ) {
            if (C668970Q5s.LJJJLL().getEnable() > 0 && C668970Q5s.LJJJLL().getDeviceAlgDelay()) {
                Disposable disposable2 = this.LJIIJ;
                if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJIIJ) != null) {
                    disposable.dispose();
                }
                ((ArrayList) this.LJIIJJI).clear();
                this.LJIIJ = Observable.interval(LJJIJL, TimeUnit.MILLISECONDS).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 343), 152));
            }
            IAudioRecorder iAudioRecorder3 = this.LJJIII;
            if (iAudioRecorder3 != null) {
                iAudioRecorder3.startRecord();
            }
            this.LJIIIZ = true;
        }
    }

    public final void LJII(long j, long j2) throws IOException {
        this.LJIIL = Long.valueOf(this.LJIL);
        this.LJIILIIL = Long.valueOf(j);
        IAudioRecorder iAudioRecorder = this.LJJIII;
        if (iAudioRecorder != null) {
            iAudioRecorder.seekBGMTo(j);
        }
        IAudioRecorder iAudioRecorder2 = this.LJJIII;
        if (iAudioRecorder2 != null) {
            iAudioRecorder2.seekMidiTo(j);
        }
        LJIIL(j2);
    }

    public SoloKtvRecordManager(String audioServerConfig, C653410PdI sourceCompositionModel) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        IAudioRecorderService iAudioRecorderService;
        Intrinsics.checkNotNullParameter(audioServerConfig, "audioServerConfig");
        Intrinsics.checkNotNullParameter(sourceCompositionModel, "sourceCompositionModel");
        this.LIZ = audioServerConfig;
        this.LIZIZ = sourceCompositionModel;
        this.LIZLLL = new MutableLiveData<>();
        Boolean boolLIZ = C0C07.LJIIL.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        boolLIZ.booleanValue();
        this.LJII = new CompositeDisposable();
        this.LJIIJJI = new ArrayList();
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(114));
        C653560PdX c653560PdX = C653560PdX.LIZ;
        MusicPanel musicPanelLIZLLL = LIZLLL();
        c653560PdX.getClass();
        this.LJIILLIIL = C653560PdX.LIZIZ(musicPanelLIZLLL, false);
        this.LJIJ = new MutableLiveData<>(Boolean.valueOf(C653560PdX.LJIIIZ() || C0C07.LJJJLL.LIZ().booleanValue()));
        PluginProperty<Integer> pluginProperty = C0C07.LJJLJ;
        Integer numLIZ = pluginProperty.LIZ();
        if (numLIZ != null && numLIZ.intValue() == -1) {
            iIntValue = C668970Q5s.LJJIJL().getVoiceVolume();
        } else {
            Integer numLIZ2 = pluginProperty.LIZ();
            Intrinsics.checkNotNull(numLIZ2);
            iIntValue = numLIZ2.intValue();
        }
        this.LJIJI = iIntValue;
        PluginProperty<Integer> pluginProperty2 = C0C07.LJL;
        Integer numLIZ3 = pluginProperty2.LIZ();
        if (numLIZ3 != null && numLIZ3.intValue() == -1) {
            iIntValue2 = C668970Q5s.LJJIJL().getMusicVolume();
        } else {
            Integer numLIZ4 = pluginProperty2.LIZ();
            Intrinsics.checkNotNull(numLIZ4);
            iIntValue2 = numLIZ4.intValue();
        }
        this.LJIJJ = iIntValue2;
        PluginProperty<Integer> pluginProperty3 = C0C07.LJJLIIIJJI;
        Integer numLIZ5 = pluginProperty3.LIZ();
        if (numLIZ5 != null && numLIZ5.intValue() == -1) {
            iIntValue3 = C668970Q5s.LJJIJL().getEchoVolume();
        } else {
            Integer numLIZ6 = pluginProperty3.LIZ();
            Intrinsics.checkNotNull(numLIZ6);
            iIntValue3 = numLIZ6.intValue();
        }
        this.LJIJJLI = iIntValue3;
        this.LJJIIJZLJL = new ArrayList();
        this.LJJIJ = true;
        this.LJJIJIIJI = -1L;
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        IAudioRecorder audioRecorder = null;
        if (iHostPlugin != null) {
            iAudioRecorderService = (IAudioRecorderService) iHostPlugin.getOrNull(IAudioRecorderService.class);
        } else {
            iAudioRecorderService = null;
        }
        boolean zBooleanValue = ((Boolean) C668970Q5s.LLLLIIIILLL.getValue(null, C668970Q5s.LIZ[180])).booleanValue();
        if (iAudioRecorderService != null) {
            Application applicationLIZ = C442650HHg.LIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
            audioRecorder = iAudioRecorderService.getAudioRecorder(zBooleanValue, applicationLIZ);
        }
        this.LJJIII = audioRecorder;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C653490PdQ c653490PdQ = new C653490PdQ(StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null), sourceCompositionModel);
        this.LJJIIJ = c653490PdQ;
        C653580PdZ.G.getClass();
        C652510Pbq.LIZ().j = c653490PdQ;
        C652510Pbq.LIZ().n = this;
    }

    @Override // com.ss.bytedance.ies.audiorecord.api.IAudioRecordEventHandler
    public void onHandleEvent(int i, int i2, String str) {
        if (i == 5201) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(this, 248));
        }
    }
}

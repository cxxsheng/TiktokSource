package X;

import android.os.ConditionVariable;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKit;
import com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.runtime.VERuntime;

/* renamed from: X.1ITW, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ITW extends C1770570w4C {
    public static final String LJI = C1ITW.class.getSimpleName();
    public HwAudioKaraokeFeatureKit LJ;
    public final ConditionVariable LJFF = new ConditionVariable();
    public final HwAudioKit LIZLLL = new HwAudioKit(VERuntime.getInstance().getContext(), new IAudioKitCallback() { // from class: X.1ITX
        @Override // com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback
        public final void onResult(int i) {
            if (i != 0) {
                boolean z = false;
                if (i != 2) {
                    if (i == 1000) {
                        C1ITW c1itw = this.LIZ;
                        HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = c1itw.LJ;
                        if (hwAudioKaraokeFeatureKit != null) {
                            int iEnableKaraokeFeature = hwAudioKaraokeFeatureKit.enableKaraokeFeature(true);
                            if (iEnableKaraokeFeature == 1806) {
                                String str = C1ITW.LJI;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Not support karaoke: ");
                                sb.append(iEnableKaraokeFeature);
                                C1765120vvP.LJI(str, StringBuilderCache.release(sb));
                            } else if (iEnableKaraokeFeature == 1805) {
                                String str2 = C1ITW.LJI;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("HeadPhone unplugged : ");
                                sb2.append(iEnableKaraokeFeature);
                                C1765120vvP.LJI(str2, StringBuilderCache.release(sb2));
                            }
                            C1ITW c1itw2 = this.LIZ;
                            if (iEnableKaraokeFeature == 0) {
                                z = true;
                            }
                            c1itw2.LIZJ = z;
                        } else {
                            c1itw.LIZJ = false;
                        }
                        this.LIZ.LJFF.open();
                        return;
                    }
                    return;
                }
                C1ITW c1itw3 = this.LIZ;
                c1itw3.LIZJ = false;
                c1itw3.LJFF.open();
                return;
            }
            this.LIZ.LIZLLL.getSupportedFeatures();
        }
    });

    @Override // X.InterfaceC1770560w4B
    public final int destroy() {
        HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = this.LJ;
        if (hwAudioKaraokeFeatureKit != null) {
            hwAudioKaraokeFeatureKit.destroy();
        }
        this.LIZLLL.destroy();
        return 0;
    }

    @Override // X.InterfaceC1770560w4B
    public final int init() {
        this.LIZLLL.initialize();
        this.LJ = (HwAudioKaraokeFeatureKit) this.LIZLLL.createFeature(HwAudioKit.FeatureType.HWAUDIO_FEATURE_KARAOKE);
        this.LJFF.block(2000L);
        this.LJFF.close();
        return 0;
    }

    @Override // X.C1770570w4C, X.InterfaceC1770560w4B
    public final int LIZ(TransmitHandler transmitHandler) {
        HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit;
        if (this.LIZJ && (hwAudioKaraokeFeatureKit = this.LJ) != null) {
            hwAudioKaraokeFeatureKit.setParameter(HwAudioKaraokeFeatureKit.ParameName.CMD_SET_VOCAL_VOLUME_BASE, 45);
        }
        super.LIZ(transmitHandler);
        return 0;
    }
}

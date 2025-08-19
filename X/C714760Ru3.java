package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ktv.ReverberationData;
import com.ss.android.ugc.aweme.ktv.TuningData;
import com.ss.android.ugc.aweme.tools.ktv.edit.ItemState;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ru3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714760Ru3 implements InterfaceC715410Rv6 {
    public final /* synthetic */ KtvTuningViewModel LIZ;
    public final /* synthetic */ InterfaceC714830RuA LIZIZ;
    public final /* synthetic */ Effect LIZJ;

    @Override // X.InterfaceC715410Rv6
    public final void onLoadFailed() {
        this.LIZIZ.onRefresh();
    }

    @Override // X.InterfaceC715410Rv6
    public final void onLoading() {
        KtvTuningViewModel ktvTuningViewModel = this.LIZ;
        List<C714780Ru5> list = ktvTuningViewModel.e;
        Effect effect = this.LIZJ;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C714780Ru5 c714780Ru5 = (C714780Ru5) it.next();
            Effect effect2 = c714780Ru5.LIZ;
            if (effect2 != null) {
                if (Intrinsics.areEqual(effect2.getEffect_id(), effect.getEffect_id())) {
                    c714780Ru5.LIZ(ItemState.DOWNLOADING);
                } else {
                    C714770Ru4 c714770Ru4 = ktvTuningViewModel.n;
                    if (c714770Ru4.LIZ.LLZZ(new Effect(effect2))) {
                        c714780Ru5.LIZ(ItemState.DOWNLOADED);
                    } else {
                        c714780Ru5.LIZ(ItemState.NOT_DOWNLOAD);
                    }
                }
            }
        }
        this.LIZIZ.onRefresh();
    }

    @Override // X.InterfaceC715410Rv6
    public final void LIZ(Effect effect) {
        Integer numValueOf;
        String path;
        Intrinsics.checkNotNullParameter(effect, "effect");
        KtvTuningViewModel ktvTuningViewModel = this.LIZ;
        ktvTuningViewModel.getClass();
        TuningData tuningDataLJFF = ktvTuningViewModel.c.LJFF();
        if (tuningDataLJFF != null) {
            if (tuningDataLJFF.getReverberation() == null) {
                C0S1H c0s1hBl1 = ktvTuningViewModel.bl1();
                Intrinsics.checkNotNull(c0s1hBl1);
                C715310Ruw.LIZLLL("", c0s1hBl1, new ALambdaS240S0300000_17(ktvTuningViewModel, effect, tuningDataLJFF, 169));
            } else {
                C0S1H c0s1hBl12 = ktvTuningViewModel.bl1();
                Intrinsics.checkNotNull(c0s1hBl12);
                C715310Ruw.LIZLLL("", c0s1hBl12, new ALambdaS240S0300000_17(tuningDataLJFF, ktvTuningViewModel, effect, 170));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change voice reverberation index = ");
            ReverberationData reverberation = tuningDataLJFF.getReverberation();
            String uuid = null;
            if (reverberation != null) {
                numValueOf = Integer.valueOf(reverberation.getIndex());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", path=");
            ReverberationData reverberation2 = tuningDataLJFF.getReverberation();
            if (reverberation2 != null) {
                path = reverberation2.getPath();
            } else {
                path = null;
            }
            sb.append(path);
            sb.append(" uuid=");
            ReverberationData reverberation3 = tuningDataLJFF.getReverberation();
            if (reverberation3 != null) {
                uuid = reverberation3.getUuid();
            }
            sb.append(uuid);
            StringBuilderCache.release(sb);
        }
        ktvTuningViewModel.XO();
        ktvTuningViewModel.c.LJIIIIZZ(effect);
        KtvTuningViewModel ktvTuningViewModel2 = this.LIZ;
        Iterator it = ((ArrayList) ktvTuningViewModel2.e).iterator();
        while (it.hasNext()) {
            C714780Ru5 c714780Ru5 = (C714780Ru5) it.next();
            Effect effect2 = c714780Ru5.LIZ;
            if (effect2 != null) {
                if (Intrinsics.areEqual(effect2.getEffect_id(), effect.getEffect_id())) {
                    c714780Ru5.LIZ(ItemState.SELECTED);
                } else {
                    if (ktvTuningViewModel2.n.LIZ.LLZZ(new Effect(effect2))) {
                        c714780Ru5.LIZ(ItemState.DOWNLOADED);
                    } else {
                        c714780Ru5.LIZ(ItemState.NOT_DOWNLOAD);
                    }
                }
            }
        }
        this.LIZIZ.onRefresh();
    }

    public C714760Ru3(KtvTuningViewModel ktvTuningViewModel, C0S28 c0s28, Effect effect) {
        this.LIZ = ktvTuningViewModel;
        this.LIZIZ = c0s28;
        this.LIZJ = effect;
    }
}

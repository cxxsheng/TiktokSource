package com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback;

import X.C0PAC;
import X.C1621630sBy;
import X.C658280Pl9;
import X.C661240Ppv;
import X.InterfaceC650530PWu;
import X.InterfaceC658490PlU;
import X.InterfaceC661260Ppx;
import Y.AObserverS386S0200000_15;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ConcertTuningVolumeOuterCallback implements InterfaceC658490PlU {
    public final InterfaceC650530PWu LIZ;
    public final C0PAC LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(167));

    @Override // X.InterfaceC658490PlU
    public final void LIZJ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }

    @Override // X.InterfaceC658490PlU
    public final void LIZ(C658280Pl9 tuningVolumeContentArea) {
        MutableLiveData<Boolean> mutableLiveDataLJIILLIIL;
        Intrinsics.checkNotNullParameter(tuningVolumeContentArea, "tuningVolumeContentArea");
        InterfaceC650530PWu interfaceC650530PWu = this.LIZ;
        if (interfaceC650530PWu != null && (mutableLiveDataLJIILLIIL = interfaceC650530PWu.LJIILLIIL()) != null) {
            mutableLiveDataLJIILLIIL.observe(tuningVolumeContentArea, new AObserverS386S0200000_15(tuningVolumeContentArea, this, 0));
        }
        InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ;
        if (interfaceC650530PWu2 != null) {
            interfaceC650530PWu2.LJJJJZ();
        }
    }

    @Override // X.InterfaceC658490PlU
    public final void LIZIZ(C658280Pl9 tuningVolumeContentArea, WeakReference<Context> context) {
        Intrinsics.checkNotNullParameter(tuningVolumeContentArea, "tuningVolumeContentArea");
        Intrinsics.checkNotNullParameter(context, "context");
        tuningVolumeContentArea.setPadding(tuningVolumeContentArea.getPaddingLeft(), tuningVolumeContentArea.getPaddingTop(), tuningVolumeContentArea.getPaddingRight(), UtilityKotlinExtentionsKt.LJIIJ(16));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(tuningVolumeContentArea);
        Context context2 = context.get();
        if (context2 != null) {
            if (((Boolean) this.LIZLLL.getValue()).booleanValue()) {
                tuningVolumeContentArea.LIZ(TuningVolumeType.VOCAL_VOLUME, new C661240Ppv(new InterfaceC661260Ppx() { // from class: X.0PlF
                    @Override // X.InterfaceC661260Ppx
                    public final InterfaceC661230Ppu LIZIZ() {
                        return new C658530PlY();
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final String LIZ() {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e54);
                        this.LIZ.getClass();
                        return strLJJIII;
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final int LIZJ() {
                        return KtvSettingHelper.LIZLLL().LJFF();
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final int LIZLLL() {
                        C0PAC c0pac = this.LIZ.LIZIZ;
                        if (c0pac != null) {
                            return (int) c0pac.LIZJ();
                        }
                        return 50;
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final void onProgressChanged(int i) {
                        C0PAC c0pac = this.LIZ.LIZIZ;
                        if (c0pac != null) {
                            c0pac.LIZLLL(i);
                        }
                    }
                }, context2, false, 28));
            }
            tuningVolumeContentArea.LIZ(TuningVolumeType.EAR_BACK_VOLUME, new C661240Ppv(new InterfaceC661260Ppx() { // from class: X.0PlG
                @Override // X.InterfaceC661260Ppx
                public final String LIZ() {
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119e53);
                }

                @Override // X.InterfaceC661260Ppx
                public final InterfaceC661230Ppu LIZIZ() {
                    return new C658530PlY();
                }

                @Override // X.InterfaceC661260Ppx
                public final int LIZJ() {
                    return KtvSettingHelper.LIZLLL().LIZLLL();
                }

                @Override // X.InterfaceC661260Ppx
                public final int LIZLLL() {
                    C0PAC c0pac = this.LIZ.LIZIZ;
                    if (c0pac != null) {
                        return (int) c0pac.LJ();
                    }
                    return 50;
                }

                @Override // X.InterfaceC661260Ppx
                public final void onProgressChanged(int i) {
                    C0PAC c0pac = this.LIZ.LIZIZ;
                    if (c0pac != null) {
                        c0pac.LJIIIZ(i);
                    }
                }
            }, context2, false, 28));
            if (!this.LIZJ) {
                TuningVolumeType tuningVolumeType = TuningVolumeType.CHORUS_SINGER_VOLUME;
                C661240Ppv c661240Ppv = new C661240Ppv(new InterfaceC661260Ppx() { // from class: X.0PlD
                    @Override // X.InterfaceC661260Ppx
                    public final String LIZ() {
                        return C1621630sBy.LJJIII(R.string.__res_0x7f119e15);
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final InterfaceC661230Ppu LIZIZ() {
                        return new C658530PlY();
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final int LIZJ() {
                        return KtvSettingHelper.LIZLLL().LJ();
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final int LIZLLL() {
                        C0PAC c0pac = this.LIZ.LIZIZ;
                        if (c0pac != null) {
                            return c0pac.LIZ();
                        }
                        return 50;
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final void onProgressChanged(int i) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("other volume change, volume: ");
                        sb.append(i);
                        ALogger.i("ConcertTuningVolumeOuterCallback", StringBuilderCache.release(sb));
                        C0PAC c0pac = this.LIZ.LIZIZ;
                        if (c0pac != null) {
                            c0pac.LJFF(i);
                        }
                    }
                }, context2, false, 28);
                c661240Ppv.setPadding(C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(25.0f));
                tuningVolumeContentArea.LIZ(tuningVolumeType, c661240Ppv);
            }
        }
    }

    public ConcertTuningVolumeOuterCallback(InterfaceC650530PWu interfaceC650530PWu, C0PAC c0pac, boolean z, int i) {
        this.LIZ = interfaceC650530PWu;
        this.LIZIZ = c0pac;
        this.LIZJ = z;
    }
}

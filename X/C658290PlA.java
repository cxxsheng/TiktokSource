package X;

import Y.AObjectS72S0200000_15;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658290PlA implements InterfaceC658490PlU {
    public final InterfaceC650530PWu LIZ;
    public LifecycleOwner LIZIZ;

    public C658290PlA(InterfaceC650530PWu interfaceC650530PWu) {
        this.LIZ = interfaceC650530PWu;
    }

    @Override // X.InterfaceC658490PlU
    public final void LIZJ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZIZ = lifecycleOwner;
    }

    @Override // X.InterfaceC658490PlU
    public final void LIZ(C658280Pl9 tuningVolumeContentArea) {
        MutableLiveData<Boolean> mutableLiveDataLJIILLIIL;
        Intrinsics.checkNotNullParameter(tuningVolumeContentArea, "tuningVolumeContentArea");
        InterfaceC650530PWu interfaceC650530PWu = this.LIZ;
        if (interfaceC650530PWu != null && (mutableLiveDataLJIILLIIL = interfaceC650530PWu.LJIILLIIL()) != null) {
            LifecycleOwner lifecycleOwner = this.LIZIZ;
            if (lifecycleOwner == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                lifecycleOwner = null;
            }
            mutableLiveDataLJIILLIIL.observe(lifecycleOwner, new AObjectS72S0200000_15(tuningVolumeContentArea, this, 6));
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(tuningVolumeContentArea);
        Context context2 = context.get();
        if (context2 != null) {
            tuningVolumeContentArea.LIZ(TuningVolumeType.EAR_BACK_VOLUME, new C661240Ppv(new InterfaceC661260Ppx() { // from class: X.0PlH
                @Override // X.InterfaceC661260Ppx
                public final InterfaceC661230Ppu LIZIZ() {
                    return new C658530PlY();
                }

                @Override // X.InterfaceC661260Ppx
                public final int LIZJ() {
                    InterfaceC650530PWu interfaceC650530PWu = this.LIZ.LIZ;
                    if (interfaceC650530PWu != null) {
                        return interfaceC650530PWu.LJIL();
                    }
                    return 100;
                }

                @Override // X.InterfaceC661260Ppx
                public final int LIZLLL() {
                    InterfaceC650530PWu interfaceC650530PWu = this.LIZ.LIZ;
                    if (interfaceC650530PWu != null) {
                        return (int) interfaceC650530PWu.LJ();
                    }
                    return 50;
                }

                @Override // X.InterfaceC661260Ppx
                public final String LIZ() {
                    InterfaceC650530PWu interfaceC650530PWu = this.LIZ.LIZ;
                    if (interfaceC650530PWu != null && interfaceC650530PWu.isInRealTimeChorus()) {
                        return C1621630sBy.LJJIII(R.string.__res_0x7f119e51);
                    }
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119e34);
                }

                @Override // X.InterfaceC661260Ppx
                public final void onProgressChanged(int i) {
                    InterfaceC650530PWu interfaceC650530PWu = this.LIZ.LIZ;
                    if (interfaceC650530PWu != null) {
                        interfaceC650530PWu.LJIIIZ(i);
                    }
                }
            }, context2, false, 28));
            tuningVolumeContentArea.LIZ(TuningVolumeType.VOCAL_VOLUME, new C661240Ppv(new C658370PlI(this), context2, false, 28));
            InterfaceC650530PWu interfaceC650530PWu = this.LIZ;
            if (interfaceC650530PWu != null && interfaceC650530PWu.LJJIJIL()) {
                tuningVolumeContentArea.LIZ(TuningVolumeType.CHORUS_SINGER_VOLUME, new C661240Ppv(new InterfaceC661260Ppx() { // from class: X.0PlK
                    @Override // X.InterfaceC661260Ppx
                    public final String LIZ() {
                        return C1621630sBy.LJJIII(R.string.__res_0x7f119dbc);
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final InterfaceC661230Ppu LIZIZ() {
                        return new C658530PlY();
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final int LIZJ() {
                        InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.LIZ;
                        if (interfaceC650530PWu2 != null) {
                            return interfaceC650530PWu2.LJJJJIZL();
                        }
                        return CameraPositionSearchWaitTime.DEFAULT;
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final int LIZLLL() {
                        InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.LIZ;
                        if (interfaceC650530PWu2 != null) {
                            return (int) interfaceC650530PWu2.LJJL();
                        }
                        return 50;
                    }

                    @Override // X.InterfaceC661260Ppx
                    public final void onProgressChanged(int i) {
                        InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.LIZ;
                        if (interfaceC650530PWu2 != null) {
                            interfaceC650530PWu2.LJJIJIIJI(i);
                        }
                    }
                }, context2, false, 28));
            }
            tuningVolumeContentArea.LIZ(TuningVolumeType.ACCOMPANIMENT_VOLUME, new C661240Ppv(new InterfaceC661260Ppx() { // from class: X.0PlP
                @Override // X.InterfaceC661260Ppx
                public final InterfaceC661230Ppu LIZIZ() {
                    final C658290PlA c658290PlA = this.LIZ;
                    return new InterfaceC661230Ppu() { // from class: X.0PlX
                        @Override // X.InterfaceC661230Ppu
                        public final boolean LIZ() {
                            boolean z;
                            InterfaceC650530PWu interfaceC650530PWu2 = c658290PlA.LIZ;
                            if (interfaceC650530PWu2 != null && interfaceC650530PWu2.LJIIIIZZ(TuningVolumeType.ACCOMPANIMENT_VOLUME)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return !z;
                        }
                    };
                }

                @Override // X.InterfaceC661260Ppx
                public final int LIZJ() {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.LIZ;
                    if (interfaceC650530PWu2 != null) {
                        return interfaceC650530PWu2.LJIJ();
                    }
                    return 100;
                }

                @Override // X.InterfaceC661260Ppx
                public final int LIZLLL() {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.LIZ;
                    if (interfaceC650530PWu2 != null) {
                        return (int) interfaceC650530PWu2.LJJJJ();
                    }
                    return 50;
                }

                @Override // X.InterfaceC661260Ppx
                public final String LIZ() {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.LIZ;
                    if (interfaceC650530PWu2 != null && interfaceC650530PWu2.isInRealTimeChorus()) {
                        return C1621630sBy.LJJIII(R.string.__res_0x7f119dbb);
                    }
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119e78);
                }

                @Override // X.InterfaceC661260Ppx
                public final void onProgressChanged(int i) {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.LIZ;
                    if (interfaceC650530PWu2 != null) {
                        interfaceC650530PWu2.LJJJJL(i);
                    }
                }
            }, context2, false, 28));
            InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ;
            if (interfaceC650530PWu2 != null && interfaceC650530PWu2.isInRealTimeChorus()) {
                return;
            }
            tuningVolumeContentArea.LIZ(TuningVolumeType.TONE_VOLUME, new C658560Plb(new InterfaceC658570Plc() { // from class: X.0PlS
                @Override // X.InterfaceC658570Plc
                public final int LIZ() {
                    InterfaceC650530PWu interfaceC650530PWu3 = this.LIZ.LIZ;
                    if (interfaceC650530PWu3 != null) {
                        return interfaceC650530PWu3.LJJJ();
                    }
                    return 0;
                }

                @Override // X.InterfaceC658570Plc
                public final void LIZIZ() {
                    InterfaceC650530PWu interfaceC650530PWu3 = this.LIZ.LIZ;
                    if (interfaceC650530PWu3 != null) {
                        interfaceC650530PWu3.LJJIIJ(1.0d);
                    }
                }

                @Override // X.InterfaceC658570Plc
                public final void LIZJ() {
                    InterfaceC650530PWu interfaceC650530PWu3 = this.LIZ.LIZ;
                    if (interfaceC650530PWu3 != null) {
                        interfaceC650530PWu3.LJJIJ(1.0d);
                    }
                }

                @Override // X.InterfaceC658570Plc
                public final boolean LJIIIIZZ(TuningVolumeType toneVolume) {
                    Intrinsics.checkNotNullParameter(toneVolume, "toneVolume");
                    InterfaceC650530PWu interfaceC650530PWu3 = this.LIZ.LIZ;
                    if (interfaceC650530PWu3 == null || !interfaceC650530PWu3.LJIIIIZZ(toneVolume)) {
                        return false;
                    }
                    return true;
                }
            }, context2, false, 28));
        }
    }
}

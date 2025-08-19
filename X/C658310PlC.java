package X;

import Y.AObjectS72S0200000_15;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PlC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658310PlC implements InterfaceC658490PlU {
    public final InterfaceC650530PWu LIZ;

    public C658310PlC(InterfaceC650530PWu interfaceC650530PWu) {
        this.LIZ = interfaceC650530PWu;
    }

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
            mutableLiveDataLJIILLIIL.observe(tuningVolumeContentArea, new AObjectS72S0200000_15(tuningVolumeContentArea, this, 5));
        }
    }

    @Override // X.InterfaceC658490PlU
    public final void LIZIZ(C658280Pl9 tuningVolumeContentArea, WeakReference<Context> context) {
        Intrinsics.checkNotNullParameter(tuningVolumeContentArea, "tuningVolumeContentArea");
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(tuningVolumeContentArea);
        Context context2 = context.get();
        if (context2 != null) {
            tuningVolumeContentArea.LIZ(TuningVolumeType.EAR_BACK_VOLUME, new C661240Ppv(new InterfaceC661260Ppx() { // from class: X.0PlO
                @Override // X.InterfaceC661260Ppx
                public final int LIZJ() {
                    return 100;
                }

                @Override // X.InterfaceC661260Ppx
                public final String LIZ() {
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119f36);
                }

                @Override // X.InterfaceC661260Ppx
                public final InterfaceC661230Ppu LIZIZ() {
                    return new C658530PlY();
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
                public final void onProgressChanged(int i) {
                    InterfaceC650530PWu interfaceC650530PWu = this.LIZ.LIZ;
                    if (interfaceC650530PWu != null) {
                        interfaceC650530PWu.LJIIIZ(i);
                    }
                }
            }, context2, false, 28));
            tuningVolumeContentArea.LIZ(TuningVolumeType.ACCOMPANIMENT_VOLUME, new C661240Ppv(new InterfaceC661260Ppx() { // from class: X.0PlT
                @Override // X.InterfaceC661260Ppx
                public final int LIZJ() {
                    return 100;
                }

                @Override // X.InterfaceC661260Ppx
                public final String LIZ() {
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119e78);
                }

                @Override // X.InterfaceC661260Ppx
                public final InterfaceC661230Ppu LIZIZ() {
                    final C658310PlC c658310PlC = this.LIZ;
                    return new InterfaceC661230Ppu() { // from class: X.0PlW
                        @Override // X.InterfaceC661230Ppu
                        public final boolean LIZ() {
                            boolean z;
                            InterfaceC650530PWu interfaceC650530PWu = c658310PlC.LIZ;
                            if (interfaceC650530PWu != null && interfaceC650530PWu.LJIIIIZZ(TuningVolumeType.ACCOMPANIMENT_VOLUME)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return !z;
                        }
                    };
                }

                @Override // X.InterfaceC661260Ppx
                public final int LIZLLL() {
                    InterfaceC650530PWu interfaceC650530PWu = this.LIZ.LIZ;
                    if (interfaceC650530PWu != null) {
                        return (int) interfaceC650530PWu.LJJJJ();
                    }
                    return 50;
                }

                @Override // X.InterfaceC661260Ppx
                public final void onProgressChanged(int i) {
                    InterfaceC650530PWu interfaceC650530PWu = this.LIZ.LIZ;
                    if (interfaceC650530PWu != null) {
                        interfaceC650530PWu.LJJJJL(i);
                    }
                }
            }, context2, false, 28));
        }
    }
}

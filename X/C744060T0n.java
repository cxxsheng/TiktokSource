package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SCJediViewModelProviders;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.editSticker.text.EditTextStickerViewModel;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0T0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744060T0n {
    public InterfaceC744180T0z LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public long LJFF;
    public float LJI;
    public float LJII;
    public boolean LJIIIIZZ;
    public int LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public HandlerC285110Azi LJIILJJIL;
    public C744010T0i LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public InterfaceC744190T1a LJIJI;
    public C0T1C LJIJJ;
    public EditTextStickerViewModel LJIJJLI;
    public int LJIIIZ = 2;
    public int LJIIJ = 3000;
    public Runnable LJIILL = new RunnableC744120T0t(this);

    public final boolean LIZIZ() {
        if (this.LJIIIZ == 3) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        boolean z;
        if (this.LJIJJLI == null) {
            FragmentActivity whenDefaultValue = (FragmentActivity) this.LJIILLIIL.getContext();
            C744010T0i c744010T0i = this.LJIILLIIL;
            Intrinsics.checkNotNullParameter(whenDefaultValue, "whenDefaultValue");
            boolean z2 = false;
            if ((whenDefaultValue instanceof SCreationPreventionActivity) && ((SCreationPreventionActivity) whenDefaultValue).Z3()) {
                z = true;
            } else {
                z = false;
            }
            Lazy lazy = SCreationConfig.LIZ;
            if (SCreationConfig.LIZ() && z) {
                z2 = true;
            }
            SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z2);
            if (singleCreativeCallScope.getEnable()) {
                singleCreativeCallScope.getCallResult().setValue(SCJediViewModelProviders.of(whenDefaultValue, c744010T0i));
            }
            if (!singleCreativeCallScope.getEnable()) {
                CallResult callResult = singleCreativeCallScope.getCallResult();
                C1ATG c1atgLIZIZ = C1AO0.LIZIZ(whenDefaultValue);
                Intrinsics.checkNotNullExpressionValue(c1atgLIZIZ, "of(...)");
                callResult.setValue(c1atgLIZIZ);
            }
            Object value = singleCreativeCallScope.getCallResult().getValue();
            if (value != null) {
                this.LJIJJLI = (EditTextStickerViewModel) ((C1ATG) value).LIZ(EditTextStickerViewModel.class);
            } else {
                "single_creation , singleCreationActivityDecoupled call value is null !!!".toString();
                throw new IllegalStateException("single_creation , singleCreationActivityDecoupled call value is null !!!");
            }
        }
        this.LJIJJLI.getClass();
    }

    public final void LIZLLL(boolean z) {
        boolean hasReadTextAudio;
        this.LJIIIIZZ = z;
        Runnable runnable = this.LJIILL;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(this.LJIILLIIL, runnable);
            this.LJIILL = null;
        }
        if (z && this.LJIILJJIL != null && this.LJIILL == null) {
            RunnableC744120T0t runnableC744120T0t = new RunnableC744120T0t(this);
            this.LJIILL = runnableC744120T0t;
            TimonTransmit.android_view_View_postDelayed(this.LJIILLIIL, runnableC744120T0t, this.LJIIJ);
        }
        this.LJIILLIIL.invalidate();
        if (this.LJIILLIIL.getData() != null) {
            hasReadTextAudio = this.LJIILLIIL.getData().getHasReadTextAudio();
        } else {
            hasReadTextAudio = false;
        }
        InterfaceC744190T1a interfaceC744190T1a = this.LJIJI;
        if (interfaceC744190T1a != null) {
            ((C744090T0q) interfaceC744190T1a).LIZ(z, false, hasReadTextAudio);
        }
    }

    public final boolean LIZJ(float f, float f2) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerView->processDown: x: ");
        sb.append(f);
        sb.append(", y:");
        sb.append(f2);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        this.LJFF = System.currentTimeMillis();
        float f3 = f - this.LJIIJJI;
        float f4 = f2 - this.LJIIL;
        this.LIZLLL = f3;
        this.LJ = f4;
        boolean z = false;
        if (this.LJIJ) {
            this.LJIIIZ = 2;
            this.LJIJ = false;
        }
        if (this.LJIIIZ != 2) {
            LIZ();
        } else {
            boolean zLJIJ = this.LJIILLIIL.LJIJ(f3, f4);
            this.LJIILIIL = zLJIJ;
            if (zLJIJ) {
                this.LJIIIZ = 3;
                this.LJI = f3;
                this.LJII = f4;
                z = true;
                InterfaceC744180T0z interfaceC744180T0z = this.LIZ;
                if (interfaceC744180T0z != null) {
                    interfaceC744180T0z.LJFF(this.LJIILLIIL);
                }
            }
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TextStickerView->processDown: ret: ");
        sb2.append(z);
        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
        return z;
    }
}

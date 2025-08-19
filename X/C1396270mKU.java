package X;

import android.graphics.Matrix;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.NLEBrushOption;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.OpenNewBrush;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396270mKU extends AbstractC730290Se0 {
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public InterfaceC1396350mKc LJIIZILJ;
    public InterfaceC1396320mKZ LJIJ;
    public float LJIJJLI;
    public float LJIL;
    public float LJJ;
    public float LJJI;
    public float LJJIFFI;
    public float LJJII;
    public float LJJIIJ;
    public float LJJIIJZLJL;
    public float LJIILLIIL = 1.0f;
    public boolean LJIJI = true;
    public boolean LJIJJ = true;
    public final Matrix LJJIII = new Matrix();

    @Override // X.InterfaceC730200Sdr
    public final boolean LJIIIIZZ(NLETrack track, NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        return true;
    }

    @Override // X.AbstractC730290Se0, X.InterfaceC730360Se7
    public final float LJJIFFI() {
        return 2.0f;
    }

    @Override // X.InterfaceC730200Sdr
    public final Pair<Float, Float> LJII(NLETrackSlot slot) {
        MutableLiveData<Pair<Float, Float>> mutableLiveData;
        Pair<Float, Float> value;
        Intrinsics.checkNotNullParameter(slot, "slot");
        PreviewPanelViewModel previewPanelViewModel = this.LIZLLL;
        if (previewPanelViewModel == null || (mutableLiveData = previewPanelViewModel.d) == null || (value = mutableLiveData.getValue()) == null) {
            return new Pair<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
        return value;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    @Override // X.AbstractC730290Se0, X.InterfaceC730350Se6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1396270mKU.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.AbstractC730290Se0, X.InterfaceC730350Se6
    public final boolean LJIIL(NLETrack track, NLETrackSlot slot, float f) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (!this.LJIJJ && !this.LJIJI) {
            this.LJJ *= f;
        }
        double d = this.LJJ;
        if (d > 1.2d || d < 0.8d) {
            this.LJIJI = false;
            this.LJIJJ = true;
        }
        if (!this.LJIJJ) {
            return super.LJIIL(track, slot, f);
        }
        this.LJIILLIIL *= f;
        this.LJJII *= f;
        this.LJJIII.reset();
        Matrix matrix = this.LJJIII;
        float f2 = this.LJJII;
        matrix.setScale(f2, f2, this.LJIILJJIL, this.LJIILL);
        float[] fArr = {this.LJJIIJ, this.LJJIIJZLJL};
        float[] fArr2 = new float[2];
        this.LJJIII.mapPoints(fArr2, fArr);
        float f3 = fArr[0] - fArr2[0];
        float f4 = fArr[1] - fArr2[1];
        float f5 = this.LJIILJJIL + f3;
        float f6 = this.LJIILL + f4;
        this.LJJI = f5;
        this.LJJIFFI = f6;
        C1096410eWq c1096410eWq = C1096410eWq.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMaterialScale: deltaX = ");
        sb.append(f3);
        sb.append(", deltaY  = ");
        sb.append(f4);
        sb.append(' ');
        c1096410eWq.LIZ(StringBuilderCache.release(sb));
        InterfaceC1396320mKZ interfaceC1396320mKZ = this.LJIJ;
        if (interfaceC1396320mKZ != null) {
            float f7 = 2;
            interfaceC1396320mKZ.LJIIJ(this.LJIILLIIL, f5 / f7, f6 / f7);
        }
        return super.LJIIL(track, slot, f);
    }

    @Override // X.AbstractC730290Se0, X.InterfaceC730350Se6
    public final boolean LJJI(NLETrack track, NLETrackSlot slot, int i, float f, float f2, float f3, float f4) {
        InterfaceC1396320mKZ interfaceC1396320mKZ;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        float f5 = this.LJIIIIZZ + f3;
        this.LJIIIIZZ = f5;
        float f6 = this.LJIIIZ + f4;
        this.LJIIIZ = f6;
        float f7 = this.LJIILLIIL;
        float f8 = 2;
        this.LJIIJ = (f5 / f7) / f8;
        this.LJIIJJI = (f6 / f7) / f8;
        if (this.LJIILIIL) {
            if (i < 2) {
                return super.LJJI(track, slot, i, f, f2, f3, f4);
            }
            if (!this.LJIJI && !this.LJIJJ) {
                this.LJIJJLI += f3;
                this.LJIL += f4;
            }
            if (Math.abs(this.LJIJJLI) > 0.1d || Math.abs(this.LJIL) > 0.1d) {
                this.LJIJI = true;
                this.LJIJJ = false;
            }
            if (!this.LJIJI) {
                return super.LJJI(track, slot, i, f, f2, f3, f4);
            }
            this.LJIILJJIL += f3;
            this.LJIILL += f4;
            C1096410eWq c1096410eWq = C1096410eWq.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMaterialMove multiPointX: ");
            sb.append(this.LJIILJJIL);
            sb.append(" multiPointY: ");
            sb.append(this.LJIILL);
            sb.append(' ');
            c1096410eWq.LIZ(StringBuilderCache.release(sb));
            InterfaceC1396320mKZ interfaceC1396320mKZ2 = this.LJIJ;
            if (interfaceC1396320mKZ2 != null) {
                interfaceC1396320mKZ2.LJIIJ(this.LJIILLIIL, this.LJIILJJIL / f8, this.LJIILL / f8);
            }
            return super.LJJI(track, slot, i, f, f2, f3, f4);
        }
        if (!this.LJIIL && !OpenNewBrush.LIZ() && (interfaceC1396320mKZ = this.LJIJ) != null) {
            interfaceC1396320mKZ.LJJ(this.LJIIIIZZ - f3, this.LJIIIZ - f4, NLEBrushOption.BrushTouchDown);
        }
        InterfaceC1396320mKZ interfaceC1396320mKZ3 = this.LJIJ;
        if (interfaceC1396320mKZ3 != null) {
            interfaceC1396320mKZ3.LJJ(this.LJIIIIZZ, this.LJIIIZ, NLEBrushOption.BrushTouchPan);
        }
        InterfaceC1396320mKZ interfaceC1396320mKZ4 = this.LJIJ;
        if (interfaceC1396320mKZ4 != null) {
            interfaceC1396320mKZ4.LJIIIZ(this.LJIIJ, this.LJIIJJI, NLEBrushOption.BrushTouchPan, 1.0f);
        }
        this.LJIIL = true;
        return true;
    }
}

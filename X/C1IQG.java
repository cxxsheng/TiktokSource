package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.editor.helper.CanvasAdsorptionState;
import com.ss.ugc.android.editor.preview.editor.helper.RotationAdsorptionState;
import com.ss.ugc.android.editor.preview.editor.helper.TransAdsorptionState;
import com.ss.ugc.android.editor.preview.editor.paint.CanvasBorderLinePaint;
import com.ss.ugc.android.editor.preview.editor.paint.CanvasCenterLinePaint;
import com.ss.ugc.android.editor.preview.editor.paint.MaterialRectPaint;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* renamed from: X.1IQG, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IQG implements InterfaceC730320Se3 {
    public C1IQI LIZ;
    public final CanvasBorderLinePaint LIZIZ;
    public final CanvasCenterLinePaint LIZJ;
    public final MaterialRectPaint LIZLLL;
    public final C1IQJ LJ;
    public final C1IQK LJFF;
    public final C1IQH LJI;
    public boolean LJII;
    public FrameLayout LJIIIIZZ;
    public InterfaceC730200Sdr LJIIIZ;
    public PreviewPanelViewModel LJIIJ;
    public Pair<Long, Long> LJIIJJI;
    public C730210Sds LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;

    @Override // X.InterfaceC730320Se3
    public final void LIZIZ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
    }

    @Override // X.InterfaceC730350Se6
    public boolean onInterceptTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    @Override // X.InterfaceC730320Se3
    public final void LIZJ() {
        this.LJIILIIL = false;
        this.LJIIJJI = null;
        this.LJIIL = null;
        PreviewPanelViewModel previewPanelViewModel = this.LJIIJ;
        if (previewPanelViewModel != null) {
            previewPanelViewModel.g.setValue(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC730320Se3
    public final void LJJII(InterfaceC730200Sdr material) {
        Intrinsics.checkNotNullParameter(material, "material");
        this.LJII = false;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIILIIL = false;
        this.LJIIJJI = null;
        this.LJIIL = null;
        PreviewPanelViewModel previewPanelViewModel = this.LJIIJ;
        if (previewPanelViewModel != null) {
            previewPanelViewModel.g.setValue(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC730320Se3
    public final void LIZLLL(long j) {
        boolean z;
        MutableLiveData<Long> mutableLiveData;
        Long value;
        Pair<Long, Long> pair = this.LJIIJJI;
        if (pair != null) {
            LongRange longRange = new LongRange(pair.getFirst().longValue(), pair.getSecond().longValue());
            PreviewPanelViewModel previewPanelViewModel = this.LJIIJ;
            if (previewPanelViewModel != null && (mutableLiveData = previewPanelViewModel.b) != null && (value = mutableLiveData.getValue()) != null && longRange.contains(value.longValue())) {
                z = true;
            } else {
                z = false;
            }
            if (z != this.LJIILIIL) {
                this.LJIILIIL = z;
                PreviewPanelViewModel previewPanelViewModel2 = this.LJIIJ;
                if (previewPanelViewModel2 != null) {
                    previewPanelViewModel2.g.setValue(Unit.INSTANCE);
                }
            }
        }
    }

    public C1IQG(C1IQI config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        CanvasBorderLinePaint canvasBorderLinePaint = new CanvasBorderLinePaint();
        this.LIZIZ = canvasBorderLinePaint;
        CanvasCenterLinePaint canvasCenterLinePaint = new CanvasCenterLinePaint();
        this.LIZJ = canvasCenterLinePaint;
        MaterialRectPaint materialRectPaint = new MaterialRectPaint();
        this.LIZLLL = materialRectPaint;
        C1IQJ c1iqj = new C1IQJ();
        this.LJ = c1iqj;
        C1IQK c1iqk = new C1IQK();
        this.LJFF = c1iqk;
        C1IQH c1iqh = new C1IQH();
        this.LJI = c1iqh;
        C1IQI config2 = this.LIZ;
        Intrinsics.checkNotNullParameter(config2, "config");
        this.LIZ = config2;
        c1iqj.LIZIZ = config2.LIZ;
        c1iqk.LIZIZ = config2.LIZIZ;
        c1iqh.LIZ = config2.LIZJ;
        canvasBorderLinePaint.LIZ().setColor(config2.LJIIIZ);
        canvasBorderLinePaint.LIZ().setStrokeWidth(config2.LJIIJ);
        canvasCenterLinePaint.LIZ().setColor(config2.LJI);
        canvasCenterLinePaint.LIZ().setStrokeWidth(config2.LJII);
        canvasCenterLinePaint.LIZIZ = config2.LJIIIIZZ;
        materialRectPaint.LIZ = config2.LIZLLL;
        ((Paint) materialRectPaint.LIZJ.getValue()).setColor(config2.LJ);
        float f = config2.LJFF;
        if (f >= 0.0f) {
            materialRectPaint.LIZIZ = f;
            ((Paint) materialRectPaint.LIZJ.getValue()).setStrokeWidth(f);
        }
    }

    @Override // X.InterfaceC730320Se3
    public final void LIZ(Canvas canvas) {
        PreviewPanelViewModel previewPanelViewModel;
        Pair<Float, Float> pairCl1;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = 0.0f;
        if (this.LJII && this.LJIILIIL) {
            if (!this.LJIILJJIL) {
                FrameLayout frameLayout = this.LJIIIIZZ;
                if (frameLayout != null && (previewPanelViewModel = this.LJIIJ) != null && (pairCl1 = previewPanelViewModel.cl1(frameLayout)) != null) {
                    CanvasCenterLinePaint canvasCenterLinePaint = this.LIZJ;
                    TransAdsorptionState transState = this.LJ.LIZ;
                    canvasCenterLinePaint.getClass();
                    Intrinsics.checkNotNullParameter(transState, "transState");
                    TransAdsorptionState transAdsorptionState = TransAdsorptionState.ALL;
                    if (transState == transAdsorptionState || transState == TransAdsorptionState.f14142X) {
                        float measuredWidth = frameLayout.getMeasuredWidth() / 2.0f;
                        canvas.drawLine(measuredWidth, 0.0f, measuredWidth, canvasCenterLinePaint.LIZIZ, canvasCenterLinePaint.LIZ());
                        float measuredHeight = frameLayout.getMeasuredHeight();
                        canvas.drawLine(measuredWidth, measuredHeight - canvasCenterLinePaint.LIZIZ, measuredWidth, measuredHeight, canvasCenterLinePaint.LIZ());
                    }
                    if (transState == transAdsorptionState || transState == TransAdsorptionState.f14143Y) {
                        float measuredHeight2 = frameLayout.getMeasuredHeight() / 2.0f;
                        f = 0.0f;
                        canvas.drawLine(0.0f, measuredHeight2, canvasCenterLinePaint.LIZIZ, measuredHeight2, canvasCenterLinePaint.LIZ());
                        float measuredWidth2 = frameLayout.getMeasuredWidth();
                        canvas.drawLine(measuredWidth2 - canvasCenterLinePaint.LIZIZ, measuredHeight2, measuredWidth2, measuredHeight2, canvasCenterLinePaint.LIZ());
                    }
                    CanvasBorderLinePaint canvasBorderLinePaint = this.LIZIZ;
                    float fFloatValue = pairCl1.getFirst().floatValue();
                    float fFloatValue2 = pairCl1.getSecond().floatValue();
                    if ((this.LJI.LIZIZ & CanvasAdsorptionState.TO_LEFT.getValue()) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ((this.LJI.LIZIZ & CanvasAdsorptionState.TO_RIGHT.getValue()) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((this.LJI.LIZIZ & CanvasAdsorptionState.TO_TOP.getValue()) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((this.LJI.LIZIZ & CanvasAdsorptionState.TO_BOTTOM.getValue()) != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    canvasBorderLinePaint.getClass();
                    if (z || z2 || z3 || z4) {
                        float f2 = 2;
                        float measuredWidth3 = (frameLayout.getMeasuredWidth() - fFloatValue) / f2;
                        float f3 = measuredWidth3 + fFloatValue;
                        float measuredHeight3 = (frameLayout.getMeasuredHeight() - fFloatValue2) / f2;
                        float f4 = measuredHeight3 + fFloatValue2;
                        if (z) {
                            canvas.drawLine(measuredWidth3, measuredHeight3, measuredWidth3, f4, canvasBorderLinePaint.LIZ());
                        }
                        if (z2) {
                            canvas.drawLine(f3, measuredHeight3, f3, f4, canvasBorderLinePaint.LIZ());
                        }
                        if (z3) {
                            canvas.drawLine(measuredWidth3, measuredHeight3, f3, measuredHeight3, canvasBorderLinePaint.LIZ());
                        }
                        if (z4) {
                            canvas.drawLine(measuredWidth3, f4, f3, f4, canvasBorderLinePaint.LIZ());
                        }
                    }
                } else {
                    return;
                }
            }
            MaterialRectPaint materialRectPaint = this.LIZLLL;
            C730210Sds c730210Sds = this.LJIIL;
            materialRectPaint.getClass();
            if (materialRectPaint.LIZ && c730210Sds != null) {
                canvas.save();
                canvas.rotate(c730210Sds.LJ, c730210Sds.LIZJ, c730210Sds.LIZLLL);
                float fLIZJ = (c730210Sds.LIZJ - (c730210Sds.LIZ / 2.0f)) - (C0SOF.LIZJ() * 1.0f);
                float fLIZJ2 = (c730210Sds.LIZLLL - (c730210Sds.LIZIZ / 2.0f)) - (C0SOF.LIZJ() * 1.0f);
                float fLIZJ3 = c730210Sds.LIZJ + (c730210Sds.LIZ / 2.0f) + (C0SOF.LIZJ() * 1.0f);
                float fLIZJ4 = c730210Sds.LIZLLL + (c730210Sds.LIZIZ / 2.0f) + (C0SOF.LIZJ() * 1.0f);
                float f5 = materialRectPaint.LIZIZ;
                canvas.drawRoundRect(new RectF(fLIZJ + f5, fLIZJ2 + f5, fLIZJ3 - f5, fLIZJ4 - f5), f, f, (Paint) materialRectPaint.LIZJ.getValue());
                canvas.restore();
                return;
            }
            return;
        }
        Paint paint = new Paint();
        paint.setColor(0);
        canvas.drawPoint(0.0f, 0.0f, paint);
    }

    @Override // X.InterfaceC730350Se6
    public final boolean LJIIJJI(NLETrack track, NLETrackSlot slot, MotionEvent e) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // X.InterfaceC730350Se6
    public final boolean LJIJI(NLETrack track, NLETrackSlot slot, MotionEvent e) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // X.InterfaceC730350Se6
    public boolean LJIIL(NLETrack track, NLETrackSlot slot, float f) {
        PreviewPanelViewModel previewPanelViewModel;
        Pair<Float, Float> pairCl1;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.LJIILJJIL = false;
        FrameLayout frameLayout = this.LJIIIIZZ;
        if (frameLayout != null && (previewPanelViewModel = this.LJIIJ) != null && (pairCl1 = previewPanelViewModel.cl1(frameLayout)) != null) {
            PreviewPanelViewModel previewPanelViewModel2 = this.LJIIJ;
            if (previewPanelViewModel2 != null) {
                C1IQI c1iqi = this.LIZ;
                previewPanelViewModel2.gl1(slot, f, c1iqi.LJIIJJI, c1iqi.LJIIL, c1iqi.LJIILIIL);
            }
            C730210Sds c730210Sds = this.LJIIL;
            if (c730210Sds != null) {
                this.LJI.LIZ(frameLayout, pairCl1.getFirst().floatValue(), pairCl1.getSecond().floatValue(), c730210Sds);
            }
        }
        return true;
    }

    @Override // X.InterfaceC730350Se6
    public boolean LJIJJ(NLETrack track, NLETrackSlot slot, int i) {
        FrameLayout frameLayout;
        int i2;
        int i3 = i;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.LJIILJJIL = false;
        if (i3 == 0 || (frameLayout = this.LJIIIIZZ) == null) {
            return true;
        }
        C1IQK c1iqk = this.LJFF;
        int iLJIIIZ = (int) slot.LJIIIZ();
        c1iqk.getClass();
        if (c1iqk.LIZIZ) {
            int i4 = iLJIIIZ + i3;
            int i5 = c1iqk.LIZJ;
            if (i5 != 0) {
                i4 += i5;
            }
            RotationAdsorptionState rotationAdsorptionState = c1iqk.LIZ;
            int i6 = i4 % 90;
            if (Math.abs(i6) < 2) {
                c1iqk.LIZJ += i3;
                c1iqk.LIZ = RotationAdsorptionState.ADSORBED;
                i4 = (i4 / 90) * 90;
            } else if (Math.abs(i6) > 88) {
                c1iqk.LIZJ += i3;
                c1iqk.LIZ = RotationAdsorptionState.ADSORBED;
                int i7 = i4 / 90;
                if (i4 < 0) {
                    i2 = -1;
                } else {
                    i2 = 1;
                }
                i4 = (i7 + i2) * 90;
            } else {
                c1iqk.LIZJ = 0;
                c1iqk.LIZ = RotationAdsorptionState.NONE;
            }
            if (rotationAdsorptionState != c1iqk.LIZ) {
                frameLayout.invalidate();
            }
            if (rotationAdsorptionState.getValue() < c1iqk.LIZ.getValue()) {
                C714400RtT.LIZIZ(frameLayout);
            }
            i3 = i4 - iLJIIIZ;
            if (i3 == 0) {
                return true;
            }
        }
        PreviewPanelViewModel previewPanelViewModel = this.LJIIJ;
        if (previewPanelViewModel != null) {
            C1IQI c1iqi = this.LIZ;
            previewPanelViewModel.fl1(slot, i3, c1iqi.LJIIJJI, c1iqi.LJIIL, c1iqi.LJIILIIL);
        }
        return true;
    }

    @Override // X.InterfaceC730320Se3
    public final void LJIL(NLETrack track, NLETrackSlot slot, C730210Sds materialRect, int i) {
        MutableLiveData<Long> mutableLiveData;
        Long value;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(materialRect, "materialRect");
        boolean z = true;
        if (i == 1) {
            return;
        }
        Pair<Long, Long> pair = new Pair<>(Long.valueOf(slot.LJ()), Long.valueOf(slot.LIZLLL()));
        LongRange longRange = new LongRange(pair.getFirst().longValue(), pair.getSecond().longValue());
        PreviewPanelViewModel previewPanelViewModel = this.LJIIJ;
        if (previewPanelViewModel == null || (mutableLiveData = previewPanelViewModel.b) == null || (value = mutableLiveData.getValue()) == null || !longRange.contains(value.longValue())) {
            z = false;
        }
        this.LJIIJJI = pair;
        if (!Intrinsics.areEqual(this.LJIIL, materialRect) || this.LJIILIIL != z) {
            this.LJIIL = materialRect;
            this.LJIILIIL = z;
            PreviewPanelViewModel previewPanelViewModel2 = this.LJIIJ;
            if (previewPanelViewModel2 != null) {
                previewPanelViewModel2.g.setValue(Unit.INSTANCE);
            }
        }
    }

    @Override // X.InterfaceC730320Se3
    public final void LJ(Fragment fragment, FragmentActivity activity, FrameLayout viewParent, InterfaceC730200Sdr material, PreviewPanelViewModel previewPanelViewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(material, "material");
        if (previewPanelViewModel == null) {
            if (fragment != null) {
                previewPanelViewModel = (PreviewPanelViewModel) ViewModelProviders.of(fragment).get(PreviewPanelViewModel.class);
            } else {
                previewPanelViewModel = (PreviewPanelViewModel) ViewModelProviders.of(activity).get(PreviewPanelViewModel.class);
            }
        }
        this.LJIIJ = previewPanelViewModel;
        this.LJII = true;
        this.LJIIIIZZ = viewParent;
        this.LJIIIZ = material;
    }

    @Override // X.InterfaceC730350Se6
    public final boolean LJIILLIIL(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LJIILJJIL = true;
        C1IQJ c1iqj = this.LJ;
        c1iqj.getClass();
        c1iqj.LIZ = TransAdsorptionState.NONE;
        C1IQK c1iqk = this.LJFF;
        c1iqk.getClass();
        c1iqk.LIZ = RotationAdsorptionState.NONE;
        c1iqk.LIZJ = 0;
        C1IQH c1iqh = this.LJI;
        c1iqh.LIZLLL = false;
        c1iqh.LIZIZ = 0;
        PreviewPanelViewModel previewPanelViewModel = this.LJIIJ;
        if (previewPanelViewModel != null) {
            previewPanelViewModel.al1();
        }
        PreviewPanelViewModel previewPanelViewModel2 = this.LJIIJ;
        if (previewPanelViewModel2 != null) {
            previewPanelViewModel2.g.setValue(Unit.INSTANCE);
        }
        return true;
    }

    @Override // X.InterfaceC730350Se6
    public final boolean LJJI(NLETrack track, NLETrackSlot slot, int i, float f, float f2, float f3, float f4) {
        PreviewPanelViewModel previewPanelViewModel;
        Pair<Float, Float> pairCl1;
        boolean z;
        TransAdsorptionState transAdsorptionState;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        boolean z2 = false;
        if (i > 1) {
            return false;
        }
        this.LJIILJJIL = false;
        FrameLayout frameLayout = this.LJIIIIZZ;
        if (frameLayout != null && (previewPanelViewModel = this.LJIIJ) != null && (pairCl1 = previewPanelViewModel.cl1(frameLayout)) != null) {
            C1IQJ c1iqj = this.LJ;
            float fFloatValue = pairCl1.getFirst().floatValue();
            float fFloatValue2 = pairCl1.getSecond().floatValue();
            float fLJIIL = slot.LJIIL();
            float fLJIILIIL = slot.LJIILIIL();
            C962040b27 c962040b27 = new C962040b27(f, f2, f3, f4);
            c1iqj.getClass();
            if (c1iqj.LIZIZ) {
                float fAbs = Math.abs(c962040b27.LIZJ + fLJIIL);
                float f5 = C1IQJ.LIZJ;
                if (fAbs <= f5 / fFloatValue) {
                    z = true;
                } else {
                    z = false;
                }
                if (Math.abs(c962040b27.LIZLLL + fLJIILIIL) <= f5 / fFloatValue2) {
                    z2 = true;
                }
                TransAdsorptionState transAdsorptionState2 = c1iqj.LIZ;
                if (z) {
                    if (z2) {
                        float f6 = -fLJIIL;
                        c962040b27.LIZ = fFloatValue * f6;
                        float f7 = -fLJIILIIL;
                        c962040b27.LIZIZ = fFloatValue2 * f7;
                        c962040b27.LIZJ = f6;
                        c962040b27.LIZLLL = f7;
                        transAdsorptionState = TransAdsorptionState.ALL;
                    } else {
                        float f8 = -fLJIIL;
                        c962040b27.LIZ = fFloatValue * f8;
                        c962040b27.LIZJ = f8;
                        transAdsorptionState = TransAdsorptionState.f14142X;
                    }
                } else if (z2) {
                    float f9 = -fLJIILIIL;
                    c962040b27.LIZIZ = fFloatValue2 * f9;
                    c962040b27.LIZLLL = f9;
                    transAdsorptionState = TransAdsorptionState.f14143Y;
                } else {
                    transAdsorptionState = TransAdsorptionState.NONE;
                }
                c1iqj.LIZ = transAdsorptionState;
                if (transAdsorptionState2 != transAdsorptionState) {
                    frameLayout.invalidate();
                }
                if (transAdsorptionState2.compareTo(c1iqj.LIZ) < 0) {
                    C714400RtT.LIZIZ(frameLayout);
                }
            }
            PreviewPanelViewModel previewPanelViewModel2 = this.LJIIJ;
            if (previewPanelViewModel2 != null) {
                float f10 = c962040b27.LIZJ;
                float f11 = c962040b27.LIZLLL;
                C1IQI c1iqi = this.LIZ;
                previewPanelViewModel2.hl1(slot, f10, f11, c1iqi.LJIIJJI, c1iqi.LJIIL, c1iqi.LJIILIIL);
            }
            C730210Sds c730210Sds = this.LJIIL;
            if (c730210Sds != null) {
                this.LJI.LIZ(frameLayout, pairCl1.getFirst().floatValue(), pairCl1.getSecond().floatValue(), c730210Sds);
            }
        }
        return true;
    }
}

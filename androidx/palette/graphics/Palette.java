package androidx.palette.graphics;

import O.O;
import X.C1678490tfg;
import X.InterfaceC1678500tfh;
import X.InterfaceC1678510tfi;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.util.SparseBooleanArray;
import androidx.collection.RenamedArrayMap;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.palette.graphics.Palette;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes28.dex */
public final class Palette {
    public static final C1678490tfg LJFF = new InterfaceC1678500tfh() { // from class: X.0tfg
        @Override // X.InterfaceC1678500tfh
        public final boolean LIZ(float[] fArr) {
            float f = fArr[2];
            if (f < 0.95f && f > 0.05f) {
                float f2 = fArr[0];
                if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    return true;
                }
            }
            return false;
        }
    };
    public final List<Swatch> LIZ;
    public final List<Target> LIZIZ;
    public final Swatch LJ;
    public final SparseBooleanArray LIZLLL = new SparseBooleanArray();
    public final RenamedArrayMap LIZJ = new RenamedArrayMap();

    /* loaded from: classes47.dex */
    public static final class Swatch {
        public final int LIZ;
        public final int LIZIZ;
        public final int LIZJ;
        public final int LIZLLL;
        public final int LJ;
        public boolean LJFF;
        public int LJI;
        public int LJII;
        public float[] LJIIIIZZ;

        public int getPopulation() {
            return this.LJ;
        }

        public int getRgb() {
            return this.LIZLLL;
        }

        public final int hashCode() {
            return (this.LIZLLL * 31) + this.LJ;
        }

        public float[] getHsl() {
            if (this.LJIIIIZZ == null) {
                this.LJIIIIZZ = new float[3];
            }
            ColorUtils.RGBToHSL(this.LIZ, this.LIZIZ, this.LIZJ, this.LJIIIIZZ);
            return this.LJIIIIZZ;
        }

        public final void LIZ() {
            int alphaComponent;
            int alphaComponent2;
            if (!this.LJFF) {
                int iCalculateMinimumAlpha = ColorUtils.calculateMinimumAlpha(-1, this.LIZLLL, 4.5f);
                int iCalculateMinimumAlpha2 = ColorUtils.calculateMinimumAlpha(-1, this.LIZLLL, 3.0f);
                if (iCalculateMinimumAlpha != -1 && iCalculateMinimumAlpha2 != -1) {
                    this.LJII = ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha);
                    this.LJI = ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha2);
                    this.LJFF = true;
                    return;
                }
                int iCalculateMinimumAlpha3 = ColorUtils.calculateMinimumAlpha(ViewCompat.MEASURED_STATE_MASK, this.LIZLLL, 4.5f);
                int iCalculateMinimumAlpha4 = ColorUtils.calculateMinimumAlpha(ViewCompat.MEASURED_STATE_MASK, this.LIZLLL, 3.0f);
                if (iCalculateMinimumAlpha3 != -1 && iCalculateMinimumAlpha4 != -1) {
                    this.LJII = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, iCalculateMinimumAlpha3);
                    this.LJI = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, iCalculateMinimumAlpha4);
                    this.LJFF = true;
                    return;
                }
                if (iCalculateMinimumAlpha != -1) {
                    alphaComponent = ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha);
                } else {
                    alphaComponent = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, iCalculateMinimumAlpha3);
                }
                this.LJII = alphaComponent;
                if (iCalculateMinimumAlpha2 != -1) {
                    alphaComponent2 = ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha2);
                } else {
                    alphaComponent2 = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, iCalculateMinimumAlpha4);
                }
                this.LJI = alphaComponent2;
                this.LJFF = true;
            }
        }

        public final String toString() {
            String simpleName = Swatch.class.getSimpleName();
            String hexString = Integer.toHexString(getRgb());
            String string = Arrays.toString(getHsl());
            Integer numValueOf = Integer.valueOf(this.LJ);
            LIZ();
            String hexString2 = Integer.toHexString(this.LJI);
            LIZ();
            return O.C(simpleName, " [RGB: #", hexString, "] [HSL: ", string, "] [Population: ", numValueOf, "] [Title Text: #", hexString2, "] [Body Text: #", Integer.toHexString(this.LJII), ']');
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Swatch.class != obj.getClass()) {
                return false;
            }
            Swatch swatch = (Swatch) obj;
            if (this.LJ == swatch.LJ && this.LIZLLL == swatch.LIZLLL) {
                return true;
            }
            return false;
        }

        public Swatch(int i, int i2) {
            this.LIZ = Color.red(i);
            this.LIZIZ = Color.green(i);
            this.LIZJ = Color.blue(i);
            this.LIZLLL = i;
            this.LJ = i2;
        }
    }

    public Swatch getDominantSwatch() {
        return this.LJ;
    }

    public Swatch getDarkMutedSwatch() {
        return getSwatchForTarget(Target.LJIIIZ);
    }

    public Swatch getDarkVibrantSwatch() {
        return getSwatchForTarget(Target.LJI);
    }

    public Swatch getLightMutedSwatch() {
        return getSwatchForTarget(Target.LJII);
    }

    public Swatch getLightVibrantSwatch() {
        return getSwatchForTarget(Target.LJ);
    }

    public Swatch getMutedSwatch() {
        return getSwatchForTarget(Target.LJIIIIZZ);
    }

    public List<Swatch> getSwatches() {
        return Collections.unmodifiableList(this.LIZ);
    }

    public Swatch getVibrantSwatch() {
        return getSwatchForTarget(Target.LJFF);
    }

    public static final class Builder {
        public final Bitmap LIZ;
        public final List<Target> LIZIZ;
        public int LIZJ;
        public int LIZLLL;
        public int LJ;
        public final List<InterfaceC1678500tfh> LJFF;
        public Rect LJI;

        public final void LIZIZ() {
            List<Target> list = this.LIZIZ;
            if (list != null) {
                ((ArrayList) list).clear();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00e7  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public androidx.palette.graphics.Palette generate() {
            /*
                Method dump skipped, instructions count: 558
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.palette.graphics.Palette.Builder.generate():androidx.palette.graphics.Palette");
        }

        public Builder maximumColorCount(int i) {
            this.LIZJ = i;
            return this;
        }

        public final void LIZ(Target target) {
            if (!((ArrayList) this.LIZIZ).contains(target)) {
                ((ArrayList) this.LIZIZ).add(target);
            }
        }

        public final void LIZJ(final InterfaceC1678510tfi interfaceC1678510tfi) {
            AsyncTaskHook.executeOnExecutor(new PthreadAsyncTask<Bitmap, Void, Palette>() { // from class: X.0tff
                @Override // android.os.AsyncTask
                public final void onPostExecute(Object obj) {
                    interfaceC1678510tfi.LIZ((Palette) obj);
                }

                @Override // android.os.AsyncTask
                public final Object doInBackground(Object[] objArr) {
                    try {
                        return this.i.generate();
                    } catch (Exception unused) {
                        return null;
                    }
                }
            }, AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR), this.LIZ);
        }

        public Builder(Bitmap bitmap) {
            ArrayList arrayList = new ArrayList();
            this.LIZIZ = arrayList;
            this.LIZJ = 16;
            this.LIZLLL = 12544;
            this.LJ = -1;
            ArrayList arrayList2 = new ArrayList();
            this.LJFF = arrayList2;
            if (bitmap != null && !bitmap.isRecycled()) {
                arrayList2.add(Palette.LJFF);
                this.LIZ = bitmap;
                arrayList.add(Target.LJ);
                arrayList.add(Target.LJFF);
                arrayList.add(Target.LJI);
                arrayList.add(Target.LJII);
                arrayList.add(Target.LJIIIIZZ);
                arrayList.add(Target.LJIIIZ);
                return;
            }
            throw new IllegalArgumentException("Bitmap is not valid");
        }

        public final void LIZLLL(int i, int i2, int i3) {
            if (this.LIZ != null) {
                if (this.LJI == null) {
                    this.LJI = new Rect();
                }
                this.LJI.set(0, 0, this.LIZ.getWidth(), this.LIZ.getHeight());
                if (!this.LJI.intersect(0, i, i2, i3)) {
                    throw new IllegalArgumentException("The given region must intersect with the Bitmap's dimensions.");
                }
            }
        }
    }

    public static Builder from(Bitmap bitmap) {
        return new Builder(bitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Swatch getSwatchForTarget(Target target) {
        return (Swatch) this.LIZJ.get(target);
    }

    public Palette(List<Swatch> list, List<Target> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
        int size = ((ArrayList) list).size();
        int population = Integer.MIN_VALUE;
        Swatch swatch = null;
        for (int i = 0; i < size; i++) {
            Swatch swatch2 = this.LIZ.get(i);
            if (swatch2.getPopulation() > population) {
                population = swatch2.getPopulation();
                swatch = swatch2;
            }
        }
        this.LJ = swatch;
    }
}

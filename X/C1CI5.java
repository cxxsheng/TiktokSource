package X;

import android.graphics.Matrix;
import androidx.collection.RenamedArrayMap;
import java.util.ArrayList;

/* renamed from: X.1CI5, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CI5 extends C1CI4 {
    public final Matrix LIZ;
    public final ArrayList<C1CI4> LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public final Matrix LJIIIZ;
    public final int LJIIJ;
    public String LJIIJJI;

    public String getGroupName() {
        return this.LJIIJJI;
    }

    public Matrix getLocalMatrix() {
        return this.LJIIIZ;
    }

    public float getPivotX() {
        return this.LIZLLL;
    }

    public float getPivotY() {
        return this.LJ;
    }

    public float getRotation() {
        return this.LIZJ;
    }

    public float getScaleX() {
        return this.LJFF;
    }

    public float getScaleY() {
        return this.LJI;
    }

    public float getTranslateX() {
        return this.LJII;
    }

    public float getTranslateY() {
        return this.LJIIIIZZ;
    }

    @Override // X.C1CI4
    public final boolean LIZ() {
        for (int i = 0; i < this.LIZIZ.size(); i++) {
            if (this.LIZIZ.get(i).LIZ()) {
                return true;
            }
        }
        return false;
    }

    public C1CI5() {
        this.LIZ = new Matrix();
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = 0.0f;
        this.LIZLLL = 0.0f;
        this.LJ = 0.0f;
        this.LJFF = 1.0f;
        this.LJI = 1.0f;
        this.LJII = 0.0f;
        this.LJIIIIZZ = 0.0f;
        this.LJIIIZ = new Matrix();
        this.LJIIJJI = null;
    }

    public final void LIZJ() {
        this.LJIIIZ.reset();
        this.LJIIIZ.postTranslate(-this.LIZLLL, -this.LJ);
        this.LJIIIZ.postScale(this.LJFF, this.LJI);
        this.LJIIIZ.postRotate(this.LIZJ, 0.0f, 0.0f);
        this.LJIIIZ.postTranslate(this.LJII + this.LIZLLL, this.LJIIIIZZ + this.LJ);
    }

    public void setPivotX(float f) {
        if (f != this.LIZLLL) {
            this.LIZLLL = f;
            LIZJ();
        }
    }

    public void setPivotY(float f) {
        if (f != this.LJ) {
            this.LJ = f;
            LIZJ();
        }
    }

    public void setRotation(float f) {
        if (f != this.LIZJ) {
            this.LIZJ = f;
            LIZJ();
        }
    }

    public void setScaleX(float f) {
        if (f != this.LJFF) {
            this.LJFF = f;
            LIZJ();
        }
    }

    public void setScaleY(float f) {
        if (f != this.LJI) {
            this.LJI = f;
            LIZJ();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.LJII) {
            this.LJII = f;
            LIZJ();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.LJIIIIZZ) {
            this.LJIIIIZZ = f;
            LIZJ();
        }
    }

    @Override // X.C1CI4
    public final boolean LIZIZ(int[] iArr) {
        boolean zLIZIZ = false;
        for (int i = 0; i < this.LIZIZ.size(); i++) {
            zLIZIZ |= this.LIZIZ.get(i).LIZIZ(iArr);
        }
        return zLIZIZ;
    }

    public C1CI5(C1CI5 c1ci5, RenamedArrayMap<String, Object> renamedArrayMap) {
        C1CI2 c1ci3;
        this.LIZ = new Matrix();
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = 0.0f;
        this.LIZLLL = 0.0f;
        this.LJ = 0.0f;
        this.LJFF = 1.0f;
        this.LJI = 1.0f;
        this.LJII = 0.0f;
        this.LJIIIIZZ = 0.0f;
        Matrix matrix = new Matrix();
        this.LJIIIZ = matrix;
        this.LJIIJJI = null;
        this.LIZJ = c1ci5.LIZJ;
        this.LIZLLL = c1ci5.LIZLLL;
        this.LJ = c1ci5.LJ;
        this.LJFF = c1ci5.LJFF;
        this.LJI = c1ci5.LJI;
        this.LJII = c1ci5.LJII;
        this.LJIIIIZZ = c1ci5.LJIIIIZZ;
        String str = c1ci5.LJIIJJI;
        this.LJIIJJI = str;
        this.LJIIJ = c1ci5.LJIIJ;
        if (str != null) {
            renamedArrayMap.put(str, this);
        }
        matrix.set(c1ci5.LJIIIZ);
        ArrayList<C1CI4> arrayList = c1ci5.LIZIZ;
        for (int i = 0; i < arrayList.size(); i++) {
            C1CI4 c1ci4 = arrayList.get(i);
            if (c1ci4 instanceof C1CI5) {
                this.LIZIZ.add(new C1CI5((C1CI5) c1ci4, renamedArrayMap));
            } else {
                if (c1ci4 instanceof C1CI7) {
                    c1ci3 = new C1CI7((C1CI7) c1ci4);
                } else if (c1ci4 instanceof C1CI3) {
                    c1ci3 = new C1CI3((C1CI3) c1ci4);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.LIZIZ.add(c1ci3);
                String str2 = c1ci3.LIZIZ;
                if (str2 != null) {
                    renamedArrayMap.put(str2, c1ci3);
                }
            }
        }
    }
}

package com.bytedance.android.live.core.gl.model;

import X.C1895440zJb;
import X.C1895450zJc;
import X.C1895470zJe;
import X.C1895490zJg;
import com.bytedance.android.live.core.gl.primitive.Align;
import com.bytedance.android.live.core.gl.primitive.PositionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Rectangle extends Model {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        public final RectangleBuilder builder() {
            return new RectangleBuilder();
        }
    }

    public Rectangle() {
        Align align = Align.CENTER;
        Intrinsics.checkNotNullParameter(align, "align");
        this.LIZ.LIZIZ(C1895440zJb.LIZJ(1.0f, 1.0f, true, align), C1895440zJb.LIZIZ(1.0f, 1.0f, false, false), C1895440zJb.LIZ(false, true), null, new short[]{1, 2, 3, 1, 3, 0});
        this.LIZ.LIZ();
        this.LIZ.LIZLLL();
    }

    public static final class RectangleBuilder {
        public static final /* synthetic */ int LJII = 0;
        public final Align LIZ = Align.CENTER;
        public float LIZIZ = 1.0f;
        public float LIZJ = 1.0f;
        public final float LIZLLL = 1.0f;
        public final float LJ = 1.0f;
        public int LJFF = -1;
        public PositionAdapter LJI;

        public final Rectangle build() {
            Rectangle rectangle = new Rectangle();
            rectangle.LIZ.LIZIZ(C1895440zJb.LIZJ(this.LIZIZ, this.LIZJ, true, this.LIZ), C1895440zJb.LIZIZ(this.LIZLLL, this.LJ, false, false), C1895440zJb.LIZ(false, true), null, new short[]{1, 2, 3, 1, 3, 0});
            rectangle.LIZ.LIZ();
            rectangle.LIZ.LIZLLL();
            if (this.LJFF != -1) {
                rectangle.getModelParams().LIZIZ = this.LJFF;
            }
            Intrinsics.checkNotNullParameter(this.LIZ, "<set-?>");
            C1895450zJc c1895450zJc = rectangle.LIZ;
            C1895470zJe c1895470zJe = c1895450zJc.LIZ;
            if (c1895470zJe != null) {
                c1895470zJe.LJ = null;
            }
            C1895470zJe c1895470zJe2 = c1895450zJc.LIZJ;
            if (c1895470zJe2 != null) {
                c1895470zJe2.LJ = null;
            }
            C1895470zJe c1895470zJe3 = c1895450zJc.LIZIZ;
            if (c1895470zJe3 != null) {
                c1895470zJe3.LJ = null;
            }
            C1895470zJe c1895470zJe4 = c1895450zJc.LIZLLL;
            if (c1895470zJe4 != null) {
                c1895470zJe4.LJ = null;
            }
            C1895490zJg c1895490zJg = c1895450zJc.LJ;
            if (c1895490zJg != null) {
                c1895490zJg.LJ = null;
            }
            return rectangle;
        }

        public final RectangleBuilder setTexture(int i) {
            this.LJFF = i;
            return this;
        }

        public final RectangleBuilder setPositionAdapter(PositionAdapter adapter) {
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            this.LJI = adapter;
            return this;
        }

        public final RectangleBuilder setSize(float f, float f2) {
            PositionAdapter positionAdapter = this.LJI;
            if (positionAdapter != null) {
                f = positionAdapter.convertWidth(f);
            }
            this.LIZIZ = f;
            PositionAdapter positionAdapter2 = this.LJI;
            if (positionAdapter2 != null) {
                f2 = positionAdapter2.convertWidth(f2);
            }
            this.LIZJ = f2;
            return this;
        }
    }
}

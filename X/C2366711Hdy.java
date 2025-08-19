package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.collection.RenamedLongSparseArray;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.TextDelegate;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.value.LottieValueCallback;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1Hdy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366711Hdy extends AbstractC2366621Hdp {
    public AbstractC2367111Hec<Float, Float> LJJ;
    public final List<AbstractC2366621Hdp> LJJI;
    public final RectF LJJIFFI;
    public final RectF LJJII;
    public Boolean LJJIII;
    public Boolean LJJIIJ;

    public final boolean LJIIL() {
        if (this.LJJIIJ == null) {
            for (int size = ((ArrayList) this.LJJI).size() - 1; size >= 0; size--) {
                AbstractC2366621Hdp abstractC2366621Hdp = (AbstractC2366621Hdp) ((ArrayList) this.LJJI).get(size);
                if (abstractC2366621Hdp instanceof C2366591Hdm) {
                    if (abstractC2366621Hdp.LJI()) {
                        this.LJJIIJ = Boolean.TRUE;
                        return true;
                    }
                } else if ((abstractC2366621Hdp instanceof C2366711Hdy) && ((C2366711Hdy) abstractC2366621Hdp).LJIIL()) {
                    this.LJJIIJ = Boolean.TRUE;
                    return true;
                }
            }
            this.LJJIIJ = Boolean.FALSE;
        }
        return this.LJJIIJ.booleanValue();
    }

    @Override // X.AbstractC2366621Hdp
    public final void LJIIJ(float f) {
        super.LJIIJ(f);
        if (C2368421Hgj.LIZJ.LIZ) {
            if (this.LJJ != null) {
                f = ((this.LJJ.LJI().floatValue() * this.LJIILJJIL.LIZIZ.getFrameRate()) - this.LJIILJJIL.LIZIZ.getStartFrame()) / (this.LJIILIIL.getComposition().getDurationFrames() + 0.01f);
            }
            if (this.LJJ == null) {
                Layer layer = this.LJIILJJIL;
                f -= layer.LJIILIIL / layer.LIZIZ.getDurationFrames();
            }
            float f2 = this.LJIILJJIL.LJIIL;
            if (f2 != 0.0f) {
                f /= f2;
            }
            int size = ((ArrayList) this.LJJI).size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((AbstractC2366621Hdp) ((ArrayList) this.LJJI).get(size)).LJIIJ(f);
                } else {
                    return;
                }
            }
        } else {
            if (this.LJJ != null) {
                f = ((long) (this.LJJ.LJI().floatValue() * 1000.0f)) / this.LJIILIIL.getComposition().getDuration();
            }
            Layer layer2 = this.LJIILJJIL;
            float f3 = layer2.LJIIL;
            if (f3 != 0.0f) {
                f /= f3;
            }
            float durationFrames = f - (layer2.LJIILIIL / layer2.LIZIZ.getDurationFrames());
            int size2 = ((ArrayList) this.LJJI).size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    ((AbstractC2366621Hdp) ((ArrayList) this.LJJI).get(size2)).LJIIJ(durationFrames);
                } else {
                    return;
                }
            }
        }
    }

    public final void LJIIJJI(RectF rectF) {
        if (C2368421Hgj.LIZJ.LIZ) {
            int size = ((ArrayList) this.LJJI).size();
            while (true) {
                size--;
                if (size >= 0) {
                    this.LJJIFFI.set(0.0f, 0.0f, 0.0f, 0.0f);
                    ((AbstractC2366621Hdp) ((ArrayList) this.LJJI).get(size)).LJFF(this.LJJIFFI, this.LJIIL);
                    rectF.union(this.LJJIFFI);
                } else {
                    return;
                }
            }
        } else {
            this.LJJIFFI.set(0.0f, 0.0f, 0.0f, 0.0f);
            int size2 = ((ArrayList) this.LJJI).size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    ((AbstractC2366621Hdp) ((ArrayList) this.LJJI).get(size2)).getBounds(this.LJJIFFI, this.LJIIL);
                    if (rectF.isEmpty()) {
                        rectF.set(this.LJJIFFI);
                    } else {
                        rectF.set(Math.min(rectF.left, this.LJJIFFI.left), Math.min(rectF.top, this.LJJIFFI.top), Math.max(rectF.right, this.LJJIFFI.right), Math.max(rectF.bottom, this.LJJIFFI.bottom));
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // X.AbstractC2366621Hdp
    public final void LJFF(RectF rectF, Matrix matrix) {
        super.LJFF(rectF, matrix);
        LJIIJJI(rectF);
    }

    @Override // X.AbstractC2366621Hdp, com.airbnb.lottie.animation.content.DrawingContent
    public final void getBounds(RectF rectF, Matrix matrix) {
        super.getBounds(rectF, matrix);
        LJIIJJI(rectF);
    }

    @Override // X.AbstractC2366621Hdp, X.InterfaceC2366191Hd8
    public final <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
        super.addValueCallback(t2, lottieValueCallback);
        if (t2 == LottieProperty.LJIL) {
            if (lottieValueCallback == null) {
                if (C2368421Hgj.LIZJ.LIZ) {
                    AbstractC2367111Hec<Float, Float> abstractC2367111Hec = this.LJJ;
                    if (abstractC2367111Hec != null) {
                        abstractC2367111Hec.LJIIJ(null);
                        return;
                    }
                    return;
                }
                this.LJJ = null;
                return;
            }
            C2367161Heh c2367161Heh = new C2367161Heh(lottieValueCallback);
            this.LJJ = c2367161Heh;
            if (C2368421Hgj.LIZJ.LIZ) {
                c2367161Heh.LIZ(this);
            }
            LIZ(this.LJJ);
        }
    }

    @Override // X.AbstractC2366621Hdp
    public final void LJ(Canvas canvas, Matrix matrix, int i) {
        L.beginSection("CompositionLayer#draw");
        canvas.save();
        RectF rectF = this.LJJII;
        Layer layer = this.LJIILJJIL;
        rectF.set(0.0f, 0.0f, layer.LJIILJJIL, layer.LJIILL);
        matrix.mapRect(this.LJJII);
        for (int size = ((ArrayList) this.LJJI).size() - 1; size >= 0; size--) {
            if (this.LJJII.isEmpty() || canvas.clipRect(this.LJJII)) {
                ((AbstractC2366621Hdp) ((ArrayList) this.LJJI).get(size)).draw(canvas, matrix, i);
            }
        }
        canvas.restore();
        L.endSection("CompositionLayer#draw");
    }

    @Override // X.AbstractC2366621Hdp
    public final void LJIIIZ(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        for (int i2 = 0; i2 < ((ArrayList) this.LJJI).size(); i2++) {
            ((AbstractC2366621Hdp) ((ArrayList) this.LJJI).get(i2)).resolveKeyPath(keyPath, i, list, keyPath2);
        }
    }

    public C2366711Hdy(final LottieDrawable lottieDrawable, Layer layer, List<Layer> list, LottieComposition lottieComposition) {
        AbstractC2366621Hdp abstractC2366621Hdp;
        AbstractC2366621Hdp c2366711Hdy;
        super(lottieDrawable, layer);
        this.LJJI = new ArrayList();
        this.LJJIFFI = new RectF();
        this.LJJII = new RectF();
        C2366901HeH c2366901HeH = layer.LJIJ;
        if (c2366901HeH != null) {
            AbstractC2367111Hec<Float, Float> abstractC2367111HecLIZ = c2366901HeH.LIZ();
            this.LJJ = abstractC2367111HecLIZ;
            LIZ(abstractC2367111HecLIZ);
            this.LJJ.LIZ(this);
        } else {
            this.LJJ = null;
        }
        RenamedLongSparseArray renamedLongSparseArray = new RenamedLongSparseArray(lottieComposition.getLayers().size());
        int size = list.size() - 1;
        AbstractC2366621Hdp abstractC2366621Hdp2 = null;
        while (true) {
            if (size >= 0) {
                final Layer layer2 = list.get(size);
                switch (C2367671HfW.LIZ[layer2.LJ.ordinal()]) {
                    case 1:
                        c2366711Hdy = new AbstractC2366621Hdp(lottieDrawable, layer2) { // from class: X.1Hdm
                            public final ContentGroup LJJ;

                            @Override // X.AbstractC2366621Hdp
                            public final void LJFF(RectF rectF, Matrix matrix) {
                                super.LJFF(rectF, matrix);
                                this.LJJ.getBounds(rectF, this.LJIIL);
                            }

                            @Override // X.AbstractC2366621Hdp, com.airbnb.lottie.animation.content.DrawingContent
                            public final void getBounds(RectF rectF, Matrix matrix) {
                                super.getBounds(rectF, matrix);
                                this.LJJ.getBounds(rectF, this.LJIIL);
                            }

                            {
                                super(lottieDrawable, layer2);
                                ContentGroup contentGroup = new ContentGroup(lottieDrawable, this, new C2366581Hdl("__container", layer2.LIZ));
                                this.LJJ = contentGroup;
                                contentGroup.setContents(Collections.emptyList(), Collections.emptyList());
                            }

                            @Override // X.AbstractC2366621Hdp
                            public final void LJ(Canvas canvas, Matrix matrix, int i) {
                                this.LJJ.draw(canvas, matrix, i);
                            }

                            @Override // X.AbstractC2366621Hdp
                            public final void LJIIIZ(KeyPath keyPath, int i, List<KeyPath> list2, KeyPath keyPath2) {
                                this.LJJ.resolveKeyPath(keyPath, i, list2, keyPath2);
                            }
                        };
                        break;
                    case 2:
                        c2366711Hdy = new C2366711Hdy(lottieDrawable, layer2, lottieComposition.getPrecomps(layer2.LJI), lottieComposition);
                        break;
                    case 3:
                        c2366711Hdy = new AbstractC2366621Hdp(lottieDrawable, layer2) { // from class: X.1He0
                            public final RectF LJJ = new RectF();
                            public final Paint LJJI;
                            public final float[] LJJIFFI;
                            public final Path LJJII;
                            public final Layer LJJIII;
                            public C2367161Heh LJJIIJ;

                            @Override // X.AbstractC2366621Hdp
                            public final void LJFF(RectF rectF, Matrix matrix) {
                                super.LJFF(rectF, matrix);
                                RectF rectF2 = this.LJJ;
                                Layer layer3 = this.LJJIII;
                                rectF2.set(0.0f, 0.0f, layer3.LJIIIZ, layer3.LJIIJ);
                                this.LJIIL.mapRect(this.LJJ);
                                rectF.set(this.LJJ);
                            }

                            @Override // X.AbstractC2366621Hdp, X.InterfaceC2366191Hd8
                            public final <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
                                super.addValueCallback(t2, lottieValueCallback);
                                if (t2 == LottieProperty.COLOR_FILTER) {
                                    if (lottieValueCallback == null) {
                                        this.LJJIIJ = null;
                                    } else {
                                        this.LJJIIJ = new C2367161Heh(lottieValueCallback);
                                    }
                                }
                            }

                            @Override // X.AbstractC2366621Hdp, com.airbnb.lottie.animation.content.DrawingContent
                            public final void getBounds(RectF rectF, Matrix matrix) {
                                super.getBounds(rectF, matrix);
                                RectF rectF2 = this.LJJ;
                                Layer layer3 = this.LJJIII;
                                rectF2.set(0.0f, 0.0f, layer3.LJIIIZ, layer3.LJIIJ);
                                this.LJIIL.mapRect(this.LJJ);
                                rectF.set(this.LJJ);
                            }

                            {
                                Paint paint = new Paint();
                                this.LJJI = paint;
                                this.LJJIFFI = new float[8];
                                this.LJJII = new Path();
                                this.LJJIII = layer2;
                                paint.setAlpha(0);
                                paint.setStyle(Paint.Style.FILL);
                                paint.setColor(layer2.LJIIJJI);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC2366621Hdp
                            public final void LJ(Canvas canvas, Matrix matrix, int i) {
                                int iAlpha = Color.alpha(this.LJJIII.LJIIJJI);
                                if (iAlpha == 0) {
                                    return;
                                }
                                int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * LJI().intValue()) / 100.0f) * 255.0f);
                                this.LJJI.setAlpha(iIntValue);
                                C2367161Heh c2367161Heh = this.LJJIIJ;
                                if (c2367161Heh != null) {
                                    this.LJJI.setColorFilter((ColorFilter) c2367161Heh.LJI());
                                }
                                if (iIntValue > 0) {
                                    float[] fArr = this.LJJIFFI;
                                    fArr[0] = 0.0f;
                                    fArr[1] = 0.0f;
                                    Layer layer3 = this.LJJIII;
                                    float f = layer3.LJIIIZ;
                                    fArr[2] = f;
                                    fArr[3] = 0.0f;
                                    fArr[4] = f;
                                    float f2 = layer3.LJIIJ;
                                    fArr[5] = f2;
                                    fArr[6] = 0.0f;
                                    fArr[7] = f2;
                                    matrix.mapPoints(fArr);
                                    this.LJJII.reset();
                                    Path path = this.LJJII;
                                    float[] fArr2 = this.LJJIFFI;
                                    path.moveTo(fArr2[0], fArr2[1]);
                                    Path path2 = this.LJJII;
                                    float[] fArr3 = this.LJJIFFI;
                                    path2.lineTo(fArr3[2], fArr3[3]);
                                    Path path3 = this.LJJII;
                                    float[] fArr4 = this.LJJIFFI;
                                    path3.lineTo(fArr4[4], fArr4[5]);
                                    Path path4 = this.LJJII;
                                    float[] fArr5 = this.LJJIFFI;
                                    path4.lineTo(fArr5[6], fArr5[7]);
                                    Path path5 = this.LJJII;
                                    float[] fArr6 = this.LJJIFFI;
                                    path5.lineTo(fArr6[0], fArr6[1]);
                                    this.LJJII.close();
                                    canvas.drawPath(this.LJJII, this.LJJI);
                                }
                            }
                        };
                        break;
                    case 4:
                        c2366711Hdy = new AbstractC2366621Hdp(lottieDrawable, layer2) { // from class: X.1Hf1
                            public final Paint LJJ;
                            public final Rect LJJI = new Rect();
                            public final Rect LJJIFFI = new Rect();
                            public final LottieImageAsset LJJII;
                            public C2367161Heh LJJIII;

                            public final void LJIIJJI(RectF rectF) {
                                int width;
                                int height;
                                Bitmap imageAsset = this.LJIILIIL.getImageAsset(this.LJIILJJIL.LJI);
                                if (imageAsset != null) {
                                    if (C2368421Hgj.LIZJ.LIZ) {
                                        LottieImageAsset lottieImageAsset = this.LJJII;
                                        if (lottieImageAsset != null && lottieImageAsset.bitmapHasBeenOptMemory) {
                                            width = lottieImageAsset.getWidth();
                                        } else {
                                            width = imageAsset.getWidth();
                                        }
                                        float fLIZLLL = width * C2367371Hf2.LIZLLL();
                                        LottieImageAsset lottieImageAsset2 = this.LJJII;
                                        if (lottieImageAsset2 != null && lottieImageAsset2.bitmapHasBeenOptMemory) {
                                            height = lottieImageAsset2.getHeight();
                                        } else {
                                            height = imageAsset.getHeight();
                                        }
                                        rectF.set(0.0f, 0.0f, fLIZLLL, height * C2367371Hf2.LIZLLL());
                                    } else {
                                        rectF.set(rectF.left, rectF.top, Math.min(rectF.right, imageAsset.getWidth()), Math.min(rectF.bottom, imageAsset.getHeight()));
                                    }
                                    this.LJIIL.mapRect(rectF);
                                }
                            }

                            @Override // X.AbstractC2366621Hdp
                            public final void LJFF(RectF rectF, Matrix matrix) {
                                super.LJFF(rectF, matrix);
                                LJIIJJI(rectF);
                            }

                            @Override // X.AbstractC2366621Hdp, com.airbnb.lottie.animation.content.DrawingContent
                            public final void getBounds(RectF rectF, Matrix matrix) {
                                super.getBounds(rectF, matrix);
                                LJIIJJI(rectF);
                            }

                            @Override // X.AbstractC2366621Hdp, X.InterfaceC2366191Hd8
                            public final <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
                                super.addValueCallback(t2, lottieValueCallback);
                                if (t2 == LottieProperty.COLOR_FILTER) {
                                    if (lottieValueCallback == null) {
                                        this.LJJIII = null;
                                    } else {
                                        this.LJJIII = new C2367161Heh(lottieValueCallback);
                                    }
                                }
                            }

                            {
                                C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
                                if (c2368311HgY.LIZ) {
                                    if (c2368311HgY.LJII && C2367691HfY.LIZ) {
                                        this.LJJ = new C2366661Hdt(1);
                                    } else {
                                        this.LJJ = new C2366661Hdt(3);
                                    }
                                } else {
                                    this.LJJ = new Paint(3);
                                }
                                LottieComposition lottieComposition2 = layer2.LIZIZ;
                                if (lottieComposition2 != null && lottieComposition2.getImages() != null) {
                                    this.LJJII = layer2.LIZIZ.getImages().get(layer2.LJI);
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC2366621Hdp
                            public final void LJ(Canvas canvas, Matrix matrix, int i) {
                                int width;
                                int height;
                                Bitmap imageAsset = this.LJIILIIL.getImageAsset(this.LJIILJJIL.LJI);
                                if (imageAsset != null && !imageAsset.isRecycled()) {
                                    float fLIZLLL = C2367371Hf2.LIZLLL();
                                    this.LJJ.setAlpha(i);
                                    C2367161Heh c2367161Heh = this.LJJIII;
                                    if (c2367161Heh != null) {
                                        this.LJJ.setColorFilter((ColorFilter) c2367161Heh.LJI());
                                    }
                                    canvas.save();
                                    canvas.concat(matrix);
                                    this.LJJI.set(0, 0, imageAsset.getWidth(), imageAsset.getHeight());
                                    Rect rect = this.LJJIFFI;
                                    LottieImageAsset lottieImageAsset = this.LJJII;
                                    if (lottieImageAsset != null && lottieImageAsset.bitmapHasBeenOptMemory) {
                                        width = lottieImageAsset.getWidth();
                                    } else {
                                        width = imageAsset.getWidth();
                                    }
                                    int i2 = (int) (width * fLIZLLL);
                                    LottieImageAsset lottieImageAsset2 = this.LJJII;
                                    if (lottieImageAsset2 != null && lottieImageAsset2.bitmapHasBeenOptMemory) {
                                        height = lottieImageAsset2.getHeight();
                                    } else {
                                        height = imageAsset.getHeight();
                                    }
                                    rect.set(0, 0, i2, (int) (height * fLIZLLL));
                                    if (imageAsset.isRecycled()) {
                                        canvas.restore();
                                    } else {
                                        canvas.drawBitmap(imageAsset, this.LJJI, this.LJJIFFI, this.LJJ);
                                        canvas.restore();
                                    }
                                }
                            }
                        };
                        break;
                    case 5:
                        c2366711Hdy = new AbstractC2366621Hdp(lottieDrawable, layer2) { // from class: X.1Hdn
                            @Override // X.AbstractC2366621Hdp
                            public final void LJ(Canvas canvas, Matrix matrix, int i) {
                            }

                            @Override // X.AbstractC2366621Hdp
                            public final void LJFF(RectF rectF, Matrix matrix) {
                                super.LJFF(rectF, matrix);
                                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                            }

                            @Override // X.AbstractC2366621Hdp, com.airbnb.lottie.animation.content.DrawingContent
                            public final void getBounds(RectF rectF, Matrix matrix) {
                                super.getBounds(rectF, matrix);
                                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                        };
                        break;
                    case 6:
                        c2366711Hdy = new AbstractC2366621Hdp(lottieDrawable, layer2) { // from class: X.1Hez
                            public final char[] LJJ;
                            public final RectF LJJI;
                            public final Matrix LJJIFFI;
                            public final C2367501HfF LJJII;
                            public final C2367511HfG LJJIII;
                            public final Map<C2367561HfL, List<ContentGroup>> LJJIIJ;
                            public final C2367491HfE LJJIIJZLJL;
                            public final LottieDrawable LJJIIZ;
                            public final LottieComposition LJJIIZI;
                            public final C2367001HeR LJJIJ;
                            public final C2367001HeR LJJIJIIJI;
                            public final C2366971HeO LJJIJIIJIL;
                            public final C2366971HeO LJJIJIL;

                            public final void LJIILIIL(RectF rectF) {
                                if (C2368421Hgj.LIZJ.LIZ) {
                                    rectF.set(0.0f, 0.0f, this.LJJIIZI.getBounds().width(), this.LJJIIZI.getBounds().height());
                                }
                            }

                            @Override // X.AbstractC2366621Hdp
                            public final void LJFF(RectF rectF, Matrix matrix) {
                                super.LJFF(rectF, matrix);
                                LJIILIIL(rectF);
                            }

                            @Override // X.AbstractC2366621Hdp, com.airbnb.lottie.animation.content.DrawingContent
                            public final void getBounds(RectF rectF, Matrix matrix) {
                                super.getBounds(rectF, matrix);
                                LJIILIIL(rectF);
                            }

                            @Override // X.AbstractC2366621Hdp, X.InterfaceC2366191Hd8
                            public final <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
                                C2366971HeO c2366971HeO;
                                C2366971HeO c2366971HeO2;
                                C2367001HeR c2367001HeR;
                                C2367001HeR c2367001HeR2;
                                super.addValueCallback(t2, lottieValueCallback);
                                if (t2 == LottieProperty.LIZ && (c2367001HeR2 = this.LJJIJ) != null) {
                                    c2367001HeR2.LJIIJ(lottieValueCallback);
                                    return;
                                }
                                if (t2 == LottieProperty.LIZIZ && (c2367001HeR = this.LJJIJIIJI) != null) {
                                    c2367001HeR.LJIIJ(lottieValueCallback);
                                    return;
                                }
                                if (t2 == LottieProperty.LJIIJ && (c2366971HeO2 = this.LJJIJIIJIL) != null) {
                                    c2366971HeO2.LJIIJ(lottieValueCallback);
                                } else {
                                    if (t2 != LottieProperty.LJIIJJI || (c2366971HeO = this.LJJIJIL) == null) {
                                        return;
                                    }
                                    c2366971HeO.LJIIJ(lottieValueCallback);
                                }
                            }

                            /* JADX WARN: Type inference failed for: r0v4, types: [X.1HfF] */
                            /* JADX WARN: Type inference failed for: r0v5, types: [X.1HfG] */
                            {
                                super(lottieDrawable, layer2);
                                this.LJJ = new char[1];
                                this.LJJI = new RectF();
                                this.LJJIFFI = new Matrix();
                                this.LJJII = new Paint() { // from class: X.1HfF
                                    {
                                        setStyle(Paint.Style.FILL);
                                    }
                                };
                                this.LJJIII = new Paint() { // from class: X.1HfG
                                    {
                                        setStyle(Paint.Style.STROKE);
                                    }
                                };
                                this.LJJIIJ = new HashMap();
                                this.LJJIIZ = lottieDrawable;
                                this.LJJIIZI = layer2.LIZIZ;
                                C2367481HfD c2367481HfD = layer2.LJIILLIIL;
                                c2367481HfD.getClass();
                                C2367491HfE c2367491HfE = new C2367491HfE(c2367481HfD.LIZ);
                                this.LJJIIJZLJL = c2367491HfE;
                                c2367491HfE.LIZ(this);
                                LIZ(c2367491HfE);
                                C1HXU c1hxu = layer2.LJIIZILJ;
                                if (c1hxu != null) {
                                    C2367011HeS c2367011HeS = c1hxu.LIZ;
                                    if (c2367011HeS != null) {
                                        AbstractC2367111Hec<?, ?> abstractC2367111HecLIZ2 = c2367011HeS.LIZ();
                                        this.LJJIJ = (C2367001HeR) abstractC2367111HecLIZ2;
                                        abstractC2367111HecLIZ2.LIZ(this);
                                        LIZ(abstractC2367111HecLIZ2);
                                    }
                                    C2367011HeS c2367011HeS2 = c1hxu.LIZIZ;
                                    if (c2367011HeS2 != null) {
                                        AbstractC2367111Hec<?, ?> abstractC2367111HecLIZ3 = c2367011HeS2.LIZ();
                                        this.LJJIJIIJI = (C2367001HeR) abstractC2367111HecLIZ3;
                                        abstractC2367111HecLIZ3.LIZ(this);
                                        LIZ(abstractC2367111HecLIZ3);
                                    }
                                    C2366901HeH c2366901HeH2 = c1hxu.LIZJ;
                                    if (c2366901HeH2 != null) {
                                        AbstractC2367111Hec<?, ?> abstractC2367111HecLIZ4 = c2366901HeH2.LIZ();
                                        this.LJJIJIIJIL = (C2366971HeO) abstractC2367111HecLIZ4;
                                        abstractC2367111HecLIZ4.LIZ(this);
                                        LIZ(abstractC2367111HecLIZ4);
                                    }
                                    C2366901HeH c2366901HeH3 = c1hxu.LIZLLL;
                                    if (c2366901HeH3 != null) {
                                        AbstractC2367111Hec<?, ?> abstractC2367111HecLIZ5 = c2366901HeH3.LIZ();
                                        this.LJJIJIL = (C2366971HeO) abstractC2367111HecLIZ5;
                                        abstractC2367111HecLIZ5.LIZ(this);
                                        LIZ(abstractC2367111HecLIZ5);
                                    }
                                }
                            }

                            public static void LJIIL(Path path, Paint paint, Canvas canvas) {
                                if (paint.getColor() == 0) {
                                    return;
                                }
                                if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
                                    return;
                                }
                                canvas.drawPath(path, paint);
                            }

                            public static void LJIIJJI(char[] cArr, Paint paint, Canvas canvas) {
                                if (paint.getColor() == 0) {
                                    return;
                                }
                                if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
                                    return;
                                }
                                canvas.drawText(cArr, 0, 1, 0.0f, 0.0f, paint);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
                            @Override // X.AbstractC2366621Hdp
                            public final void LJ(Canvas canvas, Matrix matrix, int i) {
                                ArrayList arrayList;
                                canvas.save();
                                if (!this.LJJIIZ.useTextGlyphs()) {
                                    if (C2368421Hgj.LIZJ.LIZ) {
                                        canvas.concat(matrix);
                                    } else {
                                        canvas.setMatrix(matrix);
                                    }
                                }
                                C2367461HfB c2367461HfBLJI = this.LJJIIJZLJL.LJI();
                                C2367611HfQ c2367611HfQ = this.LJJIIZI.getFonts().get(c2367461HfBLJI.LIZIZ);
                                if (c2367611HfQ == null) {
                                    canvas.restore();
                                    return;
                                }
                                C2367001HeR c2367001HeR = this.LJJIJ;
                                if (c2367001HeR != null) {
                                    setColor(c2367001HeR.LJI().intValue());
                                } else {
                                    setColor(c2367461HfBLJI.LJII);
                                }
                                C2367001HeR c2367001HeR2 = this.LJJIJIIJI;
                                if (c2367001HeR2 != null) {
                                    setColor(c2367001HeR2.LJI().intValue());
                                } else {
                                    setColor(c2367461HfBLJI.LJIIIIZZ);
                                }
                                int iIntValue = (LJI().intValue() * 255) / 100;
                                setAlpha(iIntValue);
                                setAlpha(iIntValue);
                                C2366971HeO c2366971HeO = this.LJJIJIIJIL;
                                if (c2366971HeO != null) {
                                    setStrokeWidth(c2366971HeO.LJI().floatValue());
                                } else {
                                    setStrokeWidth(c2367461HfBLJI.LJIIIZ * C2367371Hf2.LIZLLL() * C2367371Hf2.LJ(matrix));
                                }
                                if (this.LJJIIZ.useTextGlyphs()) {
                                    float f = ((float) c2367461HfBLJI.LIZJ) / 100.0f;
                                    float fLJ = C2367371Hf2.LJ(matrix);
                                    String str = c2367461HfBLJI.LIZ;
                                    for (int i2 = 0; i2 < str.length(); i2++) {
                                        C2367561HfL c2367561HfL = this.LJJIIZI.getCharacters().get((((str.charAt(i2) * 31) + c2367611HfQ.LIZ.hashCode()) * 31) + c2367611HfQ.LIZIZ.hashCode());
                                        if (c2367561HfL != null) {
                                            if (((HashMap) this.LJJIIJ).containsKey(c2367561HfL)) {
                                                arrayList = (List) ((HashMap) this.LJJIIJ).get(c2367561HfL);
                                            } else {
                                                List<C2366581Hdl> list2 = c2367561HfL.LIZ;
                                                int size2 = list2.size();
                                                ArrayList arrayList2 = new ArrayList(size2);
                                                for (int i3 = 0; i3 < size2; i3++) {
                                                    arrayList2.add(new ContentGroup(this.LJJIIZ, this, list2.get(i3)));
                                                }
                                                ((HashMap) this.LJJIIJ).put(c2367561HfL, arrayList2);
                                                arrayList = arrayList2;
                                            }
                                            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                                Path path = ((ContentGroup) arrayList.get(i4)).getPath();
                                                path.computeBounds(this.LJJI, false);
                                                this.LJJIFFI.set(matrix);
                                                this.LJJIFFI.preTranslate(0.0f, ((float) (-c2367461HfBLJI.LJI)) * C2367371Hf2.LIZLLL());
                                                this.LJJIFFI.preScale(f, f);
                                                path.transform(this.LJJIFFI);
                                                if (c2367461HfBLJI.LJIIJ) {
                                                    LJIIL(path, this.LJJII, canvas);
                                                    LJIIL(path, this.LJJIII, canvas);
                                                } else {
                                                    LJIIL(path, this.LJJIII, canvas);
                                                    LJIIL(path, this.LJJII, canvas);
                                                }
                                            }
                                            float fLIZLLL = ((float) c2367561HfL.LIZJ) * f * C2367371Hf2.LIZLLL() * fLJ;
                                            float fFloatValue = c2367461HfBLJI.LJ / 10.0f;
                                            C2366971HeO c2366971HeO2 = this.LJJIJIL;
                                            if (c2366971HeO2 != null) {
                                                fFloatValue += c2366971HeO2.LJI().floatValue();
                                            }
                                            canvas.translate(fLIZLLL + (fFloatValue * fLJ), 0.0f);
                                        }
                                    }
                                } else {
                                    float fLJ2 = C2367371Hf2.LJ(matrix);
                                    Typeface typeface = this.LJJIIZ.getTypeface(c2367611HfQ.LIZ, c2367611HfQ.LIZIZ);
                                    if (typeface != null) {
                                        String textInternal = c2367461HfBLJI.LIZ;
                                        TextDelegate textDelegate = this.LJJIIZ.getTextDelegate();
                                        if (textDelegate != null) {
                                            textInternal = textDelegate.getTextInternal(textInternal);
                                        }
                                        setTypeface(typeface);
                                        setTextSize((float) (c2367461HfBLJI.LIZJ * C2367371Hf2.LIZLLL()));
                                        setTypeface(getTypeface());
                                        setTextSize(getTextSize());
                                        for (int i5 = 0; i5 < textInternal.length(); i5++) {
                                            char cCharAt = textInternal.charAt(i5);
                                            char[] cArr = this.LJJ;
                                            cArr[0] = cCharAt;
                                            if (c2367461HfBLJI.LJIIJ) {
                                                LJIIJJI(cArr, this.LJJII, canvas);
                                                LJIIJJI(this.LJJ, this.LJJIII, canvas);
                                            } else {
                                                LJIIJJI(cArr, this.LJJIII, canvas);
                                                LJIIJJI(this.LJJ, this.LJJII, canvas);
                                            }
                                            char[] cArr2 = this.LJJ;
                                            cArr2[0] = cCharAt;
                                            float fMeasureText = measureText(cArr2, 0, 1);
                                            float fFloatValue2 = c2367461HfBLJI.LJ / 10.0f;
                                            C2366971HeO c2366971HeO3 = this.LJJIJIL;
                                            if (c2366971HeO3 != null) {
                                                fFloatValue2 += c2366971HeO3.LJI().floatValue();
                                            }
                                            canvas.translate(fMeasureText + (fFloatValue2 * fLJ2), 0.0f);
                                        }
                                    }
                                }
                                canvas.restore();
                            }
                        };
                        break;
                    default:
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unknown layer type ");
                        sb.append(layer2.LJ);
                        L.warn(StringBuilderCache.release(sb));
                        continue;
                        size--;
                }
                renamedLongSparseArray.put(c2366711Hdy.LJIILJJIL.LIZLLL, c2366711Hdy);
                if (abstractC2366621Hdp2 != null) {
                    abstractC2366621Hdp2.LJIIZILJ = c2366711Hdy;
                    abstractC2366621Hdp2 = null;
                } else {
                    ((ArrayList) this.LJJI).add(0, c2366711Hdy);
                    int i = C2366211HdA.LIZ[layer2.LJIJJ.ordinal()];
                    if (i == 1 || i == 2) {
                        abstractC2366621Hdp2 = c2366711Hdy;
                    }
                }
                size--;
            } else {
                for (int i2 = 0; i2 < renamedLongSparseArray.size(); i2++) {
                    AbstractC2366621Hdp abstractC2366621Hdp3 = (AbstractC2366621Hdp) renamedLongSparseArray.get(renamedLongSparseArray.keyAt(i2));
                    if (abstractC2366621Hdp3 != null && (abstractC2366621Hdp = (AbstractC2366621Hdp) renamedLongSparseArray.get(abstractC2366621Hdp3.LJIILJJIL.LJFF)) != null) {
                        abstractC2366621Hdp3.LJIJ = abstractC2366621Hdp;
                    }
                }
                return;
            }
        }
    }
}

package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.AbstractC2367111Hec;
import X.C1HXM;
import X.C2366561Hdj;
import X.C2367371Hf2;
import X.C2368421Hgj;
import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* loaded from: classes49.dex */
public class PolystarContent implements PathContent, C1HXM, KeyPathElementContent {
    public final AbstractC2367111Hec<?, Float> innerRadiusAnimation;
    public final AbstractC2367111Hec<?, Float> innerRoundednessAnimation;
    public boolean isPathValid;
    public final LottieDrawable lottieDrawable;
    public final String name;
    public final AbstractC2367111Hec<?, Float> outerRadiusAnimation;
    public final AbstractC2367111Hec<?, Float> outerRoundednessAnimation;
    public final Path path = new Path();
    public final AbstractC2367111Hec<?, Float> pointsAnimation;
    public final AbstractC2367111Hec<?, PointF> positionAnimation;
    public final AbstractC2367111Hec<?, Float> rotationAnimation;
    public TrimPathContent trimPath;
    public CompoundTrimPathContent trimPaths;
    public final PolystarShape.Type type;

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    @Override // X.C1HXM
    public void onValueChanged() {
        invalidate();
    }

    private void invalidate() {
        this.isPathValid = false;
        this.lottieDrawable.invalidateSelf();
    }

    /* renamed from: com.airbnb.lottie.animation.content.PolystarContent$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            $SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type = iArr;
            try {
                iArr[PolystarShape.Type.Star.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type[PolystarShape.Type.Polygon.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        CompoundTrimPathContent compoundTrimPathContent;
        if (this.isPathValid) {
            return this.path;
        }
        this.path.reset();
        int i = AnonymousClass1.$SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type[this.type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                createPolygonPath();
            }
        } else {
            createStarPath();
        }
        this.path.close();
        if (C2368421Hgj.LIZJ.LIZ && (compoundTrimPathContent = this.trimPaths) != null) {
            compoundTrimPathContent.apply(this.path);
        } else {
            C2367371Hf2.LIZIZ(this.path, this.trimPath);
        }
        this.isPathValid = true;
        return this.path;
    }

    private void createPolygonPath() {
        double dFloatValue;
        int iFloor = (int) Math.floor(this.pointsAnimation.LJI().floatValue());
        AbstractC2367111Hec<?, Float> abstractC2367111Hec = this.rotationAnimation;
        if (abstractC2367111Hec == null) {
            dFloatValue = 0.0d;
        } else {
            dFloatValue = abstractC2367111Hec.LJI().floatValue();
        }
        double radians = Math.toRadians(dFloatValue - 90.0d);
        double d = iFloor;
        float fFloatValue = this.outerRoundednessAnimation.LJI().floatValue() / 100.0f;
        float fFloatValue2 = this.outerRadiusAnimation.LJI().floatValue();
        double d2 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d2);
        float fSin = (float) (Math.sin(radians) * d2);
        this.path.moveTo(fCos, fSin);
        double d3 = (float) (6.283185307179586d / d);
        double d4 = radians + d3;
        double dCeil = Math.ceil(d);
        int i = 0;
        while (i < dCeil) {
            float fCos2 = (float) (Math.cos(d4) * d2);
            float fSin2 = (float) (d2 * Math.sin(d4));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.path.cubicTo(fCos - (fCos3 * f), fSin - (fSin3 * f), fCos2 + (((float) Math.cos(dAtan22)) * f), fSin2 + (f * ((float) Math.sin(dAtan22))), fCos2, fSin2);
            } else {
                this.path.lineTo(fCos2, fSin2);
            }
            d4 += d3;
            i++;
            fSin = fSin2;
            fCos = fCos2;
        }
        PointF pointFLJI = this.positionAnimation.LJI();
        this.path.offset(pointFLJI.x, pointFLJI.y);
        this.path.close();
    }

    private void createStarPath() {
        double dFloatValue;
        float fFloatValue;
        float fFloatValue2;
        float fCos;
        float fSin;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float fFloatValue3 = this.pointsAnimation.LJI().floatValue();
        AbstractC2367111Hec<?, Float> abstractC2367111Hec = this.rotationAnimation;
        if (abstractC2367111Hec == null) {
            dFloatValue = 0.0d;
        } else {
            dFloatValue = abstractC2367111Hec.LJI().floatValue();
        }
        double radians = Math.toRadians(dFloatValue - 90.0d);
        double d2 = fFloatValue3;
        float f9 = (float) (6.283185307179586d / d2);
        float f10 = f9 / 2.0f;
        float f11 = fFloatValue3 - ((int) fFloatValue3);
        int i = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
        if (i != 0) {
            radians += (1.0f - f11) * f10;
        }
        float fFloatValue4 = this.outerRadiusAnimation.LJI().floatValue();
        float fFloatValue5 = this.innerRadiusAnimation.LJI().floatValue();
        AbstractC2367111Hec<?, Float> abstractC2367111Hec2 = this.innerRoundednessAnimation;
        if (abstractC2367111Hec2 != null) {
            fFloatValue = abstractC2367111Hec2.LJI().floatValue() / 100.0f;
        } else {
            fFloatValue = 0.0f;
        }
        AbstractC2367111Hec<?, Float> abstractC2367111Hec3 = this.outerRoundednessAnimation;
        if (abstractC2367111Hec3 != null) {
            fFloatValue2 = abstractC2367111Hec3.LJI().floatValue() / 100.0f;
        } else {
            fFloatValue2 = 0.0f;
        }
        if (i != 0) {
            f = ((fFloatValue4 - fFloatValue5) * f11) + fFloatValue5;
            double d3 = f;
            fCos = (float) (d3 * Math.cos(radians));
            fSin = (float) (d3 * Math.sin(radians));
            this.path.moveTo(fCos, fSin);
            d = radians + ((f9 * f11) / 2.0f);
        } else {
            i = 0;
            double d4 = fFloatValue4;
            fCos = (float) (Math.cos(radians) * d4);
            fSin = (float) (d4 * Math.sin(radians));
            this.path.moveTo(fCos, fSin);
            d = radians + f10;
            f = 0.0f;
        }
        double dCeil = Math.ceil(d2) * 2.0d;
        int i2 = 0;
        boolean z = false;
        while (true) {
            double d5 = i2;
            if (d5 < dCeil) {
                if (z) {
                    f2 = fFloatValue4;
                } else {
                    f2 = fFloatValue5;
                }
                if (f != 0.0f && d5 == dCeil - 2.0d) {
                    f3 = (f9 * f11) / 2.0f;
                } else {
                    f3 = f10;
                }
                if (f != 0.0f && d5 == dCeil - 1.0d) {
                    f4 = f;
                } else {
                    f4 = f;
                    f = f2;
                }
                double d6 = f;
                float fCos2 = (float) (d6 * Math.cos(d));
                float fSin2 = (float) (d6 * Math.sin(d));
                if (fFloatValue == 0.0f && fFloatValue2 == 0.0f) {
                    this.path.lineTo(fCos2, fSin2);
                } else {
                    double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                    float fCos3 = (float) Math.cos(dAtan2);
                    float fSin3 = (float) Math.sin(dAtan2);
                    double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan22);
                    float fSin4 = (float) Math.sin(dAtan22);
                    if (z) {
                        f5 = fFloatValue;
                        f6 = fFloatValue2;
                        f7 = fFloatValue5;
                        f8 = fFloatValue4;
                    } else {
                        f5 = fFloatValue2;
                        f6 = fFloatValue;
                        f7 = fFloatValue4;
                        f8 = fFloatValue5;
                    }
                    float f12 = f7 * f5 * 0.47829f;
                    float f13 = fCos3 * f12;
                    float f14 = f12 * fSin3;
                    float f15 = f8 * f6 * 0.47829f;
                    float f16 = fCos4 * f15;
                    float f17 = f15 * fSin4;
                    if (i != 0) {
                        if (i2 == 0) {
                            f13 *= f11;
                            f14 *= f11;
                        } else if (d5 == dCeil - 1.0d) {
                            f16 *= f11;
                            f17 *= f11;
                        }
                    }
                    this.path.cubicTo(fCos - f13, fSin - f14, fCos2 + f16, fSin2 + f17, fCos2, fSin2);
                }
                d += f3;
                z = !z;
                i2++;
                fCos = fCos2;
                fSin = fSin2;
                f = f4;
            } else {
                PointF pointFLJI = this.positionAnimation.LJI();
                this.path.offset(pointFLJI.x, pointFLJI.y);
                this.path.close();
                return;
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        CompoundTrimPathContent compoundTrimPathContent;
        for (int i = 0; i < list.size(); i++) {
            Content content = list.get(i);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.getType() == ShapeTrimPath.Type.Simultaneously) {
                    if (C2368421Hgj.LIZJ.LIZ && (compoundTrimPathContent = this.trimPaths) != null) {
                        compoundTrimPathContent.addTrimPath(trimPathContent);
                        trimPathContent.addListener(this);
                    } else {
                        this.trimPath = trimPathContent;
                        trimPathContent.addListener(this);
                    }
                }
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
        AbstractC2367111Hec<?, Float> abstractC2367111Hec;
        AbstractC2367111Hec<?, Float> abstractC2367111Hec2;
        if (t2 == LottieProperty.LJIILJJIL) {
            this.pointsAnimation.LJIIJ(lottieValueCallback);
            return;
        }
        if (t2 == LottieProperty.LJIILL) {
            this.rotationAnimation.LJIIJ(lottieValueCallback);
            return;
        }
        if (t2 == LottieProperty.LJII) {
            this.positionAnimation.LJIIJ(lottieValueCallback);
            return;
        }
        if (t2 == LottieProperty.LJIILLIIL && (abstractC2367111Hec2 = this.innerRadiusAnimation) != null) {
            abstractC2367111Hec2.LJIIJ(lottieValueCallback);
            return;
        }
        if (t2 == LottieProperty.LJIIZILJ) {
            this.outerRadiusAnimation.LJIIJ(lottieValueCallback);
            return;
        }
        if (t2 == LottieProperty.LJIJ && (abstractC2367111Hec = this.innerRoundednessAnimation) != null) {
            abstractC2367111Hec.LJIIJ(lottieValueCallback);
        } else {
            if (t2 != LottieProperty.LJIJI) {
                return;
            }
            this.outerRoundednessAnimation.LJIIJ(lottieValueCallback);
        }
    }

    public PolystarContent(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, PolystarShape polystarShape) {
        if (C2368421Hgj.LIZJ.LIZ) {
            this.trimPaths = new CompoundTrimPathContent();
        }
        this.lottieDrawable = lottieDrawable;
        this.name = polystarShape.LIZ;
        PolystarShape.Type type = polystarShape.LIZIZ;
        this.type = type;
        AbstractC2367111Hec<Float, Float> abstractC2367111HecLIZ = polystarShape.LIZJ.LIZ();
        this.pointsAnimation = abstractC2367111HecLIZ;
        AbstractC2367111Hec<PointF, PointF> abstractC2367111HecLIZ2 = polystarShape.LIZLLL.LIZ();
        this.positionAnimation = abstractC2367111HecLIZ2;
        AbstractC2367111Hec<Float, Float> abstractC2367111HecLIZ3 = polystarShape.LJ.LIZ();
        this.rotationAnimation = abstractC2367111HecLIZ3;
        AbstractC2367111Hec<Float, Float> abstractC2367111HecLIZ4 = polystarShape.LJI.LIZ();
        this.outerRadiusAnimation = abstractC2367111HecLIZ4;
        AbstractC2367111Hec<Float, Float> abstractC2367111HecLIZ5 = polystarShape.LJIIIIZZ.LIZ();
        this.outerRoundednessAnimation = abstractC2367111HecLIZ5;
        PolystarShape.Type type2 = PolystarShape.Type.Star;
        if (type == type2) {
            this.innerRadiusAnimation = polystarShape.LJFF.LIZ();
            this.innerRoundednessAnimation = polystarShape.LJII.LIZ();
        } else {
            this.innerRadiusAnimation = null;
            this.innerRoundednessAnimation = null;
        }
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ2);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ3);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ4);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ5);
        if (type == type2) {
            abstractC2366621Hdp.LIZ(this.innerRadiusAnimation);
            abstractC2366621Hdp.LIZ(this.innerRoundednessAnimation);
        }
        abstractC2367111HecLIZ.LIZ(this);
        abstractC2367111HecLIZ2.LIZ(this);
        abstractC2367111HecLIZ3.LIZ(this);
        abstractC2367111HecLIZ4.LIZ(this);
        abstractC2367111HecLIZ5.LIZ(this);
        if (type == type2) {
            this.innerRadiusAnimation.LIZ(this);
            this.innerRoundednessAnimation.LIZ(this);
        }
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        C2366561Hdj.LIZLLL(keyPath, i, list, keyPath2, this);
    }
}

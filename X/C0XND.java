package X;

import android.content.res.ColorStateList;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XND, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XND {
    public static final boolean LIZIZ(int i) {
        if (Build.VERSION.SDK_INT > i) {
            return true;
        }
        return false;
    }

    public static final C0XN9 LIZ(Drawable getReplayDrawableDesc) {
        Intrinsics.checkNotNullParameter(getReplayDrawableDesc, "$this$getReplayDrawableDesc");
        if (getReplayDrawableDesc instanceof ColorDrawable) {
            return new C0XN9(getReplayDrawableDesc, "c", String.valueOf(((ColorDrawable) getReplayDrawableDesc).getColor()));
        }
        Integer numValueOf = null;
        if (getReplayDrawableDesc instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) getReplayDrawableDesc;
            String strRelease = "";
            if (LIZIZ(23)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                ColorStateList color = gradientDrawable.getColor();
                if (color != null) {
                    numValueOf = Integer.valueOf(color.getDefaultColor());
                }
                sb.append(numValueOf);
                String strRelease2 = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                sb2.append('|');
                sb2.append(gradientDrawable.getShape());
                strRelease = StringBuilderCache.release(sb2);
            }
            return new C0XN9(getReplayDrawableDesc, "g", strRelease);
        }
        if (getReplayDrawableDesc instanceof LayerDrawable) {
            final LayerDrawable layerDrawable = (LayerDrawable) getReplayDrawableDesc;
            return new C0XN9(layerDrawable) { // from class: X.0XNB
                public final List<? extends C0XN9> LJIJ;

                @Override // X.C0XN9
                public final String LIZ() {
                    List<? extends C0XN9> list = this.LJIJ;
                    if (list != null && (!list.isEmpty())) {
                        String strRelease3 = "";
                        for (C0XN9 c0xn9 : list) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease3);
                            sb3.append(c0xn9);
                            strRelease3 = StringBuilderCache.release(sb3);
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append('[');
                        sb4.append(strRelease3);
                        sb4.append(']');
                        String strRelease4 = StringBuilderCache.release(sb4);
                        if (strRelease4 != null) {
                            return strRelease4;
                        }
                    }
                    return "";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(layerDrawable, "l", 4);
                    Intrinsics.checkNotNullParameter(layerDrawable, "layer");
                    int numberOfLayers = layerDrawable.getNumberOfLayers();
                    if (numberOfLayers > 0) {
                        ArrayList arrayList = new ArrayList();
                        int i = 0;
                        do {
                            Drawable drawable = layerDrawable.getDrawable(i);
                            if (drawable != null) {
                                arrayList.add(C0XND.LIZ(drawable));
                            }
                            i++;
                        } while (i < numberOfLayers);
                        this.LJIJ = arrayList;
                    }
                }
            };
        }
        if (getReplayDrawableDesc instanceof InsetDrawable) {
            return new C0XNC(getReplayDrawableDesc, ((DrawableWrapper) getReplayDrawableDesc).getDrawable(), "i", 8);
        }
        if (getReplayDrawableDesc instanceof ScaleDrawable) {
            return new C0XNC(getReplayDrawableDesc, ((DrawableWrapper) getReplayDrawableDesc).getDrawable(), "s", 8);
        }
        if (getReplayDrawableDesc instanceof ClipDrawable) {
            return new C0XNC(getReplayDrawableDesc, ((DrawableWrapper) getReplayDrawableDesc).getDrawable(), (String) null, 12);
        }
        if (getReplayDrawableDesc instanceof RotateDrawable) {
            RotateDrawable rotateDrawable = (RotateDrawable) getReplayDrawableDesc;
            Drawable drawable = rotateDrawable.getDrawable();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(rotateDrawable.getFromDegrees());
            sb3.append('|');
            sb3.append(rotateDrawable.getToDegrees());
            sb3.append('|');
            sb3.append(rotateDrawable.getPivotX());
            sb3.append('|');
            sb3.append(rotateDrawable.getPivotY());
            sb3.append('|');
            sb3.append(C0XNG.LIZJ(Boolean.valueOf(rotateDrawable.isPivotXRelative())));
            sb3.append('|');
            sb3.append(C0XNG.LIZJ(Boolean.valueOf(rotateDrawable.isPivotYRelative())));
            return new C0XNC(getReplayDrawableDesc, drawable, "r", StringBuilderCache.release(sb3));
        }
        if (LIZIZ(22) && (getReplayDrawableDesc instanceof DrawableWrapper)) {
            return new C0XNC(getReplayDrawableDesc, ((DrawableWrapper) getReplayDrawableDesc).getDrawable(), (String) null, 12);
        }
        return new C0XN9(getReplayDrawableDesc, (String) null, 6);
    }
}

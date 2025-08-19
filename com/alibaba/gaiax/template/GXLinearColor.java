package com.alibaba.gaiax.template;

import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
import com.alibaba.gaiax.render.view.drawable.GXLinearColorGradientDrawable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXLinearColor {
    public final List<GXColor> colors;
    public final GradientDrawable.Orientation direction;

    public final List<GXColor> getColors() {
        return this.colors;
    }

    public final GradientDrawable.Orientation getDirection() {
        return this.direction;
    }

    public final GradientDrawable createDrawable() {
        int i = 0;
        if (this.colors.size() == 1) {
            int iValue = this.colors.get(0).value(null);
            return new GXLinearColorGradientDrawable(this.direction, new int[]{iValue, iValue});
        }
        int[] iArr = new int[this.colors.size()];
        for (Object obj : this.colors) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            iArr[i] = ((GXColor) obj).value(null);
            i = i2;
        }
        return new GXLinearColorGradientDrawable(this.direction, iArr);
    }

    public final Shader createShader(TextView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        float f = view.getLayoutParams().height;
        float f2 = view.getLayoutParams().width;
        int i = 0;
        if (this.colors.size() == 1) {
            int iValue = this.colors.get(0).value(view.getContext());
            return GXStyleConvert.Companion.getInstance().createLinearGradient(f2, f, this.direction, new int[]{iValue, iValue});
        }
        int[] iArr = new int[this.colors.size()];
        for (Object obj : this.colors) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            iArr[i] = ((GXColor) obj).value(view.getContext());
            i = i2;
        }
        return GXStyleConvert.Companion.getInstance().createLinearGradient(f2, f, this.direction, iArr);
    }

    public GXLinearColor(GradientDrawable.Orientation direction, List<GXColor> colors) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.direction = direction;
        this.colors = colors;
    }
}

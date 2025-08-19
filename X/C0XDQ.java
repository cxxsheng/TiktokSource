package X;

import android.graphics.Color;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;

/* renamed from: X.0XDQ, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XDQ {
    public static Color LIZ(Color color, Color color2) {
        if (Objects.equals(color.getModel(), color2.getModel())) {
            if (!Objects.equals(color2.getColorSpace(), color.getColorSpace())) {
                color = color.convert(color2.getColorSpace());
            }
            float[] components = color.getComponents();
            float[] components2 = color2.getComponents();
            float fAlpha = color.alpha();
            float fAlpha2 = color2.alpha() * (1.0f - fAlpha);
            int componentCount = color2.getComponentCount() - 1;
            float f = fAlpha + fAlpha2;
            components2[componentCount] = f;
            if (f > 0.0f) {
                fAlpha /= f;
                fAlpha2 /= f;
            }
            for (int i = 0; i < componentCount; i++) {
                components2[i] = (components[i] * fAlpha) + (components2[i] * fAlpha2);
            }
            return Color.valueOf(components2, color2.getColorSpace());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Color models must match (");
        sb.append(color.getModel());
        sb.append(" vs. ");
        sb.append(color2.getModel());
        sb.append(")");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}

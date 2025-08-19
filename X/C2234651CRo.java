package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CRo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234651CRo extends RelativeLayout.LayoutParams {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    @Override // android.widget.RelativeLayout.LayoutParams
    public final int[] getRules() {
        resolveLayoutDirection(getLayoutDirection());
        return super.getRules();
    }

    public C2234651CRo(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }

    public C2234651CRo(RelativeLayout.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public C2234651CRo(C2234651CRo c2234651CRo) {
        super((RelativeLayout.LayoutParams) c2234651CRo);
    }

    @Override // android.widget.RelativeLayout.LayoutParams
    public final String debug(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("ViewGroup.LayoutParams={ width=");
        sb.append(((RelativeLayout.LayoutParams) this).width);
        sb.append(", height=");
        sb.append(((RelativeLayout.LayoutParams) this).height);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public C2234651CRo(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public C2234651CRo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public C2234651CRo(int i, int i2) {
        super(i, i2);
    }
}

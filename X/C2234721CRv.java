package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234721CRv extends RelativeLayout.LayoutParams {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    @Override // android.widget.RelativeLayout.LayoutParams
    public final int[] getRules() {
        resolveLayoutDirection(getLayoutDirection());
        return super.getRules();
    }

    public C2234721CRv() {
        super(-2, -2);
    }

    public C2234721CRv(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }

    public C2234721CRv(RelativeLayout.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public C2234721CRv(C2234721CRv c2234721CRv) {
        super((RelativeLayout.LayoutParams) c2234721CRv);
    }

    public C2234721CRv(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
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

    public C2234721CRv(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

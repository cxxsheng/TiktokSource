package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234711CRu extends RelativeLayout.LayoutParams {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    @Override // android.widget.RelativeLayout.LayoutParams
    public final int[] getRules() {
        resolveLayoutDirection(getLayoutDirection());
        return super.getRules();
    }

    public C2234711CRu() {
        super(-2, -2);
    }

    public C2234711CRu(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }

    public C2234711CRu(C2234711CRu c2234711CRu) {
        super((RelativeLayout.LayoutParams) c2234711CRu);
    }

    public C2234711CRu(RelativeLayout.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public C2234711CRu(ViewGroup.LayoutParams layoutParams) {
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

    public C2234711CRu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

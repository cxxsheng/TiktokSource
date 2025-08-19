package X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2H, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E2H extends ViewGroup.MarginLayoutParams {
    public final int LIZ;

    public C0E2H() {
        super(-2, -2);
        this.LIZ = -1;
    }

    public C0E2H(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.LIZ = -1;
    }

    public C0E2H(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        Resources.Theme theme;
        super(context, attributeSet);
        this.LIZ = -1;
        Integer numValueOf = null;
        if (context != null && (theme = context.getTheme()) != null) {
            typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0407eb, R.attr.__res_0x7f040812}, 0, 0);
            if (typedArrayObtainStyledAttributes != null) {
                numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(1, -1));
            }
        } else {
            typedArrayObtainStyledAttributes = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        this.LIZ = numValueOf.intValue();
        typedArrayObtainStyledAttributes.recycle();
    }
}

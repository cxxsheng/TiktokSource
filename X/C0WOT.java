package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WOT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WOT extends RelativeLayout.LayoutParams {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C0WOT(int i, int i2) {
        super(i, i2);
        this.LIZ = 1;
        this.LIZIZ = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WOT(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = 1;
        this.LIZIZ = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040a80, R.attr.__res_0x7f040a81, R.attr.__res_0x7f040a82});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.LIZ = typedArrayObtainStyledAttributes.getInteger(1, 1);
        this.LIZIZ = typedArrayObtainStyledAttributes.getInteger(2, 1);
        this.LIZJ = typedArrayObtainStyledAttributes.getInteger(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}

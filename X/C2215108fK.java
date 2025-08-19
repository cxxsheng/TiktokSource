package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08fK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2215108fK extends LinearLayout.LayoutParams {
    public final int LIZ;
    public final int LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2215108fK(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, new int[]{R.attr.__res_0x7f040805, R.attr.__res_0x7f040806});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 1) {
                this.LIZ = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == 0) {
                this.LIZIZ = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

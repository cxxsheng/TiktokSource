package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334920Cxr extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C334920Cxr(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public static void h2(Float f, TextView textView, View view) {
        if (f != null) {
            if (textView != null) {
                textView.setAlpha(1 - ((float) Math.sqrt(f.floatValue())));
            }
            if (view != null) {
                view.setAlpha(f.floatValue());
            }
        }
    }
}

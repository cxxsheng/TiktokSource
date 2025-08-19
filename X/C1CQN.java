package X;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CQN, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CQN {
    public final Map<String, C2234351CQk> LIZ = new LinkedHashMap();

    public final void LIZ(String attr, C2234351CQk type, DmtGradientDrawableTextView view, ConstraintLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Context context = view.getContext();
        String strLJFF = C2234381CQn.LJFF(attr);
        if (Intrinsics.areEqual(strLJFF, "GDTV_fill_color")) {
            this.LIZ.put(strLJFF, type);
            Intrinsics.checkNotNull(context);
            view.setFillColor(C2234381CQn.LIZIZ(context, type));
        } else if (Intrinsics.areEqual(strLJFF, "GDTV_corner_radius")) {
            this.LIZ.put(strLJFF, type);
            Intrinsics.checkNotNull(context);
            view.setCornerRadius(C2234381CQn.LIZJ(context, type));
        } else {
            if (!Intrinsics.areEqual(strLJFF, "GDTV_border_width") && !Intrinsics.areEqual(strLJFF, "GDTV_border_color")) {
                if (!Intrinsics.areEqual(strLJFF, "GDTV_start_gradient_color") && !Intrinsics.areEqual(strLJFF, "GDTV_end_gradient_color") && !Intrinsics.areEqual(strLJFF, "GDTV_gradient_orientation")) {
                    return;
                }
                this.LIZ.put(strLJFF, type);
                return;
            }
            this.LIZ.put(strLJFF, type);
        }
    }
}

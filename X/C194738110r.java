package X;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;

/* renamed from: X.110r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194738110r {
    public static void LIZ(ConstraintLayout constraintLayout) {
        constraintLayout.setBackground(ContextCompat.getDrawable(constraintLayout.getContext(), R.drawable.__res_0x7f08098f));
    }

    public static void LIZIZ(View view, boolean z) {
        if (z && IMProxy.get().getExperimentService().LLIIII()) {
            Drawable drawableMutate = ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f0808e9).mutate();
            if (drawableMutate instanceof RippleDrawable) {
                Drawable drawableMutate2 = ((LayerDrawable) drawableMutate).getDrawable(0).mutate();
                if (drawableMutate2 instanceof ColorDrawable) {
                    ((ColorDrawable) drawableMutate2).setColor(IMProxy.get().getExperimentService().LLFZ());
                    view.setBackground(drawableMutate2);
                    return;
                }
                return;
            }
            return;
        }
        view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f0808e9));
    }
}

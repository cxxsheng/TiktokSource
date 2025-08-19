package X;

import android.R;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupDialog;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q4Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1540160q4Z {
    public final AbsPopupFragment LIZ;

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract ObjectAnimator LIZJ();

    public abstract ObjectAnimator LIZLLL();

    public abstract float[] LJ();

    public abstract int LJFF();

    public abstract void LJI();

    public abstract AbsPopupDialog LJIIIIZZ();

    public abstract void LJIIJ();

    public final boolean LJII() {
        Resources resources;
        Configuration configuration;
        if (!this.LIZ.getConfig().getUniformStyleAdapter() || (resources = this.LIZ.getAct().getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.screenWidthDp < 480) {
            return false;
        }
        return true;
    }

    public AbstractC1540160q4Z(AbsPopupFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    public void LJIIIZ(int i, boolean z, Integer num) {
        Dialog dialog = this.LIZ.getDialog();
        View viewFindViewById = null;
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.content);
        }
        if ((viewFindViewById instanceof FrameLayout) && viewFindViewById != null) {
            viewFindViewById.setPadding(0, 0, 0, i);
            viewFindViewById.requestLayout();
        }
    }
}

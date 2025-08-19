package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTBottomTipsModule;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTCustomAboveInteractionModule;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTCustomAboveTitleModule;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTGradientLayerModule;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTInteractionModule;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTTitleModule;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateInteractionView;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0taV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675280taV {
    public final QUIManager LIZ;
    public AbsAlienCardTemplateHolderFactory LIZIZ;
    public C1226190huA LIZJ;
    public VideoItemParams LIZLLL;
    public final Set<Function1<Boolean, Unit>> LJ;
    public View LJFF;
    public View LJI;
    public AlienCardTemplateInteractionView LJII;
    public AlienCardTemplateInteractionView LJIIIIZZ;

    public final void LIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        AlienCardTemplateInteractionView alienCardTemplateInteractionView = this.LJIIIIZZ;
        if (alienCardTemplateInteractionView != null) {
            alienCardTemplateInteractionView.setText(text);
        }
    }

    public C1675280taV(QUIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        this.LIZ = uiManager;
        this.LIZIZ = null;
        this.LJ = new LinkedHashSet();
    }

    public final void LIZLLL(int i) {
        this.LIZ.setVisibility(ACTInteractionModule.class, i);
        this.LIZ.setVisibility(ACTBottomTipsModule.class, i);
        this.LIZ.setVisibility(ACTCustomAboveInteractionModule.class, i);
        this.LIZ.setVisibility(ACTCustomAboveTitleModule.class, i);
        this.LIZ.setVisibility(ACTTitleModule.class, i);
        this.LIZ.setVisibility(ACTGradientLayerModule.class, i);
    }

    public final void LIZIZ(Drawable drawable, boolean z) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (z) {
            View view = this.LJFF;
            if (view != null) {
                view.setBackground(drawable);
                return;
            }
            return;
        }
        View view2 = this.LJI;
        if (view2 == null) {
            return;
        }
        view2.setBackground(drawable);
    }

    public static void LIZJ(C1675280taV c1675280taV, int i, Pair pair, boolean z, int i2) {
        GradientDrawable.Orientation orientation;
        View view;
        if ((i2 & 4) != 0) {
            pair = null;
        }
        c1675280taV.getClass();
        if (z) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            view = c1675280taV.LJFF;
        } else {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
            view = c1675280taV.LJI;
        }
        int[] iArr = {i, 0};
        if (view != null) {
            GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
            if (pair != null) {
                gradientDrawable.setGradientCenter(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
            }
            view.setBackground(gradientDrawable);
        }
    }
}

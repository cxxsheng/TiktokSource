package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;

/* renamed from: X.1DXK, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXK {
    public Context LIZ;
    public C2261651DXk LIZIZ;
    public C1DXQ LIZJ;
    public Aweme LIZLLL;
    public ViewGroup LJ;
    public TextView LJFF;
    public ImageView LJI;
    public ImageView LJII;
    public TextView LJIIIIZZ;
    public String LJIIIZ;
    public Drawable LJIIJ;
    public Drawable LJIIJJI;
    public Drawable LJIIL;
    public Drawable LJIILIIL;
    public DmtTextView LJIILJJIL;
    public DmtTextView LJIILL;
    public DmtTextView LJIILLIIL;
    public TextView LJIIZILJ;
    public View LJIJ;
    public TextView LJIJI;
    public C1693150u3K LJIJJ;
    public DmtTextView LJIJJLI;
    public Drawable LJIL;
    public Drawable LJJ;
    public C1693150u3K LJJI;

    public static CharSequence LIZIZ(long j) {
        String strLIZ = C1HGI.LIZ(j);
        if ((LargeFontModeService.LIZ().inFeatureListExperimentGroups() || C10HS.LIZ()) && strLIZ.contains("w")) {
            return strLIZ.replace("w", "万");
        }
        return strLIZ;
    }

    public final void LIZLLL(boolean z) {
        long diggCount;
        long j;
        if (z) {
            this.LJIIL = PostTabHolderHelper.LIZJ();
        } else {
            this.LJIIL = PostTabHolderHelper.LJIIJ(false);
        }
        LIZJ(this.LJFF, this.LJIIL);
        AwemeStatistics statistics = this.LIZLLL.getStatistics();
        if (statistics == null) {
            diggCount = 0;
        } else {
            diggCount = statistics.getDiggCount();
        }
        if (z) {
            j = diggCount + 1;
        } else {
            j = diggCount - 1;
        }
        CharSequence charSequenceLIZIZ = LIZIZ(j);
        this.LJFF.setText(charSequenceLIZIZ);
        this.LJFF.setContentDescription(this.LIZ.getString(R.string.__res_0x7f116e5c, charSequenceLIZIZ));
        this.LJIIIZ = this.LIZ.getString(R.string.__res_0x7f116e5c, charSequenceLIZIZ);
    }

    public static void LIZJ(TextView textView, Drawable drawable) {
        if (textView == null) {
            return;
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(int r19, com.ss.android.ugc.aweme.feed.model.Aweme r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 1458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DXK.LIZ(int, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):boolean");
    }
}

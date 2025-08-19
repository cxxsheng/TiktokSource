package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.ProfileAwemeExtKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CoverTopLeftCorner;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1DXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2261701DXp extends AbstractC2261431DWo {
    public static int LJII;
    public DuxTextView LIZJ;
    public C1693150u3K LIZLLL;
    public Aweme LJ;
    public View LJFF;
    public final C1DYA LJI = new View.OnLayoutChangeListener() { // from class: X.1DYA
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            final AbstractC2261701DXp abstractC2261701DXp = this.a;
            View view2 = abstractC2261701DXp.LJFF;
            if (view2 != null) {
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.1DYB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view3;
                        if (abstractC2261701DXp.LJ() && (view3 = abstractC2261701DXp.LJFF) != null) {
                            view3.removeOnLayoutChangeListener(this);
                        }
                    }
                });
            }
        }
    };

    public abstract boolean LIZLLL(Aweme aweme, boolean z);

    @Override // X.C1DY5
    public final boolean isVisible() {
        return ViewUtils.LJI(this.LIZJ);
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final boolean LJJLIIIJJIZ() {
        Aweme aweme = this.LJ;
        if (aweme != null && ProfileAwemeExtKt.LIZIZ(aweme, true) != null) {
            return true;
        }
        return false;
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        DuxTextView duxTextView;
        CharSequence text;
        if (!isVisible() || (duxTextView = this.LIZJ) == null || (text = duxTextView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final boolean LJJLIIIJL() {
        CoverTopLeftCorner coverTopLeftCornerLIZIZ;
        Aweme aweme = this.LJ;
        if (aweme == null || (coverTopLeftCornerLIZIZ = ProfileAwemeExtKt.LIZIZ(aweme, true)) == null || coverTopLeftCornerLIZIZ.getResidentType() != 0) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        int maxWidth;
        View view = this.LJFF;
        if (view == null) {
            return false;
        }
        if (view.getMeasuredWidth() > 0) {
            LJII = view.getMeasuredWidth();
        }
        DuxTextView duxTextView = this.LIZJ;
        if (duxTextView != null) {
            maxWidth = duxTextView.getMaxWidth();
        } else {
            maxWidth = 0;
        }
        int i = LJII;
        int i2 = (int) (i * 0.68f);
        if (i <= 0 || maxWidth == i2) {
            return false;
        }
        DuxTextView duxTextView2 = this.LIZJ;
        if (duxTextView2 != null) {
            duxTextView2.setMaxWidth(i2);
        }
        return true;
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._10c_res_0x7f0ab5e7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.LJFF = itemView;
    }

    public final void LJFF(Aweme aweme) {
        String title;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        try {
            if (this.LIZJ == null) {
                C1693150u3K c1693150u3K = this.LIZLLL;
                if (c1693150u3K != null) {
                    duxTextView2 = (DuxTextView) c1693150u3K.LIZ(R.id._10b_res_0x7f0ab5e6);
                } else {
                    duxTextView2 = null;
                }
                this.LIZJ = duxTextView2;
            }
            CoverTopLeftCorner coverTopLeftCornerLIZIZ = ProfileAwemeExtKt.LIZIZ(aweme, true);
            if (coverTopLeftCornerLIZIZ == null || (title = coverTopLeftCornerLIZIZ.getTitle()) == null) {
                title = "";
            }
            if (!LJ() && (duxTextView = this.LIZJ) != null) {
                duxTextView.addOnLayoutChangeListener(this.LJI);
            }
            DuxTextView duxTextView3 = this.LIZJ;
            if (duxTextView3 != null) {
                duxTextView3.setText(title);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ada.awe113.lef5.com317", "intev", "java/lang/Exception", ProfileManager.VERSION);
            PandaLog.LIZJ("CommonPublishLabel", "initTextView", e);
        }
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LJ = aweme;
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        if (LIZLLL(aweme, z)) {
            LJFF(aweme);
            DuxTextView duxTextView = this.LIZJ;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
        }
        if (LIZIZ()) {
            LIZJ(14, this.LIZJ);
        } else {
            LIZJ(12, this.LIZJ);
        }
        return isVisible();
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        this.LJ = aweme;
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        if (LIZLLL(aweme, z)) {
            LJFF(aweme);
            DuxTextView duxTextView = this.LIZJ;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
        }
        if (LIZIZ()) {
            LIZJ(14, this.LIZJ);
        } else {
            LIZJ(12, this.LIZJ);
        }
        return isVisible();
    }
}

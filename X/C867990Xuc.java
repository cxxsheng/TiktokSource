package X;

import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xuc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867990Xuc {
    public final Function0<View> LIZ;
    public final Function0<View> LIZIZ;
    public final ArrayList<View> LIZJ;
    public final View LIZLLL;
    public final boolean LJ;
    public View LJFF;
    public View LJI;
    public final View LJII;
    public final SmartImageView LJIIIIZZ;
    public final View LJIIIZ;
    public final LinearLayout LJIIJ;
    public final View LJIIJJI;
    public final DuxTextView LJIIL;
    public final DuxTextView LJIILIIL;
    public WeakReference<Function0<Unit>> LJIILJJIL;
    public InterfaceC863410XnE LJIILL;
    public long LJIILLIIL;

    public final View LIZ() {
        if (this.LJFF == null) {
            this.LJFF = this.LIZ.invoke();
        }
        return this.LJFF;
    }

    public final View LIZIZ() {
        if (this.LJI == null) {
            this.LJI = this.LIZIZ.invoke();
        }
        return this.LJI;
    }

    public final String LIZJ() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btnPlay:");
        View viewLIZ = LIZ();
        Integer numValueOf2 = null;
        if (viewLIZ != null) {
            numValueOf = Integer.valueOf(C888870YnC.LIZIZ(viewLIZ));
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" musicTime:");
        View viewLIZIZ = LIZIZ();
        if (viewLIZIZ != null) {
            numValueOf2 = Integer.valueOf(C888870YnC.LIZIZ(viewLIZIZ));
        }
        sb.append(numValueOf2);
        sb.append(" vContainer:");
        sb.append(C888870YnC.LIZIZ(this.LIZLLL));
        sb.append(" vCover:");
        sb.append(C888870YnC.LIZIZ(this.LJII));
        sb.append(" vMask:");
        sb.append(C888870YnC.LIZIZ(this.LJIIIZ));
        sb.append(" ivCover:");
        sb.append(C888870YnC.LIZIZ(this.LJIIIIZZ));
        sb.append(" vTag:");
        sb.append(C888870YnC.LIZIZ(this.LJIIJJI));
        sb.append(" tvCd:");
        sb.append(C888870YnC.LIZIZ(this.LJIIL));
        sb.append(" tvPaid:");
        sb.append(C888870YnC.LIZIZ(this.LJIILIIL));
        sb.append(" llEnd:");
        sb.append(C888870YnC.LIZIZ(this.LJIIJ));
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C867990Xuc(Function0<? extends View> btnPlayFun, Function0<? extends View> musicTimeFun, ArrayList<View> conflictTagViews, View vContainer, boolean z) {
        Intrinsics.checkNotNullParameter(btnPlayFun, "btnPlayFun");
        Intrinsics.checkNotNullParameter(musicTimeFun, "musicTimeFun");
        Intrinsics.checkNotNullParameter(conflictTagViews, "conflictTagViews");
        Intrinsics.checkNotNullParameter(vContainer, "vContainer");
        this.LIZ = btnPlayFun;
        this.LIZIZ = musicTimeFun;
        this.LIZJ = conflictTagViews;
        this.LIZLLL = vContainer;
        this.LJ = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vContainer, R.id.fcc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIIIZZ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._4e__res_0x7f0ac57e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.uh5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIJ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vContainer, R.id.s6k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vContainer, R.id.r_s_res_0x7f0a78be);
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Intrinsics.checkNotNull(duxTextView);
        C0YN2.LJIIJ(duxTextView, 4, true, true, true, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "apply(...)");
        this.LJIIL = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vContainer, R.id.szx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIILIIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.LJIILLIIL = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01be  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v4, types: [X.08hE, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r14, X.InterfaceC863410XnE r15, com.ss.android.ugc.aweme.feed.model.Aweme r16, long r17, boolean r19) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C867990Xuc.LIZLLL(java.lang.String, X.0XnE, com.ss.android.ugc.aweme.feed.model.Aweme, long, boolean):void");
    }
}

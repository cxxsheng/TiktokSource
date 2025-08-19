package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21029417Az {
    public final C17C3 LIZ;
    public final boolean LIZIZ;
    public final C21038817Ep LIZJ;
    public final C21034317Cw LIZLLL;
    public IRoom LJ;
    public RevSeiFrame LJFF;
    public RectF LJI;
    public RectF LJII;
    public Matrix LJIIIIZZ;
    public Pair<Integer, Integer> LJIIIZ;
    public C17DR LJIIJ;
    public float LJIIJJI;
    public RectF LJIIL;

    public static void LIZIZ(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            if (!LIZ(view.getLayoutParams(), layoutParams2)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            }
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
            if (!LIZ(view.getLayoutParams(), layoutParams3)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
            }
        }
    }

    public C21029417Az(C17C3 scope, boolean z) {
        C17DR c17do;
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = scope;
        this.LIZIZ = z;
        C21038817Ep c21038817Ep = new C21038817Ep();
        this.LIZJ = c21038817Ep;
        C21034317Cw c21034317Cw = new C21034317Cw();
        c21034317Cw.LIZ = c21038817Ep;
        this.LIZLLL = c21034317Cw;
        this.LJIIJJI = 1.0f;
        if (!z) {
            RectF rectF = this.LJIIL;
            if (rectF == null) {
                c17do = null;
            } else {
                c17do = new C17DO(rectF);
            }
        } else {
            c17do = C17DV.LIZ;
        }
        this.LJIIJ = c17do;
    }

    public static boolean LIZ(ViewGroup.LayoutParams layoutParams, ViewGroup.LayoutParams layoutParams2) {
        if (layoutParams == null) {
            return false;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            if (marginLayoutParams.width != marginLayoutParams2.width || marginLayoutParams.height != marginLayoutParams2.height || marginLayoutParams.leftMargin != marginLayoutParams2.leftMargin || marginLayoutParams.rightMargin != marginLayoutParams2.rightMargin || marginLayoutParams.topMargin != marginLayoutParams2.topMargin || marginLayoutParams.bottomMargin != marginLayoutParams2.bottomMargin) {
                return false;
            }
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 instanceof FrameLayout.LayoutParams)) {
            if (((FrameLayout.LayoutParams) layoutParams).gravity != ((FrameLayout.LayoutParams) layoutParams2).gravity) {
                return false;
            }
            return true;
        }
        if (!(layoutParams instanceof RelativeLayout.LayoutParams) || !(layoutParams2 instanceof RelativeLayout.LayoutParams) || ((RelativeLayout.LayoutParams) layoutParams).alignWithParent != ((RelativeLayout.LayoutParams) layoutParams2).alignWithParent) {
            return false;
        }
        return true;
    }
}

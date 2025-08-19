package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRS, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YRS implements InterfaceC877710YOo {
    public final Context LIZ;
    public final View LIZIZ;
    public SearchAdLynxView LIZJ;
    public final FrameLayout LIZLLL;
    public FrameLayout LJ;
    public C0YOR LJFF;
    public C0YRU LJI;
    public View LJII;
    public final C0YRQ LJIIIIZZ;

    @Override // X.InterfaceC877710YOo
    public final void LIZ() {
        C0YRU c0yru = this.LJI;
        if (c0yru != null && C877410YNk.LJIIZILJ(c0yru.LJFF)) {
            c0yru.LJ();
        }
    }

    @Override // X.InterfaceC877710YOo
    public final void LIZLLL() {
        C0YRU c0yru = this.LJI;
        if (c0yru != null && C877410YNk.LJIIZILJ(c0yru.LJFF)) {
            c0yru.LJ();
        }
    }

    @Override // X.InterfaceC877710YOo
    public final void onAttachToWindow() {
        C0YRU c0yru = this.LJI;
        if (c0yru != null) {
            c0yru.LIZIZ.setAlpha(0.0f);
        }
    }

    @Override // X.InterfaceC877710YOo
    public final void stopPlay() {
        C0YRU c0yru = this.LJI;
        if (c0yru != null) {
            QmiHandler.removeCallbacksAndMessages2(c0yru.LJ, null);
        }
    }

    @Override // X.InterfaceC877710YOo
    public final void onDetachToWindow() {
        C0YRU c0yru = this.LJI;
        if (c0yru != null) {
            QmiHandler.removeCallbacksAndMessages2(c0yru.LJ, null);
            C2354571GzU c2354571GzU = c0yru.LIZJ;
            if (c2354571GzU != null) {
                c2354571GzU.pause();
            }
        }
    }

    @Override // X.InterfaceC877710YOo
    public final void pausePlay() {
        C2354571GzU c2354571GzU;
        C0YRU c0yru = this.LJI;
        if (c0yru != null) {
            QmiHandler.removeCallbacksAndMessages2(c0yru.LJ, null);
            if (c0yru.LJIIIIZZ == 7 && (c2354571GzU = c0yru.LIZJ) != null) {
                c2354571GzU.pause();
            }
        }
    }

    @Override // X.InterfaceC877710YOo
    public final void clear() {
        FrameLayout frameLayout = this.LJ;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        SearchAdLynxView searchAdLynxView = this.LIZJ;
        if (searchAdLynxView != null) {
            searchAdLynxView.setVisibility(8);
        }
        View view = this.LJII;
        if (view != null) {
            view.setVisibility(8);
        }
        C0YRU c0yru = this.LJI;
        if (c0yru != null) {
            C2354571GzU c2354571GzU = c0yru.LIZJ;
            if (c2354571GzU != null) {
                c2354571GzU.LIZJ(c0yru.LIZIZ);
            }
            C2354571GzU c2354571GzU2 = c0yru.LIZJ;
            if (c2354571GzU2 != null) {
                c2354571GzU2.release();
            }
            c0yru.LIZJ = null;
            QmiHandler.removeCallbacksAndMessages2(c0yru.LJ, null);
            c0yru.LIZLLL = null;
        }
    }

    @Override // X.InterfaceC877710YOo
    public final void LJ(Function0<Long> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0YRU c0yru = this.LJI;
        if (c0yru != null) {
            c0yru.LJI = callback;
        }
    }

    @Override // X.InterfaceC877710YOo
    public final void LIZJ(long j) {
        C0YRU c0yru = this.LJI;
        if (c0yru != null) {
            if (c0yru.LJIIIIZZ == 7 && j > c0yru.LIZIZ()) {
                C2354571GzU c2354571GzU = c0yru.LIZJ;
                if (c2354571GzU != null) {
                    c2354571GzU.LIZLLL();
                    return;
                }
                return;
            }
            C2354571GzU c2354571GzU2 = c0yru.LIZJ;
            if (c2354571GzU2 != null) {
                c2354571GzU2.pause();
            }
            c0yru.LIZLLL(j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    @Override // X.InterfaceC877710YOo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C0YOR r8) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YRS.LIZIZ(X.0YOR):void");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0YRQ] */
    public C0YRS(Context context, View itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = context;
        this.LIZIZ = itemView;
        this.LIZLLL = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4m__res_0x7f0ac6bd);
        this.LJIIIIZZ = new C0YRX() { // from class: X.0YRQ
            @Override // X.C0YRX
            public final void LIZ(int i, int i2) {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                int width;
                int i3;
                Aweme awemeLIZLLL;
                Video video;
                Aweme awemeLIZLLL2;
                Video video2;
                C0YRS c0yrs = this.LIZ;
                FrameLayout frameLayout = c0yrs.LJ;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
                if (frameLayout != null) {
                    layoutParams = frameLayout.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    int screenWidth = UIUtils.getScreenWidth(c0yrs.LIZ);
                    float fDip2Px = UIUtils.dip2Px(c0yrs.LIZ, 16.0f);
                    float f = i2 / i;
                    C0YOR c0yor = c0yrs.LJFF;
                    int height = 1;
                    if (c0yor != null && (awemeLIZLLL2 = c0yor.LIZLLL()) != null && (video2 = awemeLIZLLL2.getVideo()) != null) {
                        width = video2.getWidth();
                    } else {
                        width = 1;
                    }
                    C0YOR c0yor2 = c0yrs.LJFF;
                    if (c0yor2 != null && (awemeLIZLLL = c0yor2.LIZLLL()) != null && (video = awemeLIZLLL.getVideo()) != null) {
                        height = video.getHeight();
                    }
                    float f2 = height / width;
                    int i4 = (int) (screenWidth - (2 * fDip2Px));
                    float f3 = i4;
                    int i5 = (int) (f2 * f3);
                    int i6 = (int) (f3 * f);
                    marginLayoutParams.width = i4;
                    marginLayoutParams.height = i6;
                    marginLayoutParams.leftMargin = (int) fDip2Px;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0yrs.LIZIZ, R.id.tv_desc);
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        i3 = marginLayoutParams2.topMargin;
                    } else {
                        i3 = 0;
                    }
                    int i7 = i6 - i5;
                    if (C877410YNk.LJIJ(c0yrs.LJFF)) {
                        i7 = (int) ((i7 / 82.0f) * 54.0f);
                    }
                    int iDip2Px = i7 - ((int) UIUtils.dip2Px(c0yrs.LIZ, 35.0f));
                    if (iDip2Px > 0) {
                        if (marginLayoutParams2 != null) {
                            marginLayoutParams2.topMargin = iDip2Px;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams2);
                    } else {
                        marginLayoutParams.topMargin = i3 - iDip2Px;
                    }
                    FrameLayout frameLayout2 = c0yrs.LJ;
                    if (frameLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, marginLayoutParams);
                    }
                }
            }
        };
    }
}

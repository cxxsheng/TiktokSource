package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.view.swipeback.SwipeBackLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.1EAp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2281201EAp extends AbstractC2281221EAr {
    public final /* synthetic */ SwipeBackLayout LIZ;

    @Override // X.AbstractC2281221EAr
    public final int LIZIZ() {
        this.LIZ.getClass();
        FragmentActivity fragmentActivity = this.LIZ.e;
        if (fragmentActivity == null || !(fragmentActivity instanceof C0JHA) || fragmentActivity.getSupportFragmentManager().getBackStackEntryCount() > 1) {
            return 0;
        }
        return 1;
    }

    public C2281201EAp(SwipeBackLayout swipeBackLayout) {
        this.LIZ = swipeBackLayout;
    }

    @Override // X.AbstractC2281221EAr
    public final void LIZJ(int i) {
        Object objValueOf;
        SwipeBackLayout swipeBackLayout = this.LIZ;
        int i2 = swipeBackLayout.l;
        if ((i2 & 1) != 0) {
            swipeBackLayout.c = Math.abs(i / (swipeBackLayout.getWidth() + this.LIZ.g.getIntrinsicWidth()));
            this.LIZ.q = i;
        } else if ((i2 & 2) != 0) {
            swipeBackLayout.c = Math.abs(i / (swipeBackLayout.f.getWidth() + this.LIZ.h.getIntrinsicWidth()));
        }
        AppBrandLogger.d("SwipeBackLayout", "mScrollPercent:", Float.valueOf(this.LIZ.c));
        this.LIZ.invalidate();
        this.LIZ.getClass();
        if (this.LIZ.c > 1.0f) {
            if (C0JTV.LIZIZ()) {
                int i3 = this.LIZ.l;
                if ((i3 & 1) != 0) {
                    AppBrandLogger.d("SwipeBackLayout", "left:", Integer.valueOf(i), "getWidth():", Integer.valueOf(this.LIZ.getWidth()), "mShadowLeft.getIntrinsicWidth():", Integer.valueOf(this.LIZ.g.getIntrinsicWidth()));
                } else if ((i3 & 2) != 0) {
                    Object[] objArr = new Object[6];
                    objArr[0] = "left:";
                    objArr[1] = Integer.valueOf(i);
                    objArr[2] = "mContentView.getWidth() :";
                    objArr[3] = Integer.valueOf(this.LIZ.f.getWidth());
                    objArr[4] = "mShadowLeft.getIntrinsicWidth():";
                    Drawable drawable = this.LIZ.g;
                    if (drawable != null) {
                        objValueOf = Integer.valueOf(drawable.getIntrinsicWidth());
                    } else {
                        objValueOf = "";
                    }
                    objArr[5] = objValueOf;
                    AppBrandLogger.d("SwipeBackLayout", objArr);
                }
            }
            this.LIZ.getClass();
            C2281191EAo c2281191EAo = this.LIZ.b;
            if (c2281191EAo.LIZ == 0) {
                return;
            }
            c2281191EAo.LJIILIIL(0);
            if (!this.LIZ.e.isFinishing()) {
                SwipeBackLayout swipeBackLayout2 = this.LIZ;
                InterfaceC2266281DgN interfaceC2266281DgN = swipeBackLayout2.f8321t;
                if (interfaceC2266281DgN != null) {
                    interfaceC2266281DgN.LIZ(swipeBackLayout2.e);
                }
                if (this.LIZ.e instanceof ActivityC489520J1n) {
                    C0J9U.LIZLLL(new Runnable() { // from class: X.1EAq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AppBrandLogger.i("SwipeBackLayout", "resetSwipeViewAfterSwipeBack");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a.LIZ, 0);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(4);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getX() > 0.0f) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom());
                                }
                            }
                            this.a.LIZ.q = 0;
                        }
                    }, true);
                }
            }
        }
    }

    @Override // X.AbstractC2281221EAr
    public final int LIZ(View view, int i) {
        int i2 = this.LIZ.l;
        if ((i2 & 1) != 0) {
            return Math.min(view.getWidth(), Math.max(i, 0));
        }
        if ((i2 & 2) == 0) {
            return 0;
        }
        return Math.min(0, Math.max(i, -view.getWidth()));
    }
}

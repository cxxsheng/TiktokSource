package Y;

import X.C1054003xX;
import X.C330570Cqq;
import X.C337620D5h;
import X.C343090DQi;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.inflow.common.ui.InFeedCardAdapter;
import com.bytedance.android.shopping.inflow.promo.PromoProductFeedFragment;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public class ASListenerS0S0101000_7 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (1 - this.$t != 0) {
            super.onScrollStateChanged(recyclerView, i);
        } else {
            onScrollStateChanged$0(this, recyclerView, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) throws JSONException {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS0S0101000_7(C330570Cqq c330570Cqq, int i) {
        this.$t = i;
        this.l0 = c330570Cqq;
        this.i1 = -1;
    }

    public ASListenerS0S0101000_7(PromoProductFeedFragment promoProductFeedFragment, int i) {
        this.$t = i;
        this.l0 = promoProductFeedFragment;
    }

    public static final void onScrollStateChanged$0(ASListenerS0S0101000_7 aSListenerS0S0101000_7, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        float f;
        Integer numValueOf;
        View view;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            View view2 = null;
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                PromoProductFeedFragment promoProductFeedFragment = (PromoProductFeedFragment) aSListenerS0S0101000_7.l0;
                View viewFindSnapView = promoProductFeedFragment.f7150t.findSnapView(linearLayoutManager);
                if (viewFindSnapView != null) {
                    int position = linearLayoutManager.getPosition(viewFindSnapView);
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(position);
                    InFeedCardAdapter inFeedCardAdapter = promoProductFeedFragment.s;
                    if (inFeedCardAdapter != null) {
                        inFeedCardAdapter.LLLLLLL(position, viewHolderFindViewHolderForAdapterPosition);
                    }
                    if (position == 0) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    View view3 = promoProductFeedFragment.l;
                    if (view3 != null) {
                        view3.setAlpha(f);
                    }
                    ECDraweeView eCDraweeView = promoProductFeedFragment.k;
                    if (eCDraweeView != null) {
                        eCDraweeView.setAlpha(f);
                    }
                    if (position == 0) {
                        FrameLayout frameLayout = promoProductFeedFragment.n;
                        if (frameLayout != null) {
                            numValueOf = Integer.valueOf(frameLayout.getChildCount());
                        } else {
                            numValueOf = null;
                        }
                        if (C337620D5h.LJI(numValueOf) > 0) {
                            FrameLayout frameLayout2 = promoProductFeedFragment.n;
                            if (frameLayout2 != null) {
                                C343090DQi c343090DQi = promoProductFeedFragment.p;
                                if (c343090DQi != null) {
                                    view = c343090DQi.b;
                                } else {
                                    view = null;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, view);
                            }
                            C1054003xX c1054003xX = promoProductFeedFragment.o;
                            if (c1054003xX != null) {
                                C343090DQi c343090DQi2 = promoProductFeedFragment.p;
                                if (c343090DQi2 != null) {
                                    view2 = c343090DQi2.b;
                                }
                                c1054003xX.addView(view2);
                            }
                            TextView textView = promoProductFeedFragment.q;
                            if (textView != null) {
                                textView.setVisibility(4);
                            }
                        }
                    }
                }
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                int itemCount = linearLayoutManager.getItemCount();
                if (itemCount > 0 && iFindLastVisibleItemPosition >= itemCount - 3) {
                    promoProductFeedFragment.uV().cl1();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrolled$0(Y.ASListenerS0S0101000_7 r2, androidx.recyclerview.widget.RecyclerView r3, int r4, int r5) throws org.json.JSONException {
        /*
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            super.onScrolled(r3, r4, r5)
            if (r4 <= 0) goto L3c
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r3.getLayoutManager()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L4f
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            if (r1 == 0) goto L4f
            int r1 = r1.findLastVisibleItemPosition()
        L1a:
            int r0 = r2.i1
            if (r1 == r0) goto L3b
            if (r1 < 0) goto L3b
            r2.i1 = r1
            java.lang.Object r0 = r2.l0
            X.0Cqq r0 = (X.C330570Cqq) r0
            X.0Cqs r2 = r0.LIZ(r1)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.Long r0 = r2.LIZIZ
            if (r0 != 0) goto L38
            r2.LIZIZ = r1
        L38:
            r2.LIZ()
        L3b:
            return
        L3c:
            if (r4 >= 0) goto L51
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r3.getLayoutManager()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L4f
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            if (r1 == 0) goto L4f
            int r1 = r1.findFirstVisibleItemPosition()
            goto L1a
        L4f:
            r1 = -1
            goto L1a
        L51:
            java.lang.Object r0 = r2.l0
            X.0Cqq r0 = (X.C330570Cqq) r0
            X.0Cqb r0 = r0.LIZ
            int r1 = r0.getCurrentPosition()
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS0S0101000_7.onScrolled$0(Y.ASListenerS0S0101000_7, androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    public static final void onScrolled$1(ASListenerS0S0101000_7 aSListenerS0S0101000_7, RecyclerView recyclerView, int i, int i2) {
        View view;
        Integer numValueOf;
        View view2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        aSListenerS0S0101000_7.i1 += i2;
        C343090DQi c343090DQi = ((PromoProductFeedFragment) aSListenerS0S0101000_7.l0).p;
        if (c343090DQi != null && (view = c343090DQi.b) != null) {
            float fAbs = Math.abs(aSListenerS0S0101000_7.i1) / view.getMeasuredHeight();
            if (fAbs > 1.0f) {
                fAbs = 1.0f;
            } else if (fAbs < 0.0f) {
                fAbs = 0.0f;
            }
            View view3 = ((PromoProductFeedFragment) aSListenerS0S0101000_7.l0).l;
            if (view3 != null) {
                view3.setAlpha(fAbs);
            }
            ECDraweeView eCDraweeView = ((PromoProductFeedFragment) aSListenerS0S0101000_7.l0).k;
            if (eCDraweeView != null) {
                eCDraweeView.setAlpha(fAbs);
            }
            C1054003xX c1054003xX = ((PromoProductFeedFragment) aSListenerS0S0101000_7.l0).o;
            View view4 = null;
            if (c1054003xX != null) {
                numValueOf = Integer.valueOf(c1054003xX.getChildCount());
            } else {
                numValueOf = null;
            }
            if (C337620D5h.LJI(numValueOf) > 0 && i2 != 0) {
                PromoProductFeedFragment promoProductFeedFragment = (PromoProductFeedFragment) aSListenerS0S0101000_7.l0;
                C1054003xX c1054003xX2 = promoProductFeedFragment.o;
                if (c1054003xX2 != null) {
                    C343090DQi c343090DQi2 = promoProductFeedFragment.p;
                    if (c343090DQi2 != null) {
                        view2 = c343090DQi2.b;
                    } else {
                        view2 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1054003xX2, view2);
                }
                PromoProductFeedFragment promoProductFeedFragment2 = (PromoProductFeedFragment) aSListenerS0S0101000_7.l0;
                FrameLayout frameLayout = promoProductFeedFragment2.n;
                if (frameLayout != null) {
                    C343090DQi c343090DQi3 = promoProductFeedFragment2.p;
                    if (c343090DQi3 != null) {
                        view4 = c343090DQi3.b;
                    }
                    frameLayout.addView(view4);
                }
                TextView textView = ((PromoProductFeedFragment) aSListenerS0S0101000_7.l0).q;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            }
        }
    }
}

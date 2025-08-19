package X;

import Y.ATListenerS632S0100000_26;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0h78, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195790h78 extends ScrollBackgroundHolder {
    public C837510WmY LJJIJIIJIL;
    public C850880XJj LJJIJIL;
    public Integer LJJIL;
    public boolean LJJIZ;
    public final PointF LJJIJL = new PointF(0.0f, 0.0f);
    public final PointF LJJIJLIJ = new PointF(0.0f, 0.0f);
    public final C1195840h7D LJJJ = new InterfaceC837520WmZ() { // from class: X.0h7D
        public boolean LIZ = true;

        @Override // X.InterfaceC837520WmZ
        public final boolean LIZ() {
            boolean z = this.LIZ;
            if (z) {
                this.LIZ = false;
            }
            return z;
        }
    };
    public final ATListenerS632S0100000_26 LJJJI = new ATListenerS632S0100000_26(this, 12);

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder, X.InterfaceC1194750h5S
    public final void detach() {
        super.detach();
        RelativeLayout relativeLayout = this.LIZLLL;
        if (relativeLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(relativeLayout, this.LJJIJIIJIL);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        RelativeLayout relativeLayout = this.LIZLLL;
        ImageView imageView = this.LJ;
        C837510WmY c837510WmY = this.LJJIJIIJIL;
        if (relativeLayout != null && imageView != null && c837510WmY != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(5, imageView.getId());
            layoutParams.addRule(6, imageView.getId());
            layoutParams.addRule(7, imageView.getId());
            layoutParams.addRule(8, imageView.getId());
            relativeLayout.addView(c837510WmY, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIILLIIL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        C837510WmY c837510WmY = this.LJJIJIIJIL;
        if (c837510WmY != null) {
            c837510WmY.setBitmap(bitmap);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIIZILJ(int i) {
        List<RectF> listGl1;
        super.LJIIZILJ(i);
        C837510WmY c837510WmY = this.LJJIJIIJIL;
        if (c837510WmY != null) {
            VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
            if (visualSearchResultViewModel != null) {
                listGl1 = visualSearchResultViewModel.gl1(this.LIZIZ);
            } else {
                listGl1 = null;
            }
            c837510WmY.setDetectionList(listGl1);
        }
        C837510WmY c837510WmY2 = this.LJJIJIIJIL;
        if (c837510WmY2 != null) {
            c837510WmY2.setSelectedIndex(i);
        }
    }

    public final void LJIJJ(MotionEvent motionEvent) {
        RelativeLayout.LayoutParams layoutParams;
        if (!this.LJI || this.LJJII == 3) {
            return;
        }
        RelativeLayout relativeLayout = this.LIZLLL;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (relativeLayout != null) {
            layoutParams2 = relativeLayout.getLayoutParams();
        }
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            int i = layoutParams.topMargin;
            int rawY = (int) ((i + motionEvent.getRawY()) - this.LJJIJLIJ.y);
            IntRange intRange = this.LJIIIZ;
            int first = intRange.getFirst();
            if (rawY <= intRange.getLast() && first <= rawY) {
                layoutParams.topMargin = rawY;
                RelativeLayout relativeLayout2 = this.LIZLLL;
                if (relativeLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, layoutParams);
                }
                this.LJIIL = rawY;
                return;
            }
            if (rawY < this.LJIIIZ.getFirst()) {
                if (i >= this.LJIIIZ.getFirst()) {
                    int first2 = this.LJIIIZ.getFirst();
                    layoutParams.topMargin = first2;
                    RelativeLayout relativeLayout3 = this.LIZLLL;
                    if (relativeLayout3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout3, layoutParams);
                    }
                    this.LJIIL = first2;
                    return;
                }
                if (rawY <= i) {
                    return;
                }
                layoutParams.topMargin = rawY;
                RelativeLayout relativeLayout4 = this.LIZLLL;
                if (relativeLayout4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout4, layoutParams);
                }
                this.LJIIL = rawY;
                return;
            }
            if (rawY <= this.LJIIIZ.getLast()) {
                return;
            }
            if (i <= this.LJIIIZ.getLast()) {
                int last = this.LJIIIZ.getLast();
                layoutParams.topMargin = last;
                RelativeLayout relativeLayout5 = this.LIZLLL;
                if (relativeLayout5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout5, layoutParams);
                }
                this.LJIIL = last;
                return;
            }
            if (rawY >= i) {
                return;
            }
            layoutParams.topMargin = rawY;
            RelativeLayout relativeLayout6 = this.LIZLLL;
            if (relativeLayout6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout6, layoutParams);
            }
            this.LJIIL = rawY;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIIJ(int i, boolean z, Integer num) {
        if (!z && num != null && num.intValue() == 5) {
            return;
        }
        super.LJIIJ(i, z, num);
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIILL(Fragment fragment, RelativeLayout relativeLayout, ImageView imageView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (relativeLayout == null || imageView == null) {
            return;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            C837510WmY c837510WmY = new C837510WmY(activity);
            this.LJJIJIIJIL = c837510WmY;
            c837510WmY.setStrategy(this.LJJJ);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c837510WmY, this.LJJJI);
        }
        super.LJIILL(fragment, relativeLayout, imageView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C850880XJj LJIJJLI(int i, int i2, boolean z) {
        Integer num;
        List<RectF> absDetectionList;
        RectF rectF;
        List<RectF> absDetectionList2;
        C837510WmY c837510WmY;
        List<RectF> absDetectionList3;
        RectF rectF2;
        int i3;
        MutableLiveData mutableLiveDataDl1;
        VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
        if (visualSearchResultViewModel != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1(this.LIZIZ)) != null) {
            num = (Integer) mutableLiveDataDl1.getValue();
        } else {
            num = null;
        }
        if (num != null && z && (c837510WmY = this.LJJIJIIJIL) != null && (absDetectionList3 = c837510WmY.getAbsDetectionList()) != null && (rectF2 = absDetectionList3.get(num.intValue())) != null) {
            float f = rectF2.left;
            float f2 = this.LJJIII;
            float f3 = rectF2.top;
            if (new Region((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2)).contains(i, i2)) {
                i3 = 1;
            } else {
                float f4 = rectF2.right;
                float f5 = this.LJJIII;
                float f6 = rectF2.top;
                if (new Region((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5)).contains(i, i2)) {
                    i3 = 2;
                } else {
                    float f7 = rectF2.right;
                    float f8 = this.LJJIII;
                    float f9 = rectF2.bottom;
                    if (new Region((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8)).contains(i, i2)) {
                        i3 = 3;
                    } else {
                        float f10 = rectF2.left;
                        float f11 = this.LJJIII;
                        float f12 = rectF2.bottom;
                        if (new Region((int) (f10 - f11), (int) (f12 - f11), (int) (f10 + f11), (int) (f12 + f11)).contains(i, i2)) {
                            i3 = 4;
                        }
                    }
                }
            }
            return new C850880XJj(i3, num, rectF2);
        }
        C837510WmY c837510WmY2 = this.LJJIJIIJIL;
        if (c837510WmY2 != null && (absDetectionList2 = c837510WmY2.getAbsDetectionList()) != null) {
            int i4 = 0;
            for (Object obj : absDetectionList2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RectF rectF3 = (RectF) obj;
                if ((num == null || i4 != num.intValue()) && new Region((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom).contains(i, i2)) {
                    return new C850880XJj(0, Integer.valueOf(i4), rectF3);
                }
                i4 = i5;
            }
        }
        if (num != null) {
            int iIntValue = num.intValue();
            C837510WmY c837510WmY3 = this.LJJIJIIJIL;
            if (c837510WmY3 != null && (absDetectionList = c837510WmY3.getAbsDetectionList()) != null && (rectF = absDetectionList.get(iIntValue)) != null && new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom).contains(i, i2)) {
                return new C850880XJj(0, Integer.valueOf(iIntValue), rectF);
            }
        }
        return new C850880XJj(-1, null, null);
    }
}

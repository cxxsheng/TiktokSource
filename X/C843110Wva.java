package X;

import Y.AObjectS158S0100000_20;
import android.widget.ImageView;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.ClassroomRoundImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843110Wva extends AbstractC843130Wvc {
    public ClassroomRoundImageView e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final AObjectS158S0100000_20 j;
    public final AObjectS158S0100000_20 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C843110Wva(C843180Wvh config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.f = -1L;
        this.h = -1;
        this.i = -1;
        this.j = new AObjectS158S0100000_20(this, 7);
        this.k = new AObjectS158S0100000_20(this, 6);
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.player.seekbar.presenter.BaseEPSeekbarPresenter
    public final void U(InterfaceC843090WvY interfaceC843090WvY) {
        long jDuration;
        int iIntValue;
        boolean zIsDebug;
        Throwable th;
        C843040WvT c843040WvTT;
        C843040WvT c843040WvTT2;
        C843040WvT c843040WvTT3;
        C843040WvT c843040WvTT4;
        C09B9<C842350WuM> c09b9;
        C09B9<C842350WuM> c09b92;
        C09B9<C843060WvV> c09b93;
        C09B9<C843060WvV> c09b94;
        int i;
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZIZ3;
        int iMax;
        ImageView.ScaleType scaleType;
        int iLIZIZ4;
        Pair<Integer, Integer> pairLIZ;
        Pair<Integer, Integer> pairLIZ2;
        this.d.getClass();
        InterfaceC843090WvY interfaceC843090WvY2 = this.a;
        if (interfaceC843090WvY2 != null) {
            jDuration = interfaceC843090WvY2.duration();
        } else {
            jDuration = -1;
        }
        this.f = jDuration;
        InterfaceC843090WvY interfaceC843090WvY3 = this.a;
        int iIntValue2 = -1;
        if (interfaceC843090WvY3 != null && (pairLIZ2 = interfaceC843090WvY3.LIZ()) != null) {
            iIntValue = pairLIZ2.getFirst().intValue();
        } else {
            iIntValue = -1;
        }
        this.h = iIntValue;
        InterfaceC843090WvY interfaceC843090WvY4 = this.a;
        if (interfaceC843090WvY4 != null && (pairLIZ = interfaceC843090WvY4.LIZ()) != null) {
            iIntValue2 = pairLIZ.getSecond().intValue();
        }
        this.i = iIntValue2;
        try {
            ClassroomRoundImageView classroomRoundImageView = (ClassroomRoundImageView) getQuery().find(R.id.ff6).view();
            this.e = classroomRoundImageView;
            int i2 = this.i;
            if (i2 > 0 && (i = this.h) > 0 && classroomRoundImageView != null) {
                float f = i2 / i;
                if (f > 0.75f) {
                    Pair<Integer, Integer> pair = this.d.c.b;
                    if (pair != null) {
                        iLIZIZ2 = pair.getFirst().intValue();
                    } else {
                        iLIZIZ2 = C842950WvK.LIZIZ(88);
                    }
                    int i3 = (int) (iLIZIZ2 * f);
                    if (pair != null) {
                        iLIZIZ4 = pair.getSecond().intValue();
                    } else {
                        iLIZIZ4 = C842950WvK.LIZIZ(140);
                    }
                    iMax = Math.min(i3, iLIZIZ4);
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                } else {
                    Pair<Integer, Integer> pair2 = this.d.c.c;
                    if (pair2 != null) {
                        iLIZIZ = pair2.getFirst().intValue();
                    } else {
                        iLIZIZ = C842950WvK.LIZIZ(140);
                    }
                    iLIZIZ2 = C842950WvK.LIZIZ(1) + iLIZIZ;
                    int i4 = (int) (iLIZIZ2 * f);
                    if (pair2 != null) {
                        iLIZIZ3 = pair2.getSecond().intValue();
                    } else {
                        iLIZIZ3 = C842950WvK.LIZIZ(78);
                    }
                    iMax = Math.max(i4, iLIZIZ3);
                    scaleType = ImageView.ScaleType.FIT_CENTER;
                }
                classroomRoundImageView.getLayoutParams().width = iLIZIZ2 + classroomRoundImageView.getPaddingLeft() + classroomRoundImageView.getPaddingRight();
                classroomRoundImageView.getLayoutParams().height = iMax + classroomRoundImageView.getPaddingTop() + classroomRoundImageView.getPaddingBottom();
                classroomRoundImageView.setScaleType(scaleType);
                classroomRoundImageView.setImageDrawable(null);
            }
            getView().setVisibility(8);
        } finally {
            if (zIsDebug) {
            }
            c843040WvTT = T();
            if (c843040WvTT != null) {
                c09b94.removeObserver(this.k);
            }
            c843040WvTT2 = T();
            if (c843040WvTT2 != null) {
                c09b93.observe(getQContext().lifecycleOwner(), this.k);
            }
            c843040WvTT3 = T();
            if (c843040WvTT3 != null) {
                c09b92.removeObserver(this.j);
            }
            c843040WvTT4 = T();
            if (c843040WvTT4 == null) {
            } else {
                return;
            }
        }
        c843040WvTT = T();
        if (c843040WvTT != null && (c09b94 = c843040WvTT.b) != null) {
            c09b94.removeObserver(this.k);
        }
        c843040WvTT2 = T();
        if (c843040WvTT2 != null && (c09b93 = c843040WvTT2.b) != null) {
            c09b93.observe(getQContext().lifecycleOwner(), this.k);
        }
        c843040WvTT3 = T();
        if (c843040WvTT3 != null && (c09b92 = c843040WvTT3.a) != null) {
            c09b92.removeObserver(this.j);
        }
        c843040WvTT4 = T();
        if (c843040WvTT4 == null && (c09b9 = c843040WvTT4.a) != null) {
            c09b9.observe(getQContext().lifecycleOwner(), this.j);
        }
    }
}

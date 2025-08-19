package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.base.ui.DampScrollableLayout;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.discovery.ui.TeenBallSquareSubPageFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307240k0t implements InterfaceC1323930kRo, InterfaceC1305170jxY {
    public final TeenBallSquareSubPageFragment a;
    public boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    @Override // X.InterfaceC1323930kRo
    public final boolean onScrollEnd() {
        return false;
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScrolled(float f, float f2) {
    }

    @Override // X.InterfaceC1305170jxY
    public final View LJJI() {
        return this.a._$_findCachedViewById(R.id.af_);
    }

    public C1307240k0t(TeenBallSquareSubPageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = TiktokSkinHelper.isNightMode();
        this.d = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a91);
        this.e = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a93);
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        int i3;
        MutableLiveData<Float> mutableLiveData;
        MutableLiveData<Float> mutableLiveData2;
        int i4;
        MutableLiveData<Integer> mutableLiveData3;
        TeenBallSquareSubPageFragment teenBallSquareSubPageFragment = this.a;
        C1307250k0u c1307250k0u = teenBallSquareSubPageFragment.l;
        if (c1307250k0u != null && (mutableLiveData3 = c1307250k0u.l) != null) {
            mutableLiveData3.setValue(Integer.valueOf(i));
        }
        if (this.b) {
            TeenBallSquareSubPageFragment teenBallSquareSubPageFragment2 = this.a;
            float f = (i - (((teenBallSquareSubPageFragment2.f12960m - teenBallSquareSubPageFragment2.n) - teenBallSquareSubPageFragment2.o) - this.e)) / (r7 - r1);
            boolean z = true;
            float fMin = 1 - Math.min(1.0f, Math.max(0.0f, f));
            if (fMin != 0.0f) {
                z = false;
            }
            if (z) {
                if (this.c) {
                    i4 = R.drawable.__res_0x7f085d5e;
                } else {
                    i4 = R.drawable.__res_0x7f085d5d;
                }
                TeenBallSquareSubPageFragment teenBallSquareSubPageFragment3 = this.a;
                teenBallSquareSubPageFragment3._$_findCachedViewById(R.id.z2__res_0x7f0aa9b0).setVisibility(0);
                teenBallSquareSubPageFragment3._$_findCachedViewById(R.id.z28).setBackground(UiExtKt.LJIIIZ(i4));
            } else {
                TeenBallSquareSubPageFragment teenBallSquareSubPageFragment4 = this.a;
                teenBallSquareSubPageFragment4._$_findCachedViewById(R.id.z2__res_0x7f0aa9b0).setVisibility(4);
                teenBallSquareSubPageFragment4._$_findCachedViewById(R.id.z28).setBackground(UiExtKt.LJIIIZ(R.drawable.__res_0x7f085d5f));
            }
            C1307250k0u c1307250k0u2 = this.a.l;
            if (c1307250k0u2 != null && (mutableLiveData2 = c1307250k0u2.k) != null) {
                mutableLiveData2.setValue(Float.valueOf(fMin));
            }
        } else {
            teenBallSquareSubPageFragment._$_findCachedViewById(R.id.z2__res_0x7f0aa9b0).setVisibility(0);
        }
        float f2 = i;
        if (this.b) {
            TeenBallSquareSubPageFragment teenBallSquareSubPageFragment5 = this.a;
            i3 = ((teenBallSquareSubPageFragment5.f12960m - teenBallSquareSubPageFragment5.n) - teenBallSquareSubPageFragment5.o) + this.d;
        } else {
            i3 = this.a.p;
        }
        float fMin2 = Math.min(1.0f, Math.max(0.0f, (f2 - i3) / this.a._$_findCachedViewById(R.id.z2__res_0x7f0aa9b0).getHeight()));
        C1307250k0u c1307250k0u3 = this.a.l;
        if (c1307250k0u3 != null && (mutableLiveData = c1307250k0u3.j) != null) {
            mutableLiveData.setValue(Float.valueOf(fMin2));
        }
        ((DampScrollableLayout) teenBallSquareSubPageFragment._$_findCachedViewById(R.id.z3b)).setMaxScrollHeight(UiExtKt.LJIIL());
    }
}

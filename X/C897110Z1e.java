package X;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.ILunaExtService;
import com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView;
import com.ss.android.ugc.aweme.miniluna.LunaExtService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897110Z1e extends ViewModel {
    public WeakReference<AbsLunaMinibarView> a;
    public final MutableLiveData<Boolean> b = new MutableLiveData<>(Boolean.FALSE);

    public final boolean isShow() {
        Boolean value = this.b.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final void hide() {
        Boolean boolValueOf;
        AbsLunaMinibarView absLunaMinibarView;
        AbsLunaMinibarView absLunaMinibarView2;
        WeakReference<AbsLunaMinibarView> weakReference = this.a;
        if (weakReference != null && (absLunaMinibarView2 = weakReference.get()) != null) {
            absLunaMinibarView2.hide();
        }
        MutableLiveData<Boolean> mutableLiveData = this.b;
        WeakReference<AbsLunaMinibarView> weakReference2 = this.a;
        if (weakReference2 != null && (absLunaMinibarView = weakReference2.get()) != null) {
            boolValueOf = Boolean.valueOf(absLunaMinibarView.isShowing());
        } else {
            boolValueOf = Boolean.FALSE;
        }
        mutableLiveData.setValue(boolValueOf);
    }

    public final void show() {
        AbsLunaMinibarView absLunaMinibarView;
        AbsLunaMinibarView absLunaMinibarView2;
        WeakReference<AbsLunaMinibarView> weakReference = this.a;
        Boolean boolValueOf = null;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<AbsLunaMinibarView> weakReference2 = this.a;
            if (weakReference2 != null && (absLunaMinibarView2 = weakReference2.get()) != null) {
                absLunaMinibarView2.show();
            }
            MutableLiveData<Boolean> mutableLiveData = this.b;
            WeakReference<AbsLunaMinibarView> weakReference3 = this.a;
            if (weakReference3 != null && (absLunaMinibarView = weakReference3.get()) != null) {
                boolValueOf = Boolean.valueOf(absLunaMinibarView.isShowing());
            }
            mutableLiveData.setValue(boolValueOf);
            return;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final void Yk1(ViewGroup parent) {
        AbsLunaMinibarView miniBarView$default;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(parent, "parent");
        WeakReference<AbsLunaMinibarView> weakReference = this.a;
        if (weakReference == null || (miniBarView$default = weakReference.get()) == null) {
            ILunaExtService iLunaExtServiceLIZLLL = LunaExtService.LIZLLL();
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            miniBarView$default = ILunaExtService.DefaultImpls.getMiniBarView$default(iLunaExtServiceLIZLLL, context, null, 0, Integer.valueOf(R.color.__res_0x7f060004), 6, null);
            if (miniBarView$default != null) {
                this.a = new WeakReference<>(miniBarView$default);
            } else {
                return;
            }
        }
        if (Intrinsics.areEqual(miniBarView$default.getParent(), parent)) {
            return;
        }
        ViewParent parent2 = miniBarView$default.getParent();
        if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, miniBarView$default);
        }
        parent.addView(miniBarView$default);
    }
}

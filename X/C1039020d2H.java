package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039020d2H extends C1038650d1g<C1038870d22, C1038920d27<C1038870d22>> implements InterfaceC1036430cy6 {
    public final C1047690dGG e;
    public ViewGroup f;
    public int g;

    @Override // X.InterfaceC1036430cy6
    public final int getContainerHeight() {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            return viewGroup.getHeight();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ixf);
        this.f = viewGroup;
        if (this.e.f && viewGroup != null) {
            viewGroup.setPadding(0, 0, 0, 0);
        }
        ViewGroup viewGroup2 = this.f;
        if (viewGroup2 != null) {
            viewGroup2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0d2I
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    MutableLiveData<Integer> mutableLiveData;
                    ViewGroup viewGroup3 = this.a.f;
                    if (viewGroup3 == null) {
                        return;
                    }
                    int height = viewGroup3.getHeight();
                    C1039020d2H c1039020d2H = this.a;
                    if (height != c1039020d2H.g) {
                        C1043750d9u c1043750d9u = c1039020d2H.e.i;
                        if (c1043750d9u != null && (mutableLiveData = c1043750d9u.A) != null) {
                            mutableLiveData.setValue(Integer.valueOf(height));
                        }
                        this.a.g = height;
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1039020d2H(C1047690dGG cmtContext, C1038920d27<C1038870d22> viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        Fragment fragment = cmtContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1036430cy6.class, this, fragment);
        }
    }
}

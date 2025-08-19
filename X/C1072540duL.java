package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pinch.ui.PinchMoreView;
import com.ss.android.ugc.aweme.pinch.ui.PinchPIPView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0duL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072540duL extends AbstractC1072510duI {
    public final ViewGroup k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public PinchMoreView f2904m;
    public PinchPIPView n;

    @Override // X.AbstractC1072510duI
    public final void LJIILL() {
        PinchPIPView pinchPIPView = this.n;
        if (pinchPIPView != null) {
            pinchPIPView.onResume();
        }
    }

    public final boolean LJIIZILJ() {
        if (C21629519e6.LJJJIL(this.h) || C21629519e6.LJIJI(this.h)) {
            return false;
        }
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null && c1658270t94.LJJIJIL && C21629519e6.LJJIFFI(this.h)) {
            return false;
        }
        C1658410t9I c1658410t9I = this.f;
        if (c1658410t9I != null && c1658410t9I.Sf0()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x012b  */
    @Override // X.AbstractC1072510duI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL() {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1072540duL.LJIILJJIL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1072540duL(View rootView, ViewGroup parentView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.k = parentView;
        this.l = LayoutInflater.from(this.e).inflate(R.layout.__res_0x7f0d08b4, parentView);
    }
}

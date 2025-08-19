package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261421DWn extends AbstractC1040350d4Q<C961330b0y> {
    public TextView LJI;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Boolean boolValueOf;
        C961330b0y state = (C961330b0y) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        TextView textView = this.LJI;
        if (textView != null) {
            textView.setVisibility(state.LIZ);
        }
        TextView textView2 = this.LJI;
        if (textView2 != null && ViewExtensionsKt.isVisibile(textView2)) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(10));
            C1DXT c1dxtLIZ = C1DXD.LIZ(this);
            if (c1dxtLIZ != null) {
                boolValueOf = Boolean.valueOf(c1dxtLIZ.LJJIFFI());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                TextView textView3 = this.LJI;
                if (textView3 != null) {
                    textView3.setTextSize(1, 12.0f);
                }
                TextView textView4 = this.LJI;
                if (textView4 != null && ProfileLargeFontModeUtil.LJIJI() > 1.0f) {
                    textView4.setTextSize(1, 14.0f);
                    ViewGroup.LayoutParams layoutParams = textView4.getLayoutParams();
                    layoutParams.width = -2;
                    layoutParams.height = -2;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    @Override // X.AbstractC1040350d4Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC961310b0w LJIJI(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r1 = r6 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            r0 = 0
            if (r1 == 0) goto L87
            X.C1DXD.LIZ(r5)
            X.C1DXD.LIZ(r5)
            android.content.Context r0 = r5.LJIIIZ()
            boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
            java.lang.String r2 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            if (r0 == 0) goto Lb4
            android.content.Context r0 = r5.LJIIIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<X.1DWm> r0 = X.C2261411DWm.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.1DWm r0 = (X.C2261411DWm) r0
            boolean r0 = r0.b
            if (r0 == 0) goto Lb4
            X.140Q r4 = X.C140Q.b
        L30:
            if (r4 == 0) goto L80
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            boolean r0 = X.C0LPM.LIZJ(r6)
            r3 = 0
            if (r0 == 0) goto La5
            android.content.Context r0 = r5.LJIIIZ()
            boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L80
            android.content.Context r0 = r5.LJIIIZ()
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<X.1DWm> r0 = X.C2261411DWm.class
            androidx.lifecycle.ViewModel r1 = r1.get(r0)
            X.1DWm r1 = (X.C2261411DWm) r1
            if (r1 == 0) goto L80
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r0 = r1.a
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L80
            java.lang.String r0 = r6.getAid()
            if (r0 == 0) goto L88
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r0 = r1.a
            java.lang.Object r1 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.util.Set r1 = (java.util.Set) r1
            java.lang.String r0 = r6.getAid()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L88
        L80:
            r3 = 8
        L82:
            X.0b0y r0 = new X.0b0y
            r0.<init>(r3)
        L87:
            return r0
        L88:
            java.util.List r0 = X.C0LPM.LIZ(r6)
            java.util.Iterator r2 = r0.iterator()
        L90:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r1 = r2.next()
            java.lang.String r0 = r6.getAuthorUid()
            boolean r0 = r4.LIZIZ(r1, r0)
            if (r0 == 0) goto L90
            goto L82
        La5:
            java.lang.String r1 = r6.getAuthorUid()
            java.lang.String r0 = r6.getAid()
            boolean r0 = r4.LIZIZ(r0, r1)
            if (r0 == 0) goto L80
            goto L82
        Lb4:
            android.content.Context r0 = r5.LJIIIZ()
            boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L80
            android.content.Context r0 = r5.LJIIIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<X.1DWm> r0 = X.C2261411DWm.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.1DWm r0 = (X.C2261411DWm) r0
            boolean r0 = r0.c
            if (r0 == 0) goto L80
            X.140S r4 = X.C140S.b
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2261421DWn.LJIJI(java.lang.Object):X.0b0w");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3hz_res_0x7f0abf97);
    }
}

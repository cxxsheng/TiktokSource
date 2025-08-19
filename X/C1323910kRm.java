package X;

import android.os.Build;

/* renamed from: X.0kRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323910kRm {
    public InterfaceC1305170jxY LIZ;
    public final int LIZIZ = Build.VERSION.SDK_INT;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() {
        /*
            r7 = this;
            X.0jxY r0 = r7.LIZ
            r6 = 0
            if (r0 != 0) goto La
            r5 = r6
        L6:
            r3 = 0
            if (r5 != 0) goto Lf
            return r3
        La:
            android.view.View r5 = r0.LJJI()
            goto L6
        Lf:
            boolean r0 = r5 instanceof android.widget.AdapterView
            if (r0 == 0) goto L29
            android.widget.AdapterView r5 = (android.widget.AdapterView) r5
            int r1 = r5.getFirstVisiblePosition()
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r5, r3)
            if (r0 == 0) goto L27
            if (r1 != 0) goto L28
            int r0 = r0.getTop()
            if (r0 != 0) goto L28
        L27:
            r3 = 1
        L28:
            return r3
        L29:
            boolean r0 = r5 instanceof android.widget.ScrollView
            if (r0 == 0) goto L35
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r5)
            if (r0 > 0) goto L34
            r3 = 1
        L34:
            return r3
        L35:
            boolean r0 = r5 instanceof X.InterfaceC1323950kRq
            if (r0 == 0) goto L40
            X.0kRq r5 = (X.InterfaceC1323950kRq) r5
            boolean r0 = r5.isTop()
            return r0
        L40:
            boolean r0 = r5 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto L90
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            androidx.recyclerview.widget.RecyclerView$LayoutManager r4 = r5.getLayoutManager()
            boolean r0 = r4 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L6d
            r0 = r4
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r0 = r0.findFirstVisibleItemPosition()
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r5, r3)
            if (r2 == 0) goto L6b
            if (r0 != 0) goto L6d
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r1 = r0.topMargin
            int r0 = r2.getTop()
            if (r0 < r1) goto L6d
        L6b:
            r3 = 1
        L6c:
            return r3
        L6d:
            boolean r0 = r4 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto L6c
            androidx.recyclerview.widget.StaggeredGridLayoutManager r4 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r4
            int[] r0 = r4.findFirstVisibleItemPositions(r6)
            r0 = r0[r3]
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r5, r3)
            if (r2 == 0) goto L6b
            if (r0 != 0) goto L6c
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r1 = r0.topMargin
            int r0 = r2.getTop()
            if (r0 < r1) goto L6c
            goto L6b
        L90:
            boolean r0 = r5 instanceof android.webkit.WebView
            if (r0 == 0) goto L9c
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r5)
            if (r0 > 0) goto L9b
            r3 = 1
        L9b:
            return r3
        L9c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "scrollableView must be a instance of AdapterView|ScrollView|RecyclerView"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1323910kRm.LIZ():boolean");
    }
}

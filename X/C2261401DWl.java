package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261401DWl extends AbstractC2261431DWo {
    public C1693150u3K LIZJ;
    public DuxTextView LIZLLL;

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        return false;
    }

    @Override // X.C1DY5
    public final boolean isVisible() {
        return ViewUtils.LJI(this.LIZLLL);
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        DuxTextView duxTextView;
        CharSequence text;
        if (!isVisible() || (duxTextView = this.LIZLLL) == null || (text = duxTextView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.LIZ(itemView);
        this.LIZ = itemView.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2jr_res_0x7f0ab993);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2ae7);
        this.LIZJ = new C1693150u3K(viewStub);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        if (r5.LIZIZ(r9.getAid(), r9.getAuthorUid()) != false) goto L41;
     */
    @Override // X.C1DY5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLIIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r9, boolean r10) {
        /*
            r8 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.dux.text.DuxTextView r0 = r8.LIZLLL
            if (r0 == 0) goto Lc
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
        Lc:
            r7 = 0
            if (r10 == 0) goto L10
            return r7
        L10:
            android.content.Context r3 = r8.LIZ
            if (r3 != 0) goto L15
            return r7
        L15:
            X.1DYI r0 = r8.LIZIZ
            if (r0 == 0) goto L7b
            X.1DXT r0 = X.C1DXD.LIZ(r0)
            if (r0 == 0) goto L7b
            boolean r4 = r3 instanceof androidx.fragment.app.FragmentActivity
            r0 = 0
            if (r4 == 0) goto Le7
            r1 = r3
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            androidx.lifecycle.ViewModelProvider r2 = androidx.lifecycle.ViewModelProviders.of(r1)
            java.lang.Class<X.1DWm> r1 = X.C2261411DWm.class
            androidx.lifecycle.ViewModel r1 = r2.get(r1)
            X.1DWm r1 = (X.C2261411DWm) r1
            boolean r1 = r1.b
            if (r1 == 0) goto Ld0
            X.140Q r5 = X.C140Q.b
        L39:
            if (r5 == 0) goto Le7
            boolean r1 = X.C0LPM.LIZJ(r9)
            r6 = 1
            if (r1 == 0) goto L7c
            if (r4 == 0) goto L7b
            r1 = r3
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            androidx.lifecycle.ViewModelProvider r2 = androidx.lifecycle.ViewModelProviders.of(r1)
            java.lang.Class<X.1DWm> r1 = X.C2261411DWm.class
            androidx.lifecycle.ViewModel r2 = r2.get(r1)
            X.1DWm r2 = (X.C2261411DWm) r2
            if (r2 == 0) goto L7b
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r1 = r2.a
            java.lang.Object r1 = r1.getValue()
            if (r1 == 0) goto L7b
            java.lang.String r1 = r9.getAid()
            if (r1 == 0) goto L8b
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r1 = r2.a
            java.lang.Object r2 = r1.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.util.Set r2 = (java.util.Set) r2
            java.lang.String r1 = r9.getAid()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            boolean r1 = r2.contains(r1)
            if (r1 == 0) goto L8b
        L7b:
            return r7
        L7c:
            java.lang.String r2 = r9.getAuthorUid()
            java.lang.String r1 = r9.getAid()
            boolean r1 = r5.LIZIZ(r1, r2)
            if (r1 == 0) goto L7b
            goto La7
        L8b:
            java.util.List r1 = X.C0LPM.LIZ(r9)
            java.util.Iterator r4 = r1.iterator()
        L93:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L7b
            java.lang.Object r2 = r4.next()
            java.lang.String r1 = r9.getAuthorUid()
            boolean r1 = r5.LIZIZ(r2, r1)
            if (r1 == 0) goto L93
        La7:
            com.bytedance.dux.text.DuxTextView r1 = r8.LIZLLL
            if (r1 != 0) goto Lba
            X.0u3K r1 = r8.LIZJ
            if (r1 == 0) goto Lb8
            r0 = 2131408358(0x7f0ab5e6, float:1.8437793E38)
            android.view.View r0 = r1.LIZ(r0)
            com.bytedance.dux.text.DuxTextView r0 = (com.bytedance.dux.text.DuxTextView) r0
        Lb8:
            r8.LIZLLL = r0
        Lba:
            com.bytedance.dux.text.DuxTextView r0 = r8.LIZLLL
            if (r0 == 0) goto Lc1
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIIZZ(r0)
        Lc1:
            com.bytedance.dux.text.DuxTextView r1 = r8.LIZLLL
            if (r1 == 0) goto Lcf
            r0 = 2131849222(0x7f117006, float:1.9331972E38)
            java.lang.String r0 = r3.getString(r0)
            r1.setText(r0)
        Lcf:
            return r6
        Ld0:
            r1 = r3
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            androidx.lifecycle.ViewModelProvider r2 = androidx.lifecycle.ViewModelProviders.of(r1)
            java.lang.Class<X.1DWm> r1 = X.C2261411DWm.class
            androidx.lifecycle.ViewModel r1 = r2.get(r1)
            X.1DWm r1 = (X.C2261411DWm) r1
            boolean r1 = r1.c
            if (r1 == 0) goto Le7
            X.140S r5 = X.C140S.b
            goto L39
        Le7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2261401DWl.LJJLIIIJ(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):boolean");
    }
}

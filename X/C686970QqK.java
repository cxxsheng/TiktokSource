package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.widget.ScrollableLinearLayout;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C686970QqK extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final ShortVideoContext b;
    public final C694510R5y<C686210Qp6> c;
    public final C692300Qyv<Integer> d;
    public final C689040Qtf<Pair<Boolean, Boolean>> e;
    public final String f;
    public TabHost g;
    public ScrollableLinearLayout h;
    public View i;
    public final int j;
    public final int k;
    public final int l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final void LLJJIJIIJIL(int i, String text, String tag) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tag, "tag");
        C687700QrV c687700QrVLIZ = C687690QrU.LIZ();
        ScrollableLinearLayout scrollableLinearLayout = this.h;
        ScrollableLinearLayout scrollableLinearLayout2 = null;
        if (scrollableLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
            scrollableLinearLayout = null;
        }
        C687160Qqd c687160Qqd = new C687160Qqd(c687700QrVLIZ, scrollableLinearLayout.getContext());
        c687160Qqd.I1(10, 17, 10, 16);
        c687160Qqd.setText(text);
        c687160Qqd.setTag(tag);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c687160Qqd, new ViewGroup.LayoutParams(-2, -1));
        ScrollableLinearLayout scrollableLinearLayout3 = this.h;
        if (scrollableLinearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
        } else {
            scrollableLinearLayout2 = scrollableLinearLayout3;
        }
        scrollableLinearLayout2.addView(c687160Qqd, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d3  */
    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.ViewGroup onCreateView(android.view.LayoutInflater r16, android.view.ViewGroup r17, android.os.Bundle r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C686970QqK.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.ViewGroup");
    }

    public C686970QqK(ObjectContainer diContainer, ShortVideoContext shortVideoContext, C694510R5y tabIndexChangeEvent, C692300Qyv splitTabVisibility, C689040Qtf c689040Qtf, String defaultSelectTabTag) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(tabIndexChangeEvent, "tabIndexChangeEvent");
        Intrinsics.checkNotNullParameter(splitTabVisibility, "splitTabVisibility");
        Intrinsics.checkNotNullParameter(defaultSelectTabTag, "defaultSelectTabTag");
        this.a = diContainer;
        this.b = shortVideoContext;
        this.c = tabIndexChangeEvent;
        this.d = splitTabVisibility;
        this.e = c689040Qtf;
        this.f = defaultSelectTabTag;
        this.j = C2276541Dwv.LIZIZ();
        this.k = C2276541Dwv.LIZJ();
        this.l = C2276541Dwv.LIZ();
    }
}

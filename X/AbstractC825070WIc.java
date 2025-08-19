package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC825070WIc extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public View f2367m;
    public int n;
    public ViewGroup o;
    public ViewGroup p;
    public ViewGroup.LayoutParams q;

    @Override // X.C818380Vwn
    public void unBind() {
        W();
    }

    public final void W() {
        ViewGroup viewGroup = this.o;
        if (viewGroup != null && this.n != -1) {
            ViewGroup viewGroup2 = this.p;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.f2367m);
            }
            viewGroup.addView(this.f2367m, this.n);
            View view = this.f2367m;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, this.q);
            }
            this.n = -1;
            this.f2367m = null;
            this.o = null;
            this.p = null;
            this.q = null;
        }
    }

    public final void V(View view, ViewGroup viewGroup) {
        ViewParent parent;
        this.f2367m = view;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) parent;
        if (Intrinsics.areEqual(viewGroup2, viewGroup)) {
            return;
        }
        this.o = viewGroup2;
        this.p = viewGroup;
        if (viewGroup2 != null) {
            Iterator<View> it = new C825060WIb(viewGroup2).iterator();
            int i = 0;
            while (true) {
                C825050WIa c825050WIa = (C825050WIa) it;
                if (c825050WIa.hasNext()) {
                    Object next = c825050WIa.next();
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (next == this.f2367m) {
                        if (i != -1) {
                            View view2 = this.f2367m;
                            if (view2 != null) {
                                layoutParams = view2.getLayoutParams();
                            }
                            this.q = layoutParams;
                            this.n = i;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.f2367m);
                            ViewGroup viewGroup3 = this.p;
                            if (viewGroup3 != null) {
                                viewGroup3.addView(this.f2367m);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }
}

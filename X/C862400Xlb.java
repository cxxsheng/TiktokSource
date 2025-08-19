package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xlb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862400Xlb extends ScrollStateObserver {
    public final View j;
    public final Rect k;
    public final int[] l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Integer> f2451m;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        return String.valueOf(hashCode());
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        Function0<Integer> function0 = this.f2451m;
        if (function0 != null) {
            return function0.invoke().intValue();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.j, this.l);
        Rect rect = this.k;
        int[] iArr = this.l;
        int i = iArr[0];
        rect.set(i, iArr[1], this.j.getWidth() + i, this.l[1] + this.j.getHeight());
        return this.k;
    }

    public C862400Xlb(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.j = itemView;
        this.k = new Rect();
        this.l = new int[2];
    }
}

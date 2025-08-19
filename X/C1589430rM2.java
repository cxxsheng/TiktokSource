package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rM2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589430rM2 {
    public final ViewGroup LIZ;
    public final Context LIZIZ;

    public C1589430rM2(ViewGroup pinContainer) {
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        this.LIZ = pinContainer;
        Context context = pinContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZIZ = context;
    }

    public final View LIZ(int i) throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZIZ), i, this.LIZ, true);
        View childAt = this.LIZ.getChildAt(0);
        Intrinsics.checkNotNull(childAt);
        return childAt;
    }
}

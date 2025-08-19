package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2204631BAc extends AbstractC2204171B8i {
    public final boolean a = true;

    public abstract int LIZ();

    public boolean LIZIZ() {
        return this.a;
    }

    @Override // X.AbstractC2204171B8i
    public void onCardViewCreated(View itemView) {
        View rootView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        if (LIZIZ() && (rootView = getRootView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(rootView.getContext()), LIZ(), (ViewGroup) rootView, true);
        }
    }
}

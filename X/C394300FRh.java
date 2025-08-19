package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394300FRh {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0FRi] */
    public static C394310FRi LIZ(final int i, final Function1 viewHolderFactory) {
        Intrinsics.checkNotNullParameter(viewHolderFactory, "viewHolderFactory");
        return new C0FSD<C0FSH, C0FSC<C0FSH>>() { // from class: X.0FRi
            @Override // X.C0FSD
            public final C0FSC<C0FSH> LIZ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false);
                Function1<View, C0FSC<C0FSH>> function1 = viewHolderFactory;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return function1.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        };
    }
}

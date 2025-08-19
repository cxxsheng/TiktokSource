package X;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553980qQr extends AbstractC1550400qL5 {
    public final ViewGroup LJIIJ;
    public boolean LJIIJJI;
    public Map<String, ? extends Object> LJIIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1553980qQr(FragmentActivity context, ViewGroup rootView) {
        super(context);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIJ = rootView;
    }
}

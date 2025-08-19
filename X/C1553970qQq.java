package X;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553970qQq extends AbstractC1550400qL5 {
    public final ViewGroup LJIIJ;
    public boolean LJIIJJI;
    public Aweme LJIIL;
    public Map<String, ? extends Object> LJIILIIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1553970qQq(FragmentActivity context, ViewGroup rootView) {
        super(context);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIJ = rootView;
    }
}

package X;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.teen.base.quick.ext.TeenQuickExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2273208oh extends C2377609Df {
    public final Lazy a = TeenQuickExtKt.LIZIZ(this, C1305840jyd.class);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        View view;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        TeenAmeBaseFragment teenAmeBaseFragmentLJ = TeenQuickExtKt.LJ(this);
        if (teenAmeBaseFragmentLJ != null && (view = teenAmeBaseFragmentLJ.getView()) != null) {
            C2203208dP.LIZ(view, C2203208dP.LIZJ(new ALambdaS888S0100000_4(this, 721)));
        }
    }
}

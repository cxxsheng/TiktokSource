package X;

import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.ALambdaS18S0001000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0V7x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796940V7x<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;

    public C796940V7x(C0V2S c0v2s) {
        this.a = c0v2s;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            if (dIContainerBH.LJFF().containsKey(Integer.valueOf(R.id.p1b))) {
                View view = dIContainerBH.LJFF().get(Integer.valueOf(R.id.p1b));
                if (view instanceof DuxTextView) {
                    return view;
                }
            } else {
                View view2 = dIContainerBH.LIZ;
                if (view2 != null && (viewLIZ = C511630JvC.LIZ(view2, new ALambdaS18S0001000_1(R.id.p1b, 25))) != null) {
                    dIContainerBH.LIZIZ(R.id.p1b, viewLIZ);
                    if (viewLIZ instanceof DuxTextView) {
                        return viewLIZ;
                    }
                }
            }
        }
        return null;
    }
}

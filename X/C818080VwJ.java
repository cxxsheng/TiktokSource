package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818080VwJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(ViewGroup viewGroup, ViewStub viewStub, ViewGroup.LayoutParams layoutParams, QUIModule qUIModule) {
        int iIndexOfChild = viewGroup.indexOfChild(viewStub);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, viewStub);
        if (layoutParams != null) {
            Object tag = viewStub.getTag(-2);
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.view.View");
            viewGroup.addView((View) tag, iIndexOfChild, layoutParams);
        } else {
            Object tag2 = viewStub.getTag(-2);
            Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type android.view.View");
            viewGroup.addView((View) tag2, iIndexOfChild);
        }
        qUIModule.setView((View) viewStub.getTag(-2));
        viewStub.setTag(-2, null);
    }

    public static void LIZ(InterfaceC791860Uv7 component, InterfaceC818090VwK interfaceC818090VwK, FluxComponentLifecycle.Event event, Function3 bindFunction, Function0 unbindFunction) {
        View view;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bindFunction, "bindFunction");
        Intrinsics.checkNotNullParameter(unbindFunction, "unbindFunction");
        switch (C791980UvJ.LIZ[event.ordinal()]) {
            case 1:
            case 3:
            case 4:
            case 6:
                return;
            case 2:
                if (interfaceC818090VwK == null || (view = interfaceC818090VwK.getView()) == null) {
                    return;
                }
                if (component instanceof QIMust) {
                    ((QIMust) component).mustBind(interfaceC818090VwK.LIZIZ(), interfaceC818090VwK.LIZ());
                }
                bindFunction.invoke(interfaceC818090VwK.LIZIZ(), view, interfaceC818090VwK.LIZ());
                return;
            case 5:
                if (interfaceC818090VwK == null) {
                    return;
                }
                if (component instanceof QIMust) {
                    ((QIMust) component).mustUnbind();
                }
                unbindFunction.invoke();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}

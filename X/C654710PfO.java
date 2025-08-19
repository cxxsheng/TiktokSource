package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654710PfO extends ViewModelProviders {
    public static final C654710PfO LIZ = new C654710PfO();

    public static ViewModelProvider LIZ(C0PR3 widget, ViewModelProvider.Factory factory) {
        Context contextLJI;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget.isViewValid) {
            contextLJI = widget.context;
            Intrinsics.checkNotNull(contextLJI);
        } else {
            contextLJI = C1621630sBy.LJI();
            Intrinsics.checkNotNull(contextLJI);
        }
        Intrinsics.checkNotNull(contextLJI, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Application application = ((Activity) contextLJI).getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        if (factory == null) {
            factory = C0XDA.LIZ(application);
        }
        return new ViewModelProvider(widget, factory);
    }
}

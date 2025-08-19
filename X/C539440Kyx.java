package X;

import android.view.View;
import android.webkit.WebView;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kyx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539440Kyx {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ(XContextProviderFactory xContextProviderFactory) {
        ContextProviderFactory contextProviderFactory;
        if (xContextProviderFactory != null && (contextProviderFactory = (ContextProviderFactory) xContextProviderFactory.provideInstance(ContextProviderFactory.class)) != null) {
            for (Class<?> cls : contextProviderFactory.keys()) {
                if (Intrinsics.areEqual(cls.getName(), "com.lynx.tasm.LynxView")) {
                    Object objProvideInstance = contextProviderFactory.provideInstance(cls);
                    if (objProvideInstance instanceof View) {
                        return (View) objProvideInstance;
                    }
                }
            }
            View view = (View) contextProviderFactory.provideInstance(BulletContainerView.class);
            if (view != null) {
                return view;
            }
            View view2 = (View) contextProviderFactory.provideInstance(WebView.class);
            if (view2 != null) {
                return view2;
            }
        }
        return null;
    }
}

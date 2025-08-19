package X;

import android.content.Context;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WP6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WP6 implements InterfaceC834820WiD {
    public final Function0<Context> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0WP6(Function0<? extends Context> contextProvider) {
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        this.LIZ = contextProvider;
    }

    @Override // X.InterfaceC834820WiD
    public final View LIZ(Context context, int i, ViewGroup viewGroup, String scene) throws Throwable {
        LayoutInflater layoutInflaterCloneInContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            layoutInflaterCloneInContext = LayoutInflater.from(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "LayoutInflater.from(context)");
        } else {
            Context contextInvoke = this.LIZ.invoke();
            if (contextInvoke == null) {
                layoutInflaterCloneInContext = LayoutInflater.from(context).cloneInContext(context);
            } else {
                layoutInflaterCloneInContext = LayoutInflater.from(context).cloneInContext(contextInvoke);
            }
            Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "if (newCtx == null) {\n  …ext(newCtx)\n            }");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterCloneInContext, i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflater.inflate(id, parent, false)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185370gqK {
    public static final /* synthetic */ int LIZ = 0;

    public static Context LIZ(XContextProviderFactory xContextProviderFactory) {
        if (xContextProviderFactory == null) {
            return null;
        }
        return (Context) C524630Kb4.LIZ(xContextProviderFactory, Context.class);
    }

    public static ViewModel LIZIZ(XContextProviderFactory xContextProviderFactory, Class modelClass) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Context contextLIZ = LIZ(xContextProviderFactory);
        if (!(contextLIZ instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) contextLIZ) == null) {
            return null;
        }
        return ViewModelProviders.of(fragmentActivity).get(modelClass);
    }
}

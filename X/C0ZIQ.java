package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.helper.ambient.SearchAmbientController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZIQ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZIQ {
    public static InterfaceC901590ZIk LIZ(FragmentActivity context, String tabType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAmbientController_");
        sb.append(tabType);
        return (InterfaceC901590ZIk) viewModelProviderOf.get(StringBuilderCache.release(sb), SearchAmbientController.class);
    }
}

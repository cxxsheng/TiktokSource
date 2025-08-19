package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHL, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZHL {
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final FragmentActivity LIZJ;
    public final C874120YAt LIZLLL;
    public final PageConfig LJ;

    public C0ZHL(Context context, Fragment fragment, FragmentActivity fragmentActivity, C874120YAt moduleManager, PageConfig pageConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(moduleManager, "moduleManager");
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = fragmentActivity;
        this.LIZLLL = moduleManager;
        this.LJ = pageConfig;
    }
}

package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OGH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OGH extends RecyclerView.ViewHolder {
    public final QUIManager a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OGH(QUIManager uiManager, ViewGroup parent, Fragment fragment) {
        super(uiManager.rootView());
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = uiManager;
    }
}

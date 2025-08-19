package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowSearchResultItemType;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04FK, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C04FK extends RecyclerView.ViewHolder {
    public final QUIManager a;
    public final View b;

    public abstract void h2(C04FM c04fm);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04FK(QUIManager qUIManager, View holderView, WindowSearchResultItemType type) {
        super(holderView);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = qUIManager;
        this.b = holderView;
    }
}

package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.store.search.recyclerview.vo.SearchResultItemType;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.040x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC10716040x extends RecyclerView.ViewHolder {
    public final QUIManager a;
    public final View b;

    public abstract void h2(AbstractC10715040w abstractC10715040w);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC10716040x(QUIManager qUIManager, View holderView, SearchResultItemType type) {
        super(holderView);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = qUIManager;
        this.b = holderView;
    }
}

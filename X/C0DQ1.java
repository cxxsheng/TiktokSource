package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQ1, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQ1 extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final QUIManager a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DQ1(View itemView, QUIManager uiManager) {
        super(itemView);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = uiManager;
    }
}

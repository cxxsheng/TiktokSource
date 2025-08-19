package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.livetab.LiveTabViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2252701CzZ<T> extends RecyclerView.ViewHolder {
    public int a;

    public void h2(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2252701CzZ(LiveTabViewModel tabViewModel, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}

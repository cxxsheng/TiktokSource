package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10pK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19405910pK extends RecyclerView.ViewHolder {
    public abstract void h2(Set<String> set);

    public abstract void i2(IMUser iMUser, String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19405910pK(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}

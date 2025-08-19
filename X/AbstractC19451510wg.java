package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10wg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19451510wg extends RecyclerView.ViewHolder {
    public InterfaceC19451810wj a;
    public Function1<? super User, Boolean> b;
    public C2238541Ccj c;

    public abstract void bind(User user, int i);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19451510wg(View container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
    }
}

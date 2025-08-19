package X;

import Y.AObjectS175S0100000_38;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.recommenduser.single.RecUserSingleCardViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10i0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19360510i0 extends RecyclerView.ViewHolder {
    public final RecUserSingleCardViewModel a;
    public final Fragment b;
    public final String c;
    public C439301ga d;
    public boolean e;

    public abstract void h2(C439301ga c439301ga);

    public abstract void i2(C439301ga c439301ga);

    public abstract void j2();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19360510i0(RecUserSingleCardViewModel singleViewModel, Fragment fragment, Fragment fragment2, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(singleViewModel, "singleViewModel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = singleViewModel;
        this.b = fragment;
        this.c = "AbsSingleCardViewHolder";
        if (!ViewLeakFixV3.LIZ() || (fragment = fragment2) != null) {
            singleViewModel.c.observe(fragment, new AObjectS175S0100000_38(this, 31));
        }
    }
}

package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.mob.helpers.MusicAladdinMobHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878480YRn extends RecyclerView.ViewHolder {
    public final FragmentActivity a;
    public ViewOnClickListenerC878510YRq b;
    public final Lazy c;
    public final Lazy d;

    public final MusicAladdinMobHelper h2() {
        return (MusicAladdinMobHelper) this.d.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C878480YRn(FragmentActivity activity, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 457));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 456));
    }
}

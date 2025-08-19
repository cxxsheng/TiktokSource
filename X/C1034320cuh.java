package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cuh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1034320cuh extends RecyclerView.ViewHolder {
    public final C1699430uDS a;
    public final CompilationListFragment b;
    public final int c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1034320cuh(View view, C1699430uDS config, CompilationListFragment component) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(component, "component");
        this.a = config;
        this.b = component;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060198);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.TextPrimary);
    }
}

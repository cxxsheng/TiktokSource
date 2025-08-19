package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177070gcw implements InterfaceC1177200gd9<Boolean> {
    public int LIZ;

    @Override // X.InterfaceC1177200gd9
    public final InterfaceC1177720gdz<Boolean> LIZ(C1177230gdC buildParams) {
        Intrinsics.checkNotNullParameter(buildParams, "buildParams");
        Context context = buildParams.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final FragmentActivity fragmentActivity = (FragmentActivity) context;
        final View viewLJ = C893090Yu0.LIZ(fragmentActivity).ul1().LJ(PropertyHolderViewTag.ICON_DIVIDER);
        if (C1167710gNq.LIZJ(fragmentActivity)) {
            Integer numLIZ = C1166390gLi.LIZ(R.color.__res_0x7f0600f3, 0, fragmentActivity);
            if (numLIZ != null) {
                this.LIZ = numLIZ.intValue();
            }
            Integer numLIZ2 = C1166390gLi.LIZ(R.color.__res_0x7f0600f3, 3, fragmentActivity);
            if (numLIZ2 != null) {
                numLIZ2.intValue();
            }
        }
        return new PropertyHolder<Boolean>(viewLJ, this, fragmentActivity) { // from class: X.0gd7
            public final /* synthetic */ View LJII;
            public final /* synthetic */ C1177070gcw LJIIIIZZ;

            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(Boolean bool) {
                if (bool.booleanValue()) {
                    View view = this.LJII;
                    if (view != null) {
                        this.LJIIIIZZ.getClass();
                        view.setBackgroundColor(this.LJIIIIZZ.LIZ);
                        return;
                    }
                    return;
                }
                View view2 = this.LJII;
                if (view2 == null) {
                    return;
                }
                view2.setBackgroundColor(this.LJIIIIZZ.LIZ);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(Boolean.FALSE, Boolean.TRUE, null);
            }
        };
    }
}

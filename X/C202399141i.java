package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.FollowSkyLightUnreadDotUnderTakeStyle;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.141i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202399141i {
    public final ViewGroup LIZ;
    public RecyclerView LIZIZ;
    public View LIZJ;

    public final void LIZIZ() {
        this.LIZIZ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.recycler_view);
    }

    public final View LIZ() {
        View viewInflate;
        if (this.LIZJ == null) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._44__res_0x7f0ac998);
            if (FollowSkyLightUnreadDotUnderTakeStyle.LIZIZ()) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d11d8);
            } else {
                if (viewStub == null) {
                    viewInflate = null;
                }
                this.LIZJ = viewInflate;
            }
            viewInflate = viewStub.inflate();
            this.LIZJ = viewInflate;
        }
        return this.LIZJ;
    }

    public C202399141i(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.LIZ = viewGroup;
    }

    public final void LIZJ(C202438142v adapter, List<? extends C141Y> allData) {
        boolean z;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(allData, "allData");
        if (FollowSkyLightUnreadDotUnderTakeStyle.LIZIZ()) {
            Collection collection = adapter.mItems;
            if (collection != null && !collection.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                View viewLIZ = LIZ();
                if (viewLIZ != null) {
                    viewLIZ.setVisibility(0);
                }
                RecyclerView recyclerView = this.LIZIZ;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                    return;
                }
                return;
            }
            View viewLIZ2 = LIZ();
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(8);
            }
            RecyclerView recyclerView2 = this.LIZIZ;
            if (recyclerView2 == null) {
                return;
            }
            recyclerView2.setVisibility(0);
        }
    }
}

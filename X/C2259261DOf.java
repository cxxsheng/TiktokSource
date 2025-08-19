package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.Banner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259261DOf extends RecyclerView.ViewHolder {
    public final C1DP7 a;
    public final C1DOS b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1DOz] */
    public C2259261DOf(View itemView, C2259341DOn c2259341DOn) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c2259341DOn;
        ?? r3 = new C1DP7() { // from class: X.1DOz
            @Override // X.C1DP7
            public final void LIZ(C1DO0 bannerBean, Banner banner, int i) {
                Intrinsics.checkNotNullParameter(bannerBean, "bannerBean");
                Intrinsics.checkNotNullParameter(banner, "banner");
                C1DP7 c1dp7 = this.LIZ.a;
                if (c1dp7 != null) {
                    c1dp7.LIZ(bannerBean, banner, i);
                }
            }

            @Override // X.C1DP7
            public final void LIZIZ(C1DO0 bannerBean, Banner banner, int i) {
                Intrinsics.checkNotNullParameter(bannerBean, "bannerBean");
                Intrinsics.checkNotNullParameter(banner, "banner");
                C1DP7 c1dp7 = this.LIZ.a;
                if (c1dp7 != null) {
                    c1dp7.LIZIZ(bannerBean, banner, i);
                }
            }
        };
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.b = new C1DOS(context, itemView, r3);
    }
}

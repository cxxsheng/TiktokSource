package X;

import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YLL, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YLL {
    @JvmStatic
    public static RecyclerView.ViewHolder LIZ(RecyclerView parent, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, SearchRecomWordModel searchRecomWordModel) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(searchRecomWordModel, "searchRecomWordModel");
        if (interfaceC872300Y3t == null) {
            int i = C0YLZ.h;
            return C876910YLm.LIZ(parent);
        }
        if (a0Var == null) {
            int i2 = C0YLZ.h;
            return C876910YLm.LIZ(parent);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1178, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout");
        return new C0Y6Y((FollowFeedLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC872300Y3t, a0Var, new InterfaceC872790Y5q() { // from class: X.0YLx
            @Override // X.InterfaceC872790Y5q
            public final /* synthetic */ void LJJJZ(long j, Aweme aweme) {
            }

            @Override // X.InterfaceC872790Y5q
            public final /* synthetic */ String LLILLL() {
                return null;
            }

            @Override // X.InterfaceC872790Y5q
            public final void LLLLIL(String str, int i3, long j, Aweme aweme) {
            }

            @Override // X.InterfaceC872790Y5q
            public final void P(Aweme aweme, int i3, String str, long j, Map map) {
            }
        }, searchRecomWordModel);
    }
}

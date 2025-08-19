package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveReplayViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YAB, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YAB {
    @JvmStatic
    public static SearchLiveReplayViewHolder LIZ(ViewGroup parent, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 scrollStateManager, SearchIntermediateViewModel searchIntermediateViewModel) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3050, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new SearchLiveReplayViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, provider, playVideoObserver, scrollStateManager, searchIntermediateViewModel);
    }
}

package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdMixStaggerVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xtu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867550Xtu implements InterfaceC866970Xsy {
    @JvmStatic
    public static SearchAdMixStaggerVideoViewHolder LIZIZ(View view, Fragment fragment, SearchRecomWordModel searchRecomWordModel, InterfaceC872790Y5q interfaceC872790Y5q, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) throws Throwable {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ViewGroup viewGroup = (ViewGroup) view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d30ac, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new SearchAdMixStaggerVideoViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, fragment, searchRecomWordModel, interfaceC872790Y5q, interfaceC872300Y3t, c0y11, a0Var, eventType);
    }

    @Override // X.InterfaceC866970Xsy
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder LIZ(View view, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String str) {
        return LIZIZ(view, fragment, searchRecomWordModel, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, str);
    }
}

package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.191a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215131191a implements InterfaceC1574150qxO {
    public final Map<String, Integer> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("right_container", Integer.valueOf(R.id.v_3)), TuplesKt.to("user_avatar", Integer.valueOf(R.id.user_avatar)), TuplesKt.to("share_icon", Integer.valueOf(R.id.x37)), TuplesKt.to("comment_icon", Integer.valueOf(R.id.d_j_res_0x7f0a2055)), TuplesKt.to("music_icon", Integer.valueOf(R.id.rqu)), TuplesKt.to("title_container", Integer.valueOf(R.id.nv7)), TuplesKt.to("description_container", Integer.valueOf(R.id.fv__res_0x7f0a2a33)), TuplesKt.to("native_button", Integer.valueOf(R.id.ryg)), TuplesKt.to("left_container", Integer.valueOf(R.id.bh4)), TuplesKt.to("left_lynx_top_button", Integer.valueOf(R.id.p___res_0x7f0a6c65)), TuplesKt.to("bottom_container", Integer.valueOf(R.id.b_j_res_0x7f0a12b1)));
    public final Map<String, Integer> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("top_control_bar", Integer.valueOf(R.id.etj)));
    public final /* synthetic */ AsyncLokiComponent LIZJ;

    @Override // X.InterfaceC1574150qxO
    public final View z1(String str) {
        View rootView;
        InterfaceC21510018zv interfaceC21510018zvLIZLLL;
        IComponentView iComponentViewLJIIJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (str == null || (rootView = this.LIZJ.a.getRootView()) == null) {
            return null;
        }
        Integer num = this.LIZ.get(str);
        if (num != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, num.intValue())) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        Integer num2 = this.LIZIZ.get(str);
        if (num2 != null) {
            int iIntValue = num2.intValue();
            Context context = rootView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            View viewFindViewById = ((Activity) context).findViewById(iIntValue);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        C191Z c191z = this.LIZJ.H;
        if (c191z == null || (interfaceC21510018zvLIZLLL = c191z.LIZLLL(str)) == null || (iComponentViewLJIIJ = interfaceC21510018zvLIZLLL.LJIIJ()) == null) {
            return null;
        }
        return iComponentViewLJIIJ.realView();
    }

    public C215131191a(AsyncLokiComponent asyncLokiComponent) {
        this.LIZJ = asyncLokiComponent;
    }
}

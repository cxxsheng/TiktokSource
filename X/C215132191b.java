package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.191b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215132191b implements InterfaceC1574150qxO {
    public final Map<String, Integer> LIZ;
    public final Map<String, Integer> LIZIZ;
    public final /* synthetic */ LokiComponent LIZJ;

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
        C191Z c191z = this.LIZJ.B;
        if (c191z == null || (interfaceC21510018zvLIZLLL = c191z.LIZLLL(str)) == null || (iComponentViewLJIIJ = interfaceC21510018zvLIZLLL.LJIIJ()) == null) {
            return null;
        }
        return iComponentViewLJIIJ.realView();
    }

    public C215132191b(LokiComponent lokiComponent) {
        User author;
        int i;
        this.LIZJ = lokiComponent;
        Pair[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("right_container", Integer.valueOf(R.id.v_3));
        Aweme aweme = lokiComponent.a.getAweme();
        Aweme aweme2 = lokiComponent.a.getAweme();
        if (aweme2 != null) {
            author = aweme2.getAuthor();
        } else {
            author = null;
        }
        if (C865970XrM.LIZ(aweme, author)) {
            i = R.id._3z6_res_0x7f0ac27b;
        } else {
            i = R.id.user_avatar;
        }
        pairArr[1] = TuplesKt.to("user_avatar", Integer.valueOf(i));
        pairArr[2] = TuplesKt.to("share_icon", Integer.valueOf(R.id.x37));
        pairArr[3] = TuplesKt.to("comment_icon", Integer.valueOf(R.id.d_j_res_0x7f0a2055));
        pairArr[4] = TuplesKt.to("music_icon", Integer.valueOf(R.id.rqu));
        pairArr[5] = TuplesKt.to("title_container", Integer.valueOf(R.id.nv7));
        pairArr[6] = TuplesKt.to("description_container", Integer.valueOf(R.id.fv__res_0x7f0a2a33));
        pairArr[7] = TuplesKt.to("native_button", Integer.valueOf(R.id.ryg));
        pairArr[8] = TuplesKt.to("left_container", Integer.valueOf(R.id.bh4));
        pairArr[9] = TuplesKt.to("left_lynx_top_button", Integer.valueOf(R.id.p___res_0x7f0a6c65));
        pairArr[10] = TuplesKt.to("bottom_container", Integer.valueOf(R.id.b_j_res_0x7f0a12b1));
        this.LIZ = MapsKt__MapsKt.mutableMapOf(pairArr);
        this.LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("top_control_bar", Integer.valueOf(R.id.etj)));
    }
}

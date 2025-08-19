package X;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardForSpot;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YIJ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YIJ {
    public final View LIZ;
    public final ViewStub LIZIZ;
    public final ViewStub LIZJ;
    public final ViewStub LIZLLL;
    public View LJ;
    public SearchAwemeCardForSpot LJFF;
    public View LJI;
    public C872720Y5j LJII;
    public View LJIIIIZZ;
    public C885400Yhb LJIIIZ;
    public C0YIS LJIIJ;
    public final SparseArray<C0YIS> LJIIJJI;
    public SearchUser LJIIL;
    public SearchAdData LJIILIIL;
    public ItemMobParam LJIILJJIL;

    public C0YIJ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w4__res_0x7f0a970b);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xe__res_0x7f0a9943);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ksr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZLLL = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w4_);
        this.LJIIJJI = new SparseArray<>();
        ItemMobParam.LJLIL.getClass();
        this.LJIILJJIL = new ItemMobParam();
    }
}

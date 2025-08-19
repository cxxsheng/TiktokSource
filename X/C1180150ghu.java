package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.helper.imagex.CommoditySearchImageExperiments;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ghu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180150ghu extends RecyclerView.ViewHolder {
    public final int a;
    public final DmtTextView b;
    public final SmartImageView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final SmartImageView f;
    public final SmartImageView g;
    public final SmartImageView h;
    public final ViewGroup i;
    public final LinearLayout j;
    public final Space k;
    public final Space l;

    /* renamed from: m, reason: collision with root package name */
    public final Space f3002m;
    public final Space n;
    public final Space o;
    public GuideSearchWord p;
    public int q;
    public int r;

    public final GuideSearchWord i2() {
        GuideSearchWord guideSearchWord = this.p;
        if (guideSearchWord != null) {
            return guideSearchWord;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gsWord");
        return null;
    }

    public final void j2(int i) {
        C1044620dBJ.LJJJLL(this.f, i);
        C1044620dBJ.LJJJZ(this.f, i);
        C1044620dBJ.LJJJLL(this.h, i);
        C1044620dBJ.LJJJZ(this.h, i);
        C1044620dBJ.LJJJLL(this.g, i);
        C1044620dBJ.LJJJZ(this.g, i);
    }

    public final void h2(GuideSearchWord word) {
        String str;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(word, "word");
        if (CommoditySearchImageExperiments.LIZ()) {
            C1212410hXw c1212410hXw = new C1212410hXw("commodity_search", "guide_word_view");
            SmartImageView itemImageView = this.h;
            Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView");
            UrlModel wordImage = word.getWordImage();
            if (wordImage == null || (urlList = wordImage.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                str = "";
            }
            C1886730z5Y.LIZ(itemImageView, str, c1212410hXw, Integer.valueOf(this.h.getWidth()), Integer.valueOf(this.h.getHeight()), ReportExperiment.MASK_REPORT);
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(word.getWordImage()));
        lightenImageRequestBuilderLoad.callerId("guide_word_view");
        lightenImageRequestBuilderLoad.into(this.h);
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1180150ghu(View itemView, int i) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = i;
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j_e_res_0x7f0a45ff);
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j_d_res_0x7f0a45fe);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j___res_0x7f0a45fa);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j_h_res_0x7f0a4602);
        this.f = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l80);
        this.g = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l83);
        this.h = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l8_);
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l8__res_0x7f0a525e);
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a6d);
        this.k = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0vc_res_0x7f0aaed3);
        this.l = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j___res_0x7f0a45f9);
        this.f3002m = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j_g_res_0x7f0a4601);
        this.n = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a6e);
        this.o = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3t);
        this.r = 1;
    }
}

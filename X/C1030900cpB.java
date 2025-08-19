package X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.exp.LVTheaterTabLargeFontExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030900cpB extends RecyclerView.ViewHolder implements InterfaceC1031000cpL {
    public static final /* synthetic */ int h = 0;
    public final RemoteImageView a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final DuxButton f;
    public C1031040cpP g;

    @Override // X.InterfaceC1031000cpL
    public final void K1() {
        String strLIZJ;
        C1031040cpP c1031040cpP = this.g;
        if (c1031040cpP == null || (strLIZJ = c1031040cpP.LIZJ()) == null) {
            strLIZJ = "";
        }
        C1067770dme.LJFF(strLIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1030900cpB(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._00__res_0x7f0aafc4);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s_j_res_0x7f0a7e9a);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xkx);
        this.f = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cvl);
    }

    public final void h2(String str) {
        String strLIZJ;
        String strLIZJ2;
        String strLIZJ3;
        String strLIZJ4;
        C1031040cpP c1031040cpP = this.g;
        if (c1031040cpP == null) {
            return;
        }
        String str2 = "";
        if (!TextUtils.isEmpty(c1031040cpP.LJII())) {
            SmartRouter.buildRoute(this.itemView.getContext(), Uri.parse(c1031040cpP.LJII()).buildUpon().appendQueryParameter("from", "collection_ysz_list").appendQueryParameter("previous_page", str).toString()).open();
        } else {
            String strLIZIZ = C1339250kqW.LIZIZ();
            C1031040cpP c1031040cpP2 = this.g;
            if (c1031040cpP2 == null || (strLIZJ = c1031040cpP2.LIZJ()) == null) {
                strLIZJ = "";
            }
            C1339250kqW.LIZLLL(strLIZIZ, strLIZJ, "collection_ysz_list");
        }
        if (!TextUtils.isEmpty(c1031040cpP.LJIIIIZZ())) {
            C1031040cpP c1031040cpP3 = this.g;
            if (c1031040cpP3 == null || (strLIZJ4 = c1031040cpP3.LIZJ()) == null) {
                strLIZJ4 = "";
            }
            C1067770dme.LIZLLL(strLIZJ4, "collection_yingshizong", c1031040cpP.LJIIIIZZ(), "ysz_movie_cell_click");
        } else {
            C1031040cpP c1031040cpP4 = this.g;
            if (c1031040cpP4 == null || (strLIZJ2 = c1031040cpP4.LIZJ()) == null) {
                strLIZJ2 = "";
            }
            C1067770dme.LIZLLL(strLIZJ2, "favorite_page", "entertainment", null);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "favorite_page");
        C1031040cpP c1031040cpP5 = this.g;
        if (c1031040cpP5 != null && (strLIZJ3 = c1031040cpP5.LIZJ()) != null) {
            str2 = strLIZJ3;
        }
        eventMapBuilderNewBuilder.appendParam("entertainment_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_entertainment_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolderV2", "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolderV2", "gotoDetail", "(Ljava/lang/String;)V", "0");
    }

    public final void i2(DuxTextView duxTextView, float f) {
        if (LVTheaterTabLargeFontExp.LIZ()) {
            if (duxTextView != null) {
                duxTextView.setTextSize(2, f);
            }
        } else {
            if (duxTextView == null) {
                return;
            }
            ResUtil.INSTANCE.getClass();
            duxTextView.setTextSize(0, ResUtil.LIZ(f));
        }
    }
}

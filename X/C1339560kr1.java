package X;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;

/* renamed from: X.0kr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339560kr1 extends RecyclerView.ViewHolder implements InterfaceC1031000cpL {
    public RemoteImageView a;
    public DmtTextView b;
    public DmtTextView c;
    public DmtTextView d;
    public DmtTextView e;
    public AppCompatImageView f;
    public DmtTextView g;
    public LinearLayout h;
    public DmtTextView i;
    public DmtTextView j;
    public final View k;
    public NewFaceStickerBean l;

    @Override // X.InterfaceC1031000cpL
    public final void K1() {
        C433370GsG.LIZ(this.l, "collection_prop", CollectionType.StickerCollectionType.getTabKeyWord());
    }

    public C1339560kr1(View view) {
        super(view);
        this.k = view;
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wzp);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3a0_res_0x7f0abe80);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._14v_res_0x7f0ab69a);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3iu_res_0x7f0abfbb);
        this.f = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ne__res_0x7f0a5a4d);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._14y_res_0x7f0ab69d);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2s__res_0x7f0abb12);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ps1);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2rw_res_0x7f0abadc);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2rz_res_0x7f0abadf);
        this.b.setFontType(FontName.BOLD);
    }
}

package X;

import Y.AObjectS180S0100000_43;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.revlink.impl.multianchor.ui.AnchorLinkInfoView;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.ILinkedUserInfo;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.177p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210206177p implements InterfaceC210216177z {
    public final LayoutInflater LIZ;
    public final ViewGroup LIZIZ;
    public Context LIZJ;
    public View LIZLLL;
    public VHeadView LJ;
    public VHeadView LJFF;
    public TextView LJI;
    public PkTagsContainerView LJII;
    public ViewGroup LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public ImageView LJIIJ;
    public TextView LJIIJJI;
    public AnchorLinkInfoView LJIIL;
    public Button LJIILIIL;
    public IImageModel LJIILJJIL;
    public String LJIILL;
    public Integer LJIILLIIL;
    public List<? extends IBattleRivalTag> LJIIZILJ;
    public Integer LJIJ;
    public Integer LJIJI;
    public Long LJIJJ;
    public Boolean LJIJJLI;
    public List<? extends ILinkedUserInfo> LJIL;
    public Boolean LJJ;
    public Boolean LJJI;
    public Boolean LJJIFFI;
    public Map<String, Long> LJJII;
    public String LJJIII;
    public Boolean LJJIIJ;
    public Boolean LJJIIJZLJL;
    public Boolean LJJIIZ;
    public Runnable LJJIIZI;
    public String LJJIJ;
    public long LJJIJIIJI;
    public final AObjectS180S0100000_43 LJJIJIIJIL;

    @Override // X.InterfaceC210216177z
    public final View getView() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC210216177z
    public final C1944407cl LIZ() {
        Context context = this.LIZJ;
        Intrinsics.checkNotNull(context);
        return new C1944407cl(context);
    }

    @Override // X.InterfaceC210216177z
    public final void init() throws Throwable {
        Context context;
        VHeadView vHeadView;
        VHeadView vHeadView2;
        TextView textView;
        PkTagsContainerView pkTagsContainerView;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ImageView imageView;
        TextView textView2;
        AnchorLinkInfoView anchorLinkInfoView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZ, R.layout.__res_0x7f0d3c87, this.LIZIZ, false);
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Button button = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
        } else {
            context = null;
        }
        this.LIZJ = context;
        View view = this.LIZLLL;
        if (view != null) {
            vHeadView = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        } else {
            vHeadView = null;
        }
        this.LJ = vHeadView;
        View view2 = this.LIZLLL;
        if (view2 != null) {
            vHeadView2 = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.m3s);
        } else {
            vHeadView2 = null;
        }
        this.LJFF = vHeadView2;
        View view3 = this.LIZLLL;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._2r__res_0x7f0abaea);
        } else {
            textView = null;
        }
        this.LJI = textView;
        View view4 = this.LIZLLL;
        if (view4 != null) {
            pkTagsContainerView = (PkTagsContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.zz5);
        } else {
            pkTagsContainerView = null;
        }
        this.LJII = pkTagsContainerView;
        View view5 = this.LIZLLL;
        if (view5 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.pz0);
        } else {
            viewGroup = null;
        }
        this.LJIIIIZZ = viewGroup;
        View view6 = this.LIZLLL;
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.m9r);
        }
        View view7 = this.LIZLLL;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._154_res_0x7f0ab6cb);
        }
        View view8 = this.LIZLLL;
        if (view8 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.a60);
        } else {
            viewGroup2 = null;
        }
        this.LJIIIZ = viewGroup2;
        View view9 = this.LIZLLL;
        if (view9 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.mk4);
        } else {
            imageView = null;
        }
        this.LJIIJ = imageView;
        View view10 = this.LIZLLL;
        if (view10 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id._1pt_res_0x7f0ab43e);
        } else {
            textView2 = null;
        }
        this.LJIIJJI = textView2;
        View view11 = this.LIZLLL;
        if (view11 != null) {
            anchorLinkInfoView = (AnchorLinkInfoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id._4o2_res_0x7f0ac705);
        } else {
            anchorLinkInfoView = null;
        }
        this.LJIIL = anchorLinkInfoView;
        View view12 = this.LIZLLL;
        if (view12 != null) {
            button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.ccr);
        }
        this.LJIILIIL = button;
        ViewGroup viewGroup3 = this.LJIIIZ;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        PkTagsContainerView pkTagsContainerView2 = this.LJII;
        if (pkTagsContainerView2 != null) {
            pkTagsContainerView2.setVisibility(0);
        }
        ViewGroup viewGroup4 = this.LJIIIIZZ;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        }
    }

    @Override // X.InterfaceC210216177z
    public final void LIZIZ(MutableLiveData uiStateLiveData) {
        Intrinsics.checkNotNullParameter(uiStateLiveData, "uiStateLiveData");
        Intrinsics.checkNotNull(uiStateLiveData);
        C20964416u7.LJII(uiStateLiveData, this.LJJIJIIJIL);
    }

    public C210206177p(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = inflater;
        this.LIZIZ = parent;
        this.LJJIJIIJIL = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 125);
    }
}

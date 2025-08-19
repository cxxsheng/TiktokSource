package X;

import Y.AObjectS180S0100000_43;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.ILinkedUserInfo;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.177r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210208177r implements InterfaceC210216177z {
    public final LayoutInflater LIZ;
    public final ViewGroup LIZIZ;
    public Context LIZJ;
    public View LIZLLL;
    public VHeadView LJ;
    public VHeadView LJFF;
    public TextView LJI;
    public PkTagsContainerView LJII;
    public ViewGroup LJIIIIZZ;
    public TextView LJIIIZ;
    public TextView LJIIJ;
    public TextView LJIIJJI;
    public Button LJIIL;
    public IImageModel LJIILIIL;
    public String LJIILJJIL;
    public Integer LJIILL;
    public List<? extends IBattleRivalTag> LJIILLIIL;
    public Integer LJIIZILJ;
    public Integer LJIJ;
    public Long LJIJI;
    public List<? extends ILinkedUserInfo> LJIJJ;
    public Boolean LJIJJLI;
    public Boolean LJIL;
    public Boolean LJJ;
    public Map<String, Long> LJJI;
    public String LJJIFFI;
    public Boolean LJJII;
    public Boolean LJJIII;
    public Runnable LJJIIJ;
    public String LJJIIJZLJL;
    public long LJJIIZ;
    public final AObjectS180S0100000_43 LJJIIZI;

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
        TextView textView2;
        TextView textView3;
        TextView textView4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZ, R.layout.__res_0x7f0d3c8d, this.LIZIZ, false);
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
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.a60);
        } else {
            viewGroup = null;
        }
        this.LJIIIIZZ = viewGroup;
        View view6 = this.LIZLLL;
        if (view6 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._1pt_res_0x7f0ab43e);
        } else {
            textView2 = null;
        }
        this.LJIIIZ = textView2;
        View view7 = this.LIZLLL;
        if (view7 != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._4o3_res_0x7f0ac706);
        } else {
            textView3 = null;
        }
        this.LJIIJ = textView3;
        View view8 = this.LIZLLL;
        if (view8 != null) {
            textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._4o2_res_0x7f0ac705);
        } else {
            textView4 = null;
        }
        this.LJIIJJI = textView4;
        View view9 = this.LIZLLL;
        if (view9 != null) {
            button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.ccr);
        }
        this.LJIIL = button;
        ViewGroup viewGroup2 = this.LJIIIIZZ;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        PkTagsContainerView pkTagsContainerView2 = this.LJII;
        if (pkTagsContainerView2 != null) {
            pkTagsContainerView2.setVisibility(0);
        }
    }

    @Override // X.InterfaceC210216177z
    public final void LIZIZ(MutableLiveData uiStateLiveData) {
        Intrinsics.checkNotNullParameter(uiStateLiveData, "uiStateLiveData");
        AObjectS180S0100000_43 aObjectS180S0100000_43 = this.LJJIIZI;
        if (aObjectS180S0100000_43 != null) {
            Intrinsics.checkNotNull(uiStateLiveData);
            C20964416u7.LJII(uiStateLiveData, aObjectS180S0100000_43);
        }
    }

    public C210208177r(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = inflater;
        this.LIZIZ = parent;
        this.LJJIIZI = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 126);
    }
}

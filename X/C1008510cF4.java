package X;

import Y.ACListenerS60S0100000_23;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectCityMob;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectNearbyActivity;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.widget.CityViewTagLayout;

/* renamed from: X.0cF4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008510cF4 extends RecyclerView.ViewHolder {
    public final CityViewTagLayout a;
    public final CityViewTagLayout b;
    public final TextView c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final CityViewTagLayout g;
    public final InterfaceC851510XLu h;
    public final View i;
    public final View j;
    public final View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final View f2788m;
    public final View n;
    public final boolean o;
    public final boolean p;

    public C1008510cF4(View view, InterfaceC851510XLu interfaceC851510XLu, boolean z, boolean z2) {
        super(view);
        this.o = z;
        this.p = z2;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_6_res_0x7f0a45a3);
        CityViewTagLayout cityViewTagLayout = (CityViewTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.history_tag);
        this.a = cityViewTagLayout;
        CityViewTagLayout cityViewTagLayout2 = (CityViewTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_n_res_0x7f0a8bbe);
        this.b = cityViewTagLayout2;
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_j_res_0x7f0a45dc);
        this.f2788m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_k);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dmh);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m7t);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._121_res_0x7f0ab650);
        this.e = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_l_res_0x7f0a458d);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._122_res_0x7f0ab651);
        this.f = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_m_res_0x7f0a458e);
        CityViewTagLayout cityViewTagLayout3 = (CityViewTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_v);
        this.g = cityViewTagLayout3;
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_d);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_7_res_0x7f0a45a4);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_e);
        if (C0X27.LIZ) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        ACListenerS60S0100000_23 aCListenerS60S0100000_23 = new ACListenerS60S0100000_23(this, 8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, aCListenerS60S0100000_23);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, aCListenerS60S0100000_23);
        cityViewTagLayout3.setListener(new C0X28() { // from class: X.0cF8
            @Override // X.C0X28
            public final void LIZ(NearbyCities.CityBean cityBean) {
                InterfaceC851510XLu interfaceC851510XLu2 = this.LIZ.h;
                if (interfaceC851510XLu2 != null) {
                    ((SelectNearbyActivity) interfaceC851510XLu2).d4(cityBean, false, SelectCityMob.ClickPosition.HOT_CITY);
                }
            }
        });
        cityViewTagLayout.setListener(new C0X28() { // from class: X.0cF9
            @Override // X.C0X28
            public final void LIZ(NearbyCities.CityBean cityBean) {
                InterfaceC851510XLu interfaceC851510XLu2 = this.LIZ.h;
                if (interfaceC851510XLu2 != null) {
                    ((SelectNearbyActivity) interfaceC851510XLu2).d4(cityBean, false, SelectCityMob.ClickPosition.HISTORY_VISIT_CITY);
                }
            }
        });
        cityViewTagLayout2.setListener(new C0X28() { // from class: X.0cFA
            @Override // X.C0X28
            public final void LIZ(NearbyCities.CityBean cityBean) {
                InterfaceC851510XLu interfaceC851510XLu2 = this.LIZ.h;
                if (interfaceC851510XLu2 != null) {
                    ((SelectNearbyActivity) interfaceC851510XLu2).d4(cityBean, false, SelectCityMob.ClickPosition.QUICK_ACCESS_CITY);
                }
            }
        });
        this.h = interfaceC851510XLu;
    }
}

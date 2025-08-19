package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21063017Nx extends AbstractC1934707bC implements InterfaceC18544077z {
    public View c;
    public C1438100nPx e;
    public final View.OnClickListener b = null;
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // X.InterfaceC18544077z
    public final View.OnClickListener getBehavior() {
        return this.b;
    }

    @Override // X.InterfaceC1933107aw
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        String string = new C07Y1((String) C21146617iP.LJFF.getValue(null, C21146617iP.LIZ[4])).toString();
        if (!TextUtils.isEmpty(string)) {
            InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC824070WEg.S(context, string);
        }
        HashMap map = new HashMap();
        map.put("request_page", "shortcut");
        map.put("charge_reason", "exchange_diamond");
        C1148780ftJ.LIZLLL("livesdk_exchange_entrance_click", map, IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1933107aw
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.d.clear();
        C1438100nPx c1438100nPx = this.e;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
    }

    @Override // X.InterfaceC1933107aw
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        boolean zIsAnchor;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        SimpleDraweeView simpleDraweeView;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.c = view;
        InterfaceC21063117Ny interfaceC21063117NyCo0 = ((C17O1) C658270Pl8.LIZ(C17O1.class)).Co0();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            zIsAnchor = interfaceC1642330sjM.isAnchor();
        } else {
            zIsAnchor = false;
        }
        if (interfaceC21063117NyCo0.LIZIZ(Boolean.valueOf(zIsAnchor))) {
            interfaceC21063117NyCo0.LIZ(this.c);
        }
        View view3 = this.c;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.icon);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof HSImageView) && (simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f086d02);
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.CASH_EXCHANGE_TOOLBAR_POPUP_SHOWN;
        if (!pluginProperty.LIZ().booleanValue() && (view2 = this.c) != null) {
            C1438100nPx c1438100nPx = new C1438100nPx(view2.getContext());
            c1438100nPx.d = null;
            c1438100nPx.e = R.layout.__res_0x7f0d3ed0;
            c1438100nPx.l = true;
            c1438100nPx.LIZ();
            this.e = c1438100nPx;
            c1438100nPx.LJIIIIZZ(view2, 1, 0, 0, -C1621630sBy.LIZJ(4.0f));
            this.d.add(Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 401), 723), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(191), 724)));
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
        }
        HashMap map = new HashMap();
        map.put("request_page", "shortcut");
        map.put("charge_reason", "exchange_diamond");
        C1148780ftJ.LIZLLL("livesdk_exchange_entrance_show", map, IRoom.class, C274780Aj3.class);
    }
}

package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.17O4, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17O4 extends AbstractC1934707bC implements InterfaceC18544077z {
    public View b;
    public final CompositeDisposable c = new CompositeDisposable();
    public C1438100nPx d;

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final void LIZIZ(AbstractC1934607bB command) {
        Intrinsics.checkNotNullParameter(command, "command");
    }

    @Override // X.InterfaceC18544077z
    public final View.OnClickListener getBehavior() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        return (View.OnClickListener) callScope.getCallResult().value;
    }

    @Override // X.InterfaceC1933107aw
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str = (String) C21146617iP.LJIIJ.getValue(null, C21146617iP.LIZ[9]);
        if (!TextUtils.isEmpty(str)) {
            ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(context, str);
        }
        C17O3.LIZ("shortcut", true);
    }

    @Override // X.InterfaceC1933107aw
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.c.clear();
        C1438100nPx c1438100nPx = this.d;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        this.d = null;
        this.b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1933107aw
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        boolean zIsAnchor;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        View view2;
        SimpleDraweeView simpleDraweeView;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = view;
        InterfaceC21063117Ny interfaceC21063117NyCo0 = ((C17O1) C658270Pl8.LIZ(C17O1.class)).Co0();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            zIsAnchor = interfaceC1642330sjM.isAnchor();
        } else {
            zIsAnchor = false;
        }
        if (interfaceC21063117NyCo0.LIZIZ(Boolean.valueOf(zIsAnchor))) {
            interfaceC21063117NyCo0.LIZ(this.b);
        }
        View view3 = this.b;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.icon);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (C07NY.LIZ.getValue().booleanValue()) {
            i = R.drawable.__res_0x7f08439c;
        } else {
            i = R.drawable.__res_0x7f086d02;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof HSImageView) && (simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            simpleDraweeView.setActualImageResource(i);
        }
        Preference preference = C17N2.LJ;
        KProperty<?>[] kPropertyArr = C17N2.LIZ;
        if (!((Boolean) preference.getValue(null, kPropertyArr[3])).booleanValue() && (view2 = this.b) != null) {
            WeakReference weakReference = new WeakReference(view2.getContext());
            View viewInflate = LayoutInflater.from(view2.getContext()).inflate(R.layout.__res_0x7f0d3ed0, (ViewGroup) null);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hz__res_0x7f0a376a);
            if (C17OA.LIZ() != 0 && !((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo().getHideCombineExchange()) {
                textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11926a, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
            } else {
                textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11926b, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
            }
            C1438100nPx c1438100nPx = new C1438100nPx((Context) weakReference.get());
            c1438100nPx.d = viewInflate;
            c1438100nPx.e = 0;
            c1438100nPx.f6901m = 5L;
            c1438100nPx.n = true;
            c1438100nPx.l = true;
            c1438100nPx.LIZ();
            this.d = c1438100nPx;
            c1438100nPx.LJIIIIZZ(view2, 1, 0, 0, -C1621630sBy.LIZJ(4.0f));
            if (!((Boolean) C21146617iP.LIZLLL.getValue(null, C21146617iP.LIZ[2])).booleanValue()) {
                this.c.add(Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 229), 460), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(112), 461)));
            }
            preference.setValue(null, kPropertyArr[3], Boolean.TRUE);
        }
        C17O3.LIZIZ(Integer.valueOf(((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo().getExchangeDiamond()), "shortcut");
    }
}

package X;

import Y.ACListenerS42S0100000_4;
import Y.AObjectS185S0100000_50;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FU6, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FU6<DATA> extends C1FU3<DATA> {
    public final C1FU9<DATA> LJIIIZ;
    public final C0MAV<DATA> LJIIJ;
    public final boolean LJIIJJI;
    public final C1FU7 LJIIL;
    public View LJIILIIL;
    public TextView LJIILJJIL;
    public TextView LJIILL;
    public View LJIILLIIL;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1FU3
    public final void LJFF() {
        InterfaceC568420MAz<DATA> interfaceC568420MAz;
        MutableLiveData mutableLiveDataLIZIZ;
        Pair pair;
        MutableLiveData mutableLiveDataQ71;
        List list;
        if (!this.LJIIL.LJIIIIZZ || ((interfaceC568420MAz = this.LIZJ) != null && (mutableLiveDataQ71 = interfaceC568420MAz.Q71()) != null && (list = (List) mutableLiveDataQ71.getValue()) != null && !list.isEmpty())) {
            super.LJFF();
            return;
        }
        C0MAV<DATA> c0mav = this.LJIIJ;
        if (c0mav == null || (mutableLiveDataLIZIZ = c0mav.LIZIZ()) == null || (pair = (Pair) mutableLiveDataLIZIZ.getValue()) == null) {
            return;
        }
        Object first = pair.getFirst();
        InterfaceC568420MAz<DATA> interfaceC568420MAz2 = this.LIZJ;
        if (interfaceC568420MAz2 == 0) {
            return;
        }
        interfaceC568420MAz2.wY(first);
    }

    @Override // X.C1FU3
    public final void LJ() {
        MutableLiveData mutableLiveDataQ71;
        View view;
        super.LJ();
        ViewGroup content = LIZLLL();
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.xo3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(this, 67));
        this.LJIILIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup content2 = LIZLLL();
        Intrinsics.checkNotNullParameter(content2, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.lqc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIILL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup content3 = LIZLLL();
        Intrinsics.checkNotNullParameter(content3, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content3, R.id._0la_res_0x7f0aad2e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIILJJIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup content4 = LIZLLL();
        Intrinsics.checkNotNullParameter(content4, "content");
        this.LJIILLIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content4, R.id.ulf);
        C1FU7 c1fu7 = this.LJIIL;
        int i = c1fu7.LJI;
        if (i != 0 && (view = this.LJIIIIZZ) != null) {
            view.setBackgroundResource(i);
        }
        if (c1fu7.LJII != 0) {
            ColorStateList colorStateList = ContextCompat.getColorStateList(LIZLLL().getContext(), c1fu7.LJII);
            TextView textView = this.LJII;
            if (textView != null) {
                textView.setTextColor(colorStateList);
            }
        }
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        C1FU9<DATA> c1fu9 = this.LJIIIZ;
        if (c1fu9 != null) {
            c1fu9.xb().observe(lifecycleOwner, new AObjectS185S0100000_50(this, 3));
        }
        InterfaceC568420MAz<DATA> interfaceC568420MAz = this.LIZJ;
        if (interfaceC568420MAz != null && (mutableLiveDataQ71 = interfaceC568420MAz.Q71()) != null) {
            mutableLiveDataQ71.observe(lifecycleOwner, new AObjectS185S0100000_50(this, 4));
        }
    }

    @Override // X.C1FU3
    public final TextView LJII(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        TextView textViewLJII = super.LJII(content);
        if (textViewLJII != null) {
            if (this.LJIIL.LJIIIIZZ) {
                textViewLJII.setSelected(true);
            }
            return textViewLJII;
        }
        return null;
    }

    @Override // X.C1FU3
    public final ViewGroup LJIIIZ(ViewGroup root) throws Throwable {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d3762, root, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.C1FU3
    public final String LIZJ(int i, String confirmText) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Function2<? super String, ? super Integer, String> function2 = this.LJIIL.LJIIIZ;
        if (function2 == null || (strInvoke = function2.invoke(confirmText, Integer.valueOf(i))) == null) {
            return super.LIZJ(i, confirmText);
        }
        return strInvoke;
    }

    public final void LJIIJ(MaterialSelectedState state, boolean z) {
        float f;
        Intrinsics.checkNotNullParameter(state, "state");
        TextView textView = this.LJIILJJIL;
        float f2 = 1.0f;
        if (textView != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.34f;
            }
            textView.setAlpha(f);
        }
        TextView textView2 = this.LJIILL;
        if (textView2 != null) {
            if (!z) {
                f2 = 0.34f;
            }
            textView2.setAlpha(f2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FU6(ViewGroup root, LifecycleOwner lifecycleOwner, InterfaceC568420MAz interfaceC568420MAz, C0MB0 c0mb0, C0MAV c0mav, boolean z, boolean z2, String confirmText, Function1 function1) {
        super(root, lifecycleOwner, interfaceC568420MAz, z2, confirmText);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        this.LJIIIZ = c0mb0;
        this.LJIIJ = c0mav;
        this.LJIIJJI = z;
        C1FU7 c1fu7 = new C1FU7(null);
        this.LJIIL = c1fu7;
        function1.invoke(c1fu7);
    }
}

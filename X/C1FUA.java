package X;

import Y.AObjectS185S0100000_50;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FUA, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FUA extends C1FU3<InterfaceC568000M9j> {
    public final InterfaceC568440MBb<C0M99> LJIIIZ;
    public final C1FUB LJIIJ;
    public TextView LJIIJJI;

    @Override // X.C1FU3
    public final void LJ() {
        MutableLiveData mutableLiveDataLIZIZ;
        View view;
        super.LJ();
        ViewGroup content = LIZLLL();
        Intrinsics.checkNotNullParameter(content, "content");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id._298_res_0x7f0abdc0);
        if (textView != null) {
            textView.setText(this.LJIIJ.LIZ);
        } else {
            textView = null;
        }
        this.LJIIJJI = textView;
        int i = this.LJIIJ.LJ;
        if (i != 0 && (view = this.LJIIIIZZ) != null) {
            view.setBackgroundResource(i);
        }
        InterfaceC568440MBb<C0M99> interfaceC568440MBb = this.LJIIIZ;
        if (interfaceC568440MBb != null && (mutableLiveDataLIZIZ = interfaceC568440MBb.LIZIZ()) != null) {
            mutableLiveDataLIZIZ.observe(this.LIZIZ, new AObjectS185S0100000_50(this, 10));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FUA(ViewGroup root, LifecycleOwner lifecycleOwner, InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAz, InterfaceC568440MBb<C0M99> interfaceC568440MBb, boolean z, String confirmText, Function1<? super C1FUB, Unit> function1) {
        super(root, lifecycleOwner, interfaceC568420MAz, z, confirmText);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        this.LJIIIZ = interfaceC568440MBb;
        C1FUB c1fub = new C1FUB(0);
        this.LJIIJ = c1fub;
        if (function1 != null) {
            function1.invoke(c1fub);
        }
    }
}

package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219481Bn5 extends C1FUA {
    public final Function1<Boolean, Unit> LJIIL;

    @Override // X.C1FU3
    public final ViewGroup LJIIIZ(ViewGroup root) throws Throwable {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d0f39, root, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        final DuxCheckBox duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dh__res_0x7f0a1b20);
        duxCheckBox.setChecked(false);
        duxCheckBox.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.1Bn4
            @Override // X.InterfaceC675100QTh
            public final void LIZ(DuxCheckBox buttonView, boolean z) {
                Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                Function1<Boolean, Unit> function1 = this.LIZ.LJIIL;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(duxCheckBox.isChecked()));
                }
            }
        });
        return viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2219481Bn5(ViewGroup root, LifecycleOwner lifecycleOwner, InterfaceC568420MAz interfaceC568420MAz, InterfaceC568440MBb interfaceC568440MBb, boolean z, String confirmText, Function1 function1) {
        super(root, lifecycleOwner, interfaceC568420MAz, interfaceC568440MBb, z, confirmText, null);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        this.LJIIL = function1;
    }
}

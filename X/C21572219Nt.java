package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "只在ResourceLancet内部使用，后续移除，use DuxToast instead", replaceWith = @ReplaceWith(expression = "DuxToast", imports = {"com.bytedance.dux.toast.DuxToast"}))
/* renamed from: X.19Nt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21572219Nt {
    public Toast LIZ;

    public final void LIZ(Context context, CharSequence charSequence) {
        if (context == null) {
            return;
        }
        this.LIZ = new Toast(context);
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d0bd6, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(charSequence);
        Toast toast = this.LIZ;
        if (toast != null) {
            toast.setView(viewInflate);
        }
        Toast toast2 = this.LIZ;
        if (toast2 != null) {
            toast2.setGravity(17, 0, 0);
        }
    }
}

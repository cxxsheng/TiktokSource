package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lMC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358890lMC extends RecyclerView.ViewHolder {
    public final TextView a;
    public final TextView b;
    public ViewTreeObserverOnPreDrawListenerC1077090e1g c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1358890lMC(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2p7_res_0x7f0aba97);
        this.a = textView;
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2p6_res_0x7f0aba96);
        if (textView != null) {
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
            textView.setTypeface(fontSync == null ? Typeface.DEFAULT : fontSync);
        }
    }
}

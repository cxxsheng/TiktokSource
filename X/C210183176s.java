package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210183176s extends C0XF0<AnonymousClass1779, C210182176r> {
    public final boolean b;

    public C210183176s(boolean z) {
        this.b = z;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cc1, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C210182176r(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, AnonymousClass1779 anonymousClass1779) {
        String string;
        int i;
        C210182176r holder = (C210182176r) viewHolder;
        AnonymousClass1779 item = anonymousClass1779;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        holder.e = item;
        CharSequence charSequence = item.LIZ;
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        holder.c = string;
        boolean z = item.LIZJ;
        holder.d = z;
        View view = holder.b;
        if (z) {
            i = 75;
        } else {
            i = 34;
        }
        LayoutParamExtensionsKt.LJIIJ(view, UtilityKotlinExtentionsKt.LJIIJ(i));
        int i2 = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.b, R.id.title).setVisibility(0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.b, R.id.title)).setText(item.LIZ);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.b, R.id.title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#c0161823"));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.b, R.id.divider);
        if (!item.LIZIZ) {
            i2 = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        if (holder.a && !item.LIZJ) {
            LayoutParamExtensionsKt.LJIIJ(holder.b, UtilityKotlinExtentionsKt.LJIIJ(32));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.b, R.id.title)).setPadding(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.b, R.id.title).getPaddingLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.b, R.id.title).getPaddingTop(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.b, R.id.title).getPaddingRight(), UtilityKotlinExtentionsKt.LJIIJ(4));
        }
    }
}

package X;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1278604sf extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public int a = (int) UtilityKotlinExtentionsKt.LIZ(92.0f);
    public final int b = 1;
    public final List<String> c = new ArrayList();
    public Function2<? super String, ? super Integer, Unit> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1316, parent, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.a;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1256304p4 c1256304p4 = new C1256304p4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c1256304p4.b = this.d;
        return c1256304p4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1256304p4) {
            C1256304p4 c1256304p4 = (C1256304p4) holder;
            String content = (String) ((ArrayList) this.c).get(i);
            c1256304p4.getClass();
            Intrinsics.checkNotNullParameter(content, "content");
            c1256304p4.c = content;
            c1256304p4.d = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1256304p4.d + 1);
            sb.append(". ");
            sb.append(content);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C1740710vI2.LIZJ(), R.color.__res_0x7f060156));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1256304p4.d + 1);
            sb2.append('.');
            spannableStringBuilder.setSpan(foregroundColorSpan, 0, StringBuilderCache.release(sb2).length(), 17);
            c1256304p4.a.setText(spannableStringBuilder);
        }
    }
}

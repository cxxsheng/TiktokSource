package X;

import Y.ACListenerS37S0200000_24;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0crj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032480crj extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C1032070cr4> a;
    public final ExtensionMisc b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1032480crj(List<C1032070cr4> itemList, ExtensionMisc extensionMisc) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        this.a = itemList;
        this.b = extensionMisc;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e75, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C782480Ufz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1032070cr4 data = this.a.get(i);
        C782480Ufz c782480Ufz = (C782480Ufz) holder;
        ExtensionMisc extensionMisc = this.b;
        c782480Ufz.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        String strLJ = data.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        String strValueOf = String.valueOf(data.LJFF());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!StringsKt__StringsKt.isBlank(strLJ)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) strLJ);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(C555070Lj4.LIZ(R.color.__res_0x7f0616ee)), length, spannableStringBuilder.length(), 33);
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) " | ");
            spannableStringBuilder.setSpan(new ForegroundColorSpan(C555070Lj4.LIZ(R.color.__res_0x7f060187)), length2, spannableStringBuilder.length(), 33);
        }
        int length3 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) strValueOf);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C555070Lj4.LIZ(R.color.__res_0x7f0616ee)), length3, spannableStringBuilder.length(), 33);
        c782480Ufz.a.setText(spannableStringBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c782480Ufz.itemView, new ACListenerS37S0200000_24(data, extensionMisc, 104));
    }
}

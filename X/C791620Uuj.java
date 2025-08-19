package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uuj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791620Uuj extends RecyclerView.Adapter<C782430Ufu> {
    public List<Long> a;
    public InterfaceC791640Uul b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<Long> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3c9e, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C782430Ufu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strLJJIIJ;
        C782430Ufu viewHolder2 = (C782430Ufu) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        List<Long> list = this.a;
        if (list != null) {
            final long jLongValue = list.get(i).longValue();
            TextView textView = viewHolder2.a;
            int i2 = (int) (jLongValue / 100.0f);
            float f = i2;
            if (f < 10000.0f) {
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11acd6, Integer.valueOf(i2));
                Intrinsics.checkNotNull(strLJJIIJ);
            } else {
                float f2 = f / 10000.0f;
                if (i2 % 10000 == 0) {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11acd8, Integer.valueOf((int) f2));
                } else {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11acd8, C698302hG.LIZ("%.1f", Float.valueOf(f2)));
                }
                Intrinsics.checkNotNull(strLJJIIJ);
            }
            textView.setText(strLJJIIJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.itemView, new View.OnClickListener() { // from class: X.0Uuk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C791620Uuj c791620Uuj = this.a;
                    long j = jLongValue;
                    InterfaceC791640Uul interfaceC791640Uul = c791620Uuj.b;
                    if (interfaceC791640Uul != null) {
                        interfaceC791640Uul.onItemSelected(j);
                    }
                }
            });
        }
    }
}

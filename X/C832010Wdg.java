package X;

import Y.ACListenerS21S0300000_20;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832010Wdg extends RecyclerView.Adapter<C832000Wdf> {
    public final List<AbstractC832020Wdh> a;
    public final C0WER b;
    public final Function0<Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2d22, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(parent.context)\n   …hare_item, parent, false)");
        return new C832000Wdf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C832000Wdf holder = (C832000Wdf) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AbstractC832020Wdh abstractC832020Wdh = this.a.get(i);
        Integer numLIZIZ = abstractC832020Wdh.LIZIZ();
        if (numLIZIZ != null) {
            holder.a.setImageResource(numLIZIZ.intValue());
        }
        final String strLIZJ = abstractC832020Wdh.LIZJ();
        if (strLIZJ != null) {
            holder.b.setText(strLIZJ);
            C0HHQ.LIZJ(holder.itemView, new InterfaceC832040Wdj() { // from class: X.0Wdi
                @Override // X.InterfaceC832040Wdj
                public final void LIZ(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    accessibilityNodeInfoCompat.setContentDescription(strLIZJ);
                }
            });
        }
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS21S0300000_20(view, this, abstractC832020Wdh, 6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C832010Wdg(List<? extends AbstractC832020Wdh> channels, C0WER screenshotMob, Function0<Unit> dismiss) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        Intrinsics.checkNotNullParameter(screenshotMob, "screenshotMob");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        this.a = channels;
        this.b = screenshotMob;
        this.c = dismiss;
    }
}

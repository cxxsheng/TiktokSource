package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.track.filter.GPViewFilter;
import com.bytedance.android.gamecp.common.track.model.GPViewTrackData;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19713911xu extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final List<C19714111xw> b;
    public Function1<? super C19714111xw, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C19713911xu(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        GPViewFilter gPViewFilter;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition != -1) {
            C19714111xw c19714111xw = (C19714111xw) ((ArrayList) this.b).get(adapterPosition);
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GamecpTracker.LJIIZILJ(itemView, "write_comment_keyword", MapsKt__MapsKt.mapOf(TuplesKt.to("keyword", c19714111xw.LIZ), TuplesKt.to("keyword_rank", String.valueOf(adapterPosition))), new TrackRegisterStrategy() { // from class: X.11xl
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 1;
                }
            }, false, 48);
            if (c19714111xw.LIZLLL == null) {
                C0IQF c0iqfLJIIIIZZ = GamecpTracker.LJIIIIZZ(GPViewTrackData.class);
                if ((c0iqfLJIIIIZZ instanceof GPViewFilter) && (gPViewFilter = (GPViewFilter) c0iqfLJIIIIZZ) != null) {
                    HashMap<String, String> map = new HashMap<>();
                    View itemView2 = holder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    gPViewFilter.LIZIZ(itemView2, map, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", "unclick")), true, "write_comment_keyword");
                    ((C19714111xw) ((ArrayList) this.b).get(adapterPosition)).LIZLLL = map;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d140a, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C19714011xv c19714011xv = new C19714011xv(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c19714011xv.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.k78);
        return c19714011xv;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C19714011xv c19714011xv = (C19714011xv) holder;
        C19714111xw c19714111xw = (C19714111xw) ((ArrayList) this.b).get(i);
        if (c19714111xw.LIZIZ) {
            i2 = R.drawable.__res_0x7f08228a;
            i3 = R.color.__res_0x7f060ce7;
        } else {
            i2 = R.drawable.__res_0x7f08228b;
            i3 = R.color.__res_0x7f060cdc;
        }
        c19714011xv.itemView.setBackground(ResourcesCompat.getDrawable(this.a.getResources(), i2, null));
        TextView textView = c19714011xv.a;
        if (textView != null) {
            textView.setTextColor(ResourcesCompat.getColor(this.a.getResources(), i3, null));
        }
        TextView textView2 = c19714011xv.a;
        if (textView2 != null) {
            textView2.setText(c19714111xw.LIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19714011xv.itemView, new ACListenerS7S0101000_2(i, this, 1));
    }
}

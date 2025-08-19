package X;

import Y.ACListenerS6S0301000_20;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.EvaluationVideo;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.text.DecimalFormat;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826930WPg extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<EvaluationVideo> a = CollectionsKt__CollectionsKt.emptyList();
    public StringBuilder b = new StringBuilder();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public final void LLLLIL(List<EvaluationVideo> modelList) {
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        this.a = modelList;
        this.b = new StringBuilder();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            if (i == 0) {
                this.b.append(this.a.get(i).a);
            } else {
                this.b.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                this.b.append(this.a.get(i).a);
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GamecpTracker.LJIIZILJ(itemView, "author_evaluate", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("video_card_order", String.valueOf(holder.getAdapterPosition() + 1))), new TrackRegisterStrategy() { // from class: X.0WPi
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 3;
            }
        }, false, 48);
        String order = String.valueOf(holder.getAdapterPosition() + 1);
        Intrinsics.checkNotNullParameter(order, "order");
        GameDetailTrackV2.LJII("livesdk_game_promote_user_promote_detail_author_card_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("video_card_order", order)), null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d13c5, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C826940WPh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String str;
        String strValueOf;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C826940WPh) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (i != 0) {
                marginLayoutParams.leftMargin = C826900WPd.LIZIZ(8.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, marginLayoutParams);
            EvaluationVideo evaluationVideo = this.a.get(i);
            C826940WPh c826940WPh = (C826940WPh) holder;
            HSImageView hSImageView = c826940WPh.b;
            ImageModel imageModel = new ImageModel();
            int iIntValue = 0;
            imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(evaluationVideo.d));
            C1618880s7X.LIZIZ(hSImageView, imageModel);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c826940WPh.b, new ACListenerS6S0301000_20(this, evaluationVideo, holder, i, 1));
            C2473709fw c2473709fw = evaluationVideo.b;
            if (c2473709fw != null) {
                HSImageView hSImageView2 = c826940WPh.c;
                ImageModel imageModel2 = new ImageModel();
                imageModel2.setUrls(CollectionsKt__CollectionsKt.arrayListOf(c2473709fw.b));
                C1618880s7X.LIZIZ(hSImageView2, imageModel2);
            }
            TextView textView = c826940WPh.d;
            C2473709fw c2473709fw2 = evaluationVideo.b;
            if (c2473709fw2 == null || (str = c2473709fw2.a) == null) {
                str = "";
            }
            textView.setText(str);
            TextView textView2 = c826940WPh.e;
            Integer num = evaluationVideo.e;
            if (num != null) {
                iIntValue = num.intValue();
            }
            DecimalFormat decimalFormat = new DecimalFormat("0.0");
            if (iIntValue >= 10000) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(decimalFormat.format(Float.valueOf(iIntValue / 10000.0f)));
                sb.append('w');
                strValueOf = StringBuilderCache.release(sb);
            } else {
                strValueOf = String.valueOf(iIntValue);
            }
            textView2.setText(strValueOf);
            c826940WPh.f.setText(evaluationVideo.c);
        }
    }
}

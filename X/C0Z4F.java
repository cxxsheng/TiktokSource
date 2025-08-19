package X;

import Y.ACListenerS22S0300000_21;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.discuss.card.DiscussFilterCard;
import com.ss.android.ugc.aweme.discover.discuss.model.DiscussFilterModel;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4F, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4F extends RecyclerView.Adapter<C0Z4I> {
    public List<C0Z4G> a = CollectionsKt__CollectionsKt.emptyList();
    public final /* synthetic */ DiscussFilterCard b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C0Z4F(DiscussFilterCard discussFilterCard) {
        this.b = discussFilterCard;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DiscussFilterCard discussFilterCard = this.b;
        ISearchBusinessService.LIZ.getClass();
        C0Z4I c0z4i = new C0Z4I(discussFilterCard, C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d2fa6, parent));
        View itemView = c0z4i.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C0YN2.LJIIJ(itemView, 4, true, true, true, true);
        return c0z4i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        C0Z4I holder = (C0Z4I) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0Z4G item = this.a.get(i);
        DiscussFilterCard discussFilterCard = this.b;
        if (discussFilterCard.G == i) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = discussFilterCard.F;
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
        TextView textView = (TextView) view;
        DiscussFilterCard discussFilterCard2 = holder.a;
        textView.setText(item.LIZJ());
        if (z) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            if (z2) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
                textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.BGInput));
            } else {
                DiscussFilterModel discussFilterModel = (DiscussFilterModel) discussFilterCard2.r;
                if (discussFilterModel != null) {
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(discussFilterModel.LJJLIIIJLJLI(context, AFLambdaS379S0000000_21.get$arr$(20)));
                    Context context2 = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    textView.setBackgroundColor(discussFilterModel.LJJLIIIJLJLI(context2, AFLambdaS379S0000000_21.get$arr$(21)));
                }
            }
            textView.setClickable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, null);
            return;
        }
        textView.setTypeface(Typeface.DEFAULT);
        if (discussFilterCard2.F) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060198));
            textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.BGInput));
        } else {
            DiscussFilterModel discussFilterModel2 = (DiscussFilterModel) discussFilterCard2.r;
            if (discussFilterModel2 != null) {
                Context context3 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView.setTextColor(discussFilterModel2.LJJLIIIJLJLI(context3, AFLambdaS379S0000000_21.get$arr$(22)));
                Context context4 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView.setBackgroundColor(discussFilterModel2.LJJLIIIJLJLI(context4, AFLambdaS379S0000000_21.get$arr$(23)));
            }
        }
        textView.setClickable(true);
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS22S0300000_21(itemView, discussFilterCard2, holder, 7));
    }
}

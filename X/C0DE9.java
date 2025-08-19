package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentStruct;
import com.bytedance.android.shopping.feed.view.InflowFeedCommentView;
import com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DE9, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DE9 extends ECViewFlipper.ECViewFlipperAdapter {
    public List<PromotionProductCommentStruct> a;
    public final /* synthetic */ InflowFeedCommentView b;

    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
    public final int getFlipperItemCount() {
        List<PromotionProductCommentStruct> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C0DE9(InflowFeedCommentView inflowFeedCommentView) {
        this.b = inflowFeedCommentView;
    }

    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
    public final ECViewFlipper.ECViewFlipperHolder onCreateViewFlipperHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = this.b.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final C0D3H c0d3h = new C0D3H(context);
        return new ECViewFlipper.ECViewFlipperHolder(c0d3h) { // from class: X.0DEA
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0d3h);
                Intrinsics.checkNotNullParameter(c0d3h, "itemView");
            }
        };
    }

    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
    public final void onBindViewFlipperHolder(ECViewFlipper.ECViewFlipperHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<PromotionProductCommentStruct> list = this.a;
        if (list != null && (holder instanceof C0DEA)) {
            PromotionProductCommentStruct comment = list.get(i);
            Intrinsics.checkNotNullParameter(comment, "comment");
            View view = holder.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.view.InflowFeedCommentItemView");
            C0D3H c0d3h = (C0D3H) view;
            c0d3h.getClass();
            ECFrescoHelper.bindImage(c0d3h.b, comment.getUserAvatar());
            c0d3h.a.setText(comment.getContent());
        }
    }
}

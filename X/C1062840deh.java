package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchCheckedViewHolder;
import com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLoadingView;
import com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchViewHolder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0deh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062840deh extends BaseAdapter<C1062920dep> {
    public TextView A;
    public C05FK B;
    public InterfaceC1062970deu C;
    public int E;
    public final CommentRoot<?> x;
    public final int y;
    public CommentAtSearchLoadingView z;
    public CommentColorMode D = CommentColorMode.MODE_LIGHT;
    public String F = "";
    public String G = "";

    @Override // X.AbstractC1334170kiK
    public final void resetLoadMoreState() {
        super.resetLoadMoreState();
        CommentAtSearchLoadingView commentAtSearchLoadingView = this.z;
        if (commentAtSearchLoadingView != null) {
            commentAtSearchLoadingView.LIZ(false);
        }
    }

    @Override // X.AbstractC1334170kiK
    public final void showLoadMoreLoading() {
        super.showLoadMoreLoading();
        CommentAtSearchLoadingView commentAtSearchLoadingView = this.z;
        if (commentAtSearchLoadingView != null) {
            commentAtSearchLoadingView.LIZ(true);
        }
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        return UnitUtils.dp2px(40.0d);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        List<C1062920dep> list = ((C1062920dep) this.mItems.get(i)).LIZJ;
        if (list != null && !list.isEmpty()) {
            return 1002;
        }
        return 1001;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        CommentAtSearchLoadingView commentAtSearchLoadingView;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        dmtStatusView.getLayoutParams().width = -2;
        dmtStatusView.requestLayout();
        Context context = viewGroup.getContext();
        String string = null;
        if (context != null) {
            commentAtSearchLoadingView = new CommentAtSearchLoadingView(context);
        } else {
            commentAtSearchLoadingView = null;
        }
        this.z = commentAtSearchLoadingView;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        builderNewBuilder.LJIIIZ(this.z);
        dmtStatusView.setBuilder(builderNewBuilder);
        View statusView = dmtStatusView.getStatusView(2);
        Intrinsics.checkNotNull(statusView, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) statusView;
        Context context2 = viewGroup.getContext();
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f11540f);
        }
        textView.setText(string);
        Context context3 = viewGroup.getContext();
        if (context3 != null) {
            textView.setTextColor(CommentColorUtil.LIZ(context3, R.color.__res_0x7f060198, this.D));
            CommentAtSearchLoadingView commentAtSearchLoadingView2 = this.z;
            if (commentAtSearchLoadingView2 != null) {
                commentAtSearchLoadingView2.setTextColor(CommentColorUtil.LIZ(context3, R.color.__res_0x7f060198, this.D));
            }
        }
        this.A = textView;
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    public C1062840deh(CommentRoot<?> commentRoot, int i) {
        this.x = commentRoot;
        this.y = i;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i == 1002) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d046f, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1062880del(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        int i2 = this.y;
        int i3 = R.layout.__res_0x7f0d046e;
        if (i2 != 0 && i2 == 2) {
            i3 = R.layout.__res_0x7f0d046d;
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i3, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new CommentAtSearchCheckedViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int size;
        C1062920dep c1062920dep;
        C1062920dep c1062920dep2;
        boolean z;
        if (viewHolder instanceof CommentAtSearchViewHolder) {
            CommentAtSearchViewHolder commentAtSearchViewHolder = (CommentAtSearchViewHolder) viewHolder;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C1062920dep c1062920dep3 = (C1062920dep) obj;
            CommentRoot<?> commentRoot = this.x;
            C05FK c05fk = this.B;
            int i2 = this.y;
            if (this.E == 0) {
                z = true;
            } else {
                z = false;
            }
            commentAtSearchViewHolder.h2(c1062920dep3, commentRoot, i, c05fk, i2, z, this.G, this.D);
            return;
        }
        if (!(viewHolder instanceof C1062880del)) {
            return;
        }
        C1062880del c1062880del = (C1062880del) viewHolder;
        Object obj2 = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        C1062920dep item = (C1062920dep) obj2;
        InterfaceC1062970deu interfaceC1062970deu = this.C;
        CommentColorMode colorMode = this.D;
        c1062880del.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        List<C1062920dep> list = item.LIZJ;
        if (list == null || (size = list.size()) <= 1) {
            return;
        }
        c1062880del.f = item.LIZJ;
        c1062880del.e = interfaceC1062970deu;
        c1062880del.a.setText(c1062880del.itemView.getContext().getString(R.string.__res_0x7f1109d4, Integer.valueOf(size)));
        List<C1062920dep> list2 = item.LIZJ;
        if (list2 != null && (c1062920dep2 = list2.get(0)) != null) {
            C1062880del.h2(c1062880del.b, c1062920dep2);
        }
        List<C1062920dep> list3 = item.LIZJ;
        if (list3 != null && (c1062920dep = list3.get(1)) != null) {
            C1062880del.h2(c1062880del.c, c1062920dep);
        }
        View view = c1062880del.itemView;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setBackgroundColor(CommentColorUtil.LIZ(context, R.color.__res_0x7f060004, colorMode));
        TextView textView = c1062880del.a;
        Context context2 = c1062880del.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setTextColor(CommentColorUtil.LIZ(context2, R.color.TextPrimary, colorMode));
        Drawable background = c1062880del.d.getBackground();
        if (background == null) {
            return;
        }
        Context context3 = c1062880del.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        background.setTint(CommentColorUtil.LIZ(context3, R.color.__res_0x7f060004, colorMode));
    }
}

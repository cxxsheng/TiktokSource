package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorIcon;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.106K, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C106K extends C106T<C106G, C106M> {
    public final C849740XEz d;

    public C106K(final C106W c106w) {
        super(c106w);
        C849740XEz c849740XEz = new C849740XEz();
        this.d = c849740XEz;
        c849740XEz.LLLLJI(AnchorCell.class, new C106T<AnchorCell, AnonymousClass1062>(c106w) { // from class: X.1061
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
                String strLIZ;
                AnonymousClass1062 holder = (AnonymousClass1062) viewHolder;
                AnchorCell cell = (AnchorCell) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(cell, "cell");
                RemoteRoundImageView remoteRoundImageView = holder.a;
                AnchorIcon anchorIconLIZ = cell.LIZ();
                if (anchorIconLIZ != null) {
                    strLIZ = anchorIconLIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                FrescoHelper.bindImage((RemoteImageView) remoteRoundImageView, strLIZ);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1da8, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new AnonymousClass1062(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1da7, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C106T<C106G, C106M>.a(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.106M
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vqh);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration((int) UIUtils.dip2Px(context, 4.0f)) { // from class: X.0xYW
                    public final int a;

                    {
                        this.a = i;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent2, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent2, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        outRect.left = this.a;
                    }
                });
                recyclerView.setAdapter(this.d);
            }
        };
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder holder, Object obj) {
        C106G module = (C106G) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(module, "module");
        ArrayList<AnchorCell> arrayListLIZ = module.LIZ();
        if (arrayListLIZ != null && !arrayListLIZ.isEmpty()) {
            C849740XEz c849740XEz = this.d;
            ArrayList<AnchorCell> arrayListLIZ2 = module.LIZ();
            Intrinsics.checkNotNull(arrayListLIZ2);
            c849740XEz.a = arrayListLIZ2;
            C849740XEz c849740XEz2 = this.d;
            c849740XEz2.notifyItemRangeChanged(0, c849740XEz2.a.size());
        }
    }
}

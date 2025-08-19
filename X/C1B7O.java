package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B7O, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B7O extends AbsCard {
    public final Context d;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        C2FeedConfig c2FeedConfig;
        C2FeedConfig c2FeedConfig2;
        Integer num;
        C2Feed c2Feed = getC2Feed();
        if (c2Feed != null && (c2FeedConfig2 = c2Feed.b) != null && (num = c2FeedConfig2.LJJJZ) != null) {
            return num.intValue();
        }
        C2Feed c2Feed2 = getC2Feed();
        if (c2Feed2 != null && (c2FeedConfig = c2Feed2.b) != null && c2FeedConfig.LJIIJJI) {
            return R.layout.__res_0x7f0d05f8;
        }
        return R.layout.__res_0x7f0d05f7;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C1B7R;
    }

    public C1B7O(Context context, C2Feed c2Feed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c2Feed, "c2Feed");
        this.d = context;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
        C2FeedConfig c2FeedConfig;
        View view;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onHolderCreated(itemView, holder);
        C2Feed c2Feed = getC2Feed();
        if (c2Feed != null && (c2FeedConfig = c2Feed.b) != null && c2FeedConfig.LJIJ && (view = holder.getView(R.id.czq)) != null) {
            view.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00c7  */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r9, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder r10) {
        /*
            r8 = this;
            boolean r4 = r9 instanceof X.C1B7R
            r7 = 0
            if (r4 == 0) goto L5b
            r0 = r9
            X.1B7R r0 = (X.C1B7R) r0
        L8:
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L58
            float r3 = r0.a
        Le:
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r0 = r8.getC2Feed()
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig r0 = r0.b
            if (r0 == 0) goto L56
            int r5 = r0.LJJIJLIJ
        L1a:
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r0 = r8.getC2Feed()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig r0 = r0.b
            if (r0 == 0) goto L54
            int r0 = r0.LJJIJIIJI
            int r2 = com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt.LJ(r0)
        L2a:
            android.content.Context r0 = r8.d
            int r1 = X.C06SV.LIZJ(r0)
            int r0 = r5 + 1
            int r2 = r2 * r0
            int r1 = r1 - r2
            int r1 = r1 / r5
            float r0 = (float) r1
            float r0 = r0 * r6
            double r0 = (double) r0
            double r1 = java.lang.Math.floor(r0)
            float r0 = (float) r1
            int r1 = (int) r0
            if (r4 == 0) goto L4c
            X.1B7R r9 = (X.C1B7R) r9
            if (r9 == 0) goto L4c
            java.lang.Integer r0 = r9.b
            if (r0 == 0) goto L4c
            int r1 = r0.intValue()
        L4c:
            float r0 = (float) r1
            float r3 = r3 * r0
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L5d
            return
        L54:
            r2 = 0
            goto L2a
        L56:
            r5 = 2
            goto L1a
        L58:
            r3 = 1065353216(0x3f800000, float:1.0)
            goto Le
        L5b:
            r0 = r7
            goto L8
        L5d:
            if (r10 == 0) goto Lc7
            r0 = 2131367830(0x7f0a1796, float:1.8355593E38)
            android.view.View r2 = r10.getView(r0)
            if (r2 == 0) goto L72
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            int r0 = (int) r3
            r1.height = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
        L72:
            if (r10 == 0) goto Lc7
            r0 = 2131367723(0x7f0a172b, float:1.8355376E38)
            android.view.View r1 = r10.getView(r0)
        L7b:
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r0 = r8.getC2Feed()
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig r0 = r0.b
            if (r0 == 0) goto L90
            boolean r0 = r0.LJIIZILJ
            if (r0 != 0) goto L90
            if (r1 == 0) goto L90
            r0 = 8
            r1.setVisibility(r0)
        L90:
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r0 = r8.getC2Feed()
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig r0 = r0.b
            if (r0 == 0) goto Lc2
            boolean r0 = r0.LJIJI
            if (r0 != 0) goto Lc2
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r0 = r8.getC2Feed()
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig r0 = r0.b
            if (r0 == 0) goto Lae
            int r0 = r0.LJIJJ
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        Lae:
            if (r10 == 0) goto Lc2
            r0 = 2131367829(0x7f0a1795, float:1.835559E38)
            android.view.View r1 = r10.getView(r0)
            if (r1 == 0) goto Lc2
            if (r7 == 0) goto Lc3
            int r0 = r7.intValue()
        Lbf:
            r1.setBackgroundResource(r0)
        Lc2:
            return
        Lc3:
            r0 = 2131234546(0x7f080ef2, float:1.808526E38)
            goto Lbf
        Lc7:
            r1 = r7
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1B7O.onBindData(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder):void");
    }
}

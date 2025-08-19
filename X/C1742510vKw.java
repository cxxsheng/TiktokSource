package X;

import Y.AObjectS171S0100000_34;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.emoji.store.mine.MineEmojiActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742510vKw extends BaseAdapter<C1742240vKV> {
    public int A;
    public final String B;
    public final InterfaceC286970B6m C;
    public final ArrayList<InterfaceC1742710vLG> D;
    public boolean E;
    public final AObjectS171S0100000_34 F;
    public final LifecycleOwner x;
    public final C1742520vKx y;
    public final RecyclerView z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < 0 && i >= this.mItems.size()) {
            return super.getItemViewType(i);
        }
        return ((C1742240vKV) this.mItems.get(i)).LIZ;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof InterfaceC1742710vLG) {
            this.D.add(holder);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof InterfaceC1742710vLG) {
            this.D.remove(holder);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                int i2 = C0BC9.n;
                LifecycleOwner lifecycleOwner = this.x;
                C1742520vKx viewModel = this.y;
                InterfaceC286970B6m listener = this.C;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(listener, "listener");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f85, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C0BC9(lifecycleOwner, viewModel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listener);
            }
            int i3 = C1742610vL6.b;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f86, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C1742610vL6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        int i4 = C05OK.e;
        LifecycleOwner lifecycleOwner2 = this.x;
        C1742520vKx viewModel2 = this.y;
        String str = this.B;
        InterfaceC286970B6m listener2 = this.C;
        Intrinsics.checkNotNullParameter(lifecycleOwner2, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
        Intrinsics.checkNotNullParameter(listener2, "listener");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f84, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C05OK(lifecycleOwner2, viewModel2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r9, final int r10) {
        /*
            r8 = this;
            X.0vKx r1 = r8.y
            Y.AObjectS171S0100000_34 r0 = r8.F
            r1.dl1(r0)
            boolean r0 = r9 instanceof X.C0BC9
            if (r0 == 0) goto Lc2
            X.0BC9 r9 = (X.C0BC9) r9
            java.util.List<T> r0 = r8.mItems
            java.lang.Object r3 = r0.get(r10)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            X.0vKV r3 = (X.C1742240vKV) r3
            int r5 = r8.A
            r9.getClass()
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r9.k = r3
            r9.l = r5
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r9.g
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r3.LIZIZ
            r7 = 0
            if (r0 == 0) goto Le1
            java.lang.String r0 = r0.getDisplayName()
        L33:
            r1.setText(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r9.h
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r3.LIZIZ
            if (r0 == 0) goto Lde
            java.lang.String r0 = r0.getDescription()
        L40:
            r1.setText(r0)
            com.ss.android.ugc.aweme.emoji.utils.LoadParams$Builder r6 = new com.ss.android.ugc.aweme.emoji.utils.LoadParams$Builder
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r9.f
            r6.<init>(r0)
            com.ss.android.ugc.aweme.emoji.utils.LoadParams r0 = r6.LIZIZ
            r4 = 1
            r0.LJI = r4
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r3.LIZIZ
            if (r0 == 0) goto Ldb
            java.lang.String r1 = r0.getIconUrl()
        L57:
            com.ss.android.ugc.aweme.emoji.utils.LoadParams r0 = r6.LIZIZ
            r0.LIZJ = r1
            X.0xzm r0 = com.ss.android.ugc.aweme.im.service.IIMInternalService.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = X.C1844710xzm.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getImMainProxy()
            r2 = 0
            if (r0 == 0) goto Ld9
            X.0vQm r0 = r0.userFrescoImCache()
            if (r0 == 0) goto Ld9
            boolean r0 = r0.LIZ
            if (r0 != r4) goto Ld9
            r0 = 1
        L76:
            r6.LIZIZ(r0)
            com.ss.android.ugc.aweme.emoji.utils.LoadParams r0 = r6.LIZ()
            X.C1883590z0U.LIZIZ(r0)
            r1 = 8
            if (r5 != r4) goto Lc9
            android.widget.ImageView r0 = r9.e
            r0.setVisibility(r1)
            android.widget.ImageView r0 = r9.j
            r0.setVisibility(r1)
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r3.LIZIZ
            boolean r0 = com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiModel.LIZLLL(r0)
            if (r0 != 0) goto Lc3
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r3.LIZIZ
            if (r0 == 0) goto La2
            int r0 = r0.getStickerType()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        La2:
            boolean r0 = com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager.LJII(r7)
            if (r0 != 0) goto Lc3
            android.widget.ImageView r0 = r9.i
            r0.setVisibility(r2)
        Lad:
            X.0vKx r1 = r9.b
            Y.AObjectS146S0100000_6 r0 = r9.f1388m
            r1.dl1(r0)
            boolean r0 = r8.E
            if (r0 != 0) goto Lc2
            android.view.View r1 = r9.itemView
            X.0vL0 r0 = new X.0vL0
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        Lc2:
            return
        Lc3:
            android.widget.ImageView r0 = r9.i
            r0.setVisibility(r1)
            goto Lad
        Lc9:
            android.widget.ImageView r0 = r9.e
            r0.setVisibility(r2)
            android.widget.ImageView r0 = r9.j
            r0.setVisibility(r2)
            android.widget.ImageView r0 = r9.i
            r0.setVisibility(r1)
            goto Lad
        Ld9:
            r0 = 0
            goto L76
        Ldb:
            r1 = r7
            goto L57
        Lde:
            r0 = r7
            goto L40
        Le1:
            r0 = r7
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1742510vKw.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public C1742510vKw(LifecycleOwner lifecycleOwner, C1742520vKx viewModel, RecyclerView rv, int i, String str, MineEmojiActivity.AnonymousClass4 listener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.x = lifecycleOwner;
        this.y = viewModel;
        this.z = rv;
        this.A = i;
        this.B = str;
        this.C = listener;
        this.D = new ArrayList<>();
        this.F = new AObjectS171S0100000_34(this, 1);
    }
}

package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kVN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326140kVN extends BaseAdapter<Aweme> {
    public Fragment x;
    public AwemeListCategoryStub y;

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof C1326120kVL) {
            C1326120kVL c1326120kVL = (C1326120kVL) holder;
            ((C1326160kVP) c1326120kVL.c.getValue()).a.removeObserver(c1326120kVL.d);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1326120kVL) {
            C1326120kVL c1326120kVL = (C1326120kVL) holder;
            ((C1326160kVP) c1326120kVL.c.getValue()).a.observe(c1326120kVL.a, c1326120kVL.d);
            c1326120kVL.i2();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C1326120kVL.f;
        Fragment fragment = this.x;
        Intrinsics.checkNotNull(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1baf, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1326120kVL(fragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r6, int r7) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof X.C1326120kVL
            if (r0 == 0) goto L9c
            X.0kVL r6 = (X.C1326120kVL) r6
            java.util.List<T> r0 = r5.mItems
            java.lang.Object r1 = r0.get(r7)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub r2 = r5.y
            r6.getClass()
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r6.b = r1
            r6.e = r2
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r3 = new com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams
            android.view.View r4 = r6.itemView
            r0 = 2131371387(0x7f0a257b, float:1.8362807E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r3.<init>(r0)
            java.lang.String r0 = "cause_MyFavoriteAwemeViewHolder"
            r3.setCallerId(r0)
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            if (r0 == 0) goto Ld8
            boolean r0 = r1.isImage()
            if (r0 != 0) goto Ld8
            boolean r0 = r1.isMeteor()
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.blurCover
            boolean r0 = r6.h2(r0)
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.blurCover
        L60:
            r3.setUrlModel(r0)
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LJJIJIIJI(r3)
            android.view.View r3 = r6.itemView
            r0 = 2131404645(0x7f0aa765, float:1.8430263E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r4 = (android.widget.TextView) r4
            com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub r3 = com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub.FavoriteMy
            if (r2 != r3) goto La1
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r1.getStatistics()
            if (r0 == 0) goto Lac
            long r0 = r0.getDiggCount()
        L7f:
            java.lang.String r0 = X.C1HGI.LIZ(r0)
            r4.setText(r0)
            android.view.View r1 = r6.itemView
            r0 = 2131406116(0x7f0aad24, float:1.8433246E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.exview.ImImageView r1 = (com.ss.android.ugc.exview.ImImageView) r1
            if (r2 != r3) goto L9d
            r0 = 2131246401(0x7f083d41, float:1.8109306E38)
        L96:
            r1.setImageResource(r0)
            r6.i2()
        L9c:
            return
        L9d:
            r0 = 2131246402(0x7f083d42, float:1.8109308E38)
            goto L96
        La1:
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r1.getStatistics()
            if (r0 == 0) goto Lac
            long r0 = r0.getPlayCount()
            goto L7f
        Lac:
            r0 = 0
            goto L7f
        Laf:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getOptimizedCover()
            boolean r0 = r6.h2(r0)
            if (r0 == 0) goto Lcc
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getOptimizedCover()
            goto L60
        Lcc:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            goto L60
        Ld8:
            java.util.List r4 = r1.getImageInfos()
            boolean r0 = X.C1748690vUu.LIZIZ(r4)
            if (r0 == 0) goto Lf3
            if (r4 == 0) goto Lf3
            r0 = 0
            java.lang.Object r0 = r4.get(r0)
            com.ss.android.ugc.aweme.feed.model.ImageInfo r0 = (com.ss.android.ugc.aweme.feed.model.ImageInfo) r0
            if (r0 == 0) goto Lf3
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getLabelThumb()
            goto L60
        Lf3:
            r0 = 0
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1326140kVN.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}

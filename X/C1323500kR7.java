package X;

import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayerService;
import com.ss.android.ugc.aweme.story.api.model.AwemeWithComment;
import com.ss.android.ugc.aweme.story.profile.view.VideoWrapperFragment;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kR7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323500kR7 extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ByteXGenericLifecycleObserver {
    public final VideoWrapperFragment a;
    public final ArrayList<AwemeWithComment> b;
    public boolean c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.b.get(i).getAwemeType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Set<InterfaceC1323550kRC> set = C1323540kRB.LIZ;
        C1323540kRB.LIZ.clear();
    }

    public C1323500kR7(VideoWrapperFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1323490kR6) {
            C1323490kR6 c1323490kR6 = (C1323490kR6) holder;
            c1323490kR6.f.setVisibility(0);
            IPlayerService iPlayerService = c1323490kR6.d.a;
            if (iPlayerService != null) {
                iPlayerService.stopPlay();
            }
            C1323420kQz c1323420kQz = c1323490kR6.d;
            if (c1323420kQz.LIZ()) {
                c1323420kQz.a.stopSamplePlayProgress();
            }
            Surface surface = c1323490kR6.g.getSurface();
            if (surface != null) {
                surface.release();
            }
            C1323420kQz c1323420kQz2 = c1323490kR6.d;
            if (c1323420kQz2.b == c1323490kR6.g.getSurface()) {
                c1323420kQz2.b = null;
            }
        }
        if (this.c) {
            this.c = false;
            int itemCount = getItemCount();
            int layoutPosition = holder.getLayoutPosition();
            if (itemCount - 1 != layoutPosition) {
                layoutPosition++;
            }
            this.a.setCurrentPosition(layoutPosition);
            RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = this.a.getRecyclerVideoArea().findViewHolderForLayoutPosition(layoutPosition);
            if (viewHolderFindViewHolderForLayoutPosition instanceof C1323490kR6) {
                ((C1323490kR6) viewHolderFindViewHolderForLayoutPosition).i2();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 15) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d449a, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1883250yzw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d44cc, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C1323490kR6(this.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00be  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r5, int r6) {
        /*
            r4 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5 instanceof X.C1323490kR6
            r1 = 0
            java.lang.String r2 = "mAwemeWithComment"
            if (r0 == 0) goto L5d
            java.util.ArrayList<com.ss.android.ugc.aweme.story.api.model.AwemeWithComment> r0 = r4.b
            java.lang.Object r0 = r0.get(r6)
            com.ss.android.ugc.aweme.story.api.model.AwemeWithComment r0 = (com.ss.android.ugc.aweme.story.api.model.AwemeWithComment) r0
            r3 = r5
            X.0kR6 r3 = (X.C1323490kR6) r3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r3.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            r3.c = r0
            X.0kR9 r0 = r3.e
            r0.getClass()
            r3.i = r1
            android.widget.ImageView r2 = r3.h
            r0 = 8
            r2.setVisibility(r0)
            com.ss.android.ugc.aweme.base.ui.AnimatedImageView r0 = r3.f
            r0.setVisibility(r1)
            com.ss.android.ugc.aweme.base.ui.AnimatedImageView r2 = r3.f
            com.ss.android.ugc.aweme.story.api.model.AwemeWithComment r0 = r3.c
            r1 = 0
            if (r0 != 0) goto L42
            java.lang.String r0 = "mStory"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L42:
            com.ss.android.ugc.aweme.story.api.model.LifeStory r0 = r0.getLifeStory()
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getOriginCover()
        L52:
            com.ss.android.ugc.aweme.base.FrescoHelper.LJIIJJI(r1, r2)
            java.util.Set<X.0kRC> r0 = X.C1323540kRB.LIZ
            java.util.Set<X.0kRC> r0 = X.C1323540kRB.LIZ
            r0.add(r5)
        L5c:
            return
        L5d:
            boolean r0 = r5 instanceof X.C1883250yzw
            if (r0 == 0) goto L5c
            java.util.ArrayList<com.ss.android.ugc.aweme.story.api.model.AwemeWithComment> r0 = r4.b
            java.lang.Object r3 = r0.get(r6)
            com.ss.android.ugc.aweme.story.api.model.AwemeWithComment r3 = (com.ss.android.ugc.aweme.story.api.model.AwemeWithComment) r3
            X.0yzw r5 = (X.C1883250yzw) r5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r5.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            com.ss.android.ugc.aweme.story.api.model.LifeStory r0 = r3.getLifeStory()
            com.ss.android.ugc.aweme.feed.model.ImageInfo r0 = r0.getImageInfo()
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.getLabelLarge()
            if (r2 == 0) goto L5c
            java.util.List r0 = r2.getUrlList()
            if (r0 == 0) goto Lbe
            java.util.List r0 = r2.getUrlList()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lbe
            java.util.List r0 = r2.getUrlList()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.get(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = (java.lang.String) r0
        La5:
            android.net.Uri r0 = android.net.Uri.parse(r0)
            boolean r0 = com.ss.android.ugc.aweme.base.FrescoHelper.isDownloaded(r0)
            if (r0 == 0) goto Lc1
            android.view.View r1 = r5.a
            r0 = 2131381684(0x7f0a4db4, float:1.8383692E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.aweme.base.ui.AnimatedImageView r0 = (com.ss.android.ugc.aweme.base.ui.AnimatedImageView) r0
            X.C1883250yzw.h2(r0, r2, r3)
            return
        Lbe:
            java.lang.String r0 = ""
            goto La5
        Lc1:
            X.0kRA r0 = new X.0kRA
            r0.<init>()
            com.ss.android.ugc.aweme.base.FrescoHelper.LJIJ(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1323500kR7.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}

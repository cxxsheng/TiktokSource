package X;

import android.view.View;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.alading.video.ITopicVideoItemDelegate;
import com.ss.android.ugc.aweme.discover.alading.video.SearchVideoItemDelegate;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC872470Y4k extends AbsSearchViewHolder implements InterfaceC872480Y4l {
    public final SearchVideoView h;
    public final SmartImageView i;
    public final InterfaceC872300Y3t j;
    public final C0Y11 k;
    public final InterfaceC872480Y4l l;

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        this.l.LJIIIIZZ();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        this.l.LJIIIZ();
    }

    @Override // X.InterfaceC872480Y4l
    public final InterfaceC871950Y2k LJJJJL() {
        return this.l.LJJJJL();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJJLI() {
        this.l.LJJLI();
    }

    @Override // X.InterfaceC872480Y4l
    public final void LJJLL(InterfaceC871950Y2k interfaceC871950Y2k) {
        this.l.LJJLL(interfaceC871950Y2k);
    }

    @Override // X.InterfaceC872480Y4l
    public final C873350Y7u e() {
        return this.l.e();
    }

    @Override // X.InterfaceC872480Y4l
    public final SearchVideoDataProvider getDataProvider() {
        return this.l.getDataProvider();
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public boolean o2() {
        return true;
    }

    @Override // X.InterfaceC872110Y3a
    public final void onDestroy() {
        this.l.onDestroy();
    }

    public SearchVideoView t2() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final ScrollStateObserver m2() {
        return e();
    }

    @Override // X.InterfaceC872110Y3a
    public void LJLJLLL(long j) {
        this.h.getCore();
    }

    public final void s2(int i) {
        InterfaceC872480Y4l interfaceC872480Y4l = this.l;
        if (interfaceC872480Y4l instanceof SearchVideoItemDelegate) {
            ((SearchVideoItemDelegate) interfaceC872480Y4l).setAdapterPosition(i);
        } else {
            if (!(interfaceC872480Y4l instanceof ITopicVideoItemDelegate)) {
                return;
            }
            ((InterfaceC872490Y4m) interfaceC872480Y4l).setAdapterPosition(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC872470Y4k(View itemView, SearchVideoView mVideoView, SmartImageView mCoverView, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, InterfaceC872480Y4l mSearchVideoItemDelegate) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mVideoView, "mVideoView");
        Intrinsics.checkNotNullParameter(mCoverView, "mCoverView");
        Intrinsics.checkNotNullParameter(mSearchVideoItemDelegate, "mSearchVideoItemDelegate");
        this.h = mVideoView;
        this.i = mCoverView;
        this.j = interfaceC872300Y3t;
        this.k = c0y11;
        this.l = mSearchVideoItemDelegate;
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xua
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC872040Y2t core = this.a.h.getCore();
                if (core != null) {
                    SearchMediaCenter.LIZ.LJIILJJIL(core);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC872040Y2t core = this.a.h.getCore();
                if (core != null) {
                    SearchMediaCenter.LIZ.LJIJ(core);
                }
            }
        });
    }
}

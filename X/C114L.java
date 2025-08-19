package X;

import android.util.LruCache;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.comment.mutual.widget.FoldableLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.114L, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C114L implements InterfaceC194816113r {
    public Long a;
    public final /* synthetic */ C114K b;

    @Override // X.InterfaceC194816113r
    public final void Wn(boolean z) {
    }

    @Override // X.InterfaceC194816113r
    public final CharSequence dR(int i, String bottom) {
        Intrinsics.checkNotNullParameter(bottom, "bottom");
        return "";
    }

    @Override // X.InterfaceC194816113r
    public final void Qh() {
        this.a = Long.valueOf(System.currentTimeMillis());
    }

    @Override // X.InterfaceC194816113r
    public final void onLoadLikeUserLoading() {
        this.a = Long.valueOf(System.currentTimeMillis());
    }

    public C114L(C114K c114k) {
        this.b = c114k;
    }

    @Override // X.InterfaceC194816113r
    public final void cL(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        LIZ(false, true, false);
    }

    @Override // X.InterfaceC194816113r
    public final void d6(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        FoldableLayout foldableLayout = this.b.e;
        if (foldableLayout != null) {
            foldableLayout.c.getClass();
        }
        LIZ(false, true, true);
    }

    public final void LIZ(boolean z, boolean z2, boolean z3) {
        String enterFrom;
        Long l = this.a;
        if (l != null) {
            C114K c114k = this.b;
            long jLongValue = l.longValue();
            this.a = null;
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            VideoCommentPageParam videoCommentPageParam = c114k.o;
            if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
                enterFrom = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean bool = Boolean.TRUE;
            eventMapBuilderNewBuilder.appendParam("is_success", Intrinsics.areEqual(boolValueOf, bool) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_empty", Intrinsics.areEqual(Boolean.valueOf(z2), bool) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_fetch", Intrinsics.areEqual(Boolean.valueOf(z3 ^ true), bool) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("story_comment_panel_digglist", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.comment.mutual.widget.CommentMutualDiggLayout", "com.ss.android.ugc.aweme.interaction.comment.mutual.widget.CommentMutualDiggLayout$likeUsersCallback$1", "logLoadUserLike", "(ZZZ)V", "0");
        }
    }

    @Override // X.InterfaceC194816113r
    public final void Cx(boolean z, boolean z2, CharSequence noDiggOrVcdInfoText, long j) {
        String aid;
        Intrinsics.checkNotNullParameter(noDiggOrVcdInfoText, "noDiggOrVcdInfoText");
        C114K c114k = this.b;
        c114k.LIZIZ();
        Aweme aweme = c114k.n;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C1065490diy.LIZIZ.put(aid, Boolean.FALSE);
        }
        EventBusWrapper.post(new C1043200d91());
        C03A9.LIZ.evictAll();
        this.b.LJ(Long.valueOf(j), null);
        LIZ(true, true, false);
    }

    @Override // X.InterfaceC194816113r
    public final void Sh(CharSequence noDiggOrVcdInfoText, List list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(noDiggOrVcdInfoText, "noDiggOrVcdInfoText");
        C114K c114k = this.b;
        c114k.LIZLLL();
        ((ArrayList) c114k.g.c).addAll(list);
        FoldableLayout foldableLayout = c114k.e;
        if (foldableLayout != null) {
            foldableLayout.c.getClass();
        }
        FoldableLayout foldableLayout2 = c114k.e;
        if (foldableLayout2 != null) {
            foldableLayout2.setHasMore(z);
        }
        FoldableLayout foldableLayout3 = c114k.e;
        if (foldableLayout3 != null) {
            foldableLayout3.c.notifyDataSetChanged();
        }
        LIZ(true, false, true);
    }

    @Override // X.InterfaceC194816113r
    public final void Fp(List<C19445810vl> list, boolean z, boolean z2, CharSequence noDiggOrVcdInfoText, long j) {
        String aid;
        String aid2;
        Intrinsics.checkNotNullParameter(noDiggOrVcdInfoText, "noDiggOrVcdInfoText");
        C114K c114k = this.b;
        c114k.LIZLLL();
        FoldableLayout foldableLayout = c114k.e;
        if (foldableLayout != null) {
            foldableLayout.c.c = true;
        }
        ((ArrayList) c114k.g.c).clear();
        if (list != null) {
            ((ArrayList) c114k.g.c).addAll(list);
        }
        FoldableLayout foldableLayout2 = c114k.e;
        if (foldableLayout2 != null) {
            foldableLayout2.setHasMore(z);
        }
        FoldableLayout foldableLayout3 = c114k.e;
        if (foldableLayout3 != null) {
            foldableLayout3.c.notifyDataSetChanged();
        }
        Aweme aweme = c114k.n;
        if (aweme != null && (aid2 = aweme.getAid()) != null) {
            C1065490diy.LIZIZ.put(aid2, Boolean.TRUE);
        }
        EventBusWrapper.post(new C1043200d91());
        this.b.LJ(Long.valueOf(j), list);
        LruCache<String, C114M> lruCache = C03A9.LIZ;
        lruCache.evictAll();
        if (j >= 0 && ABManager.getInstance().getIntValue(true, "story_24_digg_cache_switch", 31744, 1) == 1) {
            Aweme aweme2 = this.b.n;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            C114M c114m = new C114M();
            c114m.LIZ = list;
            c114m.LIZIZ = z2;
            c114m.LIZJ = noDiggOrVcdInfoText;
            if (aid != null) {
                lruCache.put(C03A9.LIZ(aid), c114m);
            }
        }
        LIZ(true, false, false);
    }
}

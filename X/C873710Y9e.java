package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873710Y9e implements InterfaceC871950Y2k {
    public final SearchVideoDataProvider a;
    public final View b;
    public final CachalotContext c;
    public TopicVideoCardStruct d;
    public Aweme e;
    public ItemMobParam f;
    public a0 g;
    public int h;
    public SearchSlidesPhotosAlbum i;
    public C1660070tBy j;
    public long k;

    @Override // X.InterfaceC871950Y2k
    public final void LIZ() {
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x011f  */
    @Override // X.InterfaceC871950Y2k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C873710Y9e.LIZJ():void");
    }

    public final void LIZLLL(ItemMobParam itemMobParam) {
        this.f = itemMobParam;
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZIZ(C0Y88 param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public C873710Y9e(SearchVideoDataProvider searchVideoDataProvider, SearchVideoView searchVideoView, CachalotContext cachalotContext) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.a = searchVideoDataProvider;
        this.b = searchVideoView;
        this.c = cachalotContext;
        this.h = -1;
        this.k = -1L;
    }
}

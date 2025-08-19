package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.group.impl.business.album.repo.SharedAlbumSyncAdapter$onInit$1;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0LT2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LT2 implements C0LTD, CoroutineScope {
    public final C0LT3 a;

    @Override // X.C0LTD
    public final boolean hasMore() {
        return this.a.hasMore();
    }

    @Override // X.C0LTD
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // X.C0LTD
    public final void loadMore() {
        this.a.loadMore();
    }

    @Override // X.C0LTD
    public final void onDestroy() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    }

    @Override // X.C0LTD
    public final List<Aweme> getAwemeList() {
        List<C556930Lm4> listWc = this.a.wc();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listWc, 10));
        for (C556930Lm4 c556930Lm4 : listWc) {
            Aweme aweme = new Aweme();
            aweme.setAwemeType(6002);
            aweme.setAid(String.valueOf(c556930Lm4.LJ()));
            aweme.setGroupId(String.valueOf(c556930Lm4.LJ()));
            aweme.putOtherParams("KEY_SHARED_ALBUM_MEDIA", c556930Lm4);
            arrayList.add(aweme);
        }
        return arrayList;
    }

    public C0LT2(C0LT3 repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = repository;
    }

    @Override // X.C0LTD
    public final void LIZ(C0LTC view) {
        Intrinsics.checkNotNullParameter(view, "view");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new SharedAlbumSyncAdapter$onInit$1(this, view, null), 3, null);
    }
}

package X;

import android.database.DataSetObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690620tzF extends DataSetObserver implements InterfaceC1690520tz5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public AbstractFeedAdapter LIZLLL;
    public List<? extends Aweme> LJ;

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        List<? extends Aweme> listEmptyList;
        List<Aweme> items;
        super.onChanged();
        AbstractFeedAdapter abstractFeedAdapter = this.LIZLLL;
        if (abstractFeedAdapter == null || (items = abstractFeedAdapter.getItems()) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(items)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJ = listEmptyList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PMOperate_");
        sb.append(this.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("adapter on changed ,addMedias ,sceneId = ");
        sb2.append(this.LIZIZ);
        sb2.append(",subTag = ");
        sb2.append(this.LIZJ);
        sb2.append(",awemeList size = ");
        sb2.append(this.LJ.size());
        C20101313eC.LIZ(strRelease, StringBuilderCache.release(sb2));
        C13S7.LIZ(this.LIZIZ, this.LIZJ, this.LJ, true, true);
    }

    @Override // X.InterfaceC1690520tz5
    public final void LIZJ(AbstractFeedAdapter abstractFeedAdapter) {
        if (Intrinsics.areEqual(this.LIZLLL, abstractFeedAdapter)) {
            return;
        }
        AbstractFeedAdapter abstractFeedAdapter2 = this.LIZLLL;
        if (abstractFeedAdapter2 != null) {
            abstractFeedAdapter2.w.unregisterObserver(this);
        }
        this.LIZLLL = abstractFeedAdapter;
        if (abstractFeedAdapter != null) {
            abstractFeedAdapter.w.registerObserver(this);
        }
    }

    public C1690620tzF(String sceneId, String subtag) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(subtag, "subtag");
        this.LIZ = "DispaterV2";
        this.LIZIZ = sceneId;
        this.LIZJ = subtag;
        this.LJ = CollectionsKt__CollectionsKt.emptyList();
    }
}

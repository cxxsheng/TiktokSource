package X;

import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.desc.component.ParagraphTextPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xkl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861880Xkl implements InterfaceC864540Xp3<SearchCardParams, C865660Xqr> {
    public final Integer LIZ;
    public final C861850Xki LIZIZ = new AbstractC861810Xke<SearchCardParams>() { // from class: X.0Xki
        @Override // X.AbstractC861890Xkm
        public final Aweme LIZIZ(Object obj) {
            SearchCardParams sourceModel = (SearchCardParams) obj;
            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
            this.LIZ.getClass();
            return sourceModel.f8617m;
        }

        @Override // X.AbstractC861890Xkm
        public final SearchCardParams LJI(Object obj) {
            SearchCardParams sourceModel = (SearchCardParams) obj;
            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
            this.LIZ.getClass();
            return sourceModel;
        }
    };
    public final C861870Xkk LIZJ = new AbstractC861800Xkd<SearchCardParams>() { // from class: X.0Xkk
        @Override // X.AbstractC861890Xkm
        public final Aweme LIZIZ(Object obj) {
            SearchCardParams sourceModel = (SearchCardParams) obj;
            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
            this.LIZ.getClass();
            return sourceModel.f8617m;
        }

        @Override // X.AbstractC861890Xkm
        public final SearchCardParams LJI(Object obj) {
            SearchCardParams sourceModel = (SearchCardParams) obj;
            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
            this.LIZ.getClass();
            return sourceModel;
        }
    };
    public final C861860Xkj LIZLLL = new AbstractC861830Xkg<SearchCardParams>() { // from class: X.0Xkj
        @Override // X.AbstractC861890Xkm
        public final Aweme LIZIZ(Object obj) {
            SearchCardParams sourceModel = (SearchCardParams) obj;
            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
            this.LIZ.getClass();
            return sourceModel.f8617m;
        }

        @Override // X.AbstractC861890Xkm
        public final SearchCardParams LJI(Object obj) {
            SearchCardParams sourceModel = (SearchCardParams) obj;
            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
            this.LIZ.getClass();
            return sourceModel;
        }
    };
    public final C861910Xko LJ = new AbstractC861840Xkh<SearchCardParams>() { // from class: X.0Xko
        @Override // X.AbstractC861890Xkm
        public final Aweme LIZIZ(Object obj) {
            SearchCardParams sourceModel = (SearchCardParams) obj;
            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
            this.LIZ.getClass();
            return sourceModel.f8617m;
        }

        @Override // X.AbstractC861890Xkm
        public final SearchCardParams LJI(Object obj) {
            SearchCardParams sourceModel = (SearchCardParams) obj;
            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
            this.LIZ.getClass();
            return sourceModel;
        }
    };
    public final C861900Xkn LJFF = new AbstractC861820Xkf<SearchCardParams>() { // from class: X.0Xkn
        @Override // X.AbstractC861890Xkm
        public final Aweme LIZIZ(Object obj) {
            SearchCardParams sourceModel = (SearchCardParams) obj;
            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
            this.LIZ.getClass();
            return sourceModel.f8617m;
        }

        @Override // X.AbstractC861890Xkm
        public final SearchCardParams LJI(Object obj) {
            SearchCardParams sourceModel = (SearchCardParams) obj;
            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
            this.LIZ.getClass();
            return sourceModel;
        }
    };

    @Override // X.InterfaceC864530Xp2
    public final C864590Xp8 LIZIZ(Object sourceModel) {
        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
        return new ParagraphTextPresenter(this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Xki] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Xkk] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Xkj] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Xko] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Xkn] */
    public C861880Xkl(Integer num) {
        this.LIZ = num;
    }

    @Override // X.InterfaceC864560Xp5
    public final Object LIZ(Object obj) {
        AbstractC861890Xkm abstractC861890Xkm;
        Aweme aweme;
        VideoAbstract videoAbstract;
        Integer position;
        SearchCardParams sourceModel = (SearchCardParams) obj;
        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
        Aweme aweme2 = sourceModel.f8617m;
        if (aweme2 != null && ShortAnswerDescHelper.LIZLLL(aweme2) != null) {
            abstractC861890Xkm = this.LJFF;
        } else if (!C0W41.LIZ(sourceModel.f8617m) || ((aweme = sourceModel.f8617m) != null && (videoAbstract = aweme.videoAbstract) != null && (position = videoAbstract.getPosition()) != null && position.intValue() == 2)) {
            if (C870840XzD.LIZ(sourceModel.f8617m)) {
                abstractC861890Xkm = this.LIZLLL;
            } else if (C860300XiD.LIZ(sourceModel.f8617m)) {
                abstractC861890Xkm = this.LJ;
            } else {
                abstractC861890Xkm = this.LIZIZ;
            }
        } else {
            abstractC861890Xkm = this.LIZJ;
        }
        return abstractC861890Xkm.LJII(abstractC861890Xkm.LJI(sourceModel), abstractC861890Xkm.LIZIZ(sourceModel));
    }
}

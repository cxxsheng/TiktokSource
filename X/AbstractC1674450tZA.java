package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.mix.model.MixList;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0tZA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1674450tZA extends StoryFeedRepository {
    public final int LJFF;
    public final CompositeDisposable LJI;
    public final PublishSubject<Pair<String, Integer>> LJII;
    public final PublishSubject<Integer> LJIIIIZZ;
    public int LJIIIZ;
    public Aweme[] LJIIJ;
    public final MixDetailApi LJIIJJI;
    public final String LJIIL;
    public final int LJIILIIL;

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final void LIZIZ(String str) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final int LJFF(int i, int i2) {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public void LJII(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final int LJ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1658610t9c
    public final int getTotalCount() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final List<Aweme> LIZLLL() {
        return ArraysKt___ArraysKt.toList(this.LJIIJ);
    }

    @Override // X.InterfaceC1658610t9c
    public void onClear() {
        this.LJI.clear();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Observable<Pair<String, Integer>> LJIIJJI() {
        Observable<Pair<String, Integer>> observableSubscribeOn = this.LJII.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public final void LJIILIIL(Aweme[] awemeArr) {
        Intrinsics.checkNotNullParameter(awemeArr, "<set-?>");
        this.LJIIJ = awemeArr;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Aweme LJI(int i) {
        return (Aweme) ArraysKt___ArraysKt.getOrNull(this.LJIIJ, i);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final boolean LIZ(int i) {
        String aid;
        Aweme aweme = (Aweme) ArraysKt___ArraysKt.getOrNull(this.LJIIJ, i);
        if (aweme == null || (aid = aweme.getAid()) == null || !StringsKt__StringsJVMKt.startsWith$default(aid, "fake_", false, 2, null)) {
            return false;
        }
        List mutableList = ArraysKt___ArraysKt.toMutableList(this.LJIIJ);
        mutableList.remove(i);
        ArraysKt___ArraysJvmKt.fill$default(this.LJIIJ, (Object) null, 0, 0, 6, (Object) null);
        Aweme[] awemeArr = (Aweme[]) mutableList.toArray(new Aweme[0]);
        this.LJIIIZ = awemeArr.length;
        this.LJIIJ = awemeArr;
        return true;
    }

    public final void LJIILJJIL(MixList mixList) {
        List<Aweme> list;
        String imprId;
        if (mixList != null && (list = mixList.awemeList) != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj;
                if (!TextUtils.equals(aweme.getAid(), this.LJIIL)) {
                    if (TextUtils.isEmpty(aweme.getRequestId())) {
                        LogPbBean logPbBean = mixList.logPb;
                        if (logPbBean != null) {
                            imprId = logPbBean.getImprId();
                        } else {
                            imprId = null;
                        }
                        aweme.setRequestId(imprId);
                    }
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aweme.getAid());
                    sb.append(this.LJFF);
                    iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), aweme.getRequestId());
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1674450tZA(Aweme aweme, int i) {
        int total;
        StoryGroupStruct storyGroup;
        int offset;
        int offset2;
        StoryGroupStruct storyGroup2;
        List<StoryStruct> storyList;
        StoryGroupStruct storyGroup3;
        StoryGroupStruct storyGroup4;
        StoryGroupStruct storyGroup5;
        super("", aweme, 0);
        String recommendAwemeId = "";
        int i2 = 0;
        this.LJFF = i;
        this.LJI = new CompositeDisposable();
        PublishSubject<Pair<String, Integer>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJII = publishSubjectCreate;
        PublishSubject<Integer> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIIIIZZ = publishSubjectCreate2;
        if (aweme != null && (storyGroup5 = aweme.getStoryGroup()) != null) {
            total = storyGroup5.getTotal();
        } else {
            total = 0;
        }
        this.LJIIIZ = total;
        Aweme[] awemeArr = new Aweme[total];
        int i3 = 0;
        while (true) {
            if (i3 >= total) {
                break;
            }
            awemeArr[i3] = null;
            i3++;
        }
        this.LJIIJ = awemeArr;
        MixDetailApi.LIZ.getClass();
        this.LJIIJJI = MixDetailApi.Companion.LIZ();
        if (aweme != null) {
            storyGroup = aweme.getStoryGroup();
        } else {
            storyGroup = null;
        }
        if (storyGroup instanceof MixGroupStruct) {
            StoryGroupStruct storyGroup6 = aweme != null ? aweme.getStoryGroup() : null;
            Intrinsics.checkNotNull(storyGroup6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct");
            recommendAwemeId = ((MixGroupStruct) storyGroup6).getRecommendAwemeId();
        }
        this.LJIIL = recommendAwemeId;
        if (aweme != null && (storyGroup4 = aweme.getStoryGroup()) != null) {
            offset = storyGroup4.getOffset();
        } else {
            offset = 0;
        }
        this.LJIILIIL = offset;
        Aweme aweme2 = this.LIZ;
        if (aweme2 != null && (storyGroup3 = aweme2.getStoryGroup()) != null) {
            offset2 = storyGroup3.getOffset();
        } else {
            offset2 = 0;
        }
        Aweme aweme3 = this.LIZ;
        if (aweme3 != null && (storyGroup2 = aweme3.getStoryGroup()) != null && (storyList = storyGroup2.getStoryList()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(storyList, 10));
            Iterator<T> it = storyList.iterator();
            while (it.hasNext()) {
                arrayList.add(((StoryStruct) it.next()).getStory());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int i5 = i2 + offset2;
                if (i5 < this.LJIIIZ) {
                    this.LJIIJ[i5] = next;
                }
                i2 = i4;
            }
        }
    }
}

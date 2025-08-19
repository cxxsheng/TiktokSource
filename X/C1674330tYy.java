package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.pinch.independency.experiment.PinchPodcastRecommendPerFetchNumSettings;
import com.ss.android.ugc.aweme.pinch.independency.presenter.PinchRelatedModel$handleData$2$1$1;
import com.ss.android.ugc.aweme.pinch.independency.presenter.PinchRelatedModel$loadMore$1;
import com.ss.android.ugc.aweme.pinch.independency.presenter.PinchRelatedModel$refresh$1;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0tYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674330tYy extends AbstractC1023460cdB<Aweme, FeedItemList> {
    public final Fragment a;
    public final String b;
    public final int c;
    public final InterfaceC2386409Gp<C202515145u, FeedItemList> d;
    public boolean e;
    public boolean f;

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList != null) {
            return feedItemList.getItems();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        FeedItemList feedItemList = (FeedItemList) this.mData;
        boolean z = false;
        if (feedItemList != null && feedItemList.getHasMore() == 0) {
            z = true;
        }
        return !z;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2 && (params[1] instanceof Aweme)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.f) {
            return;
        }
        Object obj = params[1];
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
            this.f = true;
            if (this.e) {
                this.e = false;
                LifecycleOwner viewLifecycleOwner = this.a.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PinchRelatedModel$refresh$1(this, aweme, null), 2, null);
                return;
            }
            LifecycleOwner viewLifecycleOwner2 = this.a.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PinchRelatedModel$loadMore$1(this, null), 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<Aweme> items;
        String imprId;
        ?? r10 = (FeedItemList) obj;
        if (r10 != 0) {
            this.f = false;
            if (!CollectionUtils.isEmpty(r10.getItems())) {
                List<Aweme> items2 = r10.getItems();
                if (items2 != null) {
                    int i = 0;
                    for (Object obj2 : items2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Aweme aweme = (Aweme) obj2;
                        if (aweme != null) {
                            LogPbBean logPb = r10.getLogPb();
                            if (logPb != null && (imprId = logPb.getImprId()) != null) {
                                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(aweme.getAid());
                                sb.append(this.c);
                                iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), imprId);
                                aweme.setRequestId(imprId);
                                C1972707hK.LIZ.LJII(r10.getLogPb(), imprId);
                            }
                            Aweme awemeHandleInfiniteMixData = FamiliarFeedService.INSTANCE.getFeedMixService().handleInfiniteMixData(this.a, this.b, AwemeService.LJIJI().LLIIIZ(aweme), false);
                            if (awemeHandleInfiniteMixData != null && (items = r10.getItems()) != null) {
                                items.set(i, awemeHandleInfiniteMixData);
                            }
                        }
                        i = i2;
                    }
                }
                int i3 = this.mListQueryType;
                if (i3 != 1) {
                    if (i3 == 4) {
                        List<Aweme> items3 = r10.getItems();
                        if (items3 != null) {
                            if (CollectionUtils.isEmpty(((FeedItemList) this.mData).getItems())) {
                                ((FeedItemList) this.mData).setItems(items3);
                            } else {
                                List<Aweme> items4 = ((FeedItemList) this.mData).getItems();
                                if (items4 != null) {
                                    C410200Fvz.LIZ(items4, items3, (PinchRelatedModel$handleData$2$1$1) new Function2<Aweme, Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.pinch.independency.presenter.PinchRelatedModel$handleData$2$1$1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme2, Aweme aweme3) {
                                            String aid;
                                            Aweme aweme4 = aweme2;
                                            Aweme aweme5 = aweme3;
                                            String aid2 = null;
                                            if (aweme4 != null) {
                                                aid = aweme4.getAid();
                                            } else {
                                                aid = null;
                                            }
                                            if (aweme5 != null) {
                                                aid2 = aweme5.getAid();
                                            }
                                            return Boolean.valueOf(TextUtils.equals(aid, aid2));
                                        }
                                    });
                                }
                            }
                        }
                        ((FeedItemList) this.mData).setHasMore(r10.getHasMore() & ((FeedItemList) this.mData).getHasMore());
                        return;
                    }
                    return;
                }
                this.mData = r10;
                return;
            }
            if (this.mData == 0) {
                this.mData = new FeedItemList();
            }
            ((FeedItemList) this.mData).setHasMore(r10.getHasMore());
        }
    }

    public C1674330tYy(int i, Fragment fragment, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = str;
        this.c = i;
        this.d = IRelatedVideoService.Companion.get().LJIILLIIL(((Number) PinchPodcastRecommendPerFetchNumSettings.LIZ.getValue()).intValue());
        this.e = true;
    }
}

package X;

import Y.AConsumerS120S0100000_33;
import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.mix.api.RecommendCompilationApi;
import com.ss.android.ugc.aweme.mix.api.RecommendMixList;
import com.ss.android.ugc.aweme.pinch.independency.experiment.PinchPodcastRecommendCountSettings;
import com.ss.android.ugc.aweme.pinch.independency.experiment.PinchPodcastRecommendPerFetchNumSettings;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tgk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679150tgk extends AbstractC1023460cdB<Aweme, RecommendMixList> {
    public final Fragment a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public Disposable g;
    public long h;
    public String i;
    public Integer j;
    public Integer k;
    public boolean l;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        RecommendMixList recommendMixList = (RecommendMixList) this.mData;
        if (recommendMixList != null) {
            return recommendMixList.getAwemeList();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        int size;
        List<Aweme> awemeList;
        RecommendMixList recommendMixList = (RecommendMixList) this.mData;
        if (recommendMixList != null && recommendMixList.getHasMore() == 0) {
            return false;
        }
        RecommendMixList recommendMixList2 = (RecommendMixList) this.mData;
        if (recommendMixList2 != null && (awemeList = recommendMixList2.getAwemeList()) != null) {
            size = awemeList.size();
        } else {
            size = 0;
        }
        if (size < this.d) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length >= 3) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Integer num;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[0];
        Integer num2 = null;
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        this.k = num;
        Object obj2 = params[1];
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        this.i = str;
        Object obj3 = params[2];
        if (obj3 instanceof Integer) {
            num2 = (Integer) obj3;
        }
        this.j = num2;
        this.h = 0L;
        LJIIJJI(0L, num2, str);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Integer num;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.l) {
            return;
        }
        Object obj = params[0];
        Integer num2 = null;
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        this.k = num;
        Object obj2 = params[1];
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        this.i = str;
        Integer num3 = this.j;
        if (num3 == null || num3.intValue() != 1) {
            Object obj3 = params[2];
            if (obj3 instanceof Integer) {
                num2 = (Integer) obj3;
            }
            this.j = num2;
        }
        LJIIJJI(this.h, this.j, this.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.ss.android.ugc.aweme.mix.api.RecommendMixList] */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, com.ss.android.ugc.aweme.mix.api.RecommendMixList] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<Aweme> awemeList;
        Integer num;
        Integer num2;
        List<Aweme> awemeList2;
        String imprId;
        ?? r12 = (RecommendMixList) obj;
        if (r12 != 0) {
            this.l = false;
            if (!CollectionUtils.isEmpty(r12.getAwemeList())) {
                List<Aweme> awemeList3 = r12.getAwemeList();
                if (awemeList3 != null) {
                    int i = 0;
                    for (Object obj2 : awemeList3) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Aweme aweme = (Aweme) obj2;
                        if (aweme != null) {
                            LogPbBean logPb = r12.getLogPb();
                            if (logPb != null && (imprId = logPb.getImprId()) != null) {
                                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(aweme.getAid());
                                sb.append(this.c);
                                iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), imprId);
                                aweme.setRequestId(imprId);
                                C1972707hK.LIZ.LJII(r12.getLogPb(), imprId);
                            }
                            Aweme awemeHandleInfiniteMixData = FamiliarFeedService.INSTANCE.getFeedMixService().handleInfiniteMixData(this.a, this.b, AwemeService.LJIJI().LLIIIZ(aweme), false);
                            if (awemeHandleInfiniteMixData != null && (awemeList2 = r12.getAwemeList()) != null) {
                                awemeList2.set(i, awemeHandleInfiniteMixData);
                            }
                        }
                        i = i2;
                    }
                }
                int i3 = this.mListQueryType;
                if (i3 != 1) {
                    if (i3 == 4) {
                        this.h = r12.getCursor();
                        List<Aweme> awemeList4 = r12.getAwemeList();
                        if (awemeList4 != null) {
                            if (CollectionUtils.isEmpty(((RecommendMixList) this.mData).getAwemeList())) {
                                ((RecommendMixList) this.mData).setAwemeList(awemeList4);
                            } else {
                                List<Aweme> awemeList5 = ((RecommendMixList) this.mData).getAwemeList();
                                if (awemeList5 != null) {
                                    int size = this.d - awemeList5.size();
                                    if (size < awemeList4.size()) {
                                        awemeList4 = awemeList4.subList(0, size);
                                    }
                                    C410200Fvz.LIZ(awemeList5, awemeList4, AFLambdaS417S0000000_4.get$arr$(101));
                                }
                            }
                        }
                        ((RecommendMixList) this.mData).setCursor(r12.getCursor());
                        ((RecommendMixList) this.mData).setHasMore(r12.getHasMore() & ((RecommendMixList) this.mData).getHasMore());
                        return;
                    }
                    return;
                }
                this.mData = r12;
                return;
            }
            RecommendMixList recommendMixList = (RecommendMixList) this.mData;
            if (recommendMixList != null && (awemeList = recommendMixList.getAwemeList()) != null && awemeList.size() == 1 && (num = this.k) != null && num.intValue() == 4 && ((num2 = this.j) == null || num2.intValue() != 1)) {
                loadMoreList(4, this.i, 1);
                return;
            }
            if (this.mData == 0) {
                this.mData = new RecommendMixList();
            }
            ((RecommendMixList) this.mData).setCursor(r12.getCursor());
            ((RecommendMixList) this.mData).setHasMore(r12.getHasMore());
        }
    }

    public C1679150tgk(int i, Fragment fragment, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = str;
        this.c = i;
        this.d = ((Number) PinchPodcastRecommendCountSettings.LIZ.getValue()).intValue() + 1;
        this.e = ((Number) PinchPodcastRecommendPerFetchNumSettings.LIZ.getValue()).intValue();
        this.f = 3;
        this.k = 1;
    }

    public final void LJIIJJI(long j, Integer num, String str) {
        int i;
        String str2 = str;
        this.l = true;
        if (j == 0) {
            i = this.f;
        } else {
            i = this.e;
        }
        RecommendCompilationApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(RecommendCompilationApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        RecommendCompilationApi recommendCompilationApi = (RecommendCompilationApi) objCreate;
        if (str2 == null) {
            str2 = "";
        }
        Disposable disposableSubscribe = recommendCompilationApi.getRecommendCompilation(str2, j, i, "", num, "", "", 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 531), 70)).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 532), 70), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 533), 70));
        if (disposableSubscribe != null) {
            this.g = disposableSubscribe;
        }
    }
}

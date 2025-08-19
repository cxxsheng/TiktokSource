package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.movie.api.MovieDetailAPi;
import com.ss.android.ugc.aweme.movie.model.MvDetailListModel;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2A, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G2A extends AbstractC1023460cdB<Aweme, MvDetailListModel> {
    public final Integer a;
    public int b;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    public C0G2A() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((MvDetailListModel) t2).getAwemeList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        T t2 = this.mData;
        if (t2 != 0) {
            if (Intrinsics.areEqual(((MvDetailListModel) t2).getHasMore(), Boolean.FALSE) && CollectionUtils.isEmpty(getItems())) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        Boolean hasMore;
        T t2 = this.mData;
        if (t2 == 0 || (hasMore = ((MvDetailListModel) t2).getHasMore()) == null || !hasMore.booleanValue()) {
            return false;
        }
        return true;
    }

    public C0G2A(Integer num) {
        this.a = num;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        Aweme deleteItem = aweme;
        Intrinsics.checkNotNullParameter(deleteItem, "deleteItem");
        return C21629519e6.LIZIZ(getItems(), deleteItem, this.mNotifyListeners);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.movie.model.MvDetailListModel] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        if (this.mData == 0) {
            this.mData = new MvDetailListModel();
        }
        ((MvDetailListModel) this.mData).setHasMore(Boolean.TRUE);
        ((MvDetailListModel) this.mData).setAwemeList((ArrayList) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        long cursor;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        if (isDataEmpty()) {
            cursor = 0;
        } else {
            cursor = ((MvDetailListModel) this.mData).getCursor();
        }
        Object obj2 = params[2];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj2).intValue();
        Object orNull = ArraysKt___ArraysKt.getOrNull(params, 4);
        if (orNull == null) {
            orNull = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) orNull).booleanValue();
        long jLJJLIIIJLLLLLLLZ = ((MvDetailListModel) this.mData).LJJLIIIJLLLLLLLZ();
        Object orNull2 = ArraysKt___ArraysKt.getOrNull(params, 5);
        if (orNull2 == null) {
            orNull2 = 0L;
        }
        LJIIJJI(cursor, zBooleanValue, jLJJLIIIJLLLLLLLZ, ((Long) orNull2).longValue(), str, iIntValue);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = params[2];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj2).intValue();
        Object orNull = ArraysKt___ArraysKt.getOrNull(params, 4);
        if (orNull == null) {
            orNull = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) orNull).booleanValue();
        Object orNull2 = ArraysKt___ArraysKt.getOrNull(params, 5);
        if (orNull2 == null) {
            orNull2 = 0L;
        }
        LJIIJJI(0L, zBooleanValue, 0L, ((Long) orNull2).longValue(), str, iIntValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.ss.android.ugc.aweme.movie.model.MvDetailListModel, java.lang.Object] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        int size;
        ArrayList<Aweme> awemeList;
        Aweme aweme;
        Aweme aweme2;
        int size2;
        ?? r8 = (MvDetailListModel) obj;
        if (r8 == 0 || (CollectionUtils.isEmpty(r8.getAwemeList()) && Intrinsics.areEqual(r8.getHasMore(), Boolean.FALSE))) {
            z = true;
        } else {
            z = false;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            Intrinsics.checkNotNull(r8);
            ArrayList<Aweme> awemeList2 = r8.getAwemeList();
            if (awemeList2 != null) {
                size = awemeList2.size();
            } else {
                size = 0;
            }
            ArrayList<Aweme> arrayListLJJLIIIJLJLI = r8.LJJLIIIJLJLI();
            if (arrayListLJJLIIIJLJLI != null && (size2 = arrayListLJJLIIIJLJLI.size()) > 0) {
                ArrayList<Aweme> awemeList3 = r8.getAwemeList();
                if (awemeList3 != null) {
                    ArrayList<Aweme> arrayListLJJLIIIJLJLI2 = r8.LJJLIIIJLJLI();
                    Intrinsics.checkNotNull(arrayListLJJLIIIJLJLI2);
                    awemeList3.addAll(arrayListLJJLIIIJLJLI2);
                }
                size += size2;
            }
            for (int i = 0; i < size; i++) {
                ArrayList<Aweme> awemeList4 = r8.getAwemeList();
                if (awemeList4 != null) {
                    aweme = awemeList4.get(i);
                } else {
                    aweme = null;
                }
                Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                if (awemeLLIIIZ != null) {
                    ArrayList<Aweme> awemeList5 = r8.getAwemeList();
                    if (awemeList5 != null && (aweme2 = awemeList5.get(i)) != null) {
                        awemeLLIIIZ.setIsTop(aweme2.getIsTop());
                    }
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(awemeLLIIIZ.getAid());
                    sb.append(this.b + 11000);
                    iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), r8.getRid());
                    ArrayList<Aweme> awemeList6 = r8.getAwemeList();
                    if (awemeList6 != null) {
                        awemeList6.set(i, awemeLLIIIZ);
                    }
                    if (r8.getLogPb() != null) {
                        C1972707hK.LIZ.LJII(r8.getLogPb(), r8.getRid());
                    }
                }
            }
            int i2 = this.mListQueryType;
            if (i2 != 1) {
                if (i2 == 4) {
                    ArrayList<Aweme> awemeList7 = r8.getAwemeList();
                    if (awemeList7 != null && (awemeList = ((MvDetailListModel) this.mData).getAwemeList()) != null) {
                        awemeList.addAll(awemeList7);
                    }
                    ((MvDetailListModel) this.mData).setCursor(r8.getCursor());
                    MvDetailListModel mvDetailListModel = (MvDetailListModel) this.mData;
                    Boolean hasMore = r8.getHasMore();
                    if (hasMore == null) {
                        hasMore = Boolean.FALSE;
                    }
                    mvDetailListModel.setHasMore(hasMore);
                    ((MvDetailListModel) this.mData).LJJLIIJ(r8.LJJLIIIJLLLLLLLZ());
                    return;
                }
                return;
            }
            this.mData = r8;
            r8.LJJLIIJ(r8.LJJLIIIJLLLLLLLZ());
            return;
        }
        T t2 = this.mData;
        if (t2 != 0) {
            ((MvDetailListModel) t2).setHasMore(Boolean.FALSE);
        }
    }

    public final void LJIIJJI(final long j, final boolean z, final long j2, final long j3, final String str, int i) {
        this.b = i;
        if (C10W6.LJIIIZ()) {
            return;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: X.0G2B
            @Override // java.util.concurrent.Callable
            public final Object call() throws ExecutionException, InterruptedException {
                int iIntValue;
                String str2 = MovieDetailAPi.LIZ;
                String mvId = str;
                Integer num = this.a;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                long j4 = j;
                boolean z2 = z;
                long j5 = j2;
                long j6 = j3;
                Intrinsics.checkNotNullParameter(mvId, "mvId");
                MvDetailListModel mvDetailListModel = ((MovieDetailAPi.MvDetail) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(MovieDetailAPi.LIZ, null).create(MovieDetailAPi.MvDetail.class)).getMvDetailList(mvId, iIntValue, j4, z2, j5, j6, AppContextManager.INSTANCE.getBussinessVersionName()).get();
                Intrinsics.checkNotNull(mvDetailListModel);
                return mvDetailListModel;
            }
        }, 0);
    }
}

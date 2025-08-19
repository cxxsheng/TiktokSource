package X;

import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.recent.OftenWatchListApi;
import com.ss.android.ugc.aweme.following.recent.OftenWatchUserAwemeResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414680G7r extends C0Z3G<Aweme, OftenWatchUserAwemeResponse> implements C0LMX {
    public int a;
    public int b;
    public final List<String> c;

    @Override // X.C0Z3G
    public final boolean LJIILIIL() {
        if (this.a >= 0) {
            return true;
        }
        return false;
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        return getItems();
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        if (this.b < this.c.size()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<C414640G7n> awemeList;
        OftenWatchUserAwemeResponse oftenWatchUserAwemeResponse = (OftenWatchUserAwemeResponse) this.mData;
        if (oftenWatchUserAwemeResponse != null && (awemeList = oftenWatchUserAwemeResponse.getAwemeList()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = awemeList.iterator();
            while (it.hasNext()) {
                Aweme awemeLIZ = ((C414640G7n) it.next()).LIZ();
                if (awemeLIZ != null) {
                    arrayList.add(awemeLIZ);
                }
            }
            List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                return mutableList;
            }
        }
        return new ArrayList();
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = this.a;
        if (i < 0) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("loadLatestList with invalid params"));
        } else {
            LJIIZILJ(2, this.c.get(i));
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.b >= this.c.size()) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("loadMoreList with invalid params"));
        } else {
            LJIIZILJ(4, this.c.get(this.b));
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int size = this.b;
        if (size < 0) {
            size = 0;
        }
        if (size >= this.c.size()) {
            size = this.c.size() - 1;
        }
        LJIIZILJ(1, this.c.get(size));
    }

    public C414680G7r(List<String> uidList, int i) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        this.a = i - 1;
        this.b = i;
        this.c = uidList;
    }

    public final void LJIIZILJ(final int i, final String str) {
        User userLIZ = C414630G7m.LIZ(str);
        if (userLIZ == null) {
            return;
        }
        OftenWatchListApi.LIZ.getClass();
        if (C414690G7s.LIZIZ == null) {
            C414690G7s.LIZIZ = (OftenWatchListApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(OftenWatchListApi.class);
        }
        OftenWatchListApi oftenWatchListApi = C414690G7s.LIZIZ;
        Intrinsics.checkNotNull(oftenWatchListApi);
        oftenWatchListApi.getOftenWatchUserItems(1, str, userLIZ.getSecUid()).continueWith(new Continuation() { // from class: X.0G7q
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.following.recent.OftenWatchUserAwemeResponse] */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                List<C414640G7n> awemeList;
                OftenWatchUserAwemeResponse oftenWatchUserAwemeResponse;
                List<C414640G7n> awemeList2;
                User userLIZ2;
                if (task.isFaulted()) {
                    C414680G7r c414680G7r = this.a;
                    c414680G7r.mIsLoading = false;
                    List<InterfaceC410620Fwf> list = c414680G7r.mNotifyListeners;
                    if (list != null) {
                        Iterator<InterfaceC410620Fwf> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onFailed(task.getError());
                        }
                    }
                } else {
                    C414680G7r c414680G7r2 = this.a;
                    c414680G7r2.mIsLoading = false;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    ?? r4 = (OftenWatchUserAwemeResponse) result;
                    int i2 = i;
                    String uid = str;
                    List<C414640G7n> awemeList3 = r4.getAwemeList();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(awemeList3, 10));
                    Iterator<T> it2 = awemeList3.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((C414640G7n) it2.next()).LIZ());
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        AwemeService.LJIJI().LLIIIZ((Aweme) it3.next());
                    }
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    if (!TextUtils.isEmpty(r4.getTitle())) {
                        C414630G7m.LIZIZ = r4.getTitle();
                    }
                    C414630G7m.LIZLLL.put(uid, Integer.valueOf(r4.getUnreadCount()));
                    C414630G7m.LIZJ.put(uid, CollectionsKt___CollectionsKt.toList(r4.getAwemeList()));
                    if (i2 == 2) {
                        c414680G7r2.a--;
                    } else {
                        c414680G7r2.b++;
                    }
                    if (r4.getAwemeList().isEmpty() && (userLIZ2 = C414630G7m.LIZ(uid)) != null) {
                        List<C414640G7n> awemeList4 = r4.getAwemeList();
                        Aweme aweme = new Aweme();
                        aweme.setAwemeType(5000);
                        aweme.setAid(uid);
                        aweme.setDesc(r4.LJJLIIIJLJLI());
                        aweme.setAuthor(userLIZ2);
                        awemeList4.add(new C414640G7n(aweme, false));
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 4 && (oftenWatchUserAwemeResponse = (OftenWatchUserAwemeResponse) c414680G7r2.mData) != null && (awemeList2 = oftenWatchUserAwemeResponse.getAwemeList()) != null) {
                                awemeList2.addAll(r4.getAwemeList());
                            }
                        } else {
                            OftenWatchUserAwemeResponse oftenWatchUserAwemeResponse2 = (OftenWatchUserAwemeResponse) c414680G7r2.mData;
                            if (oftenWatchUserAwemeResponse2 != null && (awemeList = oftenWatchUserAwemeResponse2.getAwemeList()) != null) {
                                awemeList.addAll(0, r4.getAwemeList());
                            }
                        }
                    } else {
                        c414680G7r2.mData = r4;
                    }
                    List<InterfaceC410620Fwf> list2 = this.a.mNotifyListeners;
                    if (list2 != null) {
                        Iterator<InterfaceC410620Fwf> it4 = list2.iterator();
                        while (it4.hasNext()) {
                            it4.next().onSuccess();
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}

package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import com.ss.android.ugc.aweme.teen.profile.awemelist.favorite.TeenFavoriteListResponse;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jxL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305040jxL extends AbstractC1304410jwK {
    public int A;
    public int B;
    public boolean C;
    public final MutableLiveData<String> z = new MutableLiveData<>();

    @Override // X.AbstractC1304410jwK
    public final void Zk1() {
        TeenProfileApi.LIZ.getClass();
        TeenProfileApi.Companion.LIZ().getFavoriteList(this.x, "", this.u.getValue(), 10, this.A, this.B, "1,2").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TeenFavoriteListResponse>() { // from class: X.0jxR
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.e.setValue(-2);
            }

            @Override // io.reactivex.Observer
            public final void onNext(TeenFavoriteListResponse teenFavoriteListResponse) {
                boolean z;
                TeenFavoriteListResponse t2 = teenFavoriteListResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (this.a.x != t2.getMaxCursor()) {
                    boolean z2 = false;
                    List<Aweme> listLIZ = C01NW.LIZ(t2.getItems(), false);
                    if (listLIZ.isEmpty()) {
                        String invalidItemText = t2.getInvalidItemText();
                        if (invalidItemText != null && invalidItemText.length() != 0) {
                            this.a.z.setValue(t2.getInvalidItemText());
                        }
                        this.a.e.setValue(-1);
                        MutableLiveData<Boolean> mutableLiveData = this.a.h;
                        if (t2.getHasMore() == 1) {
                            z2 = true;
                        }
                        mutableLiveData.setValue(Boolean.valueOf(z2));
                        return;
                    }
                    t2.setAwemeListRequestId();
                    C821360W3v.LIZ("profile_like_list", listLIZ);
                    List<Aweme> value = this.a.a.getValue();
                    if (value != null) {
                        ModelExtKt.LJIIJ(value, listLIZ);
                    }
                    this.a.a.setValue(value);
                    List<Aweme> listYk1 = this.a.Yk1();
                    this.a.bl1(new C1305130jxU<>(5, Integer.valueOf(listYk1.size()), Integer.valueOf(ModelExtKt.LJIIJ(listYk1, listLIZ)), listYk1));
                    MutableLiveData<Boolean> mutableLiveData2 = this.a.h;
                    if (t2.getHasMore() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mutableLiveData2.setValue(Boolean.valueOf(z));
                    this.a.e.setValue(0);
                    this.a.x = t2.getMaxCursor();
                    this.a.A = t2.getInvalidItemCount();
                    String invalidItemText2 = t2.getInvalidItemText();
                    if (invalidItemText2 == null || invalidItemText2.length() == 0) {
                        return;
                    }
                    this.a.z.setValue(t2.getInvalidItemText());
                }
            }
        });
    }

    @Override // X.AbstractC1304410jwK
    public final void al1() {
        this.x = 0L;
        this.s = true;
        TeenProfileApi.LIZ.getClass();
        TeenProfileApi.Companion.LIZ().getFavoriteList(this.x, "", this.u.getValue(), 20, 0, 0, "1,2").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TeenFavoriteListResponse>() { // from class: X.0jxS
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.d.setValue(-2);
            }

            @Override // io.reactivex.Observer
            public final void onNext(TeenFavoriteListResponse teenFavoriteListResponse) {
                TeenFavoriteListResponse t2 = teenFavoriteListResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                boolean z = false;
                List<Aweme> listLIZ = C01NW.LIZ(t2.getItems(), false);
                if (listLIZ.isEmpty()) {
                    this.a.d.setValue(-1);
                    this.a.z.setValue(t2.getInvalidItemText());
                    this.a.x = t2.getMaxCursor();
                    this.a.h.setValue(Boolean.FALSE);
                    return;
                }
                if (this.a.x == t2.getMaxCursor()) {
                    this.a.s = false;
                    return;
                }
                this.a.x = t2.getMaxCursor();
                this.a.A = t2.getInvalidItemCount();
                this.a.B = t2.getHidingInvalidItem();
                t2.setAwemeListRequestId();
                C821360W3v.LIZ("profile_like_list", listLIZ);
                this.a.bl1(new C1305130jxU<>(0, CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ), (Integer) null, 12));
                this.a.d.setValue(0);
                MutableLiveData<Boolean> mutableLiveData = this.a.h;
                if (t2.getHasMore() == 1) {
                    z = true;
                }
                mutableLiveData.setValue(Boolean.valueOf(z));
                this.a.z.setValue(t2.getInvalidItemText());
            }
        });
    }

    public final void onSubscribeAndBlockEvent(SubscribeAndBlockEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        for (Aweme aweme : Yk1()) {
            if (Intrinsics.areEqual(aweme.getAuthorUid(), event.getUid())) {
                User author = aweme.getAuthor();
                if (author == null) {
                    return;
                }
                author.setMinorBlockStatus(event.getBlock() ? 1 : 0);
                author.setMinorSubscribeStatus(event.getSubscribe() ? 1 : 0);
            }
        }
    }

    public final void onChangeCollectEvent(C1305070jxO event) {
        Integer numValueOf;
        Object next;
        long collectCount;
        AwemeStatistics statistics;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = Yk1().iterator();
        while (true) {
            numValueOf = null;
            if (it.hasNext()) {
                next = it.next();
                String aid2 = ((Aweme) next).getAid();
                Aweme aweme = event.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid2, aid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Aweme aweme2 = (Aweme) next;
        if (!Intrinsics.areEqual(event.LIZ, aweme2) && aweme2 != null) {
            Aweme aweme3 = event.LIZ;
            if (aweme3 != null) {
                numValueOf = Integer.valueOf(aweme3.getCollectStatus());
            }
            Intrinsics.checkNotNull(numValueOf);
            aweme2.teenCollectStatus = numValueOf.intValue();
            AwemeStatistics statistics2 = aweme2.getStatistics();
            if (statistics2 != null) {
                Aweme aweme4 = event.LIZ;
                if (aweme4 != null && (statistics = aweme4.getStatistics()) != null) {
                    collectCount = statistics.getCollectCount();
                } else {
                    collectCount = 0;
                }
                statistics2.setCollectCount(collectCount);
            }
        }
    }

    public final void onVideoDiggEvent(DiggChangeEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.getAweme();
        Iterator<Aweme> it = Yk1().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getAid(), aweme.getAid())) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            z = true;
        } else {
            z = false;
        }
        if (event.getType() && !z) {
            aweme.setUserDigg(1);
            List<Aweme> listYk1 = Yk1();
            listYk1.add(0, aweme);
            bl1(new C1305130jxU<>(0, (List) listYk1, (Integer) 0, 8));
            this.C = true;
            return;
        }
        if (event.getType() || !z) {
            return;
        }
        aweme.setUserDigg(0);
        List<Aweme> listYk12 = Yk1();
        listYk12.remove(i);
        bl1(new C1305130jxU<>(0, listYk12, (Integer) null, 12));
    }
}

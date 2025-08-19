package X;

import X.C0G0D;
import X.C194869115s;
import X.C2244031Cla;
import Y.AFunctionS479S0100000_48;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.friends.api.SummonFriendApi;
import com.ss.android.ugc.aweme.friends.model.RecentFriendModel;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.interaction.mention.strategy.DefaultMentionStrategy$loadSearchDataWithRefresh$1;
import com.ss.android.ugc.aweme.interaction.mention.strategy.DefaultMentionStrategy$loadSearchDataWithRefresh$2;
import com.ss.android.ugc.aweme.interaction.mention.strategy.base.MentionBaseStrategy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244031Cla extends MentionBaseStrategy {
    public final C2244141Cll LJIIIIZZ;
    public final C1385230m2g LJIIIZ;

    @Override // X.InterfaceC2244081Clf
    public final String getName() {
        return "DefaultMentionStrategy";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Cll] */
    public C2244031Cla(String discoverFrom) {
        super(discoverFrom);
        Intrinsics.checkNotNullParameter(discoverFrom, "discoverFrom");
        this.LJIIIIZZ = new Object() { // from class: X.1Cll
        };
        this.LJIIIZ = new C1385230m2g();
    }

    @Override // X.InterfaceC2244081Clf
    public final void LIZ(long j, final boolean z) {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            InterfaceC2244091Clg interfaceC2244091Clg = this.LIZLLL;
            if (interfaceC2244091Clg != null) {
                interfaceC2244091Clg.LJIIJ(1, z);
                return;
            }
            return;
        }
        getClass();
        Observable<RecentFriendModel> observableQueryRecentFriends4At = SummonFriendApi.LIZ.queryRecentFriends4At();
        Intrinsics.checkNotNullExpressionValue(observableQueryRecentFriends4At, "queryRecentFriends4At(...)");
        Observable<RecentFriendModel> observableOnErrorReturn = observableQueryRecentFriends4At.onErrorReturn(new AFunctionS479S0100000_48((Function1) AFLambdaS385S0000000_27.get$arr$(77), 11));
        this.LJIIIZ.getClass();
        Observable observableOnErrorReturn2 = C1385230m2g.LIZ().onErrorReturn(new AFunctionS479S0100000_48((Function1) AFLambdaS385S0000000_27.get$arr$(78), 11));
        final ALambdaS984S0100000_48 aLambdaS984S0100000_48 = new ALambdaS984S0100000_48(this, 30);
        Observable.zip(observableOnErrorReturn, observableOnErrorReturn2, new BiFunction(aLambdaS984S0100000_48) { // from class: X.1Clh
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aLambdaS984S0100000_48, "function");
                this.LIZ = aLambdaS984S0100000_48;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).timeout(this.LIZIZ, this.LIZJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new C2244021ClZ(z) { // from class: X.1ClY
            @Override // X.C2244021ClZ, io.reactivex.Observer
            public final /* bridge */ /* synthetic */ void onNext(SummonFriendList summonFriendList) {
                LIZ(summonFriendList);
            }

            @Override // X.C2244021ClZ
            public final void LIZ(SummonFriendList t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                this.d.getClass();
                super.LIZ(t2);
            }
        });
    }

    @Override // X.InterfaceC2244081Clf
    public final void LIZJ(final String keyword, SummonFriendList summonFriendList, boolean z) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            InterfaceC2244091Clg interfaceC2244091Clg = this.LIZLLL;
            if (interfaceC2244091Clg != null) {
                interfaceC2244091Clg.LJ(1, keyword, z);
                return;
            }
            return;
        }
        if (z) {
            if (this.LJI) {
                IUserService iUserService = C194869115s.LIZ;
                List listLIZ = C194869115s.LIZ(keyword, this.LJFF);
                if (((ArrayList) listLIZ).isEmpty()) {
                    LIZLLL(keyword, summonFriendList);
                    return;
                }
                InterfaceC2244091Clg interfaceC2244091Clg2 = this.LIZLLL;
                if (interfaceC2244091Clg2 == null) {
                    return;
                }
                interfaceC2244091Clg2.LJII(keyword, new SummonFriendList(listLIZ, 0L, true, keyword), false);
                return;
            }
            getClass();
            Observable<RecentFriendModel> observableQueryRecentFriends4At = SummonFriendApi.LIZ.queryRecentFriends4At();
            Intrinsics.checkNotNullExpressionValue(observableQueryRecentFriends4At, "queryRecentFriends4At(...)");
            Observable<RecentFriendModel> observableOnErrorReturn = observableQueryRecentFriends4At.onErrorReturn(new AFunctionS479S0100000_48((Function1) new DefaultMentionStrategy$loadSearchDataWithRefresh$1(this), 11));
            this.LJIIIZ.getClass();
            Observable observableOnErrorReturn2 = C1385230m2g.LIZ().onErrorReturn(new AFunctionS479S0100000_48((Function1) new DefaultMentionStrategy$loadSearchDataWithRefresh$2(this), 11));
            Observable observableOnErrorReturn3 = this.LJ.LIZ(keyword, summonFriendList, this.LIZ).onErrorReturn(new AFunctionS479S0100000_48((Function1) new ALambdaS172S1100000_48(this, keyword, 15), 11));
            final Function3<RecentFriendModel, RecentFriendModel, SummonFriendList, SummonFriendList> function3 = new Function3<RecentFriendModel, RecentFriendModel, SummonFriendList, SummonFriendList>() { // from class: com.ss.android.ugc.aweme.interaction.mention.strategy.DefaultMentionStrategy$loadSearchDataWithRefresh$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ SummonFriendList invoke(RecentFriendModel recentFriendModel, RecentFriendModel recentFriendModel2, SummonFriendList summonFriendList2) {
                    ArrayList arrayList;
                    String uid;
                    RecentFriendModel t1 = recentFriendModel;
                    RecentFriendModel t2 = recentFriendModel2;
                    SummonFriendList t3 = summonFriendList2;
                    Intrinsics.checkNotNullParameter(t1, "t1");
                    Intrinsics.checkNotNullParameter(t2, "t2");
                    Intrinsics.checkNotNullParameter(t3, "t3");
                    C2244031Cla c2244031Cla = this.this$0;
                    List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(t1, t2);
                    c2244031Cla.getClass();
                    SummonFriendList summonFriendListLJ = MentionBaseStrategy.LJ(listMutableListOf);
                    C2244031Cla c2244031Cla2 = this.this$0;
                    List<? extends SummonFriendItem> listLIZ2 = C0G0D.LIZ(summonFriendListLJ.getItems());
                    c2244031Cla2.getClass();
                    Intrinsics.checkNotNullParameter(listLIZ2, "<set-?>");
                    c2244031Cla2.LJFF = listLIZ2;
                    IUserService iUserService2 = C194869115s.LIZ;
                    summonFriendListLJ.setItems(C194869115s.LIZ(keyword, C0G0D.LIZ(summonFriendListLJ.getItems())));
                    List<SummonFriendItem> items = summonFriendListLJ.getItems();
                    if (items != null) {
                        items.addAll(C0G0D.LIZ(t3.getItems()));
                    }
                    List<SummonFriendItem> items2 = summonFriendListLJ.getItems();
                    if (items2 != null) {
                        HashSet hashSet = new HashSet();
                        arrayList = new ArrayList();
                        for (Object obj : items2) {
                            User user = ((SummonFriendItem) obj).getUser();
                            if (user == null || (uid = user.getUid()) == null) {
                                uid = "";
                            }
                            if (hashSet.add(uid)) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    t3.setItems(arrayList);
                    List<SummonFriendItem> items3 = t3.getItems();
                    if (items3 == null || items3.isEmpty()) {
                        t3.setHasMore(false);
                    }
                    return t3;
                }
            };
            Observable.zip(observableOnErrorReturn, observableOnErrorReturn2, observableOnErrorReturn3, new io.reactivex.functions.Function3(function3) { // from class: X.1Cli
                public final /* synthetic */ Function3 LIZ;

                {
                    Intrinsics.checkNotNullParameter(function3, "function");
                    this.LIZ = function3;
                }

                @Override // io.reactivex.functions.Function3
                public final /* synthetic */ Object apply(Object obj, Object obj2, Object obj3) {
                    return this.LIZ.invoke(obj, obj2, obj3);
                }
            }).timeout(this.LIZIZ, this.LIZJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new C2244041Clb(this, keyword, false, "default_mention_strategy_search"));
            return;
        }
        LIZLLL(keyword, summonFriendList);
    }
}

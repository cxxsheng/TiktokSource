package X;

import Y.AConsumerS123S0100000_36;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.LiveApi;
import com.ss.android.ugc.aweme.im.sdk.group.model.FollowerSearchResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.SearchUser;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843290xxU extends SearchShareListViewModel {

    /* renamed from: O, reason: collision with root package name */
    public int f3816O = 1;
    public boolean P;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel
    public final boolean tl1() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel, X.AbstractC1842920xwt
    public final void refresh() throws NumberFormatException {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.F);
        boolean zAreEqual = Intrinsics.areEqual(ConversationExtKt.LJJIJIIJIL(conversationLJII), "25");
        long j = Long.parseLong(ConversationExtKt.LJJJJZ(conversationLJII));
        int i = this.f3816O;
        ImApi imApi = C1750380vXd.LIZ;
        LiveApi.CC.getAPI().getVipList(j, 2, 15, "", i, zAreEqual ? 1 : 0).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 416), 68), new AConsumerS123S0100000_36((Function1) AFLambdaS356S0000000_4.get$arr$(390), 68));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel, X.AbstractC1842920xwt
    public final void search(String str) throws Throwable {
        Single.fromObservable(C1750380vXd.LIZ.searchFollowers(str, 0, 15, "")).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<FollowerSearchResponse>() { // from class: X.0xwc
            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(FollowerSearchResponse followerSearchResponse) {
                ArrayList arrayList;
                FollowerSearchResponse response = followerSearchResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                MutableLiveData<List<IMContact>> mutableLiveData = this.a.h;
                List<SearchUser> data = response.getData();
                if (data != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
                    for (SearchUser searchUser : data) {
                        IMUser.Companion companion = IMUser.Companion;
                        User user = searchUser.getUser();
                        Intrinsics.checkNotNull(user);
                        arrayList.add(companion.fromUser(user));
                    }
                } else {
                    arrayList = null;
                }
                mutableLiveData.setValue(arrayList);
            }
        });
    }
}

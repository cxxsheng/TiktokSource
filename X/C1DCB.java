package X;

import Y.AConsumerS135S0100000_48;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.interaction.api.mention.MentionService;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DCB, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DCB extends C1DCE {
    public final CommonPanelParams h;
    public final List<SummonFriendItem> i;
    public final SummonFriendList j;
    public final CompositeDisposable k;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.k.dispose();
    }

    public C1DCB(CommonPanelParams commonPanelParams) {
        Intrinsics.checkNotNullParameter(commonPanelParams, "commonPanelParams");
        this.h = commonPanelParams;
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new SummonFriendList(arrayList, 0L, false, "");
        this.k = new CompositeDisposable();
    }

    public final void dl1(List<User> list) {
        Iterator<User> it;
        String uid;
        if (this.h.getNeedFilterNotSeeMe() && list != null && (it = list.iterator()) != null) {
            while (it.hasNext()) {
                User next = it.next();
                List<String> list2 = this.g;
                if (next != null) {
                    uid = next.getUid();
                } else {
                    uid = null;
                }
                if (CollectionsKt___CollectionsKt.contains(list2, uid)) {
                    it.remove();
                }
            }
        }
    }

    public final void search(String str) {
        this.e = str;
        if (str != null) {
            ((C1DCH) this.b.getValue()).LIZIZ.setValue(1);
            ((ArrayList) this.i).clear();
            ((ArrayList) this.f).clear();
            this.k.add(MentionService.INSTANCE.LIZIZ(this.h.getNeedFilterBlackList(), str, null, this.h.getSearchPageSize()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 337), 75), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 338), 75)));
        }
    }
}

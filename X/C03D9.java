package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendsViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03D9, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03D9<V> implements Callable {
    public final /* synthetic */ AtFriendsViewModel a;
    public final /* synthetic */ String b;
    public final /* synthetic */ List<User> c;

    /* JADX WARN: Multi-variable type inference failed */
    public C03D9(AtFriendsViewModel atFriendsViewModel, String str, List<? extends User> list) {
        this.a = atFriendsViewModel;
        this.b = str;
        this.c = list;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        AtFriendsViewModel atFriendsViewModel = this.a;
        List<User> listLIZLLL = atFriendsViewModel.LIZLLL(atFriendsViewModel.LJ, this.b, false);
        Intrinsics.checkNotNullExpressionValue(listLIZLLL, "searchFollowIMUser(...)");
        List<User> listLIZLLL2 = this.a.LIZLLL(this.c, this.b, true);
        Intrinsics.checkNotNullExpressionValue(listLIZLLL2, "searchFollowIMUser$default(...)");
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) listLIZLLL, (Iterable) listLIZLLL2);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPlus) {
            if (hashSet.add(((User) obj).getUid())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}

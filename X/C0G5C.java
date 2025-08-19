package X;

import Y.AConsumerS97S0100000_9;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.api.PublishPermissionApi;
import com.ss.android.ugc.aweme.story.shootvideo.friends.model.KnowFriendList;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS50S0301000_38;
import kotlin.jvm.internal.ALambdaS63S0201000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5C, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5C {
    public int LIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public boolean LIZIZ = true;
    public final List<User> LJ = new ArrayList();
    public final CompositeDisposable LJFF = new CompositeDisposable();

    public final void LIZIZ(C0G5F c0g5f) {
        if (this.LIZ == 0 && !CollectionUtils.isEmpty(this.LJ)) {
            c0g5f.LIZ(this.LJ, this.LIZIZ);
        } else {
            LIZ(this, 1, null, c0g5f, 2);
        }
    }

    public static void LIZ(C0G5C c0g5c, int i, C0G5F c0g5f, C0G5F c0g5f2, int i2) {
        if ((i2 & 2) != 0) {
            c0g5f = null;
        }
        if ((i2 & 4) != 0) {
            c0g5f2 = null;
        }
        c0g5c.getClass();
        C0G5G.LIZIZ(i, c0g5f, c0g5f2);
        int i3 = c0g5c.LIZ;
        int i4 = c0g5c.LIZJ;
        PublishPermissionApi.LIZ.getClass();
        Observable<KnowFriendList> observableObserveOn = C0G5P.LIZ().getFriendList(100, i3, i4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        c0g5c.LJFF.add(observableObserveOn.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS50S0301000_38(c0g5c, (C0G5C) i, (int) c0g5f, (C0G5H<User>) c0g5f2, (C0G5H<User>) 1), 54), new AConsumerS97S0100000_9((Function1) new ALambdaS63S0201000_9(i, (int) c0g5f, (C0G5H<User>) c0g5f2, (C0G5H<User>) 8), 54)));
    }
}

package X;

import Y.AConsumerS97S0100000_9;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.api.PublishPermissionApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS33S0301000_9;
import kotlin.jvm.internal.ALambdaS63S0201000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5I, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5I {
    public long LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LJ;
    public boolean LIZLLL = true;
    public final List<User> LJFF = new ArrayList();
    public final CompositeDisposable LJI = new CompositeDisposable();

    public final void LIZIZ(C0G5F c0g5f) {
        if (this.LIZ == 0 && !CollectionUtils.isEmpty(this.LJFF)) {
            c0g5f.LIZ(this.LJFF, this.LIZLLL);
        } else {
            LIZ(this, 1, null, c0g5f, 2);
        }
    }

    public static void LIZ(C0G5I c0g5i, int i, C0G5F c0g5f, C0G5F c0g5f2, int i2) {
        C0G5F c0g5f3 = c0g5f2;
        C0G5F c0g5f4 = c0g5f;
        if ((i2 & 2) != 0) {
            c0g5f4 = null;
        }
        if ((i2 & 4) != 0) {
            c0g5f3 = null;
        }
        c0g5i.getClass();
        C0G5G.LIZIZ(i, c0g5f4, c0g5f3);
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        String currentSecUserID = C2268221DjV.LIZ().getAccountService().getCurrentSecUserID();
        long j = c0g5i.LIZ;
        int i3 = c0g5i.LIZIZ;
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getApplicationService().getClass();
        int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getApplicationService().getClass();
        int iLIZIZ2 = C1294110jfi.LIZIZ();
        int i4 = c0g5i.LIZJ;
        PublishPermissionApi.LIZ.getClass();
        Observable<FollowerItemList> observableObserveOn = C0G5P.LIZ().queryFollowerList(currentUserID, currentSecUserID, j, 20, i3, 1, iLIZIZ, iLIZIZ2, i4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        c0g5i.LJI.add(observableObserveOn.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS33S0301000_9(i, (int) c0g5i, (C0G5I) c0g5f4, (C0G5H<User>) c0g5f3, (C0G5H<User>) 4), 54), new AConsumerS97S0100000_9((Function1) new ALambdaS63S0201000_9(i, (int) c0g5f4, (C0G5H<User>) c0g5f3, (C0G5H<User>) 6), 54)));
    }
}

package X;

import Y.AFunctionS468S0100000_36;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApi;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847710y4c implements InterfaceC502450JgO<C781600UeZ> {
    public final C1847720y4d LIZ = new C1847720y4d(this);
    public final int LIZIZ = 20;

    @Override // X.InterfaceC502450JgO
    public final Observable<C781600UeZ> loadMore() {
        User userLIZIZ = C0FQE.LIZIZ();
        CommonNetApi commonNetApi = CommonNetApiUtil.LIZ;
        String uid = userLIZIZ.getUid();
        String secUid = userLIZIZ.getSecUid();
        this.LIZ.getClass();
        this.LIZ.getClass();
        C1847720y4d c1847720y4d = this.LIZ;
        int i = c1847720y4d.LIZ;
        int i2 = c1847720y4d.LIZIZ;
        c1847720y4d.getClass();
        this.LIZ.getClass();
        this.LIZ.getClass();
        this.LIZ.getClass();
        this.LIZ.getClass();
        this.LIZ.getClass();
        Observable map = commonNetApi.getFollowingList(uid, secUid, 0L, 0L, i, i2, 4, 0, 0, 0, 0, 0, 0).map(new AFunctionS468S0100000_36(new ALambdaS920S0100000_36(this, 143), 0));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC502450JgO
    public final Observable<C781600UeZ> yb(String str) {
        this.LIZ.LIZIZ = 0;
        return loadMore();
    }
}

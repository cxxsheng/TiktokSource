package Y;

import X.C410000Fvf;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.duet.model.DuetAwemeApi;
import com.ss.android.ugc.aweme.duet.model.DuetAwemeList;
import com.ss.android.ugc.aweme.setting.serverpush.api.PushSettingsApiManager;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ACallableS0S1101000_9 implements Callable {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1101000_9 aCallableS0S1101000_9) {
        DuetAwemeApi.Companion companion = DuetAwemeApi.LIZ;
        String str = aCallableS0S1101000_9.s0;
        ((C410000Fvf) aCallableS0S1101000_9.l1).getClass();
        int i = aCallableS0S1101000_9.i2;
        companion.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(DuetAwemeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ListenableFuture<DuetAwemeList> listenableFutureQueryDuetAwemeList = ((DuetAwemeApi) objCreate).queryDuetAwemeList(str, null, 20, i);
        if (listenableFutureQueryDuetAwemeList == null) {
            return null;
        }
        return listenableFutureQueryDuetAwemeList.get();
    }

    public static final Object call$1(ACallableS0S1101000_9 aCallableS0S1101000_9) {
        Object[] objArr = (Object[]) aCallableS0S1101000_9.l1;
        if (objArr.length == 2) {
            return PushSettingsApiManager.LJ(aCallableS0S1101000_9.i2, aCallableS0S1101000_9.s0);
        }
        if (objArr.length == 4) {
            PushSettingsApiManager.LJ(aCallableS0S1101000_9.i2, aCallableS0S1101000_9.s0);
            Object[] objArr2 = (Object[]) aCallableS0S1101000_9.l1;
            return PushSettingsApiManager.LJ(((Integer) objArr2[3]).intValue(), (String) objArr2[2]);
        }
        return PushSettingsApiManager.LJFF(aCallableS0S1101000_9.i2, aCallableS0S1101000_9.s0, (String) objArr[2]);
    }

    public ACallableS0S1101000_9(String str, Object obj, int i, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.l1 = obj;
        this.i2 = i;
    }
}

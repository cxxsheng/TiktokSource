package X;

import Y.AConsumerS121S0100000_34;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS85S1000000_34;

/* renamed from: X.0vEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738750vEs {
    public static Integer LIZ;

    public static int LIZ() {
        if (LIZ == null) {
            ImTask.callInBackground("ActiveLevelManager_getCurrentUserLevel", new Callable() { // from class: X.0vEt
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    if (System.currentTimeMillis() - C1754050vdY.LJ().LIZ.getLong("key_active_level_query_time", 0L) > 86400000) {
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        if (!platformAbility.getAccount().isLogin()) {
                            IMLog.LIZJ("query error, user is not login");
                        } else {
                            String curSecUserId = platformAbility.getAccount().getCurSecUserId();
                            C1750380vXd.LIZ.getActiveLevelResponse(new C781302ue(CollectionsKt__CollectionsKt.mutableListOf(curSecUserId)), ImApiDyeHelper.LIZ(true)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS85S1000000_34(curSecUserId, 18), 100), new AConsumerS121S0100000_34(AFLambdaS356S0000000_4.get$arr$(381), 100));
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            LIZ = Integer.valueOf(C1754050vdY.LJ().LIZ.getInt("key_user_active_level", 0));
        }
        Integer num = LIZ;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}

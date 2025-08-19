package X;

import android.content.Context;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.message.LiveImUnifyMessageConfig;
import com.bytedance.android.livesdk.unify.business.UnifyLiveMessageManagerProvider;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1407700mcv {
    public static final /* synthetic */ int LIZ = 0;

    public static IMessageManager LIZ(long j, boolean z, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(currentUserIdStr);
        C2258531DLk c2258531DLk = new C2258531DLk(context, j, currentUserIdStr, z, arrayList);
        LiveImUnifyMessageConfig.Companion companion = LiveImUnifyMessageConfig.Companion;
        if (companion.getBroadcastGame().useUnify()) {
            return UnifyLiveMessageManagerProvider.LIZ(companion.getBroadcastGame().getService(), companion.getBroadcastGame().getMethod(), c2258531DLk.LIZIZ(), arrayList, null, null);
        }
        return C1408970mey.LIZ(c2258531DLk);
    }
}

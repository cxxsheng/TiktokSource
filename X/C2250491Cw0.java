package X;

import com.bytedance.ies.motion.IMotionDetector;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250491Cw0 {
    public static final C2250501Cw1 LIZ = new IAccountUserService.IAccountUserChangeListener() { // from class: X.1Cw1
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "F2FShakeDetectorHolder";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            C531701vU.LIZ("F2FShakeDetectorHolder", "onUserLogin");
            C2250491Cw0.LIZ();
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            C531701vU.LIZ("F2FShakeDetectorHolder", "onUserLogout");
            C2250491Cw0.LIZ();
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            C531701vU.LIZ("F2FShakeDetectorHolder", "onUserSwitched");
            C2250491Cw0.LIZ();
        }
    };
    public static final HashMap<String, IMotionDetector> LIZIZ = new HashMap<>();

    public static void LIZ() {
        Iterator<Map.Entry<String, IMotionDetector>> it = LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().stop();
        }
        LIZIZ.clear();
        C531701vU.LIZ("F2FShakeDetectorHolder", "clean");
    }

    public static boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        IMotionDetector iMotionDetectorRemove = LIZIZ.remove(str);
        if (iMotionDetectorRemove != null) {
            iMotionDetectorRemove.stop();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsubscribeF2FShake bizID=");
        sb.append(str);
        C531701vU.LIZ("F2FShakeDetectorHolder", StringBuilderCache.release(sb));
        return true;
    }
}

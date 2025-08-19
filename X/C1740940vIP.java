package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImConversationService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0vIP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740940vIP {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final User LIZIZ() {
        return PlatformAbility.LIZIZ.getAccount().getCurrentUser();
    }

    @JvmStatic
    public static final CharSequence LIZJ() {
        return PlatformAbility.LIZIZ.getAccount().LIZ();
    }

    @JvmStatic
    public static final long LIZLLL() {
        return Long.parseLong(LIZJ().toString());
    }

    @JvmStatic
    public static final boolean LJ() {
        return PlatformAbility.LIZIZ.getAccount().isLogin();
    }

    public static LifecycleOwner LIZ(Context context) {
        Activity activity;
        IIMInternalService.Companion.getClass();
        IImConversationService conversationService = C1844710xzm.LIZ().getConversationService();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        return conversationService.LJJIII(activity);
    }
}

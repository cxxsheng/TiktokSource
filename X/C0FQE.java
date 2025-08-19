package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0FQE, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FQE {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ() {
        String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
        curUserId.toString();
        return curUserId;
    }

    @JvmStatic
    public static final User LIZIZ() {
        return PlatformAbility.LIZIZ.getAccount().getCurUser();
    }
}

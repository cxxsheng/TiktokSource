package X;

import com.ss.android.ugc.aweme.setting.IPushFollowerCommentUtils;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821640W4x implements C0W5X, IPushFollowerCommentUtils {
    public static final C821640W4x a = new C821640W4x();
    public static int b = -1;

    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.ss.android.ugc.aweme.setting.IPushFollowerCommentUtils
    public final int getPushComment2FollowerStatus() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.setting.IPushFollowerCommentUtils
    public final boolean canShowSwitch() {
        if (b != -1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.IPushFollowerCommentUtils
    public final void setStatus(int i) {
        b = i;
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        b = settings.LLLLZLLIL();
    }
}

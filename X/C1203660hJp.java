package X;

import android.app.Activity;
import android.os.Build;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.0hJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203660hJp implements InterfaceC1204880hLn {
    @Override // X.InterfaceC1204880hLn
    public final int LIZ() {
        Activity topActivity;
        if (Build.VERSION.SDK_INT >= 24 && (topActivity = ActivityStack.getTopActivity()) != null && topActivity.isInMultiWindowMode()) {
            return 0;
        }
        int i = C1204770hLc.LJFF;
        return C1204770hLc.LJFF;
    }
}

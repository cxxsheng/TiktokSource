package X;

import android.os.Build;
import com.ss.android.ugc.aweme.discover.absettings.SearchTarget15CompatExp;

/* renamed from: X.0XWP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWP {
    public static final boolean LIZ() {
        if (Build.VERSION.SDK_INT >= 34 && SearchTarget15CompatExp.LIZ()) {
            return true;
        }
        return false;
    }
}

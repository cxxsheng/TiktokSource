package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440620H9l {
    @JvmStatic
    public static final String LIZ() {
        StringBuilder sb = new StringBuilder();
        Activity[] activityStack = ActivityStack.getActivityStack();
        int iMin = Math.min(activityStack.length, 10);
        for (int i = 0; i < iMin; i++) {
            if (i > 0) {
                sb.append("\n");
            }
            sb.append(activityStack[i].getClass().getCanonicalName());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

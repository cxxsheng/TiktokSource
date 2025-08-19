package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateRulesDialog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05GL, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05GL {
    public static void LIZ(Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (!(validTopActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) validTopActivity) == null) {
                return;
            }
        }
        new PublicGroupCreateRulesDialog().show(fragmentActivity.getSupportFragmentManager(), (String) null);
    }
}

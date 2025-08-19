package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.ActivePublicGroupDialog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05GM, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05GM {
    public static void LIZ(int i, Context context, String enterMethod) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (context instanceof FragmentActivity) {
            supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        } else {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null) {
                supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            } else {
                return;
            }
        }
        if (supportFragmentManager != null) {
            ActivePublicGroupDialog activePublicGroupDialog = new ActivePublicGroupDialog();
            activePublicGroupDialog.setEnterMethod(enterMethod);
            activePublicGroupDialog.setFloatModel(i);
            activePublicGroupDialog.show(supportFragmentManager, "ActivePublicGroupDialog");
        }
    }
}

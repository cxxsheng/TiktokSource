package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.msg.ImDebugFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844160xyt {
    public static void LIZ(FragmentActivity activity, Object obj, List fields, C1844150xys debugConfigInfo, C06SB handleListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(debugConfigInfo, "debugConfigInfo");
        Intrinsics.checkNotNullParameter(handleListener, "handleListener");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String str = ImDebugFragment.TAG;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
        if (!(fragmentFindFragmentByTag instanceof ImDebugFragment) || fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = new ImDebugFragment(obj, fields, debugConfigInfo, handleListener);
        }
        if (!fragmentFindFragmentByTag.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(fragmentFindFragmentByTag, str);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}

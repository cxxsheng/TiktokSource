package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.LiveResolutionChooseDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293220BUn {
    @JvmStatic
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("LiveResolutionChooseDialog") instanceof LiveResolutionChooseDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("LiveResolutionChooseDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.dialog.LiveResolutionChooseDialog");
                DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
                if (dialogFragment.isAdded()) {
                    return;
                }
                dialogFragment.showNow(supportFragmentManager, "LiveResolutionChooseDialog");
                return;
            }
            new LiveResolutionChooseDialog().showNow(supportFragmentManager, "LiveResolutionChooseDialog");
        }
    }
}

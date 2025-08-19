package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.castscreen.views.TokenLoginDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05dT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1439205dT {
    @JvmStatic
    public static void LIZ(Context context, InterfaceC1237404m1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("TokenLoginDialogFragment");
            if (fragmentFindFragmentByTag instanceof TokenLoginDialogFragment) {
                TokenLoginDialogFragment tokenLoginDialogFragment = (TokenLoginDialogFragment) fragmentFindFragmentByTag;
                if (tokenLoginDialogFragment.isAdded()) {
                    return;
                }
                tokenLoginDialogFragment.setListener(listener);
                tokenLoginDialogFragment.setStartTime(10);
                tokenLoginDialogFragment.showNow(supportFragmentManager, "TokenLoginDialogFragment");
                return;
            }
            TokenLoginDialogFragment tokenLoginDialogFragment2 = new TokenLoginDialogFragment();
            tokenLoginDialogFragment2.setListener(listener);
            tokenLoginDialogFragment2.showNow(supportFragmentManager, "TokenLoginDialogFragment");
        }
    }
}

package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperFirstSyncTipDialogFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04oQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1252304oQ {
    public static void LIZ(FragmentManager fragmentManager, boolean z, Function1 setSelfAction, Function1 confirmAction) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(setSelfAction, "setSelfAction");
        Intrinsics.checkNotNullParameter(confirmAction, "confirmAction");
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("WallpaperFirstSyncTipDialogFragment");
        if ((fragmentFindFragmentByTag instanceof WallpaperFirstSyncTipDialogFragment) && fragmentFindFragmentByTag != null) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
        }
        WallpaperFirstSyncTipDialogFragment wallpaperFirstSyncTipDialogFragment = new WallpaperFirstSyncTipDialogFragment();
        wallpaperFirstSyncTipDialogFragment.setSelfAction = setSelfAction;
        wallpaperFirstSyncTipDialogFragment.confirmAction = confirmAction;
        Bundle bundle = new Bundle();
        bundle.putBoolean("isGroupChat", z);
        wallpaperFirstSyncTipDialogFragment.setArguments(bundle);
        fragmentTransactionBeginTransaction.add(wallpaperFirstSyncTipDialogFragment, "WallpaperFirstSyncTipDialogFragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}

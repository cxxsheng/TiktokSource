package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.dialog.FeedAutoNextEnablePromptDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tV7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671940tV7 {
    public static FeedAutoNextEnablePromptDialogFragment LIZ(FragmentManager manager, String showType) {
        FeedAutoNextEnablePromptDialogFragment feedAutoNextEnablePromptDialogFragment;
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(showType, "showType");
        String canonicalName = FeedAutoNextEnablePromptDialogFragment.class.getCanonicalName();
        Fragment fragmentFindFragmentByTag = manager.findFragmentByTag(canonicalName);
        if (!(fragmentFindFragmentByTag instanceof FeedAutoNextEnablePromptDialogFragment) || (feedAutoNextEnablePromptDialogFragment = (FeedAutoNextEnablePromptDialogFragment) fragmentFindFragmentByTag) == null) {
            feedAutoNextEnablePromptDialogFragment = new FeedAutoNextEnablePromptDialogFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putString("type", showType);
        feedAutoNextEnablePromptDialogFragment.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        fragmentTransactionBeginTransaction.add(feedAutoNextEnablePromptDialogFragment, canonicalName);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return feedAutoNextEnablePromptDialogFragment;
    }
}

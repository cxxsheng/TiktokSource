package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.GifSearchHintDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848170y5M {
    @JvmStatic
    public static boolean LIZIZ() {
        if (C568800MCl.LJ() && !PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON() && !C1754050vdY.LJ().LJII("key_has_operated_enable_rec_emoticon") && C1754050vdY.LJ().LJII("key_enable_rec_emoticon")) {
            DefaultFlavorService.LIZIZ().isImReduction();
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LIZ() {
        C1740710vI2.LIZJ();
        if (!C568800MCl.LJ() || PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON() || C1754050vdY.LJ().LJII("key_has_operated_enable_rec_emoticon") || !C1754050vdY.LJ().LJII("key_enable_rec_emoticon") || C1754050vdY.LJ().LIZIZ.getBoolean("HAS_GIF_SEARCH_HINT_SHOWN", false)) {
            return false;
        }
        DefaultFlavorService.LIZIZ().isImReduction();
        return true;
    }

    @JvmStatic
    public static GifSearchHintDialogFragment LIZJ(FragmentManager fragmentManager) {
        GifSearchHintDialogFragment gifSearchHintDialogFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("GifSearchHintDialogFragment");
        if (!(fragmentFindFragmentByTag instanceof GifSearchHintDialogFragment) || (gifSearchHintDialogFragment = (GifSearchHintDialogFragment) fragmentFindFragmentByTag) == null) {
            gifSearchHintDialogFragment = new GifSearchHintDialogFragment();
        }
        if (!gifSearchHintDialogFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(gifSearchHintDialogFragment, "GifSearchHintDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return gifSearchHintDialogFragment;
    }
}

package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.DiscoverEmoticonFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737180vCL {
    public static void LIZ(FragmentActivity activity, C1737170vCK params, FragmentManager fragmentManager) {
        DiscoverEmoticonFragment discoverEmoticonFragment;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        EmojiServiceProxy.get().LJIILJJIL();
        C1739270vFi.LIZ.LIZLLL();
        if (fragmentManager == null) {
            fragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(fragmentManager, "getSupportFragmentManager(...)");
        }
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("gif_search_fragment_tag");
        if (!(fragmentFindFragmentByTag instanceof DiscoverEmoticonFragment) || (discoverEmoticonFragment = (DiscoverEmoticonFragment) fragmentFindFragmentByTag) == null) {
            discoverEmoticonFragment = new DiscoverEmoticonFragment();
        }
        discoverEmoticonFragment.setSendListener(params.LIZ);
        discoverEmoticonFragment.setFragmentChangeListener(params.LIZIZ);
        discoverEmoticonFragment.setParams(params.LIZJ);
        discoverEmoticonFragment.setKeyWord(params.LIZLLL);
        discoverEmoticonFragment.setSessionInfo(params.LJFF);
        discoverEmoticonFragment.setComeFrom(params.LJI);
        discoverEmoticonFragment.setResetKeyBoard(params.LJII);
        discoverEmoticonFragment.source = params.LJ;
        if (!discoverEmoticonFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(discoverEmoticonFragment, "gif_search_fragment_tag");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}

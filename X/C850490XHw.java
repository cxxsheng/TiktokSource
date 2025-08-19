package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.Size;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.lvideo.PageResponse;
import com.ss.android.ugc.aweme.ml.video.ab.LongVideoPanelExp;
import com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanelV2;
import com.ss.android.ugc.aweme.ml.video.panel.ISwitchEpisodeChildPanel;
import com.ss.android.ugc.aweme.ml.video.panel.ISwitchEpisodeParentPanel;
import com.ss.android.ugc.aweme.ml.video.panel.viewmodel.FrameViewModel;
import com.ss.android.ugc.aweme.ml.video.panel.viewmodel.SeqViewModel;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LanguageInfoStruct;
import com.ss.ugc.aweme.SelectEpisodeButtonStruct;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0XHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850490XHw {
    public static final int LIZIZ(MetaInfo2 metaInfo2) {
        int size;
        List<LanguageInfoStruct> list;
        Intrinsics.checkNotNullParameter(metaInfo2, "<this>");
        C2384121IEl albumInfo = metaInfo2.getAlbumInfo();
        if (albumInfo != null && (list = albumInfo.LJIILL) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size <= 1) {
            return 1;
        }
        return size;
    }

    public static final boolean LJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (fragment.isAdded() && !fragment.isDetached()) {
            return true;
        }
        return false;
    }

    public static final FrameViewModel LJFF(EzViewHolder<?> ezViewHolder) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(ezViewHolder, "<this>");
        LifecycleOwner parent = ezViewHolder.getParent();
        if (parent instanceof Fragment) {
            fragment = (Fragment) parent;
        } else {
            fragment = null;
        }
        if ((fragment instanceof ISwitchEpisodeChildPanel) && LJ(fragment)) {
            return (FrameViewModel) new ViewModelProvider(fragment, ((ISwitchEpisodeChildPanel) fragment).getFactory()).get(FrameViewModel.class);
        }
        return new FrameViewModel();
    }

    public static final SeqViewModel LJI(EzViewHolder<?> ezViewHolder) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(ezViewHolder, "<this>");
        LifecycleOwner parent = ezViewHolder.getParent();
        if (parent instanceof Fragment) {
            fragment = (Fragment) parent;
        } else {
            fragment = null;
        }
        if ((fragment instanceof ISwitchEpisodeChildPanel) && LJ(fragment)) {
            return (SeqViewModel) new ViewModelProvider(fragment, ((ISwitchEpisodeChildPanel) fragment).getFactory()).get(SeqViewModel.class);
        }
        return new SeqViewModel();
    }

    public static final Map<String, String> LJII(QFragmentPresenter qFragmentPresenter) {
        Intrinsics.checkNotNullParameter(qFragmentPresenter, "<this>");
        Fragment fragment = qFragmentPresenter.getFragment();
        if (fragment instanceof ISwitchEpisodeChildPanel) {
            Fragment parentFragment = qFragmentPresenter.getFragment().getParentFragment();
            if (parentFragment instanceof ISwitchEpisodeParentPanel) {
                fragment = (ISwitchEpisodeParentPanel) parentFragment;
            } else {
                fragment = null;
            }
        }
        if ((fragment instanceof ISwitchEpisodeParentPanel) && LJ(fragment)) {
            return ((ISwitchEpisodeParentPanel) fragment).uV();
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static final C850500XHx LJIIIIZZ(EzViewHolder<?> ezViewHolder) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(ezViewHolder, "<this>");
        LifecycleOwner parent = ezViewHolder.getParent();
        Fragment parentFragment = null;
        if ((parent instanceof Fragment) && (fragment = (Fragment) parent) != null) {
            parentFragment = fragment.getParentFragment();
        }
        if ((parentFragment instanceof ISwitchEpisodeParentPanel) && LJ(parentFragment)) {
            return (C850500XHx) new ViewModelProvider(parentFragment, ((ISwitchEpisodeParentPanel) parentFragment).getFactory()).get(C850500XHx.class);
        }
        return new C850500XHx();
    }

    public static final C850500XHx LJIIIZ(QFragmentPresenter qFragmentPresenter) {
        Intrinsics.checkNotNullParameter(qFragmentPresenter, "<this>");
        Fragment fragment = qFragmentPresenter.getFragment();
        if (fragment instanceof ISwitchEpisodeChildPanel) {
            Fragment parentFragment = qFragmentPresenter.getFragment().getParentFragment();
            if (parentFragment instanceof ISwitchEpisodeParentPanel) {
                fragment = (ISwitchEpisodeParentPanel) parentFragment;
            } else {
                fragment = null;
            }
        }
        if ((fragment instanceof ISwitchEpisodeParentPanel) && LJ(fragment)) {
            return (C850500XHx) new ViewModelProvider(fragment, ((ISwitchEpisodeParentPanel) fragment).getFactory()).get(C850500XHx.class);
        }
        return new C850500XHx();
    }

    public static final Size LJIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (iPadCommonServiceDelegate.isPad()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
            return new Size(availableWindowSizeLJI.LIZJ, availableWindowSizeLJI.LIZLLL);
        }
        Size size = new Size(ScreenUtils.getScreenWidth(context), ScreenUtils.getScreenHeight(context));
        if (!iPadCommonServiceDelegate.isPad()) {
            return new Size(Math.min(size.getWidth(), size.getHeight()), Math.max(size.getWidth(), size.getHeight()));
        }
        return size;
    }

    public static final void LJIIJJI(FragmentManager fragmentManager, BottomEpisodePanelV2 fragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<this>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (LJ(fragment)) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public static final void LJIILIIL(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static final void LIZJ(FragmentManager fragmentManager, BottomEpisodePanelV2 fragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<this>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (LJ(fragment) && fragment.isVisible()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101f5, R.anim.__res_0x7f0101f4);
            fragmentTransactionBeginTransaction.hide(fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public static final C850470XHu LIZLLL(PageResponse pageResponse, String albumId, int i) {
        Intrinsics.checkNotNullParameter(pageResponse, "<this>");
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        C850470XHu c850470XHu = new C850470XHu(albumId, 0, i);
        c850470XHu.LIZIZ = pageResponse.getCursor() + 1;
        if (!pageResponse.getHasMore()) {
            return null;
        }
        return c850470XHu;
    }

    public static final C850470XHu LJIIJ(PageResponse pageResponse, String albumId, int i) {
        Intrinsics.checkNotNullParameter(pageResponse, "<this>");
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        C850470XHu c850470XHu = new C850470XHu(albumId, 0, i);
        int minCursor = pageResponse.getMinCursor() - i;
        c850470XHu.LIZIZ = minCursor;
        if (minCursor < 0) {
            c850470XHu.LIZIZ = 0;
            c850470XHu.LIZJ = pageResponse.getMinCursor();
        }
        if (pageResponse.getMinCursor() <= 0) {
            return null;
        }
        return c850470XHu;
    }

    public static final CharSequence LIZ(Context context, Aweme aweme, boolean z) {
        SelectEpisodeButtonStruct selectEpisodeButtonStruct;
        Drawable drawable;
        AlbumInfoStruct albumInfoStruct;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme == null || (selectEpisodeButtonStruct = aweme.selectEpisodeButton) == null) {
            return "";
        }
        if (LongVideoPanelExp.LIZ()) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.title) == null) {
                return "";
            }
            return str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str2 = selectEpisodeButtonStruct.titlePrefix;
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) str2);
        }
        spannableStringBuilder.append((CharSequence) "·");
        if (z) {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084407);
        } else {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084406);
        }
        if (drawable != null) {
            drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            spannableStringBuilder.setSpan(new CenterImageSpan(drawable), StringsKt__StringsKt.getLastIndex(spannableStringBuilder), spannableStringBuilder.length(), 17);
        }
        String str3 = selectEpisodeButtonStruct.title;
        if (str3 != null) {
            spannableStringBuilder.append((CharSequence) str3);
        }
        return spannableStringBuilder;
    }
}

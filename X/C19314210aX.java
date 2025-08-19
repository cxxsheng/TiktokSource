package X;

import Y.ACallableS5S1000000_14;
import Y.ADListenerS712S0100000_28;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.collection.RenamedLruCache;
import androidx.core.view.ViewCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.aweme.book.book.fragment.BookDetailDialogFragment;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.optimize.BookRequestPreload;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10aX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19314210aX {
    /* JADX WARN: Multi-variable type inference failed */
    public static BookDetailDialogFragment LIZ(Activity context, BookDetailParams params, Function0 function0, Function1 function1, int i) throws Throwable {
        int i2;
        int i3;
        Function1 function12 = function1;
        Function0 function02 = function0;
        if ((i & 4) != 0) {
            function02 = null;
        }
        if ((i & 8) != 0) {
            function12 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C192272103v.LIZJ();
        C192272103v.LJFF = System.currentTimeMillis();
        params.setCreateTime(System.currentTimeMillis());
        RenamedLruCache<Integer, BookRequestPreload> renamedLruCache = C192258103h.LIZJ;
        Integer numValueOf = Integer.valueOf(C192257103g.LIZ(params));
        BookRequestPreload bookRequestPreload = new BookRequestPreload(params);
        bookRequestPreload.LIZ(params);
        renamedLruCache.put(numValueOf, bookRequestPreload);
        Task.call(new ACallableS5S1000000_14("knowledge_reactlynx", 2), Task.BACKGROUND_EXECUTOR);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2158, null, false);
        C0X3X c0x3x = new C0X3X();
        int fullScreenHeight = ScreenUtils.getFullScreenHeight(context);
        int i4 = (int) (fullScreenHeight * 0.73d);
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        boolean z = !params.getFullScreen();
        if (params.getFullScreen()) {
            i2 = fullScreenHeight;
        } else {
            i2 = -1;
        }
        builder.LIZJ = z;
        builder.LIZ = i2;
        builder.LJIL = Integer.valueOf(i4);
        builder.LJJ = Integer.valueOf(fullScreenHeight);
        builder.LJJI = true;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builder.content(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builder.LJIILL = true;
        builder.LJIIIZ = true;
        builder.backgroundDimEnable(false);
        builder.useToneBg(false);
        builder.allowHeaderFloating(true);
        builder.LIZ(c0x3x);
        if (params.getFullScreen()) {
            i3 = R.style.__res_0x7f1204aa;
        } else {
            i3 = R.style.__res_0x7f12033a;
        }
        builder.LJJII = i3;
        builder.LJIIJJI = new ADListenerS712S0100000_28(function02, 25);
        BookDetailDialogFragment.Companion.getClass();
        BookDetailDialogFragment bookDetailDialogFragment = new BookDetailDialogFragment();
        bookDetailDialogFragment.setPanelConfig(builder);
        bookDetailDialogFragment.setMaxPanelHeight(builder.LIZ);
        bookDetailDialogFragment.setUseToneBg(builder.LIZIZ);
        bookDetailDialogFragment.setExpandable(builder.LIZJ);
        bookDetailDialogFragment.setFloatHeader(builder.LJFF);
        bookDetailDialogFragment.setBackgroundDimEnable(builder.LJI);
        bookDetailDialogFragment.setAdaptNavBarColor(builder.LJII);
        bookDetailDialogFragment.setPanelHeader(builder.LIZLLL);
        bookDetailDialogFragment.setNavBarColor(builder.LJIIIIZZ);
        bookDetailDialogFragment.setOnDismissListener(builder.LJIIJJI);
        bookDetailDialogFragment.setClipTopCorner(builder.LJIIIZ);
        bookDetailDialogFragment.setRetainInstance(builder.LJIIL);
        bookDetailDialogFragment.setAutoSwitchDayNight(builder.LJIILIIL);
        bookDetailDialogFragment.setOnCancelListener(builder.LJIILJJIL);
        bookDetailDialogFragment.setRemoveMinHeight(builder.LJIILL);
        bookDetailDialogFragment.setBottomSheetCallbacks(builder.LJIJJ);
        bookDetailDialogFragment.setCollapsedHeight(builder.LJIL);
        bookDetailDialogFragment.setExpandedHeight(builder.LJJ);
        bookDetailDialogFragment.setFitsSystemWindows(builder.LJJI);
        bookDetailDialogFragment.setStyleId(builder.LJJII);
        bookDetailDialogFragment.setUseToneBg(true);
        bookDetailDialogFragment.setAdaptNavBarColor(true);
        bookDetailDialogFragment.setNavBarColor(Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
        Bundle bundle = new Bundle();
        bundle.putString("book_detail_book_id", params.getBookId());
        bundle.putSerializable("book_detail_params", params);
        bookDetailDialogFragment.setArguments(bundle);
        bookDetailDialogFragment.setPlayStateChange(function12);
        return bookDetailDialogFragment;
    }
}

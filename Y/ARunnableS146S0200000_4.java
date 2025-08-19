package Y;

import X.C0LMC;
import X.C1231970i3U;
import X.C13S7;
import X.C14HE;
import X.C21018085d;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverPreviewActivity;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class ARunnableS146S0200000_4 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS146S0200000_4 aRunnableS146S0200000_4) {
        C1231970i3U c1231970i3U = (C1231970i3U) aRunnableS146S0200000_4.l0;
        Aweme aweme = (Aweme) aRunnableS146S0200000_4.l1;
        c1231970i3U.getClass();
        if (C13S7.LJIIIZ(null, aweme)) {
            MainThreadExecutor.INSTANCE.execute(new ARunnableS146S0200000_4(c1231970i3U, aweme, 2));
        }
    }

    public static final void run$4(ARunnableS146S0200000_4 aRunnableS146S0200000_4) {
        C21018085d c21018085d = (C21018085d) aRunnableS146S0200000_4.l0;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aRunnableS146S0200000_4.l1;
        c21018085d.getClass();
        lottieAnimationView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(c21018085d.b, lottieAnimationView);
        ((LinkedList) c21018085d.b.d).remove(lottieAnimationView);
    }

    public static final void run$7(ARunnableS146S0200000_4 aRunnableS146S0200000_4) {
        C0LMC c0lmc = (C0LMC) aRunnableS146S0200000_4.l0;
        Aweme aweme = (Aweme) aRunnableS146S0200000_4.l1;
        c0lmc.getClass();
        if (C13S7.LJIIIZ(null, aweme)) {
            MainThreadExecutor.INSTANCE.execute(new ARunnableS146S0200000_4(c0lmc, aweme, 6));
        }
    }

    public static final void run$0(ARunnableS146S0200000_4 aRunnableS146S0200000_4) {
        ViewGroup viewGroup;
        View parent = (View) aRunnableS146S0200000_4.l0;
        TextView tag = (TextView) aRunnableS146S0200000_4.l1;
        Intrinsics.checkNotNullParameter(parent, "$parent");
        Intrinsics.checkNotNullParameter(tag, "$tag");
        View rootView = parent.getRootView();
        if ((rootView instanceof ViewGroup) && (viewGroup = (ViewGroup) rootView) != null) {
            viewGroup.addView(tag);
        }
    }

    public static final void run$1(ARunnableS146S0200000_4 aRunnableS146S0200000_4) {
        View view = (View) aRunnableS146S0200000_4.l0;
        View view2 = (View) aRunnableS146S0200000_4.l1;
        int iDp2px = UnitUtils.dp2px(C14HE.LJIIIIZZ(Boolean.TRUE));
        ViewUtils.LJIILIIL(view, 8);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams.height != iDp2px) {
            layoutParams.height = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        UIUtils.updateLayoutMargin(view, -3, -3, -3, iDp2px);
    }

    public static final void run$2(ARunnableS146S0200000_4 aRunnableS146S0200000_4) {
        C1231970i3U c1231970i3U = (C1231970i3U) aRunnableS146S0200000_4.l0;
        Aweme aweme = (Aweme) aRunnableS146S0200000_4.l1;
        c1231970i3U.getClass();
        String aid = aweme.getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try load more preload video| sourceId : ");
        sb.append(aid);
        VideoPlayOptKt.LIZ(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(aid)) {
            c1231970i3U.basePanelProxy.LIZ();
            c1231970i3U.preparePreload(aid);
        }
    }

    public static final void run$5(ARunnableS146S0200000_4 aRunnableS146S0200000_4) {
        ProfileCoverPreviewActivity profileCoverPreviewActivity = (ProfileCoverPreviewActivity) aRunnableS146S0200000_4.l0;
        TextView textView = (TextView) aRunnableS146S0200000_4.l1;
        profileCoverPreviewActivity.getClass();
        if (textView.getWidth() - textView.getPaint().measureText(textView.getContext().getString(R.string.__res_0x7f116d2d)) >= UnitUtils.dp2px(4.0d)) {
            textView.setText(R.string.__res_0x7f116d2d);
        }
    }

    public static final void run$6(ARunnableS146S0200000_4 aRunnableS146S0200000_4) {
        C0LMC c0lmc = (C0LMC) aRunnableS146S0200000_4.l0;
        Aweme aweme = (Aweme) aRunnableS146S0200000_4.l1;
        c0lmc.getClass();
        String aid = aweme.getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try load more preload video| sourceId : ");
        sb.append(aid);
        VideoPlayOptKt.LIZ(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(aid)) {
            c0lmc.basePanelProxy.LIZ();
            c0lmc.preparePreload(aid);
        }
    }

    public ARunnableS146S0200000_4(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

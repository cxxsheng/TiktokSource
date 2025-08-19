package X;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemepaas_adapt.DouyinFeedCommonFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IFeedCommonFlavorService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05Nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1384005Nb implements StyleController {
    public final Context LIZ;
    public final Aweme LIZIZ;

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToDialog(DuxAlertDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    public C1384005Nb(FragmentActivity context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = context;
        this.LIZIZ = aweme;
    }

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToParent(Context context, FrameLayout parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        DuxTextView duxTextView = new DuxTextView(this.LIZ, null, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("本作品将展示在你的个人主页，并推荐给你的粉丝，播放和互动数据与你共享。 \n仅投稿人可提取作品收益、变更作品权限等设置项。 \n阅读");
        sb.append("《抖音共同创作投稿须知》");
        sb.append("了解更多。");
        String strRelease = StringBuilderCache.release(sb);
        SpannableString spannableString = new SpannableString(strRelease);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strRelease, "《抖音共同创作投稿须知》", 0, false, 6, (Object) null);
        int i = iIndexOf$default + 12;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.__res_0x7f0601f4)), iIndexOf$default, i, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.05Nc
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                IFeedCommonFlavorService iFeedCommonFlavorServiceLIZJ;
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                    return;
                }
                C1384005Nb c1384005Nb = this.a;
                c1384005Nb.getClass();
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedCommonFlavorService.class, false);
                if (serviceFromMap != null) {
                    iFeedCommonFlavorServiceLIZJ = (IFeedCommonFlavorService) serviceFromMap;
                } else {
                    iFeedCommonFlavorServiceLIZJ = DouyinFeedCommonFlavorService.LIZJ();
                }
                String strLIZIZ = iFeedCommonFlavorServiceLIZJ.LIZIZ(c1384005Nb.LIZIZ);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c1384005Nb.LIZ, "//webview/");
                if (!(c1384005Nb.LIZ instanceof Activity)) {
                    smartRouteBuildRoute.addFlags(268435456);
                }
                smartRouteBuildRoute.withParam("url", strLIZIZ);
                smartRouteBuildRoute.withParam("hide_nav_bar", false);
                smartRouteBuildRoute.open();
            }
        }, iIndexOf$default, i, 33);
        duxTextView.setText(spannableString);
        duxTextView.setTextSize(2, 14.0f);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextReverse2));
        duxTextView.setLineSpacing(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 1.0f);
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setSingleLine(false);
        duxTextView.setMovementMethod(LinkMovementMethod.getInstance());
        duxTextView.setLinkTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f0601f4));
        parent.addView(duxTextView, layoutParams);
    }
}

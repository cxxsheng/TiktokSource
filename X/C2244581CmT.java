package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.event.MsgTabScrollTopEvent;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.im.service.IIMMessageSplitService;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.1CmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244581CmT {
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final TextView LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public Function0<Boolean> LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;

    public final void LIZIZ() {
        if (!this.LJIILIIL && !LIZJ()) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("message_icon_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.closefriends.other.msgpull.MomentPullOpenTitleWidget", "com.ss.android.ugc.aweme.closefriends.other.msgpull.MomentPullOpenTitleWidget", "mobEntrance", "()V", "0");
        }
    }

    public final boolean LIZJ() {
        if (Intrinsics.areEqual(C2244591CmU.LIZIZ.notShowMomentIcon(), Boolean.TRUE)) {
            return true;
        }
        IIMMessageSplitService iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin = IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false);
        if (iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin.isImPageSplitToFamiliar()) {
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin.isInFragment5(ContextExtKt.LIZ(context))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Subscribe(sticky = true)
    public final void onMsgTabScrollTopEvent(MsgTabScrollTopEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ) {
            event.LIZ = true;
            C1I30.LIZIZ.LJI();
        }
    }

    @Subscribe
    public final void onFullChatFragmentShow(C1738320vEB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LJIIL && this.LJIILJJIL) {
            if (Intrinsics.areEqual(event.LIZ, "event_open")) {
                this.LJIILIIL = true;
            } else {
                if (!Intrinsics.areEqual(event.LIZ, "event_closed")) {
                    return;
                }
                this.LJIILIIL = false;
                LIZIZ();
            }
        }
    }

    public C2244581CmT(View view) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wa4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iw1);
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mq4);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1xy_res_0x7f0ab585);
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._36c_res_0x7f0ac376);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._22d_res_0x7f0abc85);
        this.LJ = textView2;
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nd__res_0x7f0a5a26);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 75));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 73));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 74));
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nd_);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._22c_res_0x7f0abc84);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 76));
        this.LJIIIZ = -1;
        if (LIZJ()) {
            textView.setVisibility(0);
            String strMomentPullTitleWidgetText = C2244591CmU.LIZIZ.momentPullTitleWidgetText();
            if (strMomentPullTitleWidgetText != null) {
                textView.setText(strMomentPullTitleWidgetText);
            }
            imageView.setVisibility(8);
        } else {
            if (C8284035j.LIZ()) {
                imageView.setImageResource(R.drawable.__res_0x7f082b80);
            }
            if (IMMessageTabBigFontOpt.LIZ() && imageView != null && (layoutParams = imageView.getLayoutParams()) != null) {
                AhaUtil.Companion.getClass();
                layoutParams.width = C1865690yXc.LJ(28.0f);
                layoutParams.height = C1865690yXc.LJ(28.0f);
            }
        }
        imageView2.setImageResource(R.drawable.__res_0x7f081dc7);
        imageView3.setImageResource(R.drawable.__res_0x7f081dc7);
        this.LJIIL = true;
        this.LJIILJJIL = true;
        BrandService brandService = BrandService.INSTANCE;
        brandService.getClass();
        Map<String, String> map = BrandService.LIZIZ;
        textView3.setText(brandService.getString(R.string.__res_0x7f112e6e, map));
        textView2.setText(brandService.getString(R.string.__res_0x7f112e6e, map));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(brandService.getString(R.string.__res_0x7f112d25, map));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(brandService.getString(R.string.__res_0x7f112d25, map));
        sb.append("，按钮");
        C1474405j9.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, StringBuilderCache.release(sb));
        EventBusWrapper.register(this);
    }

    public static void LIZ(C2244581CmT c2244581CmT, int i) {
        String string;
        String string2;
        if (i != c2244581CmT.LJIIIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeUiMode ");
            sb.append(c2244581CmT.LJIIIZ);
            sb.append(" -> ");
            sb.append(i);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        View view = (View) c2244581CmT.LJFF.getValue();
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        View view2 = c2244581CmT.LIZIZ;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        View view3 = c2244581CmT.LIZLLL;
                        if (view3 != null) {
                            view3.setVisibility(0);
                        }
                        TextView textView = c2244581CmT.LJ;
                        if (C8284035j.LIZ()) {
                            BrandService brandService = BrandService.INSTANCE;
                            brandService.getClass();
                            string2 = brandService.getString(R.string.__res_0x7f112e0d, BrandService.LIZIZ);
                        } else {
                            BrandService brandService2 = BrandService.INSTANCE;
                            brandService2.getClass();
                            string2 = brandService2.getString(R.string.__res_0x7f112e0c, BrandService.LIZIZ);
                        }
                        textView.setText(string2);
                    }
                } else {
                    c2244581CmT.LIZLLL.setAlpha(1.0f);
                    View view4 = (View) c2244581CmT.LJFF.getValue();
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                    View view5 = c2244581CmT.LIZIZ;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                    View view6 = c2244581CmT.LIZLLL;
                    if (view6 != null) {
                        view6.setVisibility(0);
                    }
                    TextView textView2 = c2244581CmT.LJ;
                    if (C8284035j.LIZ()) {
                        BrandService brandService3 = BrandService.INSTANCE;
                        brandService3.getClass();
                        string = brandService3.getString(R.string.__res_0x7f112e6f, BrandService.LIZIZ);
                    } else {
                        BrandService brandService4 = BrandService.INSTANCE;
                        brandService4.getClass();
                        string = brandService4.getString(R.string.__res_0x7f112e6e, BrandService.LIZIZ);
                    }
                    textView2.setText(string);
                }
            } else {
                View view7 = (View) c2244581CmT.LJFF.getValue();
                if (view7 != null) {
                    view7.setVisibility(8);
                }
                View view8 = c2244581CmT.LIZLLL;
                if (view8 != null) {
                    view8.setVisibility(8);
                }
                if (!c2244581CmT.LJIIJ) {
                    View view9 = c2244581CmT.LIZIZ;
                    if (view9 != null) {
                        view9.setVisibility(0);
                    }
                    c2244581CmT.LIZIZ.setAlpha(1.0f);
                }
            }
            c2244581CmT.LJIIIZ = i;
        }
    }
}

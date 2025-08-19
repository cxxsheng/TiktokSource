package X;

import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.feed.event.goodprice.enums.LocationType;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.fullproductinflow.view.titleview.InflowFullCardTitleView;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS89S1200000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DD4, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DD4 extends BubblePopupWindow {
    public final View LJIJI;
    public boolean LJIJJ;
    public C339620DCz LJIJJLI;
    public String LJIL;
    public final AObjectS143S0100000_3 LJJ;

    @Override // com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow
    public final void onDestroy() {
        ProductCardViewModel productCardViewModel;
        LiveData liveData;
        super.onDestroy();
        C339620DCz c339620DCz = this.LJIJJLI;
        if (c339620DCz != null && (productCardViewModel = c339620DCz.LJIJI) != null && (liveData = (LiveData) productCardViewModel.LIZJ.getValue()) != null) {
            liveData.removeObserver(this.LJJ);
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow, android.widget.PopupWindow
    public final void dismiss() {
        ProductCardViewModel productCardViewModel;
        LiveData liveData;
        if (!this.LJIJJ) {
            return;
        }
        this.LJIJJ = false;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
        C339620DCz c339620DCz = this.LJIJJLI;
        if (c339620DCz != null && (productCardViewModel = c339620DCz.LJIJI) != null && (liveData = (LiveData) productCardViewModel.LIZJ.getValue()) != null) {
            liveData.removeObserver(this.LJJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DD4(InflowFullCardTitleView parentView) {
        super(ExtKt.getActivity(parentView), false, true);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LJIJI = parentView;
        this.LJJ = new AObjectS143S0100000_3(this, 144);
    }

    public final void LJ(TextView textView, String str) {
        Typeface typefaceCreate;
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setText(str);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060af5));
        textView.setTextSize(13.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            typefaceCreate = Typeface.create(null, LivePhotoEditExperiments.DEFAULT, false);
        } else {
            typefaceCreate = Typeface.DEFAULT_BOLD;
        }
        textView.setTypeface(typefaceCreate);
    }

    public final void LJFF(Context context, C339620DCz inflowProduct) {
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZIZ3;
        Object objCreateFailure;
        int iIntValue;
        int i;
        C0DD1 c0dd1LJIIJJI;
        C0DD0 c0dd0LIZJ;
        String strLIZLLL;
        LifecycleOwner lifecycleOwner;
        ProductCardViewModel productCardViewModel;
        LiveData liveData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflowProduct, "inflowProduct");
        C0DD1 c0dd1LJIIJJI2 = inflowProduct.LJIIJJI();
        if (c0dd1LJIIJJI2 != null && (strLIZIZ = c0dd1LJIIJJI2.LIZIZ()) != null && strLIZIZ.length() != 0) {
            this.LJIJJLI = inflowProduct;
            C0DD0 c0dd0LIZJ2 = inflowProduct.LIZJ();
            String str = "";
            if (c0dd0LIZJ2 == null || (strLIZIZ2 = c0dd0LIZJ2.LIZIZ()) == null) {
                strLIZIZ2 = "";
            }
            this.LJIL = strLIZIZ2;
            Object context2 = this.LJIJI.getContext();
            if ((context2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context2) != null && (productCardViewModel = inflowProduct.LJIJI) != null && (liveData = (LiveData) productCardViewModel.LIZJ.getValue()) != null) {
                liveData.observe(lifecycleOwner, this.LJJ);
            }
            C339620DCz c339620DCz = this.LJIJJLI;
            if (c339620DCz != null && (c0dd0LIZJ = c339620DCz.LIZJ()) != null && (strLIZLLL = c0dd0LIZJ.LIZLLL()) != null) {
                str = strLIZLLL;
            }
            C339620DCz c339620DCz2 = this.LJIJJLI;
            if (c339620DCz2 != null && (c0dd1LJIIJJI = c339620DCz2.LJIIJJI()) != null) {
                strLIZIZ3 = c0dd1LJIIJJI.LIZIZ();
            } else {
                strLIZIZ3 = null;
            }
            LinearLayout linearLayout = new LinearLayout(this.LJIJI.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-2, -2));
            linearLayout.setGravity(16);
            TextView textView = new TextView(linearLayout.getContext());
            LJ(textView, textView.getContext().getString(R.string.__res_0x7f1127e1));
            textView.setPadding(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(11), C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(11));
            C321390Cc2.LIZIZ(textView, null, null, new ALambdaS89S1200000_7(textView, str, this, 2));
            linearLayout.addView(textView);
            View view = new View(linearLayout.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(C357840Dtj.LIZIZ(Double.valueOf(0.5d)), C357840Dtj.LIZIZ(12)));
            view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f081a26));
            linearLayout.addView(view);
            LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
            linearLayout2.setGravity(16);
            linearLayout2.setPadding(C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(11), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(11));
            TextView textView2 = new TextView(linearLayout2.getContext());
            LJ(textView2, textView2.getContext().getString(R.string.__res_0x7f1127ea));
            linearLayout2.addView(textView2);
            ImageView imageView = new ImageView(linearLayout2.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(C357840Dtj.LIZIZ(11), C357840Dtj.LIZIZ(11)));
            imageView.setBackground(ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f081a0e));
            linearLayout2.addView(imageView);
            C321390Cc2.LIZIZ(linearLayout2, null, null, new ALambdaS89S1200000_7(linearLayout2, this, strLIZIZ3, 3));
            linearLayout.addView(linearLayout2);
            try {
                setBubbleView(linearLayout, Boolean.TRUE);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.v.pop3.inf64", "spopv", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
            setBgColor(-1);
            setNeedPath(false);
            setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
            setOutsideTouchable(true);
            setFocusable(false);
            setInAnimTime(100L);
            setOutAnimTime(0L);
            setOutsideTouchable(true);
            setShadowLayerYOffset(8);
            setArrowVerticalSize(7);
            setArrowLongSize(20);
            setHorizontalPadding(0);
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LJIJI, iArr);
            Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr, 1);
            if (orNull != null) {
                iIntValue = orNull.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue - getHeightWithArrow() <= 0) {
                i = 80;
            } else {
                i = 48;
            }
            show(this.LJIJI, i, true);
            InflowFullProductTracker.LJIIJ(InflowFullProductTracker.LIZ, context, inflowProduct, "inflow_low_price_entrance_show", ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsKt.emptyList()), LocationType.INFLOW_MAIN_CARD_TITLE.getType(), "c12364.d636043", this.LJIL, inflowProduct.LIZIZ().LJIJJ);
            this.LJIJJ = true;
        }
    }
}

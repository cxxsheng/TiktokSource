package X;

import Y.AObjectS147S0100000_7;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.event.goodprice.enums.LocationType;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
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

/* renamed from: X.0DD5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DD5 extends BubblePopupWindow {
    public final View LJIJI;
    public boolean LJIJJ;
    public C0DE8 LJIJJLI;
    public String LJIL;
    public final AObjectS147S0100000_7 LJJ;

    @Override // com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow
    public final void onDestroy() {
        ProductFeedViewModel productFeedViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        super.onDestroy();
        C0DE8 c0de8 = this.LJIJJLI;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (mutableLiveData = productFeedViewModel.r) != null) {
            mutableLiveData.removeObserver(this.LJJ);
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow, android.widget.PopupWindow
    public final void dismiss() {
        ProductFeedViewModel productFeedViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        if (!this.LJIJJ) {
            return;
        }
        this.LJIJJ = false;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
        C0DE8 c0de8 = this.LJIJJLI;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (mutableLiveData = productFeedViewModel.r) != null) {
            mutableLiveData.removeObserver(this.LJJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DD5(View parentView) {
        super(ExtKt.getActivity(parentView), false, true);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LJIJI = parentView;
        this.LJJ = new AObjectS147S0100000_7(this, 109);
    }

    public final void LJFF(C0DE8 anchorInflowFeedItem) {
        PromotionProductStruct promotionInfo;
        PromotionProductExtraStruct extraInfo;
        String titleSearchSchema;
        String productId;
        String titleSearchSchema2;
        Object objCreateFailure;
        int iIntValue;
        int i;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo2;
        PromotionProductExtraStruct extraInfo2;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo;
        String title;
        LifecycleOwner lifecycleOwner;
        ProductFeedViewModel productFeedViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        PromotionProductStruct promotionInfo4;
        PromotionProductBaseStruct baseInfo2;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        Promotion promotionLJFF3 = anchorInflowFeedItem.LJFF();
        if (promotionLJFF3 != null && (promotionInfo = promotionLJFF3.getPromotionInfo()) != null && (extraInfo = promotionInfo.getExtraInfo()) != null && (titleSearchSchema = extraInfo.getTitleSearchSchema()) != null && titleSearchSchema.length() != 0) {
            this.LJIJJLI = anchorInflowFeedItem;
            Promotion promotionLJFF4 = anchorInflowFeedItem.LJFF();
            String str = "";
            if (promotionLJFF4 == null || (promotionInfo4 = promotionLJFF4.getPromotionInfo()) == null || (baseInfo2 = promotionInfo4.getBaseInfo()) == null || (productId = baseInfo2.getProductId()) == null) {
                productId = "";
            }
            this.LJIL = productId;
            Object context = this.LJIJI.getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (productFeedViewModel = anchorInflowFeedItem.LJIJ) != null && (mutableLiveData = productFeedViewModel.r) != null) {
                mutableLiveData.observe(lifecycleOwner, this.LJJ);
            }
            C0DE8 c0de8 = this.LJIJJLI;
            if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo3 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo = promotionInfo3.getBaseInfo()) != null && (title = baseInfo.getTitle()) != null) {
                str = title;
            }
            C0DE8 c0de82 = this.LJIJJLI;
            if (c0de82 != null && (promotionLJFF = c0de82.LJFF()) != null && (promotionInfo2 = promotionLJFF.getPromotionInfo()) != null && (extraInfo2 = promotionInfo2.getExtraInfo()) != null) {
                titleSearchSchema2 = extraInfo2.getTitleSearchSchema();
            } else {
                titleSearchSchema2 = null;
            }
            LinearLayout linearLayout = new LinearLayout(this.LJIJI.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-2, -2));
            linearLayout.setGravity(16);
            TextView textView = new TextView(linearLayout.getContext());
            LJ(textView, textView.getContext().getString(R.string.__res_0x7f1127e1));
            textView.setPadding(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(11), C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(11));
            C321390Cc2.LIZIZ(textView, null, null, new ALambdaS89S1200000_7(textView, str, this, 6));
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
            C321390Cc2.LIZIZ(linearLayout2, null, null, new ALambdaS89S1200000_7(linearLayout2, this, titleSearchSchema2, 7));
            linearLayout.addView(linearLayout2);
            try {
                setBubbleView(linearLayout, Boolean.TRUE);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.w.pop3.inf49", "spopv", "java/lang/Throwable", ProfileManager.VERSION);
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
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            String jSONString = ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsKt.emptyList());
            String type = LocationType.INFLOW_MAIN_CARD_TITLE.getType();
            String str2 = this.LJIL;
            String str3 = anchorInflowFeedItem.LJIJJ;
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJJ("inflow_low_price_entrance_show", anchorInflowFeedItem, jSONString, type, "c12364.d636043", str2, str3);
            this.LJIJJ = true;
        }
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
}

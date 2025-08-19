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
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS89S1200000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0DD9, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DD9 extends BubblePopupWindow {
    public final View LJIJI;
    public final C0DDB LJIJJ;
    public boolean LJIJJLI;
    public C0DE8 LJIL;
    public String LJJ;
    public String LJJI;
    public final AObjectS147S0100000_7 LJJIFFI;

    @Override // com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow
    public final void onDestroy() {
        ProductFeedViewModel productFeedViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        super.onDestroy();
        this.LJIJJ.LIZ();
        C0DE8 c0de8 = this.LJIL;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (mutableLiveData = productFeedViewModel.r) != null) {
            mutableLiveData.removeObserver(this.LJJIFFI);
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow, android.widget.PopupWindow
    public final void dismiss() {
        ProductFeedViewModel productFeedViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        if (!this.LJIJJLI) {
            return;
        }
        this.LJIJJLI = false;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
        this.LJIJJ.LIZ();
        C0DE8 c0de8 = this.LJIL;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (mutableLiveData = productFeedViewModel.r) != null) {
            mutableLiveData.removeObserver(this.LJJIFFI);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DD9(View parentView, C339630DDa iinflowHeadImageSearchPopupView) {
        super(ExtKt.getActivity(parentView), false, true);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(iinflowHeadImageSearchPopupView, "iinflowHeadImageSearchPopupView");
        this.LJIJI = parentView;
        this.LJIJJ = iinflowHeadImageSearchPopupView;
        this.LJJIFFI = new AObjectS147S0100000_7(this, 108);
    }

    public final void LJ(final C0DE8 anchorInflowFeedItem, String str) {
        PromotionProductStruct promotionInfo;
        PromotionProductExtraStruct extraInfo;
        String imgSearchSchema;
        String productId;
        String imgSearchSchema2;
        Typeface typefaceCreate;
        Object objCreateFailure;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo2;
        PromotionProductExtraStruct extraInfo2;
        LifecycleOwner lifecycleOwner;
        ProductFeedViewModel productFeedViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        Promotion promotionLJFF2 = anchorInflowFeedItem.LJFF();
        if (promotionLJFF2 != null && (promotionInfo = promotionLJFF2.getPromotionInfo()) != null && (extraInfo = promotionInfo.getExtraInfo()) != null && (imgSearchSchema = extraInfo.getImgSearchSchema()) != null && imgSearchSchema.length() != 0) {
            this.LJIL = anchorInflowFeedItem;
            Promotion promotionLJFF3 = anchorInflowFeedItem.LJFF();
            if (promotionLJFF3 == null || (promotionInfo3 = promotionLJFF3.getPromotionInfo()) == null || (baseInfo = promotionInfo3.getBaseInfo()) == null || (productId = baseInfo.getProductId()) == null) {
                productId = "";
            }
            this.LJJ = productId;
            this.LJJI = str;
            Object context = this.LJIJI.getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (productFeedViewModel = anchorInflowFeedItem.LJIJ) != null && (mutableLiveData = productFeedViewModel.r) != null) {
                mutableLiveData.observe(lifecycleOwner, this.LJJIFFI);
            }
            C0DE8 c0de8 = this.LJIL;
            if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF.getPromotionInfo()) != null && (extraInfo2 = promotionInfo2.getExtraInfo()) != null) {
                imgSearchSchema2 = extraInfo2.getImgSearchSchema();
            } else {
                imgSearchSchema2 = null;
            }
            LinearLayout linearLayout = new LinearLayout(this.LJIJI.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-2, C357840Dtj.LIZIZ(40)));
            linearLayout.setPadding(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(11), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(11));
            linearLayout.setGravity(16);
            ImageView imageView = new ImageView(linearLayout.getContext());
            linearLayout.setGravity(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(16)));
            int i = Build.VERSION.SDK_INT;
            imageView.setBackground(ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f081950));
            linearLayout.addView(imageView);
            TextView textView = new TextView(linearLayout.getContext());
            textView.setGravity(16);
            textView.setPadding(C357840Dtj.LIZIZ(4), 0, C357840Dtj.LIZIZ(2), 0);
            String string = textView.getContext().getString(R.string.__res_0x7f1127eb);
            textView.setIncludeFontPadding(false);
            textView.setGravity(16);
            textView.setText(string);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060af5));
            textView.setTextSize(13.0f);
            if (i >= 28) {
                typefaceCreate = Typeface.create(null, LivePhotoEditExperiments.DEFAULT, false);
            } else {
                typefaceCreate = Typeface.DEFAULT_BOLD;
            }
            textView.setTypeface(typefaceCreate);
            linearLayout.addView(textView);
            ImageView imageView2 = new ImageView(linearLayout.getContext());
            linearLayout.setGravity(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, new ViewGroup.LayoutParams(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12)));
            imageView2.setBackground(ContextCompat.getDrawable(imageView2.getContext(), R.drawable.__res_0x7f081a0e));
            linearLayout.addView(imageView2);
            C321390Cc2.LIZIZ(linearLayout, null, null, new ALambdaS89S1200000_7(linearLayout, this, imgSearchSchema2, 5));
            try {
                setBubbleView(linearLayout, Boolean.TRUE);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.w.pop3.inf40", "spopv", "java/lang/Throwable", ProfileManager.VERSION);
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
            setShadowLayerYOffset(0);
            setOutsideTouchable(true);
            setFocusable(false);
            setInAnimTime(100L);
            setOutAnimTime(0L);
            setOutsideTouchable(true);
            setArrowVerticalSize(7);
            setArrowLongSize(19);
            setHorizontalPadding(0);
            TimonTransmit.android_view_View_post(this.LJIJI, new Runnable() { // from class: X.0DDA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0DD9 c0dd9 = this.a;
                    c0dd9.show(c0dd9.LJIJI, C357840Dtj.LIZIZ(Double.valueOf(-1.5d)), 0, C357840Dtj.LIZIZ(2), 80);
                    FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                    C0DE8 c0de82 = anchorInflowFeedItem;
                    String jSONString = ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsKt.emptyList());
                    String type = LocationType.INFLOW_MAIN_CARD_IMAGE.getType();
                    String str2 = this.a.LJJ;
                    String str3 = anchorInflowFeedItem.LJIJJ;
                    feedProductEventTracker.getClass();
                    FeedProductEventTracker.LJJ("inflow_low_price_entrance_show", c0de82, jSONString, type, "c12364.d801587", str2, str3);
                    this.a.LJIJJLI = true;
                }
            });
        }
    }
}

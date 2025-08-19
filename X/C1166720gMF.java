package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ImageSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.gold.api.SearchExcitationResult;
import com.ss.android.ugc.aweme.search.mob.goldcoin.SearchCoinToastShowEvent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gMF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166720gMF {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v72, types: [T, java.lang.Integer] */
    public static void LIZ(SearchExcitationResult searchExcitationResult, String str) {
        CharSequence charSequence;
        String str2;
        Intrinsics.checkNotNullParameter(searchExcitationResult, "searchExcitationResult");
        C1166680gMB c1166680gMBLJJLIIIJLJLI = searchExcitationResult.LJJLIIIJLJLI();
        if (c1166680gMBLJJLIIIJLJLI == null) {
            return;
        }
        if (c1166680gMBLJJLIIIJLJLI.LIZLLL() == 0) {
            String string = C817760Vvn.LJ().getString(R.string.__res_0x7f1179a6, String.valueOf(c1166680gMBLJJLIIIJLJLI.LIZ()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            SpannableString spannableString = new SpannableString(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0, 2, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, 2, 33);
            final float fApplyDimension = TypedValue.applyDimension(2, 18.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new MetricAffectingSpan(fApplyDimension) { // from class: X.0XD0
                public final float a;

                {
                    this.a = fApplyDimension;
                }

                @Override // android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    int i = textPaint.baselineShift;
                    float fDescent = textPaint.descent();
                    float textSize = textPaint.getTextSize();
                    textPaint.setTextSize(this.a);
                    float fDescent2 = textPaint.descent();
                    textPaint.setTextSize(textSize);
                    textPaint.baselineShift = i + ((int) (fDescent - fDescent2));
                }

                @Override // android.text.style.MetricAffectingSpan
                public final void updateMeasureState(TextPaint textPaint) {
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    int i = textPaint.baselineShift;
                    float fDescent = textPaint.descent();
                    float textSize = textPaint.getTextSize();
                    textPaint.setTextSize(this.a);
                    float fDescent2 = textPaint.descent();
                    textPaint.setTextSize(textSize);
                    textPaint.baselineShift = i + ((int) (fDescent - fDescent2));
                }
            }, 0, 2, 33);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Rect rect = new Rect();
            rect.top = 0;
            rect.left = 0;
            rect.bottom = 0;
            rect.right = (int) C850710XIs.LIZIZ(2);
            shapeDrawable.setBounds(rect);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(shapeDrawable), 2, 3, 33);
            charSequence = spannableString;
        } else {
            ?? string2 = C817760Vvn.LJ().getString(R.string.__res_0x7f1179a8, String.valueOf(c1166680gMBLJJLIIIJLJLI.LIZIZ()));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = string2;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = objectRef.element;
            }
            callScope.getCallResult();
            charSequence = (CharSequence) objectRef.element;
        }
        String strLJII = c1166680gMBLJJLIIIJLJLI.LJII();
        long jLIZJ = c1166680gMBLJJLIIIJLJLI.LIZJ();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        View viewInflate = LayoutInflater.from(applicationContext).inflate(R.layout.__res_0x7f0d3018, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sf_res_0x7f0aae5e)).setText(charSequence);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0si_res_0x7f0aae61)).setText(strLJII);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0si_res_0x7f0aae61).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sf_res_0x7f0aae5e).setVisibility(0);
        if (jLIZJ > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sg_res_0x7f0aae5f).setVisibility(0);
            String strValueOf = String.valueOf(jLIZJ);
            String string3 = C817760Vvn.LJ().getString(R.string.__res_0x7f1179a9, strValueOf);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            SpannableString spannableString2 = new SpannableString(string3);
            final float fApplyDimension2 = TypedValue.applyDimension(2, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 1, strValueOf.length() + 1, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new StyleSpan(1), 1, strValueOf.length() + 1, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new MetricAffectingSpan(fApplyDimension2) { // from class: X.0XD0
                public final float a;

                {
                    this.a = fApplyDimension2;
                }

                @Override // android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    int i = textPaint.baselineShift;
                    float fDescent = textPaint.descent();
                    float textSize = textPaint.getTextSize();
                    textPaint.setTextSize(this.a);
                    float fDescent2 = textPaint.descent();
                    textPaint.setTextSize(textSize);
                    textPaint.baselineShift = i + ((int) (fDescent - fDescent2));
                }

                @Override // android.text.style.MetricAffectingSpan
                public final void updateMeasureState(TextPaint textPaint) {
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    int i = textPaint.baselineShift;
                    float fDescent = textPaint.descent();
                    float textSize = textPaint.getTextSize();
                    textPaint.setTextSize(this.a);
                    float fDescent2 = textPaint.descent();
                    textPaint.setTextSize(textSize);
                    textPaint.baselineShift = i + ((int) (fDescent - fDescent2));
                }
            }, 0, 1, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new MetricAffectingSpan(fApplyDimension2) { // from class: X.0XD0
                public final float a;

                {
                    this.a = fApplyDimension2;
                }

                @Override // android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    int i = textPaint.baselineShift;
                    float fDescent = textPaint.descent();
                    float textSize = textPaint.getTextSize();
                    textPaint.setTextSize(this.a);
                    float fDescent2 = textPaint.descent();
                    textPaint.setTextSize(textSize);
                    textPaint.baselineShift = i + ((int) (fDescent - fDescent2));
                }

                @Override // android.text.style.MetricAffectingSpan
                public final void updateMeasureState(TextPaint textPaint) {
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    int i = textPaint.baselineShift;
                    float fDescent = textPaint.descent();
                    float textSize = textPaint.getTextSize();
                    textPaint.setTextSize(this.a);
                    float fDescent2 = textPaint.descent();
                    textPaint.setTextSize(textSize);
                    textPaint.baselineShift = i + ((int) (fDescent - fDescent2));
                }
            }, strValueOf.length() + 1, string3.length(), 33);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sh_res_0x7f0aae60)).setText(spannableString2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sh_res_0x7f0aae60);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(applicationContext, 20.0f));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r__res_0x7f0aae51);
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Integer.valueOf(R.drawable.__res_0x7f085531);
            }
            imageView.setImageResource(((Number) callScope2.getCallResult().value).intValue());
        } else {
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r__res_0x7f0aae51);
            CallScope callScope3 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope3.getHasMatched()) {
                callScope3.getCallResult().value = Integer.valueOf(R.drawable.__res_0x7f08552f);
            }
            imageView2.setImageResource(((Number) callScope3.getCallResult().value).intValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sg_res_0x7f0aae5f).setVisibility(8);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
        gradientDrawable2.setCornerRadius(UIUtils.dip2Px(applicationContext, 12.0f));
        viewInflate.setBackground(gradientDrawable2);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        final PopupToast popupToast = new PopupToast(currentActivity, viewInflate);
        popupToast.showToast(0, 0, 17, popupToast.getLENGTH_SHORT());
        if (currentActivity instanceof LifecycleOwner) {
            ((LifecycleOwner) currentActivity).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0LXw
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("popupToast dismiss due to activity destroy, ");
                    sb.append(popupToast);
                    ALog.i("SearchGold", StringBuilderCache.release(sb));
                    popupToast.hidePopupToast();
                }
            });
        }
        String param = C1IUN.LIZJ.LLLLZI().getGoldTaskTypeParam();
        SearchCoinToastShowEvent searchCoinToastShowEvent = new SearchCoinToastShowEvent();
        String str3 = "0";
        if (c1166680gMBLJJLIIIJLJLI.LIZLLL() != 0) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        searchCoinToastShowEvent.LJJI("task_status", str2);
        String param2 = String.valueOf(c1166680gMBLJJLIIIJLJLI.LIZIZ());
        Intrinsics.checkNotNullParameter(param2, "param");
        searchCoinToastShowEvent.LJJI("coin_amt", param2);
        searchCoinToastShowEvent.LJJLL(str);
        Intrinsics.checkNotNullParameter(param, "param");
        searchCoinToastShowEvent.LJJI("task_type", param);
        if (!Intrinsics.areEqual(param, "search_ad")) {
            str3 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        searchCoinToastShowEvent.LJJI("search_ad_coin", str3);
        searchCoinToastShowEvent.post();
        CallScope callScope4 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope4.getHasMatched()) {
            callScope4.getCallResult().value = Unit.INSTANCE;
        }
        callScope4.getCallResult();
    }
}

package com.bytedance.android.format.profile;

import X.C071K;
import X.C12M5;
import X.C1621630sBy;
import X.C21621519co;
import X.C2277901Dz7;
import X.C2359291HGy;
import X.C300830Bjy;
import X.C300850Bk0;
import X.C902903Ya;
import X.InterfaceC13358054n;
import X.InterfaceC21621619cp;
import X.InterpolatorC300840Bjz;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS17S0200100_2;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import Y.AUListenerS212S0200000_6;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.model.GetFormatProfileDataResponse;
import com.bytedance.android.format.model.UrlStruct;
import com.bytedance.android.format.profile.FormatProfileDialog;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class FormatProfileDialog extends DialogFragment {
    public static final C300830Bjy Companion = new Object() { // from class: X.0Bjy
    };
    public long avatarUid;
    public long botId;
    public final int buttonHorizontalMargin;
    public final int buttonWidthWhenFollowed;
    public ConstraintLayout clButton;
    public ConstraintLayout clButtonFollowContainer;
    public FrameLayout closeButton;
    public View contentView;
    public HashMap<String, String> extra;
    public final int followButtonWidth;
    public long formatId;
    public HSImageView ivAiIcon;
    public HSImageView ivButtonFollowIcon;
    public int mFollowStatus;
    public final int marginBetweenTwoButton;
    public FormatProfileInfoView profileInfoView;
    public AppCompatTextView tvButtonAction;
    public AppCompatTextView tvButtonFollowText;
    public final int unfollowButtonWidth;
    public long userCount;
    public final CompositeDisposable cd = new CompositeDisposable();
    public boolean isGoToCreatorProfile = true;
    public String conversationId = "";
    public String enterFrom = "";
    public String enterMethod = "";
    public String actionType = "";
    public String logExtra = "";
    public String avatarAliasName = "";
    public String nickName = "";
    public String discussionTopic = "";
    public String iconUrl = "";

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.cd.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        setNavigationBarColor(R.color.__res_0x7f060c4f);
    }

    private final void initWindow() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.gravity = 80;
                attributes.height = -2;
            }
            if (window != null) {
                window.setAttributes(attributes);
                window.setDimAmount(0.5f);
            }
        }
    }

    public FormatProfileDialog() {
        int iDp2px = DuxUnitExtensionKt.dp2px(16) * 2;
        this.buttonHorizontalMargin = iDp2px;
        int iDp2px2 = DuxUnitExtensionKt.dp2px(8);
        this.marginBetweenTwoButton = iDp2px2;
        int iDp2px3 = DuxUnitExtensionKt.dp2px(44);
        this.followButtonWidth = iDp2px3;
        this.buttonWidthWhenFollowed = ((C1621630sBy.LJJI() - iDp2px) - iDp2px2) - iDp2px3;
        this.unfollowButtonWidth = ((C1621630sBy.LJJI() - iDp2px) - iDp2px2) / 2;
    }

    private final void changeToUnFollow() {
        String string;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        HSImageView hSImageView = this.ivButtonFollowIcon;
        ConstraintLayout constraintLayout = null;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivButtonFollowIcon");
            hSImageView = null;
        }
        hSImageView.setVisibility(8);
        AppCompatTextView appCompatTextView = this.tvButtonFollowText;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView = null;
        }
        appCompatTextView.setVisibility(0);
        AppCompatTextView appCompatTextView2 = this.tvButtonFollowText;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView2 = null;
        }
        Context context = getContext();
        if (context == null || (string = context.getString(R.string.__res_0x7f11976c)) == null) {
            string = "";
        }
        appCompatTextView2.setText(string);
        AppCompatTextView appCompatTextView3 = this.tvButtonFollowText;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView3 = null;
        }
        ViewGroup.LayoutParams layoutParams = appCompatTextView3.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams3.setMarginStart(DuxUnitExtensionKt.dp2px(0));
            AppCompatTextView appCompatTextView4 = this.tvButtonFollowText;
            if (appCompatTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
                appCompatTextView4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView4, marginLayoutParams3);
        }
        AppCompatTextView appCompatTextView5 = this.tvButtonFollowText;
        if (appCompatTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView5 = null;
        }
        appCompatTextView5.setAlpha(1.0f);
        ConstraintLayout constraintLayout2 = this.clButtonFollowContainer;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
            constraintLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = constraintLayout2.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams2.width = this.unfollowButtonWidth;
            ConstraintLayout constraintLayout3 = this.clButtonFollowContainer;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
                constraintLayout3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, marginLayoutParams2);
        }
        ConstraintLayout constraintLayout4 = this.clButton;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButton");
            constraintLayout4 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = constraintLayout4.getLayoutParams();
        if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams.width = this.unfollowButtonWidth;
            ConstraintLayout constraintLayout5 = this.clButton;
            if (constraintLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clButton");
            } else {
                constraintLayout = constraintLayout5;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, marginLayoutParams);
        }
    }

    private final void logCancelFollow() {
        HashMap map = new HashMap();
        map.put("enter_from", this.enterFrom);
        map.put("enter_method", this.enterMethod);
        map.put("format_owner_id", String.valueOf(this.avatarUid));
        map.put("format_id", String.valueOf(this.formatId));
        map.put("format_digital_human_id", String.valueOf(this.botId));
        try {
            JSONObject jSONObject = new JSONObject(URLDecoder.decode(this.logExtra));
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next, ""));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.pr.for26", "logCancelFollow", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C2359291HGy.LIZLLL().sendLogNoPrefix("follow_cancel", map, new Object[0]);
    }

    private final void logEntranceShow() {
        HashMap map = new HashMap();
        map.put("enter_from", this.enterFrom);
        map.put("enter_method", this.enterMethod);
        map.put("format_owner_id", String.valueOf(this.avatarUid));
        map.put("format_id", String.valueOf(this.formatId));
        map.put("format_digital_human_id", String.valueOf(this.botId));
        try {
            JSONObject jSONObject = new JSONObject(URLDecoder.decode(this.logExtra));
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next, ""));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.pr.for26", "lents", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C2359291HGy.LIZLLL().sendLogNoPrefix("format_entrance_show", map, new Object[0]);
    }

    private final void logFollow() {
        HashMap map = new HashMap();
        map.put("enter_from", this.enterFrom);
        map.put("enter_method", this.enterMethod);
        map.put("format_owner_id", String.valueOf(this.avatarUid));
        map.put("format_id", String.valueOf(this.formatId));
        map.put("format_digital_human_id", String.valueOf(this.botId));
        try {
            JSONObject jSONObject = new JSONObject(URLDecoder.decode(this.logExtra));
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next, ""));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.pr.for26", "lfol", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C2359291HGy.LIZLLL().sendLogNoPrefix("follow", map, new Object[0]);
    }

    public final void changeToRequesting() {
        String string;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        HSImageView hSImageView = this.ivButtonFollowIcon;
        ConstraintLayout constraintLayout = null;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivButtonFollowIcon");
            hSImageView = null;
        }
        hSImageView.setVisibility(8);
        AppCompatTextView appCompatTextView = this.tvButtonFollowText;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView = null;
        }
        Context context = getContext();
        if (context == null || (string = context.getString(R.string.__res_0x7f119769)) == null) {
            string = "";
        }
        appCompatTextView.setText(string);
        AppCompatTextView appCompatTextView2 = this.tvButtonFollowText;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView2 = null;
        }
        appCompatTextView2.setAlpha(0.34f);
        AppCompatTextView appCompatTextView3 = this.tvButtonFollowText;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView3 = null;
        }
        ViewGroup.LayoutParams layoutParams = appCompatTextView3.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams3.setMarginStart(DuxUnitExtensionKt.dp2px(0));
            AppCompatTextView appCompatTextView4 = this.tvButtonFollowText;
            if (appCompatTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
                appCompatTextView4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView4, marginLayoutParams3);
        }
        ConstraintLayout constraintLayout2 = this.clButtonFollowContainer;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
            constraintLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = constraintLayout2.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams2.width = this.unfollowButtonWidth;
            ConstraintLayout constraintLayout3 = this.clButtonFollowContainer;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
                constraintLayout3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, marginLayoutParams2);
        }
        ConstraintLayout constraintLayout4 = this.clButton;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButton");
            constraintLayout4 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = constraintLayout4.getLayoutParams();
        if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams.width = this.unfollowButtonWidth;
            ConstraintLayout constraintLayout5 = this.clButton;
            if (constraintLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clButton");
            } else {
                constraintLayout = constraintLayout5;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, marginLayoutParams);
        }
    }

    public final void startFollowAnim() {
        AppCompatTextView appCompatTextView = this.tvButtonFollowText;
        ConstraintLayout constraintLayout = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatTextView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.25f, 0.1f, 0.25f, 1.0f));
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        C902903Ya.LIZ(objectAnimatorOfFloat, new ALambdaS890S0100000_6(this, 8));
        ConstraintLayout constraintLayout2 = this.clButtonFollowContainer;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
            constraintLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(((ViewGroup.MarginLayoutParams) layoutParams2).width, this.followButtonWidth);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(new InterpolatorC300840Bjz(0.25f, 0.1f, 0.25f, 1.0f));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS212S0200000_6(layoutParams2, this, 1));
        ConstraintLayout constraintLayout3 = this.clButton;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButton");
        } else {
            constraintLayout = constraintLayout3;
        }
        ViewGroup.LayoutParams layoutParams3 = constraintLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(((ViewGroup.MarginLayoutParams) layoutParams4).width, this.buttonWidthWhenFollowed);
        valueAnimatorOfInt2.setDuration(300L);
        valueAnimatorOfInt2.setInterpolator(new InterpolatorC300840Bjz(0.25f, 0.1f, 0.25f, 1.0f));
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS212S0200000_6(layoutParams4, this, 0));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfInt, valueAnimatorOfInt2);
        animatorSet.start();
    }

    public final void startUnFollowAnim() {
        AppCompatTextView appCompatTextView = this.tvButtonFollowText;
        ConstraintLayout constraintLayout = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatTextView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.25f, 0.1f, 0.25f, 1.0f));
        HSImageView hSImageView = this.ivButtonFollowIcon;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivButtonFollowIcon");
            hSImageView = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(hSImageView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(100L);
        objectAnimatorOfFloat2.setInterpolator(new InterpolatorC300840Bjz(0.25f, 0.1f, 0.25f, 1.0f));
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        C902903Ya.LIZ(objectAnimatorOfFloat2, new ALambdaS479S0200000_6(this, objectAnimatorOfFloat, 0));
        ConstraintLayout constraintLayout2 = this.clButtonFollowContainer;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
            constraintLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(((ViewGroup.MarginLayoutParams) layoutParams2).width, this.unfollowButtonWidth);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(new InterpolatorC300840Bjz(0.25f, 0.1f, 0.25f, 1.0f));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS212S0200000_6(layoutParams2, this, 3));
        ConstraintLayout constraintLayout3 = this.clButton;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButton");
        } else {
            constraintLayout = constraintLayout3;
        }
        ViewGroup.LayoutParams layoutParams3 = constraintLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(((ViewGroup.MarginLayoutParams) layoutParams4).width, this.unfollowButtonWidth);
        valueAnimatorOfInt2.setDuration(300L);
        valueAnimatorOfInt2.setInterpolator(new InterpolatorC300840Bjz(0.25f, 0.1f, 0.25f, 1.0f));
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS212S0200000_6(layoutParams4, this, 2));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat2, valueAnimatorOfInt, valueAnimatorOfInt2);
        animatorSet.start();
    }

    private final void initData() {
        String string;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Observable<C12M5<GetFormatProfileDataResponse>> observableError;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        String string2;
        FrameLayout frameLayout = this.closeButton;
        ConstraintLayout constraintLayout = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeButton");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS16S0200000_2(frameLayout, this, 12));
        String str = "";
        if (this.isGoToCreatorProfile) {
            HSImageView hSImageView = this.ivAiIcon;
            if (hSImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAiIcon");
                hSImageView = null;
            }
            hSImageView.setVisibility(8);
            AppCompatTextView appCompatTextView = this.tvButtonAction;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvButtonAction");
                appCompatTextView = null;
            }
            Context context = getContext();
            if (context != null && (string2 = context.getString(R.string.__res_0x7f119765)) != null) {
                str = string2;
            }
            appCompatTextView.setText(str);
            ConstraintLayout constraintLayout2 = this.clButton;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clButton");
                constraintLayout2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout2, new ACListenerS40S0100000_2(this, 66));
        } else {
            HSImageView hSImageView2 = this.ivAiIcon;
            if (hSImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAiIcon");
                hSImageView2 = null;
            }
            hSImageView2.setVisibility(0);
            AppCompatTextView appCompatTextView2 = this.tvButtonAction;
            if (appCompatTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvButtonAction");
                appCompatTextView2 = null;
            }
            Context context2 = getContext();
            if (context2 != null && (string = context2.getString(R.string.__res_0x7f119766)) != null) {
                str = string;
            }
            appCompatTextView2.setText(str);
        }
        int i = this.mFollowStatus;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    ConstraintLayout constraintLayout3 = this.clButtonFollowContainer;
                    if (constraintLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
                        constraintLayout3 = null;
                    }
                    constraintLayout3.setVisibility(8);
                    ConstraintLayout constraintLayout4 = this.clButton;
                    if (constraintLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clButton");
                        constraintLayout4 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = constraintLayout4.getLayoutParams();
                    if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams3.width = -1;
                        ConstraintLayout constraintLayout5 = this.clButton;
                        if (constraintLayout5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("clButton");
                            constraintLayout5 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout5, marginLayoutParams3);
                    }
                } else {
                    changeToRequesting();
                }
            } else {
                changeToUnFollow();
            }
        } else {
            HSImageView hSImageView3 = this.ivButtonFollowIcon;
            if (hSImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivButtonFollowIcon");
                hSImageView3 = null;
            }
            hSImageView3.setVisibility(0);
            AppCompatTextView appCompatTextView3 = this.tvButtonFollowText;
            if (appCompatTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
                appCompatTextView3 = null;
            }
            appCompatTextView3.setVisibility(8);
            ConstraintLayout constraintLayout6 = this.clButtonFollowContainer;
            if (constraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
                constraintLayout6 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = constraintLayout6.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.width = -2;
                ConstraintLayout constraintLayout7 = this.clButtonFollowContainer;
                if (constraintLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
                    constraintLayout7 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout7, marginLayoutParams2);
            }
            ConstraintLayout constraintLayout8 = this.clButton;
            if (constraintLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clButton");
                constraintLayout8 = null;
            }
            ViewGroup.LayoutParams layoutParams3 = constraintLayout8.getLayoutParams();
            if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.width = this.buttonWidthWhenFollowed;
                ConstraintLayout constraintLayout9 = this.clButton;
                if (constraintLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clButton");
                    constraintLayout9 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout9, marginLayoutParams);
            }
        }
        ConstraintLayout constraintLayout10 = this.clButtonFollowContainer;
        if (constraintLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clButtonFollowContainer");
        } else {
            constraintLayout = constraintLayout10;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS19S0200000_6(constraintLayout, this, 8));
        FormatApi formatApi = C2277901Dz7.LIZ;
        long j = this.avatarUid;
        FormatApi formatApi2 = C2277901Dz7.LIZ;
        if (formatApi2 == null || (observableError = formatApi2.getProfileData(j, 0L)) == null) {
            observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        RxUtilKt.LIZIZ(observableError.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 7), 1), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(8), 1)), this.cd);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120bd7);
    }

    @JvmStatic
    public static final FormatProfileDialog newInstance(Bundle bundle) {
        Companion.getClass();
        FormatProfileDialog formatProfileDialog = new FormatProfileDialog();
        if (bundle == null) {
            bundle = new Bundle();
        }
        formatProfileDialog.setArguments(bundle);
        return formatProfileDialog;
    }

    private final void setNavigationBarColor(int i) {
        Window window;
        Window window2;
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
        }
    }

    public final void showUnfollowDialog(Function0<Unit> function0) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title("确定不再关注分身的创建者吗？");
        duxAlertDialogBuilder.negativeButton("取消", AFLambdaS417S0000000_4.get$arr$(1));
        duxAlertDialogBuilder.positiveButton("确定", new ALambdaS939S0100000_2(function0, (Function0<Unit>) 1));
        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        duxAlertDialogLIZ.setCancelable(true);
        duxAlertDialogLIZ.setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
    }

    private final void goFormat(String str) {
        Uri.Builder builderBuildUpon = Uri.parse("aweme://webcast_format").buildUpon();
        builderBuildUpon.appendQueryParameter("format_id", String.valueOf(this.formatId));
        builderBuildUpon.appendQueryParameter("enter_from", this.enterFrom);
        builderBuildUpon.appendQueryParameter("enter_method", this.enterMethod);
        builderBuildUpon.appendQueryParameter("action_type", this.actionType);
        builderBuildUpon.appendQueryParameter("log_extra", this.logExtra);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("query", str);
                Result.m1866constructorimpl(builderBuildUpon.appendQueryParameter("sayhi_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.for.pr.for26", "gofor", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        SmartRouter.buildRoute(getContext(), builderBuildUpon.build().toString()).open();
    }

    public final void requestFollowOrUnFollow(int i) {
        String str;
        String str2;
        String str3;
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        C300850Bk0 c300850Bk0 = new C300850Bk0(String.valueOf(this.avatarUid), i);
        HashMap<String, String> map = this.extra;
        String str4 = "";
        if (map == null || (str = map.get("format_chat_id")) == null) {
            str = "";
        }
        HashMap<String, String> map2 = this.extra;
        if (map2 == null || (str2 = map2.get("format_enter_from")) == null) {
            str2 = "";
        }
        HashMap<String, String> map3 = this.extra;
        if (map3 != null && (str3 = map3.get("format_enter_method")) != null) {
            str4 = str3;
        }
        C21621519co c21621519co = new C21621519co("format", "info_card", str, str2, str4);
        if (!NetworkUtils.LJ(getContext())) {
            ToastUtil.centerToast("网络错误");
        } else if (iFormatOuterServiceLJIIIIZZ != null) {
            iFormatOuterServiceLJIIIIZZ.LIZ(c21621519co, c300850Bk0, new InterfaceC21621619cp() { // from class: X.0BGX
                @Override // X.InterfaceC21621619cp
                public final void LIZJ() {
                    String string;
                    this.LIZ.changeToRequesting();
                    FormatProfileDialog formatProfileDialog = this.LIZ;
                    formatProfileDialog.mFollowStatus = 3;
                    Context context = formatProfileDialog.getContext();
                    if (context == null || (string = context.getString(R.string.__res_0x7f11975d)) == null) {
                        string = "";
                    }
                    ToastUtil.centerToast(string);
                }

                @Override // X.InterfaceC21621619cp
                public final void LIZLLL() {
                    String string;
                    this.LIZ.startUnFollowAnim();
                    FormatProfileDialog formatProfileDialog = this.LIZ;
                    formatProfileDialog.mFollowStatus = 2;
                    Context context = formatProfileDialog.getContext();
                    if (context == null || (string = context.getString(R.string.__res_0x7f11976d)) == null) {
                        string = "";
                    }
                    ToastUtil.centerToast(string);
                }

                @Override // X.InterfaceC21621619cp
                public final void LIZ() {
                    String string;
                    String string2;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    HSImageView hSImageView = this.LIZ.ivButtonFollowIcon;
                    View view = null;
                    if (hSImageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivButtonFollowIcon");
                        hSImageView = null;
                    }
                    hSImageView.setVisibility(0);
                    HSImageView hSImageView2 = this.LIZ.ivButtonFollowIcon;
                    if (hSImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivButtonFollowIcon");
                        hSImageView2 = null;
                    }
                    hSImageView2.setAlpha(1.0f);
                    AppCompatTextView appCompatTextView = this.LIZ.tvButtonFollowText;
                    if (appCompatTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
                        appCompatTextView = null;
                    }
                    Context context = this.LIZ.getContext();
                    String str5 = "";
                    if (context == null || (string = context.getString(R.string.__res_0x7f11976a)) == null) {
                        string = "";
                    }
                    appCompatTextView.setText(string);
                    AppCompatTextView appCompatTextView2 = this.LIZ.tvButtonFollowText;
                    if (appCompatTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
                        appCompatTextView2 = null;
                    }
                    appCompatTextView2.setAlpha(1.0f);
                    AppCompatTextView appCompatTextView3 = this.LIZ.tvButtonFollowText;
                    if (appCompatTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
                        appCompatTextView3 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = appCompatTextView3.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        FormatProfileDialog formatProfileDialog = this.LIZ;
                        marginLayoutParams.setMarginStart(DuxUnitExtensionKt.dp2px(6));
                        AppCompatTextView appCompatTextView4 = formatProfileDialog.tvButtonFollowText;
                        if (appCompatTextView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
                            appCompatTextView4 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView4, marginLayoutParams);
                    }
                    View view2 = this.LIZ.contentView;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    } else {
                        view = view2;
                    }
                    final FormatProfileDialog formatProfileDialog2 = this.LIZ;
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0BGY
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            formatProfileDialog2.startFollowAnim();
                        }
                    }, 500L);
                    FormatProfileDialog formatProfileDialog3 = this.LIZ;
                    formatProfileDialog3.mFollowStatus = 1;
                    Context context2 = formatProfileDialog3.getContext();
                    if (context2 != null && (string2 = context2.getString(R.string.__res_0x7f11976b)) != null) {
                        str5 = string2;
                    }
                    ToastUtil.centerToast(str5);
                }

                @Override // X.InterfaceC21621619cp
                public final void LIZIZ(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.InterfaceC21621619cp
                public final void onFollowFail(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }
            });
        }
    }

    public final void updateUi(GetFormatProfileDataResponse data) {
        List<String> urlList;
        FormatProfileInfoView formatProfileInfoView = this.profileInfoView;
        ConstraintLayout constraintLayout = null;
        if (formatProfileInfoView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileInfoView");
            formatProfileInfoView = null;
        }
        long j = this.avatarUid;
        InterfaceC13358054n interfaceC13358054n = new InterfaceC13358054n() { // from class: X.054m
            @Override // X.InterfaceC13358054n
            public final void LIZ() {
                this.LIZ.dismiss();
            }
        };
        formatProfileInfoView.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        String nickName = data.getNickName();
        if (nickName != null) {
            formatProfileInfoView.b.setText(nickName);
            AppCompatTextView appCompatTextView = formatProfileInfoView.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(nickName);
            appCompatTextView.setText(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(formatProfileInfoView.d, new ACListenerS17S0200100_2(j, formatProfileInfoView, interfaceC13358054n, 0));
        }
        AppCompatTextView appCompatTextView2 = formatProfileInfoView.c;
        String discussionTopic = data.getDiscussionTopic();
        if (discussionTopic == null) {
            discussionTopic = "";
        }
        appCompatTextView2.setText(discussionTopic);
        UrlStruct avatarMedium = data.getAvatarMedium();
        if (avatarMedium != null && (urlList = avatarMedium.getUrlList()) != null && (!urlList.isEmpty())) {
            ImageLoader.LJIIJ(formatProfileInfoView.a, urlList.get(0));
        }
        if (!this.isGoToCreatorProfile) {
            logEntranceShow();
            ConstraintLayout constraintLayout2 = this.clButton;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clButton");
            } else {
                constraintLayout = constraintLayout2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS40S0100000_2(this, 67));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initWindow();
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b9a, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uyu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.profileInfoView = (FormatProfileInfoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dm_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.clButton = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1tr_res_0x7f0ab4de);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.tvButtonAction = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dm__res_0x7f0a1be8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.clButtonFollowContainer = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dna);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.tvButtonFollowText = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dnb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.ivButtonFollowIcon = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mjt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.ivAiIcon = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cya);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.closeButton = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void setParams(String avatarUid, boolean z, HashMap<String, String> map) {
        long jLongValue;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int iIntValue;
        String str6;
        Intrinsics.checkNotNullParameter(avatarUid, "avatarUid");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(avatarUid);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        this.avatarUid = jLongValue;
        this.isGoToCreatorProfile = z;
        this.extra = map;
        String str7 = "";
        if (map == null || (str = map.get("conversation_id")) == null) {
            str = "";
        }
        this.conversationId = str;
        if (map == null || (str2 = map.get("enter_from")) == null) {
            str2 = "";
        }
        this.enterFrom = str2;
        if (map == null || (str3 = map.get("enter_method")) == null) {
            str3 = "";
        }
        this.enterMethod = str3;
        if (map == null || (str4 = map.get("action_type")) == null) {
            str4 = "";
        }
        this.actionType = str4;
        if (map != null && (str6 = map.get("log_extra")) != null) {
            str7 = str6;
        }
        this.logExtra = str7;
        if (map == null || (str5 = map.get("follow_status")) == null) {
            str5 = "0";
        }
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str5);
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        this.mFollowStatus = iIntValue;
    }

    public static /* synthetic */ void goFormat$default(FormatProfileDialog formatProfileDialog, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        formatProfileDialog.goFormat(str);
    }
}

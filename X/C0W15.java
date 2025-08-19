package X;

import Y.ACListenerS21S0200000_8;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.exp.CloseRecommendPageSettings;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W15, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W15 extends C0W06 {
    public final CommonItemView c;
    public Integer d;

    @Override // X.C0W08
    public final boolean isVisible() {
        if (!C805902yc.LIZ() && PrivacySettingManager.INSTANCE.isHideDecreaseForSetting()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W15.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.Integer r12) {
        /*
            r11 = this;
            if (r12 == 0) goto L49
            int r0 = r12.intValue()
            if (r0 != 0) goto L3f
            java.lang.String r3 = "decrease_off"
        La:
            java.lang.String r4 = "decrease_follow_card"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
            r2.<init>()
            com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel r0 = r11.b
            java.lang.String r1 = r0.d
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "event_type"
            r2.appendParam(r0, r3)
            java.lang.String r1 = "card_type"
            java.lang.String r0 = "setting"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "trigger_rule"
            java.lang.String r0 = "0"
            r2.appendParam(r1, r0)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.setting.ui.action.PrivacyRecommendFamiliarToMeItemAction"
            java.lang.String r7 = "com.ss.android.ugc.aweme.setting.ui.action.PrivacyRecommendFamiliarToMeItemAction"
            java.lang.String r8 = "mobClickReduceRecommend"
            java.lang.String r9 = "(Ljava/lang/Integer;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L3f:
            int r1 = r12.intValue()
            r0 = 1
            if (r1 != r0) goto L49
            java.lang.String r3 = "decrease"
            goto La
        L49:
            java.lang.String r3 = "show"
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0W15.LIZIZ(java.lang.Integer):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W15(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        if (C805902yc.LIZ() && commonItemView != null) {
            commonItemView.setLeftText(CloseRecommendPageSettings.LIZIZ());
        }
        this.b.getClass();
        PrivacySettingViewModel.hl1().observe(fragmentActivity, new C0FQ5(new ALambdaS903S0100000_19(this, 639)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(final C0W15 c0w15, View view) {
        int iIntValue;
        final Dialog dialog;
        Dialog dialog2;
        boolean z;
        c0w15.getClass();
        String simpleName = null;
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            if (c0w15.d == null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, c0w15.a, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                C0W28.LIZ(c0w15.b.d, "decrease_recommend");
            } else {
                boolean z2 = true;
                if (C805902yc.LIZ()) {
                    C820250Vzo c820250Vzo = new C820250Vzo();
                    PrivacySettingViewModel privacySettingViewModel = c0w15.b;
                    c820250Vzo.LIZ = privacySettingViewModel.d;
                    c820250Vzo.LIZIZ = privacySettingViewModel.e;
                    C820240Vzn.LIZLLL("click_recommend_to_me", c820250Vzo.LIZ());
                    if (!c0w15.a.isFinishing()) {
                        String switchContentText = CloseRecommendPageSettings.LIZIZ();
                        C1464905hc c1464905hc = new C1464905hc(switchContentText);
                        c1464905hc.LIZIZ = "关闭后，不再接受通讯录的人、可能认识的人和共同朋友等推荐。";
                        c1464905hc.LIZLLL = 0;
                        Intrinsics.checkNotNullParameter(switchContentText, "switchContentText");
                        c1464905hc.LJIIJJI = switchContentText;
                        c1464905hc.LIZJ(R.drawable.__res_0x7f084e64);
                        c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
                        c0w15.b.getClass();
                        Integer num = (Integer) PrivacySettingViewModel.hl1().getValue();
                        if (num != null && num.intValue() == 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        c1464905hc.LJIIJ = z;
                        c0w15.b.getClass();
                        Integer num2 = (Integer) PrivacySettingViewModel.hl1().getValue();
                        if (num2 == null || num2.intValue() != 0) {
                            z2 = false;
                        }
                        c1464905hc.LJIIIZ = z2;
                        c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(477);
                        c1464905hc.LJI = new ALambdaS903S0100000_19(c0w15, 640);
                        C0W1G c0w1gLIZ = c1464905hc.LIZ();
                        FragmentManager supportFragmentManager = c0w15.a.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        c0w1gLIZ.showDialog(supportFragmentManager, "privacy_recommend_familiar_to_me_item_action");
                    }
                } else {
                    c0w15.LIZIZ(null);
                    if (!c0w15.a.isFinishing()) {
                        ArrayList arrayList = new ArrayList();
                        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                        FragmentActivity fragmentActivity = c0w15.a;
                        c0w15.b.getClass();
                        Integer num3 = (Integer) PrivacySettingViewModel.hl1().getValue();
                        if (num3 != null) {
                            iIntValue = num3.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        simpleName = null;
                        ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = c2397761Imx.createSettingControlItemDialog(fragmentActivity, iIntValue, arrayList, null, null, null);
                        if (iSettingControlItemDialogCreateSettingControlItemDialog instanceof Dialog) {
                            dialog = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog;
                        } else {
                            dialog = null;
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("为什么会看到朋友推荐  ");
                        ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.0W13
                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint ds) {
                                Intrinsics.checkNotNullParameter(ds, "ds");
                                super.updateDrawState(ds);
                                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0w15.a, R.color.TextReverse3));
                                ds.setUnderlineText(false);
                            }

                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View widget) {
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                                    return;
                                }
                                Dialog dialog3 = dialog;
                                if (dialog3 != null) {
                                    dialog3.dismiss();
                                }
                                C19453610x1.LIZIZ.openPrivacyReminder(c0w15.a, SharePrefCache.inst().getPrivacyReminderH5Url().getCache());
                            }
                        };
                        Drawable drawable = ContextCompat.getDrawable(c0w15.a, R.drawable.__res_0x7f08584b);
                        if (drawable != null) {
                            drawable.setBounds(0, 0, UtilityKotlinExtentionsKt.getDpInt(16), UtilityKotlinExtentionsKt.getDpInt(16));
                            spannableStringBuilder.setSpan(new C1109804Fp(drawable), spannableStringBuilder.toString().length() - 1, spannableStringBuilder.toString().length(), 33);
                        }
                        spannableStringBuilder.setSpan(clickableSpan, 0, spannableStringBuilder.toString().length(), 33);
                        iSettingControlItemDialogCreateSettingControlItemDialog.setHeader(spannableStringBuilder);
                        ACListenerS21S0200000_8 aCListenerS21S0200000_8 = new ACListenerS21S0200000_8(iSettingControlItemDialogCreateSettingControlItemDialog, c0w15, 39);
                        ItemData.Builder builder = new ItemData.Builder();
                        String string = c0w15.a.getString(R.string.__res_0x7f117e3c);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        builder.withTitle(string);
                        builder.withViewId(R.id.xxh);
                        builder.withItemValue(0);
                        builder.withItemOnClickListener(aCListenerS21S0200000_8);
                        arrayList.add(builder.build());
                        ItemData.Builder builder2 = new ItemData.Builder();
                        String string2 = c0w15.a.getString(R.string.__res_0x7f117e43);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        builder2.withTitle(string2);
                        builder2.withViewId(R.id.xxt);
                        builder2.withItemOnClickListener(aCListenerS21S0200000_8);
                        builder2.withItemValue(1);
                        String str = "选择 “减少推荐” 时，你可能错过也在使用抖音的朋友";
                        try {
                            String stringValue = SettingsManager.getInstance().getStringValue("privacy_settings_reduce_recommend_dialog_text", "选择 “减少推荐” 时，你可能错过也在使用抖音的朋友");
                            Intrinsics.checkNotNull(stringValue);
                            str = stringValue;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ab.pri25", "con", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        builder2.withDec(str);
                        arrayList.add(builder2.build());
                        if ((iSettingControlItemDialogCreateSettingControlItemDialog instanceof Dialog) && (dialog2 = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog2);
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w15.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyRecommendFamiliarToMeItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyRecommendFamiliarToMeItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}

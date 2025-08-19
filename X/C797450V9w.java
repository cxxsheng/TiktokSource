package X;

import X.C797450V9w;
import X.C831970Wdc;
import Y.ACListenerS32S0200000_19;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.pushverify.PushVerifyLoginPadFragment;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0V9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797450V9w extends BaseAccountFlowFragment implements C0V2S {
    public static final /* synthetic */ KProperty<Object>[] R;
    public DIContainer L;
    public final C797460V9x M = new C797460V9x(this);
    public final C797430V9u N = new C797430V9u(this);

    /* renamed from: O, reason: collision with root package name */
    public final C797440V9v f2327O = new C797440V9v(this);
    public String P;
    public DuxBasicPanel Q;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return "ModifyMobileOriginPhoneDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "ModifyMobileOriginPhoneDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03de;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/modifymobile/ModifyMobileOriginPhoneDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ModifyMobileOriginPhoneDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.L;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        mobClick("back");
        return this instanceof PushVerifyLoginPadFragment;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return TuplesKt.to(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        DIContainer dIContainer = this.L;
        if (dIContainer != null) {
            dIContainer.LIZJ();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C797450V9w.class, "modifyBtn", "getModifyBtn()Lcom/bytedance/dux/button/DuxButton;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C797450V9w.class, "phoneMaskTv", "getPhoneMaskTv()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C797450V9w.class, "rebindRuleTv", "getRebindRuleTv()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl3);
        R = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void YV(EventMapBuilder eventMapBuilder) {
        boolean z;
        if (C796530V6i.LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        eventMapBuilder.appendParam("enter_from", getEnterFrom());
        eventMapBuilder.appendParam("bind_type", "sms_bind");
        eventMapBuilder.appendParam("mobile_type", LiveAudienceAvatarConfig.DEFAULT);
        eventMapBuilder.appendParam("uid_type", LiveAudienceAvatarConfig.DEFAULT);
        eventMapBuilder.appendParam("auth_status", C404380Fmb.LJFF(z));
        eventMapBuilder.appendParam("params_for_special", "uc_login");
    }

    public final void mobClick(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        YV(eventMapBuilder);
        eventMapBuilder.appendParam("button", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_front_page_submit", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileOriginPhoneDetailFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileOriginPhoneDetailFragment", "mobClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            C796530V6i.LIZ();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            YV(eventMapBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_front_page_notify", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileOriginPhoneDetailFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileOriginPhoneDetailFragment", "mobNotify", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String bindPhone;
        CharSequence text;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.L = new DIContainer(view);
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            bindPhone = curUser.getBindPhone();
        } else {
            bindPhone = null;
        }
        this.P = bindPhone;
        C797430V9u c797430V9u = this.N;
        KProperty<Object>[] kPropertyArr = R;
        TextView textView = (TextView) c797430V9u.getValue(this, kPropertyArr[1]);
        if (textView != null) {
            textView.setText(bindPhone);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.f2327O.getValue(this, kPropertyArr[2]);
        if (appCompatTextView != null && (text = appCompatTextView.getText()) != null) {
            TextView textView2 = (TextView) this.f2327O.getValue(this, kPropertyArr[2]);
            if (textView2 != null) {
                textView2.setHighlightColor(0);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default(text, "手机号换绑规则", 0, false, 6, (Object) null);
            int i = iIndexOf$default + 7;
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileOriginPhoneDetailFragment$initRebindRule$1
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.bgColor = 0;
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) throws Throwable {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (NoDoubleClickUtils.isDoubleClick(widget)) {
                        return;
                    }
                    C797450V9w c797450V9w = this.a;
                    DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                    Context contextRequireContext = this.a.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    C831970Wdc c831970Wdc = new C831970Wdc(contextRequireContext, false);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c831970Wdc.LJII, R.id.j70);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                    builder.header(c831970Wdc);
                    C797450V9w c797450V9w2 = this.a;
                    ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(c797450V9w2, 174);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c797450V9w2.requireContext()), R.layout.__res_0x7f0d03eb, null, false);
                    DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._27g_res_0x7f0abd54);
                    if (duxTextView != null) {
                        C797450V9w.ZV(c797450V9w2, duxTextView, "账号实名人");
                    }
                    DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._27h_res_0x7f0abd55);
                    if (duxTextView2 != null) {
                        String string = duxTextView2.getText().toString();
                        String str = c797450V9w2.P;
                        if (str == null) {
                            str = "";
                        }
                        duxTextView2.setText(StringsKt__StringsJVMKt.replace$default(string, "%s", str, false, 4, (Object) null));
                        String str2 = c797450V9w2.P;
                        if (str2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append("机主");
                            C797450V9w.ZV(c797450V9w2, duxTextView2, StringBuilderCache.release(sb));
                        }
                    }
                    DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._27i_res_0x7f0abd56);
                    if (duxTextView3 != null) {
                        String string2 = duxTextView3.getText().toString();
                        String str3 = c797450V9w2.P;
                        if (str3 == null) {
                            str3 = "";
                        }
                        duxTextView3.setText(StringsKt__StringsJVMKt.replace$default(string2, "%s", str3, false, 4, (Object) null));
                        String str4 = c797450V9w2.P;
                        if (str4 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str4);
                            sb2.append("机主的亲属");
                            C797450V9w.ZV(c797450V9w2, duxTextView3, StringBuilderCache.release(sb2));
                        }
                    }
                    DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c_x_res_0x7f0a19ab);
                    if (duxButton != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS4S0300000_2(duxButton, aLambdaS833S0100000_2, c797450V9w2, 39));
                    }
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "also(...)");
                    builder.content(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    final C797450V9w c797450V9w3 = this.a;
                    DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.04uc
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) {
                            C797450V9w c797450V9w4 = c797450V9w3;
                            c797450V9w4.getClass();
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            c797450V9w4.YV(eventMapBuilder);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_rule_page_notify", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileOriginPhoneDetailFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileOriginPhoneDetailFragment", "mobRuleShow", "()V", "0");
                        }
                    };
                    builder.getClass();
                    builder.LJIIZILJ = onShowListener;
                    c797450V9w.Q = builder.build();
                    C797450V9w c797450V9w4 = this.a;
                    DuxBasicPanel duxBasicPanel = c797450V9w4.Q;
                    if (duxBasicPanel != null) {
                        duxBasicPanel.show(c797450V9w4.getParentFragmentManager(), "");
                    }
                    this.a.mobClick("bind_rule");
                }
            }, iIndexOf$default, i, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0601f4)), iIndexOf$default, i, 33);
            TextView textView3 = (TextView) this.f2327O.getValue(this, kPropertyArr[2]);
            if (textView3 != null) {
                textView3.setText(spannableStringBuilder);
                textView3.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        DuxButton duxButton = (DuxButton) this.M.getValue(this, kPropertyArr[0]);
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS32S0200000_19(duxButton, this, 3));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        LayoutInflater layoutInflaterCloneInContext = inflater.cloneInContext(C12ZW.LIZ(16, contextRequireContext));
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    public static void ZV(C797450V9w c797450V9w, DuxTextView duxTextView, String str) {
        String string;
        Spannable spannableStringBuilder;
        int iIndexOf$default;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060279);
        CharSequence text = duxTextView.getText();
        if (text != null && (string = text.toString()) != null) {
            if (duxTextView.getText() instanceof Spannable) {
                CharSequence text2 = duxTextView.getText();
                Intrinsics.checkNotNull(text2, "null cannot be cast to non-null type android.text.Spannable");
                spannableStringBuilder = (Spannable) text2;
            } else {
                spannableStringBuilder = new SpannableStringBuilder(string);
            }
            int length = 0;
            while (length < string.length() && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, str, length, false, 4, (Object) null)) != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), iIndexOf$default, str.length() + iIndexOf$default, 33);
                length = iIndexOf$default + str.length();
            }
            duxTextView.setText(spannableStringBuilder);
        }
    }
}

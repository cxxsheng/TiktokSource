package X;

import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushClient;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class ViewOnClickListenerC797480V9z extends BaseAccountFlowFragment implements View.OnClickListener {
    public Map<Integer, View> L = new LinkedHashMap();
    public C0VA1 M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f2328O;
    public String P;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "TwiceAccountSingleAccountFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03f6;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/twiceaccount/TwiceAccountSingleAccountFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TwiceAccountSingleAccountFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.TWICE_ACCOUNT_CONFIRM.getValue());
    }

    public final void ZV() {
        String str = this.P;
        if (str == null) {
            str = "";
        }
        C796490V6e.LIZ(new C305120Bqt(true, str));
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Context context = getContext();
        if (context != null) {
            DuxToast.showText(context, message);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            YV(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC797480V9z.class.getName());
            YV(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.L == null) {
            this.L = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.L.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.L.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static void YV(ViewOnClickListenerC797480V9z viewOnClickListenerC797480V9z, View view) {
        Integer numValueOf;
        viewOnClickListenerC797480V9z.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.r_j) {
            Context context = viewOnClickListenerC797480V9z.getContext();
            if (context != null) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                duxAlertDialogBuilder.title(R.string.__res_0x7f1101bf);
                duxAlertDialogBuilder.message(R.string.__res_0x7f1101be);
                duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f1101ba, new ALambdaS956S0100000_19(viewOnClickListenerC797480V9z, 24));
                duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f1101bb, new ALambdaS956S0100000_19(viewOnClickListenerC797480V9z, 25));
                duxAlertDialogBuilder.show();
                C797470V9y.LIZLLL(null);
            }
            C797470V9y.LIZ(null, MiPushClient.COMMAND_REGISTER);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC797480V9z.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.twi.twi2", "com_ss_android_ugc_aweme_account_business_twiceaccount_TwiceAccountSingleAccountFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        TextView textView;
        C084L c084l;
        String strLIZIZ;
        String strLIZJ;
        String strLIZ;
        C21056086p c21056086pLIZ;
        List<C0VA1> listLIZ;
        C21056086p c21056086pLIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("key_response");
        } else {
            string = null;
        }
        if (string != null && string.length() != 0) {
            try {
                c084l = (C084L) GsonUtil.fromJson(string, C084L.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.twi.twi2", "inarg", "java/lang/Exception", ProfileManager.VERSION);
                c084l = null;
            }
            if (c084l != null && (c21056086pLIZ2 = c084l.LIZ()) != null) {
                strLIZIZ = c21056086pLIZ2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            this.P = strLIZIZ;
            if (c084l != null && (c21056086pLIZ = c084l.LIZ()) != null && (listLIZ = c21056086pLIZ.LIZ()) != null && !listLIZ.isEmpty()) {
                this.M = listLIZ.get(0);
            }
            C0VA1 c0va1 = this.M;
            if (c0va1 != null) {
                strLIZJ = c0va1.LIZJ();
            } else {
                strLIZJ = null;
            }
            this.f2328O = strLIZJ;
            C0VA1 c0va12 = this.M;
            if (c0va12 != null) {
                strLIZ = c0va12.LIZ();
            } else {
                strLIZ = null;
            }
            this.N = strLIZ;
        }
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS837S0100000_6(this, 275));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.zcp);
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("你的手机号已经绑定以下抖音账号，请确认是否是你的账号。点击查看 ");
            sb.append("为什么会出现非我本人的账号？");
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0BgN
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    Context context = this.a.getContext();
                    String str = C240700pe.LIZ;
                    SmartRouter.buildRoute(context, C240700pe.LIZ).open();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    Context context = this.a.getContext();
                    if (context != null) {
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f4));
                    }
                    ds.setUnderlineText(false);
                }
            }, 32, spannableString.length(), 33);
            textView2.setText(spannableString);
        }
        Context context = getContext();
        if (context != null && (textView = (TextView) _$_findCachedViewById(R.id.zcp)) != null) {
            textView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.Transparent));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.zcp);
        if (textView3 != null) {
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R.id.r_4_res_0x7f0a7878);
        if (textView4 != null) {
            textView4.setText(this.f2328O);
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) _$_findCachedViewById(R.id.bgk);
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageURI(this.N);
        }
        TextView textView5 = (TextView) _$_findCachedViewById(R.id.n99);
        if (textView5 != null) {
            Context context2 = getContext();
            if (context2 != null) {
                Object[] objArr = new Object[1];
                C0VA1 c0va13 = this.M;
                if (c0va13 != null) {
                    string2 = c0va13.LIZIZ();
                }
                objArr[0] = string2;
                string2 = context2.getString(R.string.__res_0x7f11501e, objArr);
            }
            textView5.setText(string2);
        }
        TextView textView6 = (TextView) _$_findCachedViewById(R.id.r_j);
        if (textView6 != null) {
            SpannableString spannableString2 = new SpannableString("不是我的，进行注册");
            Context context3 = getContext();
            if (context3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f0601f4)), 5, spannableString2.length(), 33);
            }
            textView6.setText(spannableString2);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._5e8_res_0x7f0acbca);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS43S0100000_6(this, 407));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.r_j);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, this);
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("check_process_type", "single_account");
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mobile_check_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountSingleAccountFragment", "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountSingleAccountFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }
}

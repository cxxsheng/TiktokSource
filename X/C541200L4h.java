package X;

import Y.ACListenerS49S0100000_12;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenProfileEditNicknameFragment;
import com.ss.android.ugc.aweme.teen.profile.presenter.TeenUserPresenter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541200L4h extends TeenAmeBaseFragment implements C0L5O, InterfaceC536710KuY, WeakHandler.IHandler {
    public AnimatedImageView g;
    public CommonItemView h;
    public CommonItemView j;
    public CommonItemView k;
    public CommonItemView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f1643m;
    public View n;
    public TeenUserPresenter o;
    public C536690KuW p;
    public C541230L4k q;
    public ImageView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtButton f1644t;
    public TeenProfileEditNicknameFragment u;
    public final C541210L4i v = new AbstractC1307960k23() { // from class: X.0L4i
        @Override // X.AbstractC1307960k23
        public final void LIZ(TeenUserSelf oldUserSelf, TeenUserSelf newUserSelf) {
            Intrinsics.checkNotNullParameter(oldUserSelf, "oldUserSelf");
            Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
            if (oldUserSelf.getAge() != newUserSelf.getAge() && newUserSelf.getAge() >= 0) {
                CommonItemView commonItemView = this.LIZ.k;
                if (commonItemView != null) {
                    commonItemView.setRightText(C1305620jyH.LIZIZ.getAgeFormat(Integer.valueOf(R.string.__res_0x7f118977), null));
                }
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    DmtToast.makeNeutralToast(activity, R.string.__res_0x7f118964).show();
                }
            }
        }
    };
    public final int w = R.layout.__res_0x7f0d36bb;
    public String x;

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/editprofile/TeenagerProfileEditFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenagerProfileEditFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C0L5O
    public final void onAllUpdateFinish(boolean z) {
    }

    public final Map<String, String> getCommonParams() {
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("enter_method", "")) != null) {
            str = string;
        }
        if (str.equals("click_button")) {
            str = "personal_homepage";
        }
        linkedHashMap.put("enter_method", str);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C536690KuW c536690KuW = this.p;
        if (c536690KuW != null) {
            c536690KuW.dismissProgressDialog();
        }
        C536690KuW c536690KuW2 = this.p;
        if (c536690KuW2 != null) {
            c536690KuW2.b = null;
        }
        TeenUserPresenter teenUserPresenter = this.o;
        if (teenUserPresenter != null) {
            teenUserPresenter.LIZ = null;
        }
        DmtStatusView dmtStatusView = this.f1643m;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        C1305620jyH.LIZIZ.removeTeenAccountChangeListener(this.v);
    }

    @Override // X.InterfaceC536710KuY
    public final void onChooseAvatarSuccess(String str) {
        this.x = str;
        C536690KuW c536690KuW = this.p;
        if (c536690KuW != null) {
            c536690KuW.uploadAvatar();
        }
    }

    public final void AV(String str) {
        if (TextUtils.isEmpty(str)) {
            CommonItemView commonItemView = this.l;
            if (commonItemView != null) {
                commonItemView.setRightText(getString(R.string.__res_0x7f11897c));
                return;
            }
            return;
        }
        CommonItemView commonItemView2 = this.l;
        if (commonItemView2 == null) {
            return;
        }
        commonItemView2.setRightText(str);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if (!(obj instanceof Exception) && (obj instanceof TeenUserSelf)) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf");
            C1305620jyH.LIZIZ.updateCurrentUser((TeenUserSelf) obj);
        }
    }

    @Override // X.InterfaceC536710KuY
    public final void onAvatarUploadFailed(Exception exc) {
        C536690KuW c536690KuW;
        if (isViewValid() && (c536690KuW = this.p) != null) {
            c536690KuW.dismissProgressDialog();
            C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f11895f);
        }
    }

    public static String zV(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNull(str);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != '\n') {
                sb.append(str.charAt(i));
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void BV(TeenUserSelf teenUserSelf) {
        int i;
        String nickname = teenUserSelf.getNickname();
        if (nickname != null && nickname.length() != 0) {
            i = 50;
        } else {
            i = 25;
        }
        if (teenUserSelf.getAge() > 0) {
            i += 25;
        }
        if (teenUserSelf.getGender() != 0) {
            i += 25;
        }
        TextView textView = this.s;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getString(R.string.__res_0x7f11898e, Integer.valueOf(i)));
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0L4k] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        CommonItemView commonItemView;
        super.onActivityCreated(bundle);
        this.q = new Object() { // from class: X.0L4k
        };
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        TeenUserSelf curUser = c1305620jyH.getCurUser();
        if (curUser != null) {
            CommonItemView commonItemView2 = this.h;
            if (commonItemView2 != null) {
                commonItemView2.setRightText(curUser.getNickname());
            }
            if (curUser.getGender() == 1) {
                CommonItemView commonItemView3 = this.j;
                if (commonItemView3 != null) {
                    commonItemView3.setRightText(getString(R.string.__res_0x7f11899c));
                }
            } else if (curUser.getGender() == 2 && (commonItemView = this.j) != null) {
                commonItemView.setRightText(getString(R.string.__res_0x7f118990));
            }
            try {
                CommonItemView commonItemView4 = this.k;
                if (commonItemView4 != null) {
                    commonItemView4.setRightText(c1305620jyH.getAgeFormat(Integer.valueOf(R.string.__res_0x7f118977), null));
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.tee50", "ind", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            AV(zV(curUser.getSignature()));
            FrescoHelper.LJIIJJI(curUser.getAvatarMedium(), this.g);
            BV(curUser);
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("need_show_age_dialog")) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "//teen_mode_only/new_profile_edit_popup");
            smartRouteBuildRoute.withParam("enter_from", "personal_homepage");
            smartRouteBuildRoute.withParam("need_show_age_dialog", true);
            smartRouteBuildRoute.open();
        }
        getArguments();
    }

    @Override // X.InterfaceC536710KuY
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
        C536690KuW c536690KuW = this.p;
        if (c536690KuW != null) {
            c536690KuW.dismissProgressDialog();
        }
        if (this.o != null && avatarUri != null) {
            HashMap map = new HashMap();
            map.put("avatar_uri", avatarUri.getUri());
            TeenUserPresenter teenUserPresenter = this.o;
            if (teenUserPresenter != null) {
                teenUserPresenter.LIZ(4, map);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(this.x);
            Uri uri = Uri.parse(StringBuilderCache.release(sb));
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            ImagePipeline imagePipeline = Fresco.getImagePipeline();
            Intrinsics.checkNotNullExpressionValue(imagePipeline, "getImagePipeline(...)");
            imagePipeline.evictFromCache(uri);
            FrescoHelper.LJIILIIL(this.g, uri.toString(), (int) UIUtils.dip2Px(getContext(), 84.0f), (int) UIUtils.dip2Px(getContext(), 84.0f));
            AnimatedImageView animatedImageView = this.g;
            if (animatedImageView != null) {
                animatedImageView.setVisibility(0);
                return;
            }
            return;
        }
        DmtToast.makeNeutralToast(getActivity(), getString(R.string.__res_0x7f11895f)).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // X.C0L5O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUserUpdateFailed(java.lang.Exception r4, int r5) {
        /*
            r3 = this;
            boolean r0 = r3.isViewValid()
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.teen.profile.presenter.TeenUserPresenter r0 = r3.o
            if (r0 == 0) goto L39
            X.0KuW r0 = r3.p
            if (r0 == 0) goto L39
            r0 = 4
            r2 = 8
            if (r0 != r5) goto L3a
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.f1643m
            if (r0 == 0) goto L1a
            r0.setVisibility(r2)
        L1a:
            X.0KuW r0 = r3.p
            if (r0 == 0) goto L21
            r0.dismissProgressDialog()
        L21:
            androidx.fragment.app.FragmentActivity r1 = r3.getActivity()
            r0 = 2131855647(0x7f11891f, float:1.9345003E38)
            X.C819590Vyk.LJFF(r1, r4, r0)
        L2b:
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.f1643m
            if (r0 == 0) goto L32
            r0.setVisibility(r2)
        L32:
            X.0KuW r0 = r3.p
            if (r0 == 0) goto L39
            r0.dismissProgressDialog()
        L39:
            return
        L3a:
            r0 = 116(0x74, float:1.63E-43)
            if (r5 == r0) goto L2b
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C541200L4h.onUserUpdateFailed(java.lang.Exception, int):void");
    }

    @Override // X.C0L5O
    public final void onHitIllegalMsg(String str, boolean z) {
        FragmentActivity activity;
        if (!isViewValid()) {
            return;
        }
        C536690KuW c536690KuW = this.p;
        if (c536690KuW != null) {
            c536690KuW.dismissProgressDialog();
        }
        DmtStatusView dmtStatusView = this.f1643m;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
        if (z && getActivity() != null) {
            Bundle arguments = getArguments();
            Intrinsics.checkNotNull(arguments);
            if (!arguments.getBoolean("if_need_finish_or_skip", false) && (activity = getActivity()) != null) {
                activity.finish();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        C536690KuW c536690KuW = this.p;
        Intrinsics.checkNotNull(c536690KuW);
        c536690KuW.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // X.C0L5O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUserUpdateSuccess(com.ss.android.ugc.aweme.profile.model.User r8, int r9, java.lang.String r10) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf r2 = X.C1314160kC3.LIZIZ(r8)
            r6 = 1
            r0 = 4
            r5 = 2
            if (r9 == 0) goto L63
            if (r9 == r6) goto L3a
            if (r9 == r5) goto L2e
            if (r9 == r0) goto L6f
            if (r9 == r6) goto L78
            if (r9 == r5) goto L78
            if (r9 == r0) goto L78
        L1a:
            r7.BV(r2)
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r1 = r7.f1643m
            if (r1 == 0) goto L26
            r0 = 8
            r1.setVisibility(r0)
        L26:
            X.0KuW r0 = r7.p
            if (r0 == 0) goto L2d
            r0.dismissProgressDialog()
        L2d:
            return
        L2e:
            java.lang.String r0 = r2.getSignature()
            java.lang.String r0 = zV(r0)
            r7.AV(r0)
            goto L78
        L3a:
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r4 = r7.j
            if (r4 == 0) goto L78
            int r3 = r2.getGender()
            android.content.res.Resources r1 = r7.getResources()
            r0 = 2130903125(0x7f030055, float:1.741306E38)
            java.lang.String[] r1 = r1.getStringArray(r0)
            java.lang.String r0 = "getStringArray(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            if (r3 == r6) goto L5f
            if (r3 == r5) goto L5c
            java.lang.String r0 = ""
        L58:
            r4.setRightText(r0)
            goto L78
        L5c:
            r0 = r1[r6]
            goto L58
        L5f:
            r0 = 0
            r0 = r1[r0]
            goto L58
        L63:
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r1 = r7.h
            if (r1 == 0) goto L78
            java.lang.String r0 = r2.getNickname()
            r1.setRightText(r0)
            goto L78
        L6f:
            com.ss.android.ugc.aweme.base.ui.AnimatedImageView r1 = r7.g
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r2.getAvatarMedium()
            com.ss.android.ugc.aweme.base.FrescoHelper.LJIIJJI(r0, r1)
        L78:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            r0 = 2131855832(0x7f1189d8, float:1.9345379E38)
            java.lang.String r0 = r7.getString(r0)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C541200L4h.onUserUpdateSuccess(com.ss.android.ugc.aweme.profile.model.User, int, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        TextView tvwRight;
        TextView tvwRight2;
        TextView tvwRight3;
        TextView tvwRight4;
        TextView tvwLeft;
        TextView tvwLeft2;
        TextView tvwLeft3;
        TextView tvwLeft4;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, this.w, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.status_bar);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(getActivity());
        }
        DmtStatusView dmtStatusView = this.f1643m;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        }
        this.r = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i6p);
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.txt_subtitle);
        this.g = (AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.klw);
        this.h = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r_7_res_0x7f0a787b);
        this.j = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jw8);
        CommonItemView commonItemView = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bz4);
        this.k = commonItemView;
        if (commonItemView != null) {
            commonItemView.setVisibility(8);
        }
        this.l = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ybu);
        this.f1643m = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        CommonItemView commonItemView2 = this.h;
        if (commonItemView2 != null && (tvwLeft4 = commonItemView2.getTvwLeft()) != null) {
            tvwLeft4.setTextSize(1, 15.0f);
        }
        CommonItemView commonItemView3 = this.j;
        if (commonItemView3 != null && (tvwLeft3 = commonItemView3.getTvwLeft()) != null) {
            tvwLeft3.setTextSize(1, 15.0f);
        }
        CommonItemView commonItemView4 = this.l;
        if (commonItemView4 != null && (tvwLeft2 = commonItemView4.getTvwLeft()) != null) {
            tvwLeft2.setTextSize(1, 15.0f);
        }
        CommonItemView commonItemView5 = this.k;
        if (commonItemView5 != null && (tvwLeft = commonItemView5.getTvwLeft()) != null) {
            tvwLeft.setTextSize(1, 15.0f);
        }
        CommonItemView commonItemView6 = this.h;
        if (commonItemView6 != null && (tvwRight4 = commonItemView6.getTvwRight()) != null) {
            tvwRight4.setTextSize(1, 14.0f);
        }
        CommonItemView commonItemView7 = this.j;
        if (commonItemView7 != null && (tvwRight3 = commonItemView7.getTvwRight()) != null) {
            tvwRight3.setTextSize(1, 14.0f);
        }
        CommonItemView commonItemView8 = this.l;
        if (commonItemView8 != null && (tvwRight2 = commonItemView8.getTvwRight()) != null) {
            tvwRight2.setTextSize(1, 14.0f);
        }
        CommonItemView commonItemView9 = this.k;
        if (commonItemView9 != null && (tvwRight = commonItemView9.getTvwRight()) != null) {
            tvwRight.setTextSize(1, 14.0f);
        }
        CommonItemView commonItemView10 = this.h;
        if (commonItemView10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView10, new ACListenerS49S0100000_12(this, 57));
        }
        AnimatedImageView animatedImageView = this.g;
        if (animatedImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(animatedImageView, new ACListenerS49S0100000_12(this, 58));
        }
        CommonItemView commonItemView11 = this.k;
        if (commonItemView11 != null) {
            UiExtKt.LJIL(commonItemView11, new ALambdaS896S0100000_12(this, 958));
        }
        CommonItemView commonItemView12 = this.l;
        if (commonItemView12 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView12, new ACListenerS49S0100000_12(this, 59));
        }
        CommonItemView commonItemView13 = this.j;
        if (commonItemView13 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView13, new ACListenerS49S0100000_12(this, 60));
        }
        ImageView imageView = this.r;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS49S0100000_12(this, 61));
        }
        C536690KuW c536690KuW = new C536690KuW();
        this.p = c536690KuW;
        c536690KuW.b = this;
        FragmentActivity context = getActivity();
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNullParameter(context, "context");
        WeakHandler weakHandler = new WeakHandler(c536690KuW);
        QmiHandler.setName2(weakHandler, "TeenAvatarPresenter_initHeadUploadHelper");
        c536690KuW.a = new C536640KuR(context, this, weakHandler, c536690KuW);
        TeenUserPresenter teenUserPresenter = new TeenUserPresenter();
        this.o = teenUserPresenter;
        teenUserPresenter.LIZ = this;
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        if (arguments.getBoolean("if_need_finish_or_skip", false)) {
            DmtButton dmtButton = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.g3_);
            this.f1644t = dmtButton;
            if (dmtButton != null) {
                dmtButton.setVisibility(0);
            }
            DmtButton dmtButton2 = this.f1644t;
            if (dmtButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton2, new View.OnClickListener() { // from class: X.0L5E
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C0L5E.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(C0L5E c0l5e, View view) {
                        String simpleName;
                        c0l5e.getClass();
                        ComplianceServiceProvider.settingsService().LIZJ("TeenagerProfileEditFragment click finish button.");
                        ComplianceServiceProvider.teenModeService().publicProcessTeenageModeOn(new C858660XfZ(TokenEnum.PAGE_TEENAGER_PROFILE_EDIT_CLICK_FINISH_BUTTON).LIZJ());
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c0l5e.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.TeenagerProfileEditFragment$initView$7", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenagerProfileEditFragment$initView$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        C1305620jyH.LIZIZ.addTeenAccountChangeListener(this.v);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

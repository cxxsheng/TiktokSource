package com.bytedance.android.live.profile.whitetag;

import X.C1139804Rd;
import X.C1621630sBy;
import X.C953280anz;
import X.C957590auw;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.WhiteCategoryCert;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class WhiteCertSubDialogFragment extends LiveDialogFragment {
    public static final C957590auw Companion = new C957590auw();
    public DataCenter dataCenter;
    public boolean goToCert;
    public Disposable loginDisposable;
    public UserProfileEvent originUserProfileEvent;
    public WhiteCategoryCert.SubCertInfo pageInfo;
    public View root;
    public boolean selfIsAnchor;
    public NewProfileUser targetUser;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/profile/whitetag/WhiteCertSubDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WhiteCertSubDialogFragment";
    }

    private final boolean isPortrait() {
        Resources resources;
        Configuration configuration;
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 1) {
            return false;
        }
        return true;
    }

    private final void logDialogShow() {
        String idStr;
        boolean z;
        String str;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        BaseProfileInfo baseProfileInfo;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NewProfileUser newProfileUser = this.targetUser;
        if (newProfileUser != null && (baseProfileInfo = newProfileUser.baseProfileInfo) != null) {
            idStr = baseProfileInfo.getIdStr();
        } else {
            idStr = null;
        }
        linkedHashMap.put("to_user_id", String.valueOf(idStr));
        WhiteCategoryCert.SubCertInfo subCertInfo = this.pageInfo;
        if (subCertInfo != null && subCertInfo.certStatus == 1) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "0";
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("tag_show_user_verify_status", str);
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
            str2 = currentUserIdStr;
        }
        linkedHashMap.put("user_id", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_profile_card_vertical_tag_verify_encouragement_show", linkedHashMap, IRoom.class);
    }

    public final void jumpToAnchorCenter() {
        String str;
        WhiteCategoryCert.SubCertInfo subCertInfo = this.pageInfo;
        String str2 = null;
        if (subCertInfo != null && (str = subCertInfo.schema) != null && str.length() != 0) {
            this.goToCert = true;
            if (isPortrait()) {
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
                if (iBaseLiveActionHandler != null) {
                    Context context = getContext();
                    WhiteCategoryCert.SubCertInfo subCertInfo2 = this.pageInfo;
                    if (subCertInfo2 != null) {
                        str2 = subCertInfo2.schema;
                    }
                    iBaseLiveActionHandler.handle(context, str2);
                }
            } else {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    WhiteCategoryCert.SubCertInfo subCertInfo3 = this.pageInfo;
                    if (subCertInfo3 != null) {
                        str2 = subCertInfo3.schema;
                    }
                    dataCenter.lambda$put$1("data_white_cert_schema", str2);
                }
                RxBus.LIZJ().LIZ(new C1139804Rd(1));
            }
            dismiss();
            return;
        }
        ALogger.e("WhiteCertSubDialogFragment", "schema is null or empty");
    }

    private final void setCertDesc(View view) {
        String str;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_k);
        if (textView != null) {
            WhiteCategoryCert.SubCertInfo subCertInfo = this.pageInfo;
            if (subCertInfo != null) {
                str = subCertInfo.desc;
            } else {
                str = null;
            }
            textView.setText(str);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (isPortrait()) {
            i = R.style.__res_0x7f120b78;
        } else {
            i = R.style.__res_0x7f120c94;
        }
        setStyle(1, i);
    }

    private final void setButton(View view) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.button);
        if (textView == null) {
            return;
        }
        WhiteCategoryCert.SubCertInfo subCertInfo = this.pageInfo;
        if (subCertInfo != null && subCertInfo.certStatus == 1) {
            textView.setVisibility(8);
        } else if (this.selfIsAnchor) {
            setButtonForAnchor(textView);
        } else {
            setButtonForAudience(textView);
        }
    }

    private final void setButtonForAudience(TextView textView) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIIZ(2.0f));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        textView.setBackground(gradientDrawable);
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ac29));
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 481));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && !isPortrait()) {
            window.setType(1000);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            window.setLayout(UtilityKotlinExtentionsKt.LJIIJ(352), -2);
            window.setGravity(8388693);
        }
    }

    private final void setButtonForAnchor(TextView textView) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIIZ(2.0f));
        gradientDrawable.setColor(-1);
        textView.setBackground(gradientDrawable);
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ac2a));
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d5c));
        textView.setTextSize(1, 13.0f);
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08732f);
        if (drawableLJIIJJI != null) {
            drawableLJIIJJI.setBounds(0, 0, UtilityKotlinExtentionsKt.LJIIJ(14), UtilityKotlinExtentionsKt.LJIIJ(14));
        }
        textView.setCompoundDrawables(drawableLJIIJJI, null, null, null);
        textView.setCompoundDrawablePadding(UtilityKotlinExtentionsKt.LJIIJ(2));
        LayoutParamExtensionsKt.LJIILL(textView, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void goToCert(android.view.View r6) {
        /*
            r5 = this;
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            if (r0 == 0) goto L1b
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto L1b
            boolean r1 = r0.isLogin()
            r0 = 1
            if (r1 != r0) goto L1b
            r5.jumpToAnchorCenter()
            return
        L1b:
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            if (r0 == 0) goto L7e
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r3 = r0.user()
            if (r3 == 0) goto L7e
            android.content.Context r2 = r5.getContext()
            com.bytedance.android.livesdk.user.MiddlewareLoginParams$Builder r1 = com.bytedance.android.livesdk.user.MiddlewareLoginParams.builder()
            r0 = 2131864619(0x7f11ac2b, float:1.93632E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setMsg(r0)
            java.lang.String r0 = "live_detail"
            r1.setEnterFrom(r0)
            java.lang.String r0 = "newprofile"
            r1.setActionType(r0)
            java.lang.String r0 = "live"
            r1.setSource(r0)
            r0 = -1
            r1.setFromType(r0)
            com.bytedance.android.livesdk.user.MiddlewareLoginParams r0 = r1.build()
            io.reactivex.Observable r4 = r3.login(r2, r0)
            if (r4 == 0) goto L7e
            kotlin.jvm.internal.ALambdaS906S0100000_22 r1 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 127(0x7f, float:1.78E-43)
            r1.<init>(r5, r0)
            Y.AConsumerS109S0100000_22 r3 = new Y.AConsumerS109S0100000_22
            r0 = 39
            r3.<init>(r1, r0)
            r0 = 54
            kotlin.jvm.internal.AFLambdaS380S0000000_22 r2 = kotlin.jvm.internal.AFLambdaS380S0000000_22.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS380S0000000_22 r2 = (kotlin.jvm.internal.AFLambdaS380S0000000_22) r2
            Y.AConsumerS109S0100000_22 r1 = new Y.AConsumerS109S0100000_22
            r0 = 39
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
        L7b:
            r5.loginDisposable = r0
            return
        L7e:
            r0 = 0
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.whitetag.WhiteCertSubDialogFragment.goToCert(android.view.View):void");
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ALogger.e("WhiteCertSubDialogFragment", "onConfigurationChanged");
        if (isPortrait()) {
            View view = this.root;
            if (view != null) {
                setDialogBackground(view);
                setCertTopArea(view);
                setCertDesc(view);
                setButton(view);
            }
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setLayout(-1, -1);
                window.setGravity(80);
                View view2 = this.root;
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n65)) != null) {
                    LayoutParamExtensionsKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, -1);
                }
                View view3 = this.root;
                if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.root)) != null) {
                    LayoutParamExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
                    LayoutParamExtensionsKt.LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
                    LayoutParamExtensionsKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -1);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        UserProfileEvent userProfileEvent;
        UserProfileEvent userProfileEvent2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (!this.goToCert && !C953280anz.LIZ.getValue().booleanValue() && (userProfileEvent = this.originUserProfileEvent) != null) {
            IBaseUser iBaseUser = userProfileEvent.user;
            if (iBaseUser != null) {
                userProfileEvent2 = new UserProfileEvent(iBaseUser);
            } else {
                userProfileEvent2 = new UserProfileEvent(userProfileEvent.getUserIdStr());
            }
            userProfileEvent2.setClickUserPosition(userProfileEvent.getClickUserPosition());
            userProfileEvent2.mSource = userProfileEvent.mSource;
            userProfileEvent2.mReportTypeForLog = userProfileEvent.mReportTypeForLog;
            userProfileEvent2.mReportSource = userProfileEvent.mReportSource;
            userProfileEvent2.secUserId = userProfileEvent.secUserId;
            userProfileEvent2.mCommentReportModel = userProfileEvent.mCommentReportModel;
            userProfileEvent2.setFromOtherIntercomRoom(userProfileEvent.isFromOtherIntercomRoom());
            RxBus.LIZJ().LIZ(userProfileEvent2);
        }
    }

    private final void setCertTopArea(View view) {
        int iLJIIJ;
        int iLJFF;
        IImageModel iImageModel;
        IImageModel iImageModel2;
        String str;
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bli);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_n);
        HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_l);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_o);
        if (isPortrait()) {
            iLJIIJ = C1621630sBy.LJJI();
        } else {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(340);
        }
        int iLJI = 0;
        if (hSImageView != null) {
            iLJFF = LayoutParamExtensionsKt.LJFF(hSImageView);
        } else {
            iLJFF = 0;
        }
        int i = iLJIIJ - iLJFF;
        if (hSImageView != null) {
            iLJI = LayoutParamExtensionsKt.LJI(hSImageView);
        }
        int i2 = i - iLJI;
        int i3 = (int) (i2 * 0.21574344023323616d);
        if (hSImageView != null) {
            LayoutParamExtensionsKt.LJIILL(hSImageView, i2);
            LayoutParamExtensionsKt.LJIIJ(hSImageView, i3);
        }
        WhiteCategoryCert.SubCertInfo subCertInfo = this.pageInfo;
        String str2 = null;
        if (subCertInfo != null) {
            iImageModel = subCertInfo.background;
        } else {
            iImageModel = null;
        }
        ImageLoader.LJI(hSImageView, iImageModel, i2, i3);
        if (textView != null) {
            WhiteCategoryCert.SubCertInfo subCertInfo2 = this.pageInfo;
            if (subCertInfo2 != null) {
                str = subCertInfo2.name;
            } else {
                str = null;
            }
            textView.setText(str);
        }
        WhiteCategoryCert.SubCertInfo subCertInfo3 = this.pageInfo;
        if (subCertInfo3 != null) {
            iImageModel2 = subCertInfo3.smallIcon;
        } else {
            iImageModel2 = null;
        }
        ImageLoader.LJFF(hSImageView2, iImageModel2);
        if (textView2 != null) {
            WhiteCategoryCert.SubCertInfo subCertInfo4 = this.pageInfo;
            if (subCertInfo4 != null) {
                str2 = subCertInfo4.smallIconDesc;
            }
            textView2.setText(str2);
        }
    }

    private final void setDialogBackground(View view) {
        float[] fArr;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (isPortrait()) {
            float f = 8;
            fArr = new float[]{UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), 0.0f, 0.0f, 0.0f, 0.0f};
        } else {
            float f2 = 8;
            fArr = new float[]{UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2)};
        }
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setColor(-1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setDialogBackground(view);
        setCertTopArea(view);
        setCertDesc(view);
        setButton(view);
        logDialogShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a74, viewGroup, false);
        this.root = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

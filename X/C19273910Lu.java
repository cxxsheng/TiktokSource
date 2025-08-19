package X;

import Y.ACListenerS16S0200000_2;
import Y.AObjectS175S0100000_38;
import Y.AUListenerS22S0101000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.profile.model.Popup;
import com.ss.android.ugc.aweme.profile.model.ProfileRemindInfo;
import com.ss.android.ugc.aweme.profile.model.RemindStyle;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.ObserveUserType;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileCollapseTextView;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS13S2200000_2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.10Lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19273910Lu extends C10TV {
    public static final List<String> k = new ArrayList();
    public View d;
    public View e;
    public View f;
    public ImageView g;
    public ProfileCollapseTextView h;
    public DuxBasicPanel i;
    public User j;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaAccountNotice";
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.j = null;
    }

    public final void LJJLJ() {
        View view;
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.e;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        C19295410Ub c19295410Ub = (C19295410Ub) LJJIJ(C19295410Ub.class);
        if (c19295410Ub != null && (view = c19295410Ub.j) != null) {
            view.setVisibility(8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAccountNoticeCloseEvent(C1296704va event) {
        Intrinsics.checkNotNullParameter(event, "event");
        final View view = this.e;
        if (view == null) {
            return;
        }
        ((ArrayList) k).add(AccountProxyService.userService().getCurUserId());
        if (LJJJLZIJ()) {
            final int height = view.getHeight();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(250L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS22S0101000_4(height, view, 9));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.10Lv
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LJJLJ();
                    LayoutParamExtensionsKt.LIZLLL(view, height);
                    view.setAlpha(1.0f);
                }
            });
            valueAnimatorOfFloat.start();
            return;
        }
        LJJLJ();
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        String dialogTitle;
        String dialogContent;
        RemindStyle remindStyleLight;
        UrlModel icon;
        String textColor;
        String bgColor;
        View view;
        View view2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        FragmentActivity fragmentActivityLJJIJIIJI;
        Intrinsics.checkNotNullParameter(user, "user");
        this.j = user;
        ProfileRemindInfo profileRemindInfo = user.profileRemindInfo;
        FragmentActivity fragmentActivityLJJIJIIJI2 = LJJIJIIJI();
        if (profileRemindInfo != null) {
            Popup popupInfo = profileRemindInfo.getPopupInfo();
            if (popupInfo != null) {
                dialogTitle = popupInfo.getDialogTitle();
            } else {
                dialogTitle = null;
                if (profileRemindInfo != null) {
                }
            }
            Popup popupInfo2 = profileRemindInfo.getPopupInfo();
            if (popupInfo2 != null) {
                dialogContent = popupInfo2.getDialogContent();
            } else {
                dialogContent = null;
                if (profileRemindInfo != null) {
                }
            }
            if (fragmentActivityLJJIJIIJI2 != null) {
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                if (!((ArrayList) k).contains(curUserId) && LJJIJIIJI() != null && profileRemindInfo.isValid() && dialogTitle != null && dialogTitle.length() != 0 && dialogContent != null && dialogContent.length() != 0) {
                    if (TiktokSkinHelper.isNightMode()) {
                        remindStyleLight = profileRemindInfo.getRemindStyleDark();
                    } else {
                        remindStyleLight = profileRemindInfo.getRemindStyleLight();
                    }
                    if (remindStyleLight != null) {
                        icon = remindStyleLight.getIcon();
                        try {
                            textColor = remindStyleLight.getTextColor();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.pan14", "lofuus", "java/lang/Throwable", ProfileManager.VERSION);
                            LJJLJ();
                            return;
                        }
                    } else {
                        icon = null;
                        textColor = null;
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
                    if (remindStyleLight != null) {
                        bgColor = remindStyleLight.getBgColor();
                    } else {
                        bgColor = null;
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor);
                    View view3 = this.e;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    View view4 = this.d;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(icon));
                    lightenImageRequestBuilderLoad.intoImageView(this.g);
                    lightenImageRequestBuilderLoad.callerId("profile_panda_account_notice");
                    lightenImageRequestBuilderLoad.display();
                    ProfileCollapseTextView profileCollapseTextView = this.h;
                    String text = profileRemindInfo.getText();
                    if (profileCollapseTextView != null && text != null && text.length() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(text);
                        sb.append(' ');
                        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                        Drawable drawable = ContextCompat.getDrawable(fragmentActivityLJJIJIIJI2, R.drawable.__res_0x7f082a00);
                        if (drawable != null) {
                            float fDp2px = DuxUnitExtensionKt.dp2px(12);
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            int iLJIJJ = (int) (fDp2px * ProfileLargeFontModeUtil.LJIJJ());
                            DrawableCompat.setTint(drawable, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            drawable.setBounds(0, 0, iLJIJJ, iLJIJJ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CenterImageSpan(drawable), spannableString.length() - 1, spannableString.length(), 33);
                        }
                        profileCollapseTextView.setText(spannableString);
                        profileCollapseTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                    View view5 = this.f;
                    if (view5 != null) {
                        C1258404pP.LIZJ(view5, new ALambdaS13S2200000_2(this, fragmentActivityLJJIJIIJI2, dialogTitle, dialogContent, 3));
                    }
                    C19295410Ub c19295410Ub = (C19295410Ub) LJJIJ(C19295410Ub.class);
                    if (c19295410Ub != null && (view2 = c19295410Ub.j) != null) {
                        Drawable[] drawableArr = new Drawable[2];
                        Lazy lazy = PandaViewUtils.LIZ;
                        if (ProfileDarkBgExp.LIZIZ && (fragmentActivityLJJIJIIJI = c19295410Ub.LJJIJIIJI()) != null) {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, R.color.__res_0x7f060004);
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = c19295410Ub.p;
                        }
                        drawableArr[0] = PandaViewUtils.LJIIJJI(12.0f, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                        drawableArr[1] = PandaViewUtils.LJIIJJI(12.0f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                        view2.setBackground(new LayerDrawable(drawableArr));
                    }
                    C19295410Ub c19295410Ub2 = (C19295410Ub) LJJIJ(C19295410Ub.class);
                    if (c19295410Ub2 != null && (view = c19295410Ub2.j) != null) {
                        view.setVisibility(0);
                    }
                    if (fragmentActivityLJJIJIIJI2 instanceof UserProfileActivity) {
                        LJJZ(user, "personal_punish_pub_show", null);
                        LJJLJLI("profile_remind_show", "profile_remind_show");
                        return;
                    }
                    return;
                }
            }
        }
        LJJLJ();
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.d = viewGroup;
        View viewLJII = PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2b86, true);
        this.e = viewLJII;
        if (viewGroup != null) {
            viewGroup.addView(viewLJII);
        }
        ProfileCollapseTextView profileCollapseTextView = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cy4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewGroup != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.scm);
        } else {
            imageView = null;
        }
        this.g = imageView;
        if (viewGroup != null) {
            profileCollapseTextView = (ProfileCollapseTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.sda);
        }
        this.h = profileCollapseTextView;
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.LIZLLL(16, this.g);
        profileLargeFontModeUtil.LIZLLL(12, this.f);
        ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(activity, this, 893);
        ProfileCollapseTextView profileCollapseTextView2 = this.h;
        if (profileCollapseTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(profileCollapseTextView2, aCListenerS16S0200000_2);
        }
        ImageView imageView2 = this.g;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, aCListenerS16S0200000_2);
        }
        View view = this.f;
        if (view != null) {
            ViewExtensionsKt.LIZIZ(view, DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(36), false);
        }
        LJJLIIIJLJLI(ObserveUserType.FULL_USER, new AObjectS175S0100000_38(this, NitaOptAB.OPEN_ALL));
        return this.e;
    }

    public final void LJJLJLI(String str, String str2) {
        Integer numValueOf;
        String remindId;
        String uid;
        String business;
        ProfileRemindInfo profileRemindInfo;
        ProfileRemindInfo profileRemindInfo2;
        ProfileRemindInfo profileRemindInfo3;
        ProfileRemindInfo profileRemindInfo4;
        C415210G9s c415210G9s = new C415210G9s(str);
        Map<String, Object> map = c415210G9s.LIZJ;
        JSONObject jSONObject = new JSONObject();
        try {
            User user = this.j;
            String remindLevel = null;
            if (user != null && (profileRemindInfo4 = user.profileRemindInfo) != null) {
                numValueOf = Integer.valueOf(profileRemindInfo4.getType());
            } else {
                numValueOf = null;
            }
            jSONObject.put("type", numValueOf);
            User user2 = this.j;
            if (user2 != null && (profileRemindInfo3 = user2.profileRemindInfo) != null) {
                remindId = profileRemindInfo3.getRemindId();
            } else {
                remindId = null;
            }
            jSONObject.put("remindId", remindId);
            User user3 = this.j;
            if (user3 != null) {
                uid = user3.getUid();
            } else {
                uid = null;
            }
            jSONObject.put("uid", uid);
            User user4 = this.j;
            if (user4 != null && (profileRemindInfo2 = user4.profileRemindInfo) != null) {
                business = profileRemindInfo2.getBusiness();
            } else {
                business = null;
            }
            jSONObject.put("business", business);
            User user5 = this.j;
            if (user5 != null && (profileRemindInfo = user5.profileRemindInfo) != null) {
                remindLevel = profileRemindInfo.getRemindLevel();
            }
            jSONObject.put("remind_level", remindLevel);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.pan14", "recordProfile", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "profile_remind_close report error");
            PandaLog.LIZJ("PandaAccountNotice", "profile_remind_close report error", th);
        }
        map.put(str2, jSONObject);
        PandaNetworkKt.LIZ(c415210G9s, PandaNetApi.RecordEnterProfile, AFLambdaS362S0000000_9.get$arr$(BuildConfig.VERSION_CODE));
    }

    public final void LJJZ(User user, String str, Map map) {
        ProfileRemindInfo profileRemindInfo;
        String str2;
        Integer numValueOf;
        String remindId;
        String business;
        String remindLevel = null;
        if (user != null && (profileRemindInfo = user.profileRemindInfo) != null && profileRemindInfo.getRemindId() != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (LJJJLIIL()) {
                str2 = "personal_homepage";
            } else {
                str2 = "others_homepage";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            ProfileRemindInfo profileRemindInfo2 = user.profileRemindInfo;
            if (profileRemindInfo2 != null) {
                numValueOf = Integer.valueOf(profileRemindInfo2.getType());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("punish_type", numValueOf);
            ProfileRemindInfo profileRemindInfo3 = user.profileRemindInfo;
            if (profileRemindInfo3 != null) {
                remindId = profileRemindInfo3.getRemindId();
            } else {
                remindId = null;
            }
            eventMapBuilderNewBuilder.appendParam("punish_id", remindId);
            eventMapBuilderNewBuilder.appendParam("author_id", user.getUid());
            ProfileRemindInfo profileRemindInfo4 = user.profileRemindInfo;
            if (profileRemindInfo4 != null) {
                business = profileRemindInfo4.getBusiness();
            } else {
                business = null;
            }
            eventMapBuilderNewBuilder.appendParam("business", business);
            ProfileRemindInfo profileRemindInfo5 = user.profileRemindInfo;
            if (profileRemindInfo5 != null) {
                remindLevel = profileRemindInfo5.getRemindLevel();
            }
            eventMapBuilderNewBuilder.appendParam("remind_level", remindLevel);
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaAccountNotice", "com.ss.android.ugc.aweme.profile.panda.PandaAccountNotice", "reportAccountNoticeEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/util/Map;)V", "0");
        }
    }
}

package X;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0aqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954880aqZ extends AbstractC954790aqQ {
    public static final int LJIIIZ = UtilityKotlinExtentionsKt.LJIIJ(30);
    public final InterfaceC954850aqW LIZIZ;
    public View LIZJ;
    public HSImageView LIZLLL;
    public TextView LJ;
    public final Lazy LJFF;
    public final C954890aqa LJI;
    public final boolean LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.MyLiveAvatarNameComponent.INSTANCE;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
        InterfaceC954870aqY interfaceC954870aqYLJIILIIL = ProfileContextKt.LJIILIIL(this.LIZIZ);
        if (interfaceC954870aqYLJIILIIL != null) {
            interfaceC954870aqYLJIILIIL.LIZLLL(this.LJI);
        }
        this.LJIIIIZZ = false;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0aqa] */
    public C954880aqZ(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 352));
        this.LJI = new C0WSB() { // from class: X.0aqa
            @Override // X.C0WSB
            public final void LIZ(int i, int i2, int i3) {
                int bottom;
                Float fValueOf;
                View view;
                Float fValueOf2;
                View view2;
                Float fValueOf3;
                View view3;
                C954880aqZ c954880aqZ = this.LIZ;
                InterfaceC954480apv interfaceC954480apv = (InterfaceC954480apv) c954880aqZ.LJFF.getValue();
                if (interfaceC954480apv != null) {
                    bottom = interfaceC954480apv.getBottom();
                } else {
                    bottom = 0;
                }
                int i4 = C954880aqZ.LJIIIZ;
                if (i >= bottom + i4) {
                    View view4 = c954880aqZ.LIZJ;
                    if (view4 != null) {
                        fValueOf3 = Float.valueOf(view4.getAlpha());
                    } else {
                        fValueOf3 = null;
                    }
                    if (!Intrinsics.areEqual(fValueOf3, 1.0f) && (view3 = c954880aqZ.LIZJ) != null) {
                        view3.setAlpha(1.0f);
                    }
                } else if (i < bottom) {
                    View view5 = c954880aqZ.LIZJ;
                    if (view5 != null) {
                        fValueOf2 = Float.valueOf(view5.getAlpha());
                    } else {
                        fValueOf2 = null;
                    }
                    if (!Intrinsics.areEqual(fValueOf2, 0.0f) && (view2 = c954880aqZ.LIZJ) != null) {
                        view2.setAlpha(0.0f);
                    }
                } else {
                    float f = (float) ((i - bottom) / i4);
                    View view6 = c954880aqZ.LIZJ;
                    if (view6 != null) {
                        fValueOf = Float.valueOf(view6.getAlpha());
                    } else {
                        fValueOf = null;
                    }
                    if (!Intrinsics.areEqual(fValueOf, f) && (view = c954880aqZ.LIZJ) != null) {
                        view.setAlpha(f);
                    }
                }
                C954880aqZ c954880aqZ2 = this.LIZ;
                if (c954880aqZ2.LJII) {
                    if (i2 >= i3) {
                        if (!c954880aqZ2.LJIIIIZZ) {
                            View view7 = c954880aqZ2.LIZJ;
                            if (view7 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new View.OnClickListener() { // from class: X.04k9
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view8) {
                                        ViewEventTracker.onViewClick(view8);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view8);
                                        } else {
                                            OperateMonitor.onClick(view8, ViewOnClickListenerC1225804k9.class.getName());
                                            LIZ(this, view8);
                                        }
                                    }

                                    public static void LIZ(ViewOnClickListenerC1225804k9 viewOnClickListenerC1225804k9, View view8) {
                                        String simpleName;
                                        viewOnClickListenerC1225804k9.getClass();
                                        ALogger.i("ProfileMyLiveAvatarNameComponent", "component click");
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(viewOnClickListenerC1225804k9.toString());
                                                sb.append(',');
                                                if (view8 == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view8.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.myl.ProfileMyLiveAvatarNameComponent$blockClick$1", "com_bytedance_android_live_profile_ui_component_descriptioncomponent_mylive_ProfileMyLiveAvatarNameComponent$blockClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                            }
                            c954880aqZ2.LJIIIIZZ = true;
                            return;
                        }
                        return;
                    }
                    if (!c954880aqZ2.LJIIIIZZ) {
                        return;
                    }
                    View view8 = c954880aqZ2.LIZJ;
                    if (view8 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, null);
                    }
                    c954880aqZ2.LJIIIIZZ = false;
                }
            }
        };
        Boolean value = new SettingKey<Boolean>() { // from class: X.07zZ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LJII = value.booleanValue();
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        ((C955080aqt) interfaceC954800aqR).LIZIZ(R.layout.__res_0x7f0d4059, true);
        this.LIZJ = LJIIJ(R.id.root);
        this.LIZLLL = (HSImageView) LJIIJ(R.id.avatar);
        this.LJ = (TextView) LJIIJ(R.id.ob2);
        InterfaceC954870aqY interfaceC954870aqYLJIILIIL = ProfileContextKt.LJIILIIL(this.LIZIZ);
        if (interfaceC954870aqYLJIILIIL != null) {
            interfaceC954870aqYLJIILIIL.LJFF(this.LJI);
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        ProfileCustomSkin profileCustomSkin;
        ProfileCustomSkin.GradientColor gradientColor;
        TextView textView;
        ProfileCustomSkin profileCustomSkin2;
        ProfileCustomSkin.BgUI bgUI;
        ProfileCustomSkin.GradientColor gradientColor2;
        IImageModel iImageModel;
        Intrinsics.checkNotNullParameter(user, "user");
        BaseProfileInfo baseProfileInfo = user.baseProfileInfo;
        if (baseProfileInfo != null && (iImageModel = baseProfileInfo.avatarThumb) != null) {
            ImageLoader.LJI(this.LIZLLL, iImageModel, UtilityKotlinExtentionsKt.LJIIJ(24), UtilityKotlinExtentionsKt.LJIIJ(24));
        }
        TextView textView2 = this.LJ;
        if (textView2 != null) {
            textView2.setText(user.getDisplayName());
        }
        ProfileSkin profileSkin = user.mProfileSkin;
        String str = null;
        if (profileSkin != null && (profileCustomSkin2 = profileSkin.skin) != null && (bgUI = profileCustomSkin2.bgSkin) != null && (gradientColor2 = bgUI.bgColor) != null) {
            str = gradientColor2.from;
        }
        View view = this.LIZJ;
        if (view != null) {
            C953670aoc.LJFF(view, str);
        }
        try {
            ProfileSkin profileSkin2 = user.mProfileSkin;
            if (profileSkin2 != null && (profileCustomSkin = profileSkin2.skin) != null && (gradientColor = profileCustomSkin.nickNameColor) != null) {
                final String str2 = gradientColor.from;
                final String str3 = gradientColor.to;
                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0 && (textView = this.LJ) != null) {
                    TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0WiJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C954880aqZ c954880aqZ = this.a;
                            TextView textView3 = c954880aqZ.LJ;
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3);
                            c954880aqZ.getClass();
                            if (textView3 != null) {
                                textView3.getPaint().setShader(new LinearGradient(0.0f, textView3.getHeight(), 0.0f, 0.0f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, Shader.TileMode.CLAMP));
                                textView3.invalidate();
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.myl.pro252", "biusd", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load name color error: ");
            sb.append(e.getMessage());
            ALogger.e("ProfileMyLiveAvatarNameComponent", StringBuilderCache.release(sb));
        }
    }
}

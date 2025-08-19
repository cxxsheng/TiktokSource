package com.bytedance.android.live.profile.ui.component;

import X.C1621630sBy;
import X.C946070acM;
import X.C946080acN;
import X.C946090acO;
import X.C946100acP;
import X.C953300ao1;
import X.C953380ao9;
import X.C954840aqV;
import X.C955390arO;
import X.InterfaceC953320ao3;
import X.InterfaceC953360ao7;
import X.InterfaceC953690aoe;
import Y.ACListenerS59S0100000_22;
import Y.AObjectS160S0100000_22;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileFollowInfo;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.component.base.DataAssembler;
import com.bytedance.android.live.profile.ui.component.view.button.ProfileFollowButtonView;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileButtonAreaComponent extends DataAssembler<C946090acO> {
    public final InterfaceC953360ao7 LJI;
    public AnimatorSet LJII;
    public ProfileFollowButtonView LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public C946070acM LJIIL;
    public C946080acN LJIILIIL;
    public C946080acN LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.BasicButtonArea.INSTANCE;
    }

    public final InterfaceC953690aoe LJJ() {
        return (InterfaceC953690aoe) this.LJIILL.getValue();
    }

    public final boolean LJJI() {
        return ((Boolean) this.LJIILLIIL.getValue()).booleanValue();
    }

    public final boolean LJJIFFI() {
        Object value = this.LJIIZILJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler, X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.LIZLLL(user);
        if (this.LJIIIIZZ != null) {
            LJJ().xP0().observe(this.LJI.LIZLLL(), new AObjectS160S0100000_22(this, 32));
            ProfileFollowButtonView profileFollowButtonView = this.LJIIIIZZ;
            if (profileFollowButtonView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(profileFollowButtonView, new ACListenerS59S0100000_22(this, 8));
            }
        }
        C946070acM c946070acM = this.LJIIL;
        if (c946070acM != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c946070acM, new ACListenerS59S0100000_22(this, 9));
        }
        if (this.LJIILIIL != null && this.LJI.LIZJ() == 1) {
            LJJ().k00().observe(this.LJI.LIZLLL(), new AObjectS160S0100000_22(this, 33));
        }
        if (this.LJIILJJIL != null) {
            LJJII(Integer.valueOf((int) user.followInfo.getFollowStatus()));
            LJJ().xP0().observe(this.LJI.LIZLLL(), new AObjectS160S0100000_22(this, 34));
            C946080acN c946080acN = this.LJIILJJIL;
            if (c946080acN != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c946080acN, new ACListenerS59S0100000_22(this, 10));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        String strLIZ;
        int i;
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJFF(user);
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            C953300ao1 c953300ao1 = (C953300ao1) it.next();
            InterfaceC953320ao3<T> interfaceC953320ao3 = c953300ao1.LIZLLL;
            if (interfaceC953320ao3 != 0) {
                interfaceC953320ao3.LIZJ(c953300ao1.LIZJ, user, LJIJ().LIZ().y);
            }
            if (c953300ao1.LIZLLL != null && (strLIZ = C955390arO.LIZ((C946090acO) c953300ao1.LIZJ)) != null) {
                if (LJJI() && ((i = c953300ao1.LIZ) == 0 || i == 1)) {
                    if (!user.isFollowing()) {
                        this.LJI.LIZIZ().bi(TrackArea.BasicAreaArea, strLIZ);
                    } else {
                        int i2 = c953300ao1.LIZ;
                        if (i2 != 0) {
                            if (i2 == 1) {
                                this.LJI.LIZIZ().bi(TrackArea.BasicAreaArea, "follow");
                            }
                        } else {
                            this.LJI.LIZIZ().bi(TrackArea.BasicAreaArea, "fans_group");
                        }
                    }
                } else {
                    this.LJI.LIZIZ().bi(TrackArea.BasicAreaArea, strLIZ);
                    if (c953300ao1.LIZ == 15) {
                        this.LJI.LIZIZ().ph().getClass();
                        MiddlewareLiveLogger.inst().sendLogNoPrefix("show_create_public_group_entry", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", "profile_card"), TuplesKt.to("enter_from", "live_room")), new Object[0]);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        NewProfileUser newProfileUserTn;
        Long lValueOf;
        Boolean boolValueOf;
        ProfileFollowInfo profileFollowInfo;
        ProfileFollowInfo profileFollowInfo2;
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileButtonAreaComponent update");
        C954840aqV c954840aqVLIZIZ = this.LJI.LIZIZ();
        Long lValueOf2 = null;
        if (c954840aqVLIZIZ != null) {
            newProfileUserTn = c954840aqVLIZIZ.tn();
        } else {
            newProfileUserTn = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("before user follow status: ");
        if (newProfileUserTn != null && (profileFollowInfo2 = newProfileUserTn.followInfo) != null) {
            lValueOf = Long.valueOf(profileFollowInfo2.getFollowStatus());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", isFollowing: ");
        if (newProfileUserTn != null) {
            boolValueOf = Boolean.valueOf(newProfileUserTn.isFollowing());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("current user follow status: ");
        ProfileFollowInfo profileFollowInfo3 = newUser.followInfo;
        if (profileFollowInfo3 != null) {
            lValueOf2 = Long.valueOf(profileFollowInfo3.getFollowStatus());
        }
        sb2.append(lValueOf2);
        sb2.append(", isFollowing: ");
        sb2.append(newUser.isFollowing());
        ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb2));
        ProfileFollowInfo profileFollowInfo4 = newUser.followInfo;
        if (profileFollowInfo4 == null || profileFollowInfo4.isInvalidFollowStatus()) {
            ALogger.e("NewUserProfile_ProfilePre", "new user follow info is error");
        }
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            C953300ao1 c953300ao1 = (C953300ao1) it.next();
            InterfaceC953320ao3<T> interfaceC953320ao3 = c953300ao1.LIZLLL;
            if (interfaceC953320ao3 != 0) {
                interfaceC953320ao3.LIZ(c953300ao1.LIZJ, newUser);
            }
            if (c953300ao1.LIZ == 7 && (profileFollowInfo = newUser.followInfo) != null) {
                LJJII(Integer.valueOf((int) profileFollowInfo.getFollowStatus()));
            }
        }
    }

    public final void LJJII(Integer num) {
        int i;
        int i2;
        int i3 = R.drawable.__res_0x7f086b0d;
        int i4 = -1;
        if (num != null) {
            if (num.intValue() == 0) {
                C946080acN c946080acN = this.LJIILJJIL;
                if (c946080acN != null) {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a308);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    c946080acN.setText(strLJJIII);
                }
                C946080acN c946080acN2 = this.LJIILJJIL;
                if (c946080acN2 != null) {
                    if (!this.LJI.LLIIIL()) {
                        i3 = -1;
                    }
                    c946080acN2.LJIIJ(Integer.valueOf(i3), null);
                    return;
                }
                return;
            }
            if (num.intValue() == 1) {
                if (LJJ().Ml0()) {
                    i2 = R.string.__res_0x7f11a30d;
                } else {
                    i2 = R.string.__res_0x7f11a30c;
                }
                C946080acN c946080acN3 = this.LJIILJJIL;
                if (c946080acN3 != null) {
                    String strLJJIII2 = C1621630sBy.LJJIII(i2);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    c946080acN3.setText(strLJJIII2);
                }
                C946080acN c946080acN4 = this.LJIILJJIL;
                if (c946080acN4 == null) {
                    return;
                }
                c946080acN4.LJIIJ(-1, null);
                return;
            }
            if (num.intValue() == 2) {
                if (LJJ().Ml0()) {
                    i = R.string.__res_0x7f11a30b;
                } else {
                    i = R.string.__res_0x7f11a30a;
                }
                if (!LJJ().Ml0()) {
                    i4 = R.drawable.__res_0x7f086b07;
                }
                C946080acN c946080acN5 = this.LJIILJJIL;
                if (c946080acN5 != null) {
                    String strLJJIII3 = C1621630sBy.LJJIII(i);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                    c946080acN5.setText(strLJJIII3);
                }
                C946080acN c946080acN6 = this.LJIILJJIL;
                if (c946080acN6 == null) {
                    return;
                }
                c946080acN6.LJIIJ(Integer.valueOf(i4), null);
                return;
            }
            if (num.intValue() != 3) {
                return;
            }
            C946080acN c946080acN7 = this.LJIILJJIL;
            if (c946080acN7 != null) {
                String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a309);
                Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                c946080acN7.setText(strLJJIII4);
            }
            C946080acN c946080acN8 = this.LJIILJJIL;
            if (c946080acN8 == null) {
                return;
            }
            if (!this.LJI.LLIIIL()) {
                i3 = -1;
            }
            c946080acN8.LJIIJ(Integer.valueOf(i3), null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileButtonAreaComponent(InterfaceC953360ao7 hostBehavior, ViewGroup container) {
        super(hostBehavior, container);
        Intrinsics.checkNotNullParameter(hostBehavior, "hostBehavior");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LJI = hostBehavior;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 334));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 333));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 335));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 337));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 336));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(36));
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler
    public final ViewGroup.LayoutParams LJIJI(int i, C946100acP c946100acP) {
        LinearLayout.LayoutParams layoutParams;
        C946090acO data = (C946090acO) c946100acP;
        Intrinsics.checkNotNullParameter(data, "data");
        if (i != 0) {
            layoutParams = new LinearLayout.LayoutParams(data.LIZJ, -1);
            layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(6);
            if (data.LIZJ == 0) {
                layoutParams.weight = 1.0f;
            }
        } else {
            layoutParams = new LinearLayout.LayoutParams(0, -1);
            layoutParams.weight = 1.0f;
            layoutParams.gravity = 17;
        }
        if (data.LIZ == 14 && C953380ao9.a == null) {
            C953380ao9 c953380ao9 = (C953380ao9) ServiceManager.getService(C953380ao9.class);
            if (c953380ao9 == null) {
                c953380ao9 = new C953380ao9();
            }
            C953380ao9.a = c953380ao9;
        }
        return layoutParams;
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler
    public final View LJIILJJIL(C946100acP data, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        int i = data.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 7) {
                            if (i != 10) {
                                if (i != 11) {
                                    Context context = LJIIZILJ().getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    return new C946080acN(context);
                                }
                                this.LJI.LIZ().jl1();
                                final Context context2 = LJIIZILJ().getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                return new C946080acN(context2) { // from class: X.0acL
                                    public TextView f;

                                    @Override // X.C946080acN
                                    /* renamed from: LIZLLL */
                                    public final void LIZIZ(C946090acO data2, NewProfileUser user2) {
                                        Intrinsics.checkNotNullParameter(data2, "data");
                                        Intrinsics.checkNotNullParameter(user2, "user");
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(context2, null, 0);
                                        Intrinsics.checkNotNullParameter(context2, "context");
                                    }

                                    @Override // X.C946080acN, android.view.View
                                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                        if (boolValueOf != null) {
                                            boolean zBooleanValue = boolValueOf.booleanValue();
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                                    return zBooleanValue;
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.but.ProfileOwnerCenterButtonView", "com_bytedance_android_live_profile_ui_component_view_button_ProfileOwnerCenterButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                            return zBooleanValue;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                    }

                                    @Override // X.C946080acN
                                    public final void LJ(Context context3) throws Throwable {
                                        Intrinsics.checkNotNullParameter(context3, "context");
                                        if (ProfilePreInflateUtil.LIZ()) {
                                            ProfilePreInflateViewInfo profilePreInflateViewInfo = ProfilePreInflateViewInfo.TTLIVE_PROFILE_OWNER_CENTER_BUTTON;
                                            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context3);
                                            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                                            ProfilePreInflateUtil.LIZJ(profilePreInflateViewInfo, context3, layoutInflaterFrom, this, true);
                                        } else {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context3), R.layout.__res_0x7f0d406f, this, true);
                                        }
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r8c);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                        setContentView((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r8d);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                    }

                                    @Override // X.C946080acN, X.InterfaceC953320ao3
                                    public final /* bridge */ /* synthetic */ void LIZ(Object obj, NewProfileUser newProfileUser) {
                                        LIZ((C946090acO) obj, newProfileUser);
                                    }

                                    @Override // X.C946080acN, X.InterfaceC953320ao3
                                    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, NewProfileUser newProfileUser) {
                                        LIZIZ((C946090acO) obj, newProfileUser);
                                    }

                                    @Override // X.C946080acN
                                    /* renamed from: LJIIJJI */
                                    public final void LIZ(C946090acO data2, NewProfileUser user2) {
                                        Intrinsics.checkNotNullParameter(data2, "data");
                                        Intrinsics.checkNotNullParameter(user2, "user");
                                        getContentView().setBackgroundResource(R.drawable.__res_0x7f086470);
                                        TextView textView = this.f;
                                        if (textView == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("text");
                                            textView = null;
                                        }
                                        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
                                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r8b);
                                        if (imageView != null) {
                                            imageView.clearColorFilter();
                                        }
                                        ProfileSkin profileSkin = user2.mProfileSkin;
                                        if (profileSkin != null) {
                                            LJFF(data2, profileSkin);
                                        }
                                    }
                                };
                            }
                            final Context context3 = LJIIZILJ().getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            return new C946080acN(context3) { // from class: X.0acQ
                                public ViewGroup f;
                                public ImageView g;
                                public View h;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(context3, null, 0);
                                    Intrinsics.checkNotNullParameter(context3, "context");
                                }

                                @Override // X.C946080acN, android.view.View
                                public final boolean onTouchEvent(MotionEvent motionEvent) {
                                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                    if (boolValueOf != null) {
                                        boolean zBooleanValue = boolValueOf.booleanValue();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                                return zBooleanValue;
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.but.ProfileAnchorSetButtonView", "com_bytedance_android_live_profile_ui_component_view_button_ProfileAnchorSetButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                        return zBooleanValue;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }

                                @Override // X.C946080acN
                                public final void LJ(Context context4) throws Throwable {
                                    Intrinsics.checkNotNullParameter(context4, "context");
                                    if (ProfilePreInflateUtil.LIZ()) {
                                        ProfilePreInflateViewInfo profilePreInflateViewInfo = ProfilePreInflateViewInfo.TTLIVE_PROFILE_ECOM_SET_BUTTON;
                                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context4);
                                        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                                        ProfilePreInflateUtil.LIZJ(profilePreInflateViewInfo, context4, layoutInflaterFrom, this, true);
                                    } else {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context4), R.layout.__res_0x7f0d4063, this, true);
                                    }
                                    this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6z);
                                    this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6v);
                                    this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6w);
                                }

                                @Override // X.C946080acN, X.InterfaceC953320ao3
                                public final /* bridge */ /* synthetic */ void LIZ(Object obj, NewProfileUser newProfileUser) {
                                    LIZ((C946090acO) obj, newProfileUser);
                                }

                                @Override // X.C946080acN, X.InterfaceC953320ao3
                                public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, NewProfileUser newProfileUser) {
                                    LIZIZ((C946090acO) obj, newProfileUser);
                                }

                                @Override // X.C946080acN, X.InterfaceC953320ao3
                                public final /* bridge */ /* synthetic */ void LJFF(Object obj, ProfileSkin profileSkin) {
                                    LJFF((C946090acO) obj, profileSkin);
                                }

                                @Override // X.C946080acN
                                /* renamed from: LIZLLL */
                                public final void LIZIZ(C946090acO data2, NewProfileUser user2) {
                                    View view;
                                    Intrinsics.checkNotNullParameter(data2, "data");
                                    Intrinsics.checkNotNullParameter(user2, "user");
                                    InterfaceC957230auM interfaceC957230auMLIZ = C946120acR.LIZ();
                                    if (interfaceC957230auMLIZ != null && interfaceC957230auMLIZ.Od1() && (view = this.h) != null) {
                                        view.setVisibility(0);
                                    }
                                }

                                @Override // X.C946080acN
                                /* renamed from: LJII */
                                public final void LJFF(C946090acO data2, ProfileSkin skin) {
                                    ProfileCustomSkin.SecondaryButtonUI secondaryButtonUI;
                                    Intrinsics.checkNotNullParameter(data2, "data");
                                    Intrinsics.checkNotNullParameter(skin, "skin");
                                    ProfileCustomSkin profileCustomSkin = skin.skin;
                                    if (profileCustomSkin != null && (secondaryButtonUI = profileCustomSkin.secondaryButtonSkin) != null) {
                                        String str = secondaryButtonUI.iconColor;
                                        String str2 = secondaryButtonUI.borderColor;
                                        String str3 = secondaryButtonUI.backgroundColor;
                                        ViewGroup viewGroup = this.f;
                                        if (viewGroup != null) {
                                            C953670aoc.LJFF(viewGroup, str3);
                                            C953670aoc.LIZJ(viewGroup, str2);
                                        }
                                        ImageView imageView = this.g;
                                        if (imageView != null) {
                                            C953670aoc.LJ(imageView, str);
                                        }
                                    }
                                }

                                @Override // X.C946080acN
                                /* renamed from: LJIIJJI */
                                public final void LIZ(C946090acO data2, NewProfileUser user2) {
                                    Intrinsics.checkNotNullParameter(data2, "data");
                                    Intrinsics.checkNotNullParameter(user2, "user");
                                    ViewGroup viewGroup = this.f;
                                    if (viewGroup != null) {
                                        viewGroup.setBackgroundResource(R.drawable.__res_0x7f086470);
                                    }
                                    ImageView imageView = this.g;
                                    if (imageView != null) {
                                        imageView.clearColorFilter();
                                    }
                                    LIZIZ(data2, user2);
                                    ProfileSkin profileSkin = user2.mProfileSkin;
                                    if (profileSkin != null) {
                                        LJFF(data2, profileSkin);
                                    }
                                }
                            };
                        }
                        Context context4 = LJIIZILJ().getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        C946080acN c946080acN = new C946080acN(context4);
                        this.LJIILJJIL = c946080acN;
                        return c946080acN;
                    }
                    final Context context5 = LJIIZILJ().getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    return new C946080acN(context5) { // from class: X.0acH
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context5, null, 0);
                            Intrinsics.checkNotNullParameter(context5, "context");
                        }

                        @Override // X.C946080acN, android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.but.ProfileJumpToOtherRoomButtonView", "com_bytedance_android_live_profile_ui_component_view_button_ProfileJumpToOtherRoomButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        @Override // X.C946080acN, X.InterfaceC953320ao3
                        public final /* bridge */ /* synthetic */ void LIZJ(Object obj, NewProfileUser newProfileUser, InterfaceC945950acA interfaceC945950acA) {
                            LIZJ((C946090acO) obj, newProfileUser, interfaceC945950acA);
                        }

                        @Override // X.C946080acN
                        /* renamed from: LJIIIIZZ */
                        public final void LIZJ(C946090acO data2, NewProfileUser user2, InterfaceC945950acA logUseCase) {
                            Intrinsics.checkNotNullParameter(data2, "data");
                            Intrinsics.checkNotNullParameter(user2, "user");
                            Intrinsics.checkNotNullParameter(logUseCase, "logUseCase");
                            C945990acE.LIZ(user2, logUseCase);
                            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", String.valueOf(user2.baseProfileInfo.getIdStr())), TuplesKt.to("room_id", String.valueOf(user2.getLiveRoomId())));
                            mapMutableMapOf.put("enter_method", "personal_card");
                            MiddlewareLiveLogger.inst().sendLog("livesdk_live_show", mapMutableMapOf, C274780Aj3.class);
                        }
                    };
                }
                Context context6 = LJIIZILJ().getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                C946080acN c946080acN2 = new C946080acN(context6);
                this.LJIILIIL = c946080acN2;
                return c946080acN2;
            }
            Context context7 = LJIIZILJ().getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            C946070acM c946070acM = new C946070acM(context7);
            c946070acM.setFansGroupEnhance(LJJI());
            c946070acM.setFansGroupTextOpt(LJJIFFI());
            this.LJIIL = c946070acM;
            Intrinsics.checkNotNull(c946070acM);
            return c946070acM;
        }
        Context context8 = LJIIZILJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        ProfileFollowButtonView profileFollowButtonView = new ProfileFollowButtonView(context8);
        profileFollowButtonView.setFansGroupEnhance(LJJI());
        profileFollowButtonView.setFansGroupTextOpt(LJJIFFI());
        this.LJIIIIZZ = profileFollowButtonView;
        Intrinsics.checkNotNull(profileFollowButtonView);
        return profileFollowButtonView;
    }
}

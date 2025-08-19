package X;

import Y.AObjectS175S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileCancelFollowDialogFragment;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10X9, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10X9 extends LinearLayout implements InterfaceC1382030lxW, C1D73 {
    public final ProfileMoreItemViewModel a;
    public boolean b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public ProfileCancelFollowDialogFragment g;
    public User h;
    public boolean i;
    public boolean j;
    public final Lazy k;
    public final C10XA l;

    @Override // android.view.View, X.C1D73
    public String getTag() {
        return "follow";
    }

    public void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
    }

    private final LinearLayout getFollowBtnContainer() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final ImageView getFollowBtnLeftIv() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final ImageView getFollowBtnRightIv() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final TextView getFollowBtnTv() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // X.InterfaceC1382030lxW
    public LifecycleOwner getLifeCycleOwner() {
        Activity activity = ViewUtils.getActivity(this);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (ComponentActivity) activity;
    }

    public final C19442610vF getUserFollowBlock() {
        return (C19442610vF) this.k.getValue();
    }

    @Override // X.C1D73
    public final void LIZ() {
        int followStatus;
        this.b = true;
        User user = this.h;
        int followerStatus = 0;
        if (user != null) {
            followStatus = user.getFollowStatus();
        } else {
            followStatus = 0;
        }
        User user2 = this.h;
        if (user2 != null) {
            followerStatus = user2.getFollowerStatus();
        }
        LJIIIZ(followStatus, followerStatus);
    }

    public final void LIZIZ() {
        if (this.h == null) {
            return;
        }
        getFollowBtnContainer().setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f084e72));
    }

    @Override // X.InterfaceC1382030lxW
    public void setFollowStatus(int i) {
        LJIIIZ(i, 0);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ProfileAvatarFollowBtn", "com_ss_android_ugc_aweme_profile_ui_ProfileAvatarFollowBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.10XA] */
    public C10X9(Context context) throws Throwable {
        FragmentActivity fragmentActivity;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ProfileMoreItemViewModel profileMoreItemViewModel = null;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 623));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 624));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 625));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 626));
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 627));
        this.l = new C19321610bj() { // from class: X.10XA
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return "others_homepage";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                return "";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(user, "user");
                if (i == 0) {
                    str = "follow_cancel";
                } else {
                    str = "follow";
                }
                if (user.getFollowerStatus() == 1) {
                    str2 = "mutual";
                } else {
                    str2 = "single";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str);
                followUserEvent.LJJLI = "avatar_follow_button";
                followUserEvent.LIZJ = "others_homepage";
                followUserEvent.LJJZ = str2;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                followUserEvent.LJLLLLLL = C2245708kG.LIZ(Integer.valueOf(i));
                followUserEvent.post();
                this.LIZ.LJIIIZ(i, user.getFollowerStatus());
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2a28, this, true);
        getFollowBtnContainer().setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f084e72));
        Activity activity = ViewUtils.getActivity(this);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            profileMoreItemViewModel = (ProfileMoreItemViewModel) ViewModelProviders.of(fragmentActivity).get(ProfileMoreItemViewModel.class);
        }
        this.a = profileMoreItemViewModel;
        C556160Lkp.LIZ.LJJJI(C08CP.LIZ(new ALambdaS922S0100000_38(this, 759)), new AObjectS175S0100000_38(this, 177));
    }

    @Override // X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) {
        CharSequence text;
        int i3;
        setVisibility(0);
        int i4 = R.string.__res_0x7f1125b7;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Resources resources = getResources();
                        if (i2 == 1) {
                            i3 = R.string.__res_0x7f1174ff;
                        } else {
                            i3 = R.string.__res_0x7f11314f;
                        }
                        text = resources.getText(i3);
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        getFollowBtnLeftIv().setVisibility(0);
                        getFollowBtnRightIv().setVisibility(8);
                        if (this.b) {
                            getFollowBtnContainer().setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f084e73));
                        }
                    } else {
                        LIZIZ();
                        text = getResources().getText(R.string.__res_0x7f113291);
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        getFollowBtnLeftIv().setVisibility(8);
                        getFollowBtnRightIv().setVisibility(8);
                    }
                } else {
                    setVisibility(8);
                    return;
                }
            } else {
                LIZIZ();
                text = getResources().getText(R.string.__res_0x7f1125b7);
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                getFollowBtnLeftIv().setVisibility(8);
                getFollowBtnRightIv().setVisibility(0);
            }
        } else {
            LIZIZ();
            Resources resources2 = getResources();
            if (i2 != 1) {
                i4 = R.string.__res_0x7f1132a2;
            }
            text = resources2.getText(i4);
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            getFollowBtnLeftIv().setVisibility(8);
            getFollowBtnRightIv().setVisibility(0);
        }
        User user = this.h;
        if (user != null && user.specialFollowStatus == 1 && i == 1) {
            text = getResources().getString(R.string.__res_0x7f1170a2);
            Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
        }
        getFollowBtnLeftIv().setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
        getFollowBtnRightIv().setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
        getFollowBtnTv().setText(text);
    }
}
